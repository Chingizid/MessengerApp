	let allChats=[];
	let stompClient = null;
	let currentChatId = null;
	let currentRecipient =null;
	let currentSubscription = null;
	const userLogin = /*[[${userLogin}]]*/ 'default';
	
	async function loadChatsFromAPI() {
	    try {
	        const response = await fetch('/api/chats');
	        if (!response.ok) throw new Error('Ошибка загрузки данных');
	        return await response.json();
	    } catch (error) {
	        console.error('Ошибка загрузки чатов:', error);
	        return [];
	    }
	}
	
	function connectWebSocket() {
	    const socket = new SockJS('http://localhost:8080/ws-chat');
	    stompClient = Stomp.over(socket);
	    
	    stompClient.connect({}, function(frame) {
	        console.log('WebSocket подключен');
	    });
	}
	
	function subscribeToChat(chatId){
	    if (currentSubscription) {
	        currentSubscription.unsubscribe();
	    }
	
	    const topic = `/topic/chat.${chatId}`;
	    currentSubscription = stompClient.subscribe(topic, function(message) {
	        const msg = JSON.parse(message.body);
	        displayMessage(msg);
	    });
	}
	
	async function loadChats(){
	    try{
	        allChats = await loadChatsFromAPI();
	        const chatList = document.getElementById('chatList');
	        chatList.innerHTML='';
	        if (allChats.length ===0){
	            chatList.innerHTML = '<h1> Нет чатов </h1>';
	            return;
	        }
	
	        allChats.forEach(chat => {
	            const chatItem = document.createElement('div');
	            chatItem.className = 'chat-cell';
	            chatItem.setAttribute('data-chat-id', chat.id);
	            const companionName = chat.user2.username !== userLogin ? chat.user2.username : chat.user1.username;
	            chatItem.setAttribute('data-companion-name', companionName);
	            chatItem.innerHTML = `
	                <div class="chat-user-name">${companionName}</div>
	                <div class="chat-last-message">Последнее сообщение...</div>
	            `;
	            chatItem.addEventListener('click', () => {
	                openChat(chat.id);
	            });
	            
	            chatList.appendChild(chatItem);
	        });
	    } catch (error) {
	        console.error('Ошибка:', error);
	        document.getElementById('chatList').innerHTML = '<div class="no-chats"><h3>Ошибка загрузки чатов</h3></div>';
	    }
	}
	
	async function showChatHeader(chatId) {
	    allChats= await loadChatsFromAPI();
	    const chat = allChats.find(c => c.id === chatId);
	    if (chat) {
	        const companionName = chat.user2.username !== userLogin ? chat.user2.username : chat.user1.username;
	        const headerSvg = document.getElementById('chatHeader');
	        headerSvg.style.display = 'block';
	        const userNameText = document.getElementById('chatUserName');
	        userNameText.textContent = companionName;
	        document.getElementById('emptyChat').style.display='none';
	    }
	}
	
	let currentActiveChat = null;
	function openChat(chatId) {
	    if (currentActiveChat) {
	        currentActiveChat.classList.remove('active');
	    }
	    
	    const selectedChat = document.querySelector(`[data-chat-id="${chatId}"]`);
	    if (selectedChat) {
	        selectedChat.classList.add('active');
	        currentActiveChat = selectedChat;
	        currentChatId = chatId;
	        currentRecipient = selectedChat.getAttribute('data-companion-name');
	        showChatHeader(chatId);
	        showChatWindow(chatId);
	         const chatMessagesContainer = document.getElementById('messagelist');
	        if (chatMessagesContainer) {
	            chatMessagesContainer.innerHTML = '';
	        }
	        loadMessageHistory(chatId);
	        subscribeToChat(chatId);
	    }
	}
	
	function showChatWindow() {
	    const input = document.querySelector('.message-content');
	    input.value = '';
	    document.getElementById("messageinput").style.display = 'flex';
	}
	
	function displayMessage(msg) {
	    const chatMessagesContainer = document.getElementById('messagelist');
	    if (!chatMessagesContainer) {
	        console.error('Элемент #messagelist не найден');
	        return;
	    }
	
	    const messageBubble = document.createElement('div');
	    messageBubble.classList.add('message-bubble');
	
	    if (msg.sender === userLogin) {
	        messageBubble.classList.add('my-message');
	    } else {
	        messageBubble.classList.add('their-message');
	    }
	
	    messageBubble.textContent = msg.content;
	    chatMessagesContainer.appendChild(messageBubble);
	
	    setTimeout(() => {
	        chatMessagesContainer.scrollTop = chatMessagesContainer.scrollHeight;
	    }, 0);
	}
	
	function sendMessage(content, recipient, chatId) {
	    if (!stompClient || !stompClient.connected) {
	        console.error('WebSocket не подключен');
	        return false;
	    }
	    
	    if (!content || !recipient) {
	        console.error('Не указан текст сообщения или получатель');
	        return false;
	    }
	    
	    const message = {
	        content: content,
	        sender: userLogin,
	        recipient: recipient,
	        conversationId: chatId
	    };
	    
	    console.log('Отправка сообщения:', message);
	    
	    try {
	        stompClient.send("/app/chat.send", {}, JSON.stringify(message));
	        console.log('Сообщение отправлено успешно');
	        return true;
	    } catch (error) {
	        console.error('Ошибка отправки сообщения:', error);
	        return false;
	    }
	}
	async function loadMessageHistory(chatId) {
	    try {
	        const response = await fetch(`/api/chat/${chatId}/messages`);
	        if (!response.ok) throw new Error('Ошибка загрузки истории');
	
	        const messages = await response.json();
	        const container = document.getElementById('messagelist');
	        if (!container) return;
	
	        container.innerHTML = '';
	
	        messages.forEach(msg => {
	            displayMessage({
	                sender: msg.sender,
	                content: msg.content
	            });
	        });
	
	        setTimeout(() => {
	            container.scrollTop = container.scrollHeight;
	        }, 0);
	
	    } catch (error) {
	        console.error('Ошибка:', error);
	    }
	}
	
	const messageContent = document.querySelector('.message-content');
	messageContent.addEventListener('input', function() {
	    this.style.height = 'auto';
	    const newHeight = Math.min(this.scrollHeight, 150);
	    this.style.height = newHeight + 'px';
	});
	
	document.addEventListener('DOMContentLoaded', function() {
	    loadChats().then(() => {
	        connectWebSocket();
	        document.getElementById('sendbtn').addEventListener('click', function() {
	            const input = document.querySelector('.message-content');
	            const content = input.value.trim();
	
	            if (!content) {
	                return;
	            }
	
	            if (sendMessage(content, currentRecipient, currentChatId)) {
	                input.value = '';
	            }
	        });
	    });
	});
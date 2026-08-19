package com.somename.messenger1.messages;

import java.time.LocalDateTime;

public class MessagesDto {
	
	private Integer id;
	private Integer conversationId;
	private String content;
	private String sender;
	private String recipient;
	private LocalDateTime sentAt;
	
	public MessagesDto() {}
	public MessagesDto(Integer id, String content, Integer conversationId, String sender, String recipient, LocalDateTime sentAt) {
		this.id = id;
		this.content= content;
		this.conversationId = conversationId;
		this.sender = sender;
		this.recipient = recipient;
		this.sentAt = sentAt;}
	
	public Integer getId() {return id;}
    public String getContent() {return content;}
    public Integer getConversationId() { return conversationId;}
    public String getSender() { return sender;}
    public String getRecipient() {return recipient;}
    public LocalDateTime getSentAt() { return sentAt; }
    
    public void setRecipient(String recipient) {this.recipient = recipient;}
    public void setSender(String sender) {this.sender = sender;}
    public void setId(Integer id) {this.id = id;}
    public void setContent(String content) {this.content = content;}
    public void setConversationId(Integer conversationId) {this.conversationId = conversationId;}
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; } 
}

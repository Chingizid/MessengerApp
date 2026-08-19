package com.somename.messenger1.messages;

import java.time.LocalDateTime;

import com.somename.messenger1.chats.Conversations;
import com.somename.messenger1.users.Users;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="messages")
public class Messages {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@Column(name ="message", columnDefinition = "TEXT")
	private String message;
	
	@Column(name = "sent_at")
    private LocalDateTime sentAt;
	
	@ManyToOne
	@JoinColumn(name="conversation_id", referencedColumnName="id")
	private Conversations conversations;
	
	@ManyToOne
	@JoinColumn(name="sender_id", referencedColumnName="id")
	private Users users;
	
	public int getId() {return id;}	
	public Conversations getConv() {return conversations;}
	public Users getSender() {return users;}
	public String getMess() {return message;}
	public LocalDateTime getSentAt() { return sentAt; }
	
	public void setMessage(String message) { this.message = message; }
    public void setConversation(Conversations conversation) { this.conversations = conversation; }
    public void setSender(Users sender) { this.users = sender; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }

}

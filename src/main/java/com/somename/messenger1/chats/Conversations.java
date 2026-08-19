package com.somename.messenger1.chats;

import java.util.ArrayList;
import java.util.List;

import com.somename.messenger1.messages.Messages;
import com.somename.messenger1.users.Users;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name="conversations")
public class Conversations {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@ManyToOne
	@JoinColumn(name="user1_id", referencedColumnName="id")
	private Users user1;
	
	@ManyToOne
	@JoinColumn(name="user2_id", referencedColumnName="id")
	private Users user2;
	
	@OneToMany(mappedBy="conversations", cascade = CascadeType.ALL)
	private List<Messages> messagesInConversation = new ArrayList<>();
	
	
	public int getId() { return id; }
    public Users getUser1() { return user1; }
    public Users getUser2() { return user2; }
    public List<Messages> getMessages() { return messagesInConversation; }

    public void setUser1(Users user1) { this.user1 = user1; }
    public void setUser2(Users user2) { this.user2 = user2; }
	
}

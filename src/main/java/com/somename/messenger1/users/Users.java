package com.somename.messenger1.users;

import java.util.ArrayList;
import java.util.List;

import com.somename.messenger1.chats.Conversations;
import com.somename.messenger1.messages.Messages;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class Users {
	
	@Id
	@Column(name="id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="login")
	private String user;
	
	@Column(name="password")
	private String password;
	
	@OneToMany(mappedBy = "users",
			cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = false )
    private List<Messages> sentMessages = new ArrayList<>();

    @OneToMany(mappedBy = "user1", 
    		cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = false )
    private List<Conversations> conversationsAsUser1 = new ArrayList<>();
 
    @OneToMany(mappedBy = "user2", 
    		cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = false )
    private List<Conversations> conversationsAsUser2 = new ArrayList<>();
    
	public String getUser() {return user;}
	public String getPassword() {return password;}
	public int getId() {return id;}
	public List<Messages> getSentMessages() {return sentMessages; }
	
	public void setUser(String user) {this.user = user;}
	public void setPassword(String password) {this.password=password;}
}

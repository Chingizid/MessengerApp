package com.somename.messenger1.chats;

import com.somename.messenger1.users.UserDto;

public class ConverDto {
	private int id;
	private UserDto user1;
	private UserDto user2;
	private UserDto companion;
	private String lastMessage; 
	
	public ConverDto() {}
	public ConverDto(int id, UserDto user1, UserDto user2, UserDto companion, String lastMessage) {
		this.user1 = user1;
		this.user2= user2;
		this.companion = companion;
		this.id = id;
		this.lastMessage = lastMessage;
	}
	
	public UserDto getCompanion() { return companion; }
	public String getLastMessage() { return lastMessage; }
	


	public UserDto getUser1() {return user1;}
	public UserDto getUser2() {return user2;}
	public int getId() {return id;}
	public static ConverDto fromEntity(Conversations chat, int currentUserId,String lastMessageText) {
        UserDto u1 = UserDto.fromEntity(chat.getUser1());
        UserDto u2 = UserDto.fromEntity(chat.getUser2());

        UserDto companion = (chat.getUser1().getId() == currentUserId) ? u2 : u1;
        
        return new ConverDto(chat.getId(), u1, u2, companion,lastMessageText);
    }
	
	public void setUser1(UserDto user1) {this.user1 = user1;}
	public void setUser2(UserDto user2) {this.user2 = user2;}
	public void setCompanion(UserDto companion) { this.companion = companion; }
	public void setLastMessage(String lastMessage) { this.lastMessage = lastMessage; }
}

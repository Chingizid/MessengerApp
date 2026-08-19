package com.somename.messenger1.users;

public class UserDto {
	private int id;
	private String login;
	
	public UserDto() {}
	public UserDto(int id,String login) {
		this.id=id;
        this.login = login;
	}
	
	public int getId() {return id;}
    public String getUsername() { return login;}
    public static UserDto fromEntity(Users user) {
        return new UserDto(
            user.getId(),
            user.getUser()
        );
    }
}

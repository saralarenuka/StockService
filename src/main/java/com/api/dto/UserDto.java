package com.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class UserDto {

	private Integer uId;
    private String uname;
    private BigDecimal email;
    private String role;
    private String phoneNo; 
    private LocalDateTime createdDate;
    private LocalDateTime modifiedDate;
	public UserDto(Integer uId, String uname, BigDecimal email, String role, String phoneNo, LocalDateTime createdDate,
			LocalDateTime modifiedDate) {
		super();
		this.uId = uId;
		this.uname = uname;
		this.email = email;
		this.role = role;
		this.phoneNo = phoneNo;
		this.createdDate = createdDate;
		this.modifiedDate = modifiedDate;
	}
	public UserDto() {
		super();
	}
	public Integer getuId() {
		return uId;
	}
	public void setuId(Integer uId) {
		this.uId = uId;
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public BigDecimal getEmail() {
		return email;
	}
	public void setEmail(BigDecimal email) {
		this.email = email;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
	public LocalDateTime getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(LocalDateTime modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	@Override
	public String toString() {
		return "UserDto [uId=" + uId + ", uname=" + uname + ", email=" + email + ", role=" + role + ", phoneNo="
				+ phoneNo + ", createdDate=" + createdDate + ", modifiedDate=" + modifiedDate + "]";
	}

   
    
}

package com.cpt.payments.pojo.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Data {
	
	@JsonProperty("Username")
    private String username;

    @JsonProperty("Password")
    private String password;

    @JsonProperty("NotificationURL")
    private String notificationURL;

    @JsonProperty("EndUserID")
    private String endUserID;

    @JsonProperty("MessageID")
    private String messageID;

    @JsonProperty("Attributes")
    private Attributes attributes;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getNotificationURL() {
		return notificationURL;
	}

	public void setNotificationURL(String notificationURL) {
		this.notificationURL = notificationURL;
	}

	public String getEndUserID() {
		return endUserID;
	}

	public void setEndUserID(String endUserID) {
		this.endUserID = endUserID;
	}

	public String getMessageID() {
		return messageID;
	}

	public void setMessageID(String messageID) {
		this.messageID = messageID;
	}

	public Attributes getAttributes() {
		return attributes;
	}

	public void setAttributes(Attributes attributes) {
		this.attributes = attributes;
	}

	@Override
	public String toString() {
		return "Data [username=" + username + ", password=" + password + ", notificationURL=" + notificationURL
				+ ", endUserID=" + endUserID + ", messageID=" + messageID + ", attributes=" + attributes + "]";
	}
}

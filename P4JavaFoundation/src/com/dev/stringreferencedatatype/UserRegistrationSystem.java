package com.dev.stringreferencedatatype;

public class UserRegistrationSystem {

	private String userName, email, password;

	public UserRegistrationSystem(String userName, String email, String password) {
		if (userName.contains(" ") == true) {
			this.userName = userName;
		} else {
			System.out.println("Username must have firstName and the lastName");
		}
		if (email.contains("@") && email.contains(".com")) {
			this.email = email;
		} else {
			System.out.println("Email should contain '@' and '.com'");
		}
		if (password.length() >= 8) {
			boolean capLetter, smallLetter, digit, specialChar;
			capLetter = smallLetter = digit = specialChar = false;
			for (int i = 0; i < password.length(); i++) {
				if (password.charAt(i) >= 'A' && password.charAt(i) <= 'Z')
					capLetter = true;
				else if (password.charAt(i) >= 'a' && password.charAt(i) <= 'z')
					smallLetter = true;
				else if (password.charAt(i) >= '0' && password.charAt(i) <= '9')
					digit = true;
				else
					specialChar = true;
			}
			if (capLetter && smallLetter && digit && specialChar) {
				this.password = password;
			} else {
				System.out.println(
						"Password must contain minimum 8 digits with atleast a capital letter, a small letter, a special character, and a digit");
			}
		} else {
			System.out.println(
					"Password must contain minimum 8 digits with atleast a capital letter, a small letter, a special character, and a digit");
		}
	}

	public void getDetails() {
		System.out.println("Username: " + userName + "\nEmail: " + email);
	}

	public static void main(String[] args) {
		
		String str = "hello";
		System.out.println(str.replace("l", "LL"));
		System.out.println(str);

		UserRegistrationSystem obj = new UserRegistrationSystem("Steve Smith", "stevesmith@gmail.com", "hello123");
		obj.getDetails();

	}

}

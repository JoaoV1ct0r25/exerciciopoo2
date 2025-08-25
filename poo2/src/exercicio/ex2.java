package exercicio;

import expoo.AccountService;
import expoo.EmailService;
import expoo.LogService;

public class ex2 {

	public static void main(String[] args) {
			AccountService accountService = new AccountService();
			EmailService emailService = new EmailService();
			LogService logService = new LogService();
			
			String email = "victoremanuel@gmail.com";
			String username = "Victor Emanuel";
			
			String msgAccount = accountService.creatAccount(username, email);
			String msgEmail = emailService.sendEmailConfimation(email);
			String msgLog = logService.logAccountCreation(username);
			
			System.out.println(msgAccount);
			System.out.println(msgEmail);
			System.out.println(msgLog);
			
		}
}

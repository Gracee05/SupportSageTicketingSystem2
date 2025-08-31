package com.example.SupportSageTicketingSystem.service;

import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class MailService {

	private static final Logger log = LoggerFactory.getLogger(MailService.class);

	@Value("${sendgrid.apiKey:}")
	private String sendgridApiKey;

	@Value("${app.mail.from:noreply@supportsage}")
	private String fromAddress;

	public void sendEmail(String to, String subject, String body) {
		if (sendgridApiKey == null || sendgridApiKey.isEmpty()) {
			// Dev fallback: log the email so codes can be retrieved without SendGrid
			log.info("[DEV EMAIL - NOT SENT] to={}, subject={}, body={}", to, subject, body);
			return;
		}
		Email from = new Email(fromAddress);
		Email toEmail = new Email(to);
		Content content = new Content("text/plain", body);
		Mail mail = new Mail(from, subject, toEmail, content);
		SendGrid sg = new SendGrid(sendgridApiKey);
		Request request = new Request();
		try {
			request.setMethod(Method.POST);
			request.setEndpoint("mail/send");
			request.setBody(mail.build());
			Response response = sg.api(request);
			log.debug("SendGrid response status: {}", response.getStatusCode());
		} catch (IOException ex) {
			log.error("Failed to send email via SendGrid", ex);
		}
	}
}



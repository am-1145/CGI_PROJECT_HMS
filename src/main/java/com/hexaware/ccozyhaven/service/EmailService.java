package com.hexaware.ccozyhaven.service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.SimpleMailMessage;

import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.mail.javamail.MimeMessageHelper;

import org.springframework.stereotype.Service;

import org.springframework.web.multipart.MultipartFile;

import com.itextpdf.kernel.colors.DeviceRgb;

import com.itextpdf.kernel.pdf.PdfDocument;

import com.itextpdf.kernel.pdf.PdfWriter;

import com.itextpdf.layout.Document;

import com.itextpdf.layout.borders.SolidBorder;

import com.itextpdf.layout.element.Paragraph;

import com.itextpdf.layout.properties.TextAlignment;

import jakarta.mail.MessagingException;

import jakarta.mail.internet.MimeMessage;

import jakarta.mail.util.ByteArrayDataSource;

@Service

public class EmailService {

	Logger log = LoggerFactory.getLogger(EmailService.class);

	@Autowired
	private JavaMailSender mailSender;

	public void updatedStatus(String toEmail, String name, String status, long reservationId, LocalDate checkInDate,
			LocalDate checkOutDate, String hotelName) throws MessagingException {



		String greetings = "Dear " + name + ",\n\n";

		String statusDetails = "Reservation Details: \n\n" +

				"Reservation Id: " + reservationId + "\n" +

				"Resrvation Status: " + status + "\n" +

				"Check In date: " + checkInDate + "\n" + "Check out Date: " + checkOutDate + "\n" + "Hotel Name: "
				+ hotelName + "\n" +

				"Customer Email Id: " + toEmail;

		String emailCOntent = greetings + "\n" +

				statusDetails + "\n\n" +

				"Thanks for choosing CozyHaven. Have a pleasant Stay";

		String htmlContent = "<html><body>" +

				"<h3>Dear " + name + ",</h3>" +

				"<p>⬇️ Below are your reservation details: ⬇️</p>" +

				"<table border='1'>" +

				"<tr><td>Reservation Id</td><td>" + reservationId + "</td></tr>" +

				"<tr><td>Reservation Status</td><td>" + status + "</td></tr>" + "<tr><td>Check In Date</td><td>"
				+ checkInDate + "</td></tr>" + "<tr><td>Check Out Date</td><td>" + checkOutDate + "</td></tr>"
				+ "<tr><td>Hotel Name</td><td>" + hotelName + "</td></tr>" +

				"<tr><td>Customer Email ID</td><td>" + toEmail + "</td></tr></table>" +

				"<p>🙏 Thanks for choosing CozyHaven 🙏 Take it From Us. You're in Good Hands</p>" +

				"</body></html>";
		log.info("Email service started");

		MimeMessage mimeMessage = mailSender.createMimeMessage();

		MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);

		mimeMessageHelper.setTo(toEmail);

		mimeMessageHelper.setSubject("Resrvation Details | CozyHaven");

		mimeMessageHelper.setText(htmlContent, true);

		mailSender.send(mimeMessage);

		log.info("Mail sent sent successfully");

	}

}

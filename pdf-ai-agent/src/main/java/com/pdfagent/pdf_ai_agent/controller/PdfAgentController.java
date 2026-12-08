package com.pdfagent.pdf_ai_agent.controller;

import com.pdfagent.pdf_ai_agent.dto.PdfAgentResponse;
import com.pdfagent.pdf_ai_agent.service.PdfAgentService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/pdf-agent")
public class PdfAgentController {

	private final PdfAgentService pdfAgentService;

	public PdfAgentController(PdfAgentService pdfAgentService) {
		this.pdfAgentService = pdfAgentService;
	}

	@PostMapping(value = "/ask", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public PdfAgentResponse ask(@RequestParam("file") MultipartFile file, @RequestParam("message") String message) {

		return pdfAgentService.ask(file, message);
	}
}
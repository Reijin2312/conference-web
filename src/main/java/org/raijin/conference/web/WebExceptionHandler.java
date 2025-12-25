package org.raijin.conference.web;

import org.raijin.conference.error.NotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletResponse;

@ControllerAdvice(basePackages = "org.raijin.conference.web")
@Controller
public class WebExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public String notFound(NotFoundException ex, Model model, HttpServletResponse resp) {
        resp.setStatus(404);
        model.addAttribute("status", 404);
        model.addAttribute("error", "Not Found");
        model.addAttribute("message", ex.getMessage());
        return "error";
    }

    @ExceptionHandler({IllegalStateException.class, DataIntegrityViolationException.class})
    public String conflict(Exception ex, Model model, HttpServletResponse resp) {
        resp.setStatus(409);
        model.addAttribute("status", 409);
        model.addAttribute("error", "Conflict");
        model.addAttribute("message", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String other(Exception ex, Model model, HttpServletResponse resp) {
        resp.setStatus(500);
        model.addAttribute("status", 500);
        model.addAttribute("error", "Internal Server Error");
        model.addAttribute("message", ex.getMessage());
        return "error";
    }
}

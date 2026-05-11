package web.handler;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import web.service.LoginService;
import web.service.MathQuestionService;

@Controller
@RequestMapping("/")
public class RoutingServlet {

	@GetMapping("/")
	public String welcome() {
		System.out.println("Welcome page opened.");
		return "view-welcome";
	}

	@GetMapping("/login")
	public String loginView() {
		System.out.println("Login page opened.");
		return "view-login";
	}

	@PostMapping("/login")
	public RedirectView login(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		System.out.println("Login form submitted.");

		String username = request.getParameter("username");
		String password = request.getParameter("passwd");
		String dob = request.getParameter("dob");

		System.out.println("Username: " + username);
		System.out.println("Password: " + password);
		System.out.println("DOB: " + dob);

		if (LoginService.login(username, password, dob)) {
			System.out.println("Login successful. Redirecting to Q1.");
			return new RedirectView("/q1", true);
		}

		System.out.println("Login failed. Redirecting back to login.");
		redirectAttributes.addFlashAttribute("message", "Incorrect credentials.");
		return new RedirectView("/login", true);
	}

	@GetMapping("/q1")
	public String q1View() {
		System.out.println("Q1 page opened.");
		return "view-q1";
	}

	@PostMapping("/q1")
	public RedirectView q1(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		System.out.println("Q1 form submitted.");

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		System.out.println("Q1 number1: " + number1);
		System.out.println("Q1 number2: " + number2);
		System.out.println("Q1 user answer: " + resultUser);

		Double calculatedResult = MathQuestionService.q1Addition(number1, number2);

		if (calculatedResult == null || resultUser == null || resultUser.isEmpty()) {
			System.out.println("Q1 invalid input.");
			redirectAttributes.addFlashAttribute("message", "Please enter valid numbers.");
			return new RedirectView("/q1", true);
		}

		try {
			Double userAnswer = Double.valueOf(resultUser);
			System.out.println("Q1 correct answer: " + calculatedResult);

			if (calculatedResult.equals(userAnswer)) {
				System.out.println("Q1 correct. Redirecting to Q2.");
				return new RedirectView("/q2", true);
			}
		} catch (NumberFormatException e) {
			System.out.println("Q1 answer was not a valid number.");
			redirectAttributes.addFlashAttribute("message", "Please enter a valid answer.");
			return new RedirectView("/q1", true);
		}

		System.out.println("Q1 wrong answer. Staying on Q1.");
		redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		return new RedirectView("/q1", true);
	}

	@GetMapping("/q2")
	public String q2View() {
		System.out.println("Q2 page opened.");
		return "view-q2";
	}

	@PostMapping("/q2")
	public RedirectView q2(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		System.out.println("Q2 form submitted.");

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		System.out.println("Q2 number1: " + number1);
		System.out.println("Q2 number2: " + number2);
		System.out.println("Q2 user answer: " + resultUser);

		Double calculatedResult = MathQuestionService.q2Subtraction(number1, number2);

		if (calculatedResult == null || resultUser == null || resultUser.isEmpty()) {
			System.out.println("Q2 invalid input.");
			redirectAttributes.addFlashAttribute("message", "Please enter valid numbers.");
			return new RedirectView("/q2", true);
		}

		try {
			Double userAnswer = Double.valueOf(resultUser);
			System.out.println("Q2 correct answer: " + calculatedResult);

			if (calculatedResult.equals(userAnswer)) {
				System.out.println("Q2 correct. Redirecting to Q3.");
				return new RedirectView("/q3", true);
			}
		} catch (NumberFormatException e) {
			System.out.println("Q2 answer was not a valid number.");
			redirectAttributes.addFlashAttribute("message", "Please enter a valid answer.");
			return new RedirectView("/q2", true);
		}

		System.out.println("Q2 wrong answer. Staying on Q2.");
		redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		return new RedirectView("/q2", true);
	}

	@GetMapping("/q3")
	public String q3View() {
		System.out.println("Q3 page opened.");
		return "view-q3";
	}

	@PostMapping("/q3")
	public RedirectView q3(HttpServletRequest request, RedirectAttributes redirectAttributes) {
		System.out.println("Q3 form submitted.");

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		System.out.println("Q3 number1: " + number1);
		System.out.println("Q3 number2: " + number2);
		System.out.println("Q3 user answer: " + resultUser);

		Double calculatedResult = MathQuestionService.q3Multiplication(number1, number2);

		if (calculatedResult == null || resultUser == null || resultUser.isEmpty()) {
			System.out.println("Q3 invalid input.");
			redirectAttributes.addFlashAttribute("message", "Please enter valid numbers.");
			return new RedirectView("/q3", true);
		}

		try {
			Double userAnswer = Double.valueOf(resultUser);
			System.out.println("Q3 correct answer: " + calculatedResult);

			if (calculatedResult.equals(userAnswer)) {
				System.out.println("Q3 correct. Redirecting to complete page.");
				redirectAttributes.addFlashAttribute("message", "Congratulations! You completed the STEM game.");
				return new RedirectView("/complete", true);
			}
		} catch (NumberFormatException e) {
			System.out.println("Q3 answer was not a valid number.");
			redirectAttributes.addFlashAttribute("message", "Please enter a valid answer.");
			return new RedirectView("/q3", true);
		}

		System.out.println("Q3 wrong answer. Staying on Q3.");
		redirectAttributes.addFlashAttribute("message", "Wrong answer, try again.");
		return new RedirectView("/q3", true);
	}

	@GetMapping("/complete")
	public String completeView() {
		System.out.println("Complete page opened.");
		return "view-complete";
	}
}
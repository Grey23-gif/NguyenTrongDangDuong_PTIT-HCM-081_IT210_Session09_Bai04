@Controller
@SessionAttributes("shopForm")
public class ShopRegistrationController {

    @ModelAttribute("shopForm")
    public ShopRegistrationForm setUpForm() {
        return new ShopRegistrationForm();
    }

    @GetMapping("/step-1")
    public String showStep1(@ModelAttribute("shopForm") ShopRegistrationForm form) {
        return "registration/step-1";
    }

    @PostMapping("/step-2")
    public String processStep1(@ModelAttribute("shopForm") ShopRegistrationForm form) {
        return "registration/step-2";
    }

    @PostMapping("/step-3")
    public String processStep2(@ModelAttribute("shopForm") ShopRegistrationForm form) {
        return "registration/step-3";
    }

    @PostMapping("/complete")
    public String finishRegistration(
            @ModelAttribute("shopForm") ShopRegistrationForm form,
            SessionStatus status
    ) {
        status.setComplete();

        return "registration/success";
    }
}
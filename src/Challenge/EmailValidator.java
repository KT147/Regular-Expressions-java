package Challenge;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidator {

	public static void main(String[] args) {
		String validEmails = """
			john.boy@valid.com
			john.boy@invalid
			jane.doe-smith@valid.co.uk
			jane_Doe1976@valid.co.uk
			bob-1964@valid.net
			""";


		String invalidEmails = """
			bob!@invalid.com
			elaine@valid-test.com.au
			elaineinvalid1983@.com
			david@valid.io
			david@invalid..com
			""";

		Pattern emailPattern =
				Pattern.compile("([a-z_0-9]+)",
						Pattern.CASE_INSENSITIVE);

		Matcher m = emailPattern.matcher(validEmails);
		m.results()
				.forEach(mr -> System.out.println(mr.group()));
	}
}

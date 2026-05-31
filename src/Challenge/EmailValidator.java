package Challenge;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailValidator {

	public static void main(String[] args) {
		String emails = """
				john.boy@valid.com
				jane.doe-smith@valid.co.uk
				jane_Doe1976@valid.co.uk
				bob-1964@valid.net
				elaine@valid-test.com.au
				david@valid.io
				
				john.boy@invalid
				bob!@invalid.com
				elaineinvalid1983@.com
				david@invalid..com
				""";


		Pattern emailPattern =
				Pattern.compile("^[a-z0-9._%+-]+@[a-z0-9-]+(\\.[a-z0-9-]+)+$",
						Pattern.CASE_INSENSITIVE);

		for (String email : emails.split("\\R")) {
			email = email.trim();
			if (emailPattern.matcher(email).matches()) {
				System.out.println(email);
			}
		}
	}
}

package Challenge;

public class Main {

    public static void main(String[] args) {

        String string = "Hello, World!" ;

        String[] patterns = {
                ".*Hello,.*",
                ".*World!.*",
        };

        for (String pattern : patterns) {
            System.out.println(string.matches(pattern));
        }

        String regex = "[A-Z].+[.?!]" ;

        String[] sentences = {
                "The bike is red, and has flat tires.",
                "I am a new student.",
                "I love being a new L.P.A. Student!",
                "How are you, Mary?",
                "hello world.",
                "How are you?"
        };

        for (String s : sentences) {
            System.out.println(s.matches(regex));
        }


    }
}

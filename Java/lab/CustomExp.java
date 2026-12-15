class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

class CustomExp {
    void checkAge(int age) throws InvalidAgeException {
        if (age < 18)
            throw new InvalidAgeException("Not eligible to vote.");
        else
            System.out.println("Eligible to vote.");
    }

    public static void main(String args[]) {
        CustomExp obj = new CustomExp();

        try {
            obj.checkAge(20);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
package ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    public List<String> getNumbers() {
        List<String> numbers = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            numbers.add(getNumber(i));
        }

        return numbers;
    }

    private String getNumber(int number) {
        if (isMultiple(number, 3) && isMultiple(number, 5)) {
            return "FizzBuzz";
        }

        if (isMultiple(number, 3)) {
            return "Fizz";
        }

        if (isMultiple(number, 5)) {
            return "Buzz";
        }

        return String.valueOf(number);
    }

    private boolean isMultiple(int number, int multiple) {
        return number % multiple == 0;
    }
}

package Homework11;

import java.util.HashMap;
import java.util.Map;

public class PasswordChecker {

    private int minLength;
    private int maxRepeat;

    public void setMinLength(int minLength) {
        if (minLength > 0) {
            this.minLength = minLength;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void setMaxRepeats(int maxRepeat) {
        if (maxRepeat > 0) {
            this.maxRepeat = maxRepeat;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public boolean verify(String password) {
        try {
            if (password.length() >= this.minLength) {
                return countOccurrences(password, this.maxRepeat);
            }
        } catch (IllegalArgumentException e) {
            return false;
        }
        return false;
    }

    public boolean countOccurrences(String password, int maxRepeat) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : password.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
            if (map.get(c) > maxRepeat) {
                return false;
            }
        }
        return true;
    }

}

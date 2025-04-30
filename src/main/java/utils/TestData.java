package utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class TestData {

    public static String email;
    public static String password;
    public static String name;
    public static String firstname;
    public static String lastname;
    public static String companyName;
    public static String state;
    public static String city;
    public static String cardholder;
    public static String zipcode;
    public static String phoneNumber;    
    public static String cardNumberValue;
    public static String cvvValue;
    public static String monthValue;
    public static String yearValue;

    static Map<String, String[]> stateCityMap = new HashMap<>();
    static Map<String, int[]> cityPinCodeMap = new HashMap<>();

    static {
        // Mapping State with its Cities
        stateCityMap.put("Delhi", new String[]{"Delhi"});
        stateCityMap.put("Rajasthan", new String[]{"Jaipur", "Jodhpur", "Udaipur"});
        stateCityMap.put("Maharashtra", new String[]{"Mumbai", "Pune", "Nagpur"});
        stateCityMap.put("Karnataka", new String[]{"Bangalore", "Mysore"});
        stateCityMap.put("Uttar Pradesh", new String[]{"Noida", "Lucknow", "Kanpur"});
        stateCityMap.put("Gujarat", new String[]{"Ahmedabad", "Surat", "Vadodara"});

        // Mapping cities to pin codes
        cityPinCodeMap.put("Delhi", new int[]{110001, 110002, 110003, 110011, 110012});
        cityPinCodeMap.put("Jaipur", new int[]{302001, 302002, 302003});
        cityPinCodeMap.put("Jodhpur", new int[]{342001, 342002, 342003});
        cityPinCodeMap.put("Udaipur", new int[]{313001, 313002, 313003});
        cityPinCodeMap.put("Mumbai", new int[]{400001, 400002, 400003});
        cityPinCodeMap.put("Pune", new int[]{411001, 411002, 411003});
        cityPinCodeMap.put("Nagpur", new int[]{440001, 440002, 440003});
        cityPinCodeMap.put("Bangalore", new int[]{560001, 560002, 560003});
        cityPinCodeMap.put("Mysore", new int[]{570001, 570002, 570003});
        cityPinCodeMap.put("Noida", new int[]{201301, 201302, 201303});
        cityPinCodeMap.put("Lucknow", new int[]{226001, 226002, 226003});
        cityPinCodeMap.put("Kanpur", new int[]{208001, 208002, 208003});
        cityPinCodeMap.put("Ahmedabad", new int[]{380001, 380002, 380003});
        cityPinCodeMap.put("Surat", new int[]{395001, 395002, 395003});
        cityPinCodeMap.put("Vadodara", new int[]{390001, 390002, 390003});

        // Generate dynamic data
        name = generateRandomName();
        firstname = generateRandomFirstName();
        lastname = generateRandomLastName();
        companyName = generateRandomCompanyName();
        cardholder = name; // same name use for cardholder
        state = generateRandomState();
        city = generateCityBasedOnState(state);
        zipcode = generatePinCodeForCity(city);  // Generating correct PinCode
        phoneNumber = generateRandomPhoneNumber();
        
        cardNumberValue = generateRandomCardNumber();
        cvvValue = generateRandomCVV();
        monthValue = generateRandomExpiryMonth();
        yearValue = generateRandomExpiryYear();
    }

    public static String generateRandomName() {
        String[] firstNames = {"Amit", "Ravi", "Suman", "Neha", "Gautam", "Priya", "Rahul"};
        String[] lastNames = {"Sharma", "Verma", "Singh", "Kumar", "Mehta", "Yadav", "Rana"};
        return firstNames[new Random().nextInt(firstNames.length)] + " " + lastNames[new Random().nextInt(lastNames.length)];
    }

    public static String generateRandomFirstName() {
        String[] firstNames = {"Amit", "Ravi", "Suman", "Neha", "Gautam", "Priya", "Rahul"};
        return firstNames[new Random().nextInt(firstNames.length)];
    }

    public static String generateRandomLastName() {
        String[] lastNames = {"Sharma", "Verma", "Singh", "Kumar", "Mehta", "Yadav", "Rana"};
        return lastNames[new Random().nextInt(lastNames.length)];
    }

    public static String generateRandomCompanyName() {
        String[] companyNames = {"G S Software Solution", "Google Technologies", "Singhtech Info", "Kumar Technology", "Tech Singh"};
        return companyNames[new Random().nextInt(companyNames.length)];
    }

    public static String generateRandomState() {
        Object[] states = stateCityMap.keySet().toArray();
        return (String) states[new Random().nextInt(states.length)];
    }

    public static String generateCityBasedOnState(String state) {
        String[] cities = stateCityMap.get(state);
        return cities[new Random().nextInt(cities.length)];
    }

    public static String generatePinCodeForCity(String city) {
        int[] pinCodes = cityPinCodeMap.get(city);
        if (pinCodes != null && pinCodes.length > 0) {
            return String.valueOf(pinCodes[new Random().nextInt(pinCodes.length)]);
        }
        return "000000"; // Default fallback pin code
    }

    public static String generateRandomPhoneNumber() {
        int first = 7 + new Random().nextInt(3); // starting digit 7, 8, or 9
        int rest = 100000000 + new Random().nextInt(900000000); // rest of the digits
        return first + String.valueOf(rest);
    }

    // Generate Random Card Number with valid format
    public static String generateRandomCardNumber() {
        Random rand = new Random();
        String bin = rand.nextBoolean() ? "4" + (rand.nextInt(900000) + 100000) : (rand.nextInt(5) + 51) + String.valueOf(rand.nextInt(900000) + 100000);
        StringBuilder cardNumber = new StringBuilder(bin);
        while (cardNumber.length() < 16) {
            cardNumber.append(rand.nextInt(10));
        }
        return cardNumber.toString();
    }

    // Luhn Algorithm to validate Card Number
    public static boolean isValidCardNumber(String cardNumber) {
        int sum = 0;
        boolean shouldDouble = false;
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(cardNumber.charAt(i));
            if (shouldDouble) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
            shouldDouble = !shouldDouble;
        }
        return sum % 10 == 0;
    }

    public static String generateRandomCVV() {
        return String.valueOf(100 + new Random().nextInt(900)); // 3 digit CVV
    }

    public static String generateRandomExpiryMonth() {
        return String.format("%02d", 1 + new Random().nextInt(12)); // Always 2 digits like 01, 02
    }

    public static String generateRandomExpiryYear() {
        int currentYear = java.time.Year.now().getValue();
        return String.valueOf(currentYear + new Random().nextInt(10)); // Current year to 10 years ahead
    }
}

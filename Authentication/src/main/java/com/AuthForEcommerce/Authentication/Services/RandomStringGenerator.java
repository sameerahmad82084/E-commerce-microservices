package com.AuthForEcommerce.Authentication.Services;


    import java.util.Random;

    public class RandomStringGenerator {

        public static String get() {

            String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
            int length = 10;

            Random random = new Random();
            StringBuilder result = new StringBuilder();

            for (int i = 0; i < length; i++) {
                int index = random.nextInt(characters.length());
                result.append(characters.charAt(index));
            }

            return result.toString();
        }
    }


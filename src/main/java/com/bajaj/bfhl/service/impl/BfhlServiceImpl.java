package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import com.bajaj.bfhl.service.BfhlService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Value("${bfhl.user.name:john_doe}")
    private String userName;

    @Value("${bfhl.user.dob:17091999}")
    private String userDob;

    @Value("${bfhl.user.email:john@xyz.com}")
    private String userEmail;

    @Value("${bfhl.user.roll_number:ABCD123}")
    private String userRollNumber;

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;
        StringBuilder allAlphabets = new StringBuilder();

        if (request != null && request.getData() != null) {
            for (String s : request.getData()) {
                if (s == null || s.isEmpty()) continue;

                // Extract all alphabetical characters for the concat_string
                for (char c : s.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allAlphabets.append(c);
                    }
                }

                if (s.matches("^-?[0-9]+$")) {
                    try {
                        long num = Long.parseLong(s);
                        sum += num;
                        if (num % 2 == 0) {
                            evenNumbers.add(s);
                        } else {
                            oddNumbers.add(s);
                        }
                    } catch (NumberFormatException e) {
                        specialCharacters.add(s);
                    }
                } else if (s.matches("^[a-zA-Z]+$")) {
                    alphabets.add(s.toUpperCase());
                } else {
                    specialCharacters.add(s);
                }
            }
        }

        String concatString = generateAlternatingCapsReverse(allAlphabets.toString());

        String userId = userName.toLowerCase() + "_" + userDob;

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(userId)
                .email(userEmail)
                .rollNumber(userRollNumber)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(sum))
                .concatString(concatString)
                .build();
    }

    private String generateAlternatingCapsReverse(String alphabetsStr) {
        String reversed = new StringBuilder(alphabetsStr).reverse().toString();
        StringBuilder result = new StringBuilder();
        boolean toUpper = true;

        for (char c : reversed.toCharArray()) {
            if (toUpper) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
            toUpper = !toUpper;
        }
        return result.toString();
    }
}

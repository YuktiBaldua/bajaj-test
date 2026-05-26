package com.bajaj.api.service;
import com.bajaj.api.dto.RequestDto;
import com.bajaj.api.dto.ResponseDto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {
    @Override
    public ResponseDto processData(RequestDto request) {
        ResponseDto res = new ResponseDto();
        res.is_success = true;
        res.user_id = "yukti_baldua_19072005";
        res.email = "yuktibaldua230984@acropolis.in";
        res.roll_number = "0827IT231153";
        res.even_numbers = new ArrayList<>();
        res.odd_numbers = new ArrayList<>();
        res.alphabets = new ArrayList<>();
        res.special_characters = new ArrayList<>();
        
        long sum = 0;
        StringBuilder alphaConcat = new StringBuilder();

        if (request.getData() != null) {
            for (String item : request.getData()) {
                if (item == null || item.isEmpty()) continue;
                if (item.matches("-?\\d+")) {
                    long num = Long.parseLong(item);
                    sum += num;
                    if (num % 2 == 0) res.even_numbers.add(item);
                    else res.odd_numbers.add(item);
                } else if (item.matches("[a-zA-Z]+")) {
                    res.alphabets.add(item.toUpperCase());
                    alphaConcat.append(item);
                } else {
                    res.special_characters.add(item);
                }
            }
        }
        res.sum = String.valueOf(sum);

        String reversed = alphaConcat.reverse().toString();
        StringBuilder finalConcat = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) finalConcat.append(Character.toUpperCase(c));
            else finalConcat.append(Character.toLowerCase(c));
        }
        res.concat_string = finalConcat.toString();

        return res;
    }
}

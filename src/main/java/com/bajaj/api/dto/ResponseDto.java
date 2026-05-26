package com.bajaj.api.dto;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
public class ResponseDto {
    @JsonProperty("is_success") public boolean is_success;
    public String user_id;
    public String email;
    public String roll_number;
    public List<String> odd_numbers;
    public List<String> even_numbers;
    public List<String> alphabets;
    public List<String> special_characters;
    public String sum;
    public String concat_string;
}

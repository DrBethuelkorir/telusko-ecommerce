package com.kiptoo.e_com_tel.Response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.kiptoo.e_com_tel.Dtos.UsersDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsersResponse {
    private Long statusCode;
    private String message;
    private UsersDto usersDto;
    private List<UsersDto> usersDtoList;
}

package com.kiptoo.e_com_tel.Response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.kiptoo.e_com_tel.Dtos.ProductsDto;
import com.kiptoo.e_com_tel.Dtos.RolesDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RolesResponse {
    private int statusCode;
    private String message;
    private RolesDto rolesDto;
    private List<RolesDto> RolesDtoList;
}

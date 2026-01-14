package com.tt.accounts.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public abstract class RequestDto
{
    private final String RequestCode;
    private final String RequstId;

    public RequestDto(String requestCode, String requstId)
    {
        RequestCode = requestCode;
        RequstId = requstId;
    }
}

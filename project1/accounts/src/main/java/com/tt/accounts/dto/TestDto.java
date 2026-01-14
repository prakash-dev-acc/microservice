package com.tt.accounts.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@JsonNaming(PropertyNamingStrategies.UpperCamelCaseStrategy.class)
@ToString
@Getter
@Setter
@Schema(name = "Test Api")
public class TestDto extends RequestDto
{
    public TestDto(String requestCode, String requstId)
    {
        super("UserAdd", "1234567890");
    }

    @Schema(name = "Name", description = "Name of customer")
    private String Name;
    private Long Id;
    private String Note;

    private List<Channel> Channels;

    @Data
    @ToString
    @JsonNaming(PropertyNamingStrategies.UpperCamelCaseStrategy.class)
    public static class Channel{

        private String X;
        private String Y;
        private String Z;

    }
}


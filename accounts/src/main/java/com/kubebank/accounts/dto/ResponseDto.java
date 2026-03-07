package com.kubebank.accounts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author Ashwani Kumar
 * Created on 06/03/26.
 */
@Data
@AllArgsConstructor
public class ResponseDto {

    private String statusCode;

    private String statusMsg;
}

package com.stock.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class MessageResponse {
  private String message;
  private Boolean success;
  private Object data;

  public MessageResponse(String message, boolean success) {
    this.message=message;
    this.success=success;

  }
}

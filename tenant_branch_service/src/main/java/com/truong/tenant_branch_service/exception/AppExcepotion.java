package com.truong.tenant_branch_service.exception;

import lombok.Getter;
@Getter
public class AppExcepotion extends RuntimeException {
  public AppExcepotion(ErrorCode errorCode) {
    super(errorCode.getMessage());
    this.errorCode = errorCode;
  }

  private ErrorCode errorCode;
}

package com.example.demo.conf;

import static org.junit.jupiter.api.Assertions.assertEquals;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;

@Slf4j
public class SecretKeyTest extends FacadeIT {
  @Value("${secret.key}")
  private String secretKey;

  @Test
  void check_test_var() {
    var trueKey = "dummytest";
    log.info(secretKey);
    assertEquals(trueKey, secretKey);
  }
}

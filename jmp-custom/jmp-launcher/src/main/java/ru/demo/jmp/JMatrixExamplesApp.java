package ru.demo.jmp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
    "ru.**.jmp.**" })
public class JMatrixExamplesApp {
  public static void main(String[] args) {
    SpringApplication.run(JMatrixExamplesApp.class, args);
  }
}

package com.sprint.mission.discodeit.exception;

import java.time.Instant;
import java.util.Map;
import java.util.NoSuchElementException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice // 모든 컨트롤러의 에러를 여기서 받기
public class GlobalExceptionHandler {

  // 우리가 만든 에러
  @ExceptionHandler(DiscodeitException.class)
  public ResponseEntity<ErrorResponse> handleDiscodeit(DiscodeitException e) {
    HttpStatus status = e.getErrorCode().getStatus(); // 메뉴판에 적힌 번호
    log.warn("요청 처리 실패: code={}, details={}", e.getErrorCode(), e.getDetails().keySet());

    ErrorResponse response = new ErrorResponse(
            e.getTimestamp(),
            e.getErrorCode().name(),
            e.getMessage(),
            e.getDetails(),
            e.getClass().getSimpleName(),
            status.value()
    );
    return ResponseEntity.status(status).body(response);
  }

  // 아직 안 바꾼 옛날 에러: 없음(404)
  @ExceptionHandler(NoSuchElementException.class)
  public ResponseEntity<ErrorResponse> handleNoSuchElement(NoSuchElementException e) {
    log.warn("대상을 찾을 수 없음: {}", e. getMessage());
    return toResponse(e, HttpStatus.NOT_FOUND);
  }

  // 아직 안 바꾼 옛날 에러: 잘못된 요청(400)
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException e) {
    log.warn("잘못된 요청: {}", e.getMessage());
    return toResponse(e, HttpStatus.BAD_REQUEST);
  }

  // 나머지 모든 에러: 서버 문제(500)
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleException(Exception e) {
    log.error("서버 오류", e);
    return toResponse(e, HttpStatus.INTERNAL_SERVER_ERROR);
  }

  // 옛날 에러로 영수증을 만드는 헲퍼
  private ResponseEntity<ErrorResponse> toResponse(Exception e, HttpStatus status) {
    ErrorResponse response = new ErrorResponse(
    Instant.now(),
    status.name(),
    e.getMessage(),
    Map.of(),
    e.getClass().getSimpleName(),
    status.value()
   );
  return  ResponseEntity.status(status).body(response);
  }
}

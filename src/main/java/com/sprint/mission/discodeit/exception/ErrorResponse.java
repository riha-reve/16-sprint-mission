package com.sprint.mission.discodeit.exception;

import java.time.Instant;
import java.util.Map;

public record ErrorResponse (
    Instant timestamp,              // 언제
    String code,                    // 에러 이름 (USER_NOT_FOND)
    String message,                 // 설명
    Map<String, Object> details,    // 자세한 내용
    String exceptionType,           // 에러 클래스 이름
    int status                      // 상태 번호(404)
) {

}

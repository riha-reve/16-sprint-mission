package com.sprint.mission.discodeit.exception;

import java.time.Instant;
import java.util.Map;
import lombok.Getter;

@Getter
public class DiscodeitException extends RuntimeException{

    private final Instant timestamp;            // 언제
    private final ErrorCode errorCode;          // 무슨 에러
    private final Map<String, Object> details;  // 자세한 내용 (예: 못 찾은 ID)

    public DiscodeitException(ErrorCode errorCode, Map<String, Object> details) {
        super(errorCode.getMessage());   // 부모에게 설명을 전한다.
        this.timestamp = Instant.now();
        this.errorCode = errorCode;// 지금 시간
        this. details = details;
    }
}

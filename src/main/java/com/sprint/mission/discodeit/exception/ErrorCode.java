package com.sprint.mission.discodeit.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter // 적어둔 값을 꺼낼 수 있개 해준다
@RequiredArgsConstructor // 값 2개를 받아 적는 칸을 만든다
public enum ErrorCode {

    // 이름(상태 번호, 설명)
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."),
    DUPLICATE_USER(HttpStatus.BAD_REQUEST, "이미 존재하는 사용자 입니다."),
    CHANNEL_NOT_FOUND(HttpStatus.NOT_FOUND, "채널을 찾을 수 없습니다"),
    PRIVATE_CHANNEL_UPDATE(HttpStatus.BAD_REQUEST, " 비공개 처널은 수정핳 수 없습니다"),
    MESSAGE_NOT_FOUND(HttpStatus.NOT_FOUND, "메세지를 찾을 수 없습니다.");

    private final HttpStatus status;
    private final String message;
}

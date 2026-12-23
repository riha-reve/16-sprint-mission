package com.sprint.mission.discodeit.exception.user;

import com.sprint.mission.discodeit.exception.ErrorCode;
import java.util.Map;
import java.util.UUID;

public class UserNotFoundException extends UserException {

    public UserNotFoundException(UUID userId) {
        // "USER_NOT_FOUND" 이름표와, 못 찾은 ID를 서랍에 담아 보내기
        super(ErrorCode.USER_NOT_FOUND, Map.of("userId", userId));
    }
}

package com.sprint.mission.discodeit.exception.user;

import com.sprint.mission.discodeit.exception.ErrorCode;
import java.util.Map;

public class UserAlreadyExistException extends  UserException{

    public UserAlreadyExistException(String field, String value) {
        // field: "email" 또는 "usernaem", value: 겹친 값
        super(ErrorCode.DUPLICATE_USER, Map.of(field, value));
    }
}

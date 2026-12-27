package com.sprint.mission.discodeit.exception.message;


import com.sprint.mission.discodeit.exception.ErrorCode;
import java.util.Map;
import java.util.UUID;

// 메세지를 못 찾았을 때
public class MessageNotFoundException extends  MessageException{

    public MessageNotFoundException(UUID messageId) {
        super(ErrorCode.MESSAGE_NOT_FOUND, Map.of("messageId", messageId)); // 못 찾은 메세지 번호
    }
}

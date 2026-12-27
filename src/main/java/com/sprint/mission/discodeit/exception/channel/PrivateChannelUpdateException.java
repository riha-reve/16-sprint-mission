package com.sprint.mission.discodeit.exception.channel;

import  com.sprint.mission.discodeit.exception.ErrorCode;
import java.util.Map;
import java.util.UUID;

// 비공개 채널을 고치려고 할 때
public class PrivateChannelUpdateException extends ChannelException{

    public PrivateChannelUpdateException(UUID channelId) {
        super(ErrorCode.PRIVATE_CHANNEL_UPDATE, Map.of("channelId", channelId)); // 고치려던 채널 번호
    }
}

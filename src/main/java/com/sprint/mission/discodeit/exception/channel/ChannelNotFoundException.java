package com.sprint.mission.discodeit.exception.channel;

import com.sprint.mission.discodeit.exception.ErrorCode;
import java.util.UUID;
import java.util.Map;

// 채널을 못 찾았을 때
public class ChannelNotFoundException extends ChannelException  {

    public ChannelNotFoundException(UUID channelId) {
        super(ErrorCode.CHANNEL_NOT_FOUND, Map.of("channelId", channelId)); // 못 찾은 채널 번호
    }
}

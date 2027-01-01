package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface SamplingRuleOrBuilder extends MessageLiteOrBuilder {
    String getEventName();

    ByteString getEventNameBytes();

    EventType getEventType();

    int getEventTypeValue();

    int getSampleRatePpm();

    String getSubEventName();

    ByteString getSubEventNameBytes();
}

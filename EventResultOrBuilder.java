package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface EventResultOrBuilder extends MessageLiteOrBuilder {
    boolean getAccepted();

    String getErrorCode();

    ByteString getErrorCodeBytes();

    String getErrorMessage();

    ByteString getErrorMessageBytes();

    String getEventId();

    ByteString getEventIdBytes();

    IngestStatus getStatus();

    int getStatusValue();
}

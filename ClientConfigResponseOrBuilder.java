package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface ClientConfigResponseOrBuilder extends MessageLiteOrBuilder {
    String getClientTraceId();

    ByteString getClientTraceIdBytes();

    int getCode();

    ClientConfigResult getData();

    String getMark();

    ByteString getMarkBytes();

    String getMsg();

    ByteString getMsgBytes();

    int getServerTime();

    boolean hasData();
}

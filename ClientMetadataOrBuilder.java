package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface ClientMetadataOrBuilder extends MessageLiteOrBuilder {
    String getChannelId();

    ByteString getChannelIdBytes();

    String getClientTraceId();

    ByteString getClientTraceIdBytes();

    String getClientVersion();

    ByteString getClientVersionBytes();

    String getDeviceId();

    ByteString getDeviceIdBytes();

    String getDeviceVersion();

    ByteString getDeviceVersionBytes();

    String getLanguage();

    ByteString getLanguageBytes();

    String getOsType();

    ByteString getOsTypeBytes();

    String getSdkVersion();

    ByteString getSdkVersionBytes();
}

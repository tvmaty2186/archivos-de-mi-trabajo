package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface EventEnvelopeOrBuilder extends MessageLiteOrBuilder {
    String getAdId();

    ByteString getAdIdBytes();

    String getAppActivateId();

    ByteString getAppActivateIdBytes();

    String getAppChannelId();

    ByteString getAppChannelIdBytes();

    String getAppId();

    ByteString getAppIdBytes();

    String getAppInstallId();

    ByteString getAppInstallIdBytes();

    String getAppLang();

    ByteString getAppLangBytes();

    String getAppUserId();

    ByteString getAppUserIdBytes();

    String getAppVersion();

    ByteString getAppVersionBytes();

    String getDeviceBrand();

    ByteString getDeviceBrandBytes();

    String getDeviceId();

    ByteString getDeviceIdBytes();

    String getDeviceModel();

    ByteString getDeviceModelBytes();

    int getDeviceNetworkType();

    String getEventId();

    ByteString getEventIdBytes();

    String getEventName();

    ByteString getEventNameBytes();

    long getEventTimeUnixMs();

    EventType getEventType();

    int getEventTypeValue();

    long getIdentifier();

    String getIdfv();

    ByteString getIdfvBytes();

    String getOsTimezoneOffset();

    ByteString getOsTimezoneOffsetBytes();

    String getOsType();

    ByteString getOsTypeBytes();

    String getOsVersion();

    ByteString getOsVersionBytes();

    String getPackageName();

    ByteString getPackageNameBytes();

    ByteString getPayload();

    String getPropertiesJson();

    ByteString getPropertiesJsonBytes();

    int getSchemaVersion();

    String getSubEventName();

    ByteString getSubEventNameBytes();
}

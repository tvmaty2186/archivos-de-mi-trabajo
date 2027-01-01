package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.hc3;
import defpackage.y02;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class EventEnvelope extends GeneratedMessageLite<EventEnvelope, Builder> implements EventEnvelopeOrBuilder {
    public static final int AD_ID_FIELD_NUMBER = 7;
    public static final int APP_ACTIVATE_ID_FIELD_NUMBER = 8;
    public static final int APP_CHANNEL_ID_FIELD_NUMBER = 9;
    public static final int APP_ID_FIELD_NUMBER = 3;
    public static final int APP_INSTALL_ID_FIELD_NUMBER = 10;
    public static final int APP_LANG_FIELD_NUMBER = 11;
    public static final int APP_USER_ID_FIELD_NUMBER = 12;
    public static final int APP_VERSION_FIELD_NUMBER = 13;
    private static final EventEnvelope DEFAULT_INSTANCE;
    public static final int DEVICE_BRAND_FIELD_NUMBER = 14;
    public static final int DEVICE_ID_FIELD_NUMBER = 15;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 16;
    public static final int DEVICE_NETWORK_TYPE_FIELD_NUMBER = 17;
    public static final int EVENT_ID_FIELD_NUMBER = 1;
    public static final int EVENT_NAME_FIELD_NUMBER = 18;
    public static final int EVENT_TIME_UNIX_MS_FIELD_NUMBER = 4;
    public static final int EVENT_TYPE_FIELD_NUMBER = 5;
    public static final int IDENTIFIER_FIELD_NUMBER = 20;
    public static final int IDFV_FIELD_NUMBER = 19;
    public static final int OS_TIMEZONE_OFFSET_FIELD_NUMBER = 21;
    public static final int OS_TYPE_FIELD_NUMBER = 22;
    public static final int OS_VERSION_FIELD_NUMBER = 23;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 24;
    private static volatile Parser<EventEnvelope> PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 6;
    public static final int PROPERTIES_JSON_FIELD_NUMBER = 26;
    public static final int SCHEMA_VERSION_FIELD_NUMBER = 2;
    public static final int SUB_EVENT_NAME_FIELD_NUMBER = 25;
    private int deviceNetworkType_;
    private long eventTimeUnixMs_;
    private int eventType_;
    private long identifier_;
    private int schemaVersion_;
    private String eventId_ = "";
    private String appId_ = "";
    private ByteString payload_ = ByteString.EMPTY;
    private String adId_ = "";
    private String appActivateId_ = "";
    private String appChannelId_ = "";
    private String appInstallId_ = "";
    private String appLang_ = "";
    private String appUserId_ = "";
    private String appVersion_ = "";
    private String deviceBrand_ = "";
    private String deviceId_ = "";
    private String deviceModel_ = "";
    private String eventName_ = "";
    private String idfv_ = "";
    private String osTimezoneOffset_ = "";
    private String osType_ = "";
    private String osVersion_ = "";
    private String packageName_ = "";
    private String subEventName_ = "";
    private String propertiesJson_ = "";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<EventEnvelope, Builder> implements EventEnvelopeOrBuilder {
        public Builder clearAdId() {
            copyOnWrite();
            EventEnvelope.j((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearAppActivateId() {
            copyOnWrite();
            EventEnvelope.n((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearAppChannelId() {
            copyOnWrite();
            EventEnvelope.q((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearAppId() {
            copyOnWrite();
            EventEnvelope.p0((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearAppInstallId() {
            copyOnWrite();
            EventEnvelope.t((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearAppLang() {
            copyOnWrite();
            EventEnvelope.w((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearAppUserId() {
            copyOnWrite();
            EventEnvelope.A((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearAppVersion() {
            copyOnWrite();
            EventEnvelope.D((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearDeviceBrand() {
            copyOnWrite();
            EventEnvelope.G((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearDeviceId() {
            copyOnWrite();
            EventEnvelope.K((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearDeviceModel() {
            copyOnWrite();
            EventEnvelope.N((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearDeviceNetworkType() {
            copyOnWrite();
            EventEnvelope.Q((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearEventId() {
            copyOnWrite();
            EventEnvelope.m((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearEventName() {
            copyOnWrite();
            EventEnvelope.S((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearEventTimeUnixMs() {
            copyOnWrite();
            EventEnvelope.c((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearEventType() {
            copyOnWrite();
            EventEnvelope.f((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearIdentifier() {
            copyOnWrite();
            EventEnvelope.Z((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearIdfv() {
            copyOnWrite();
            EventEnvelope.W((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearOsTimezoneOffset() {
            copyOnWrite();
            EventEnvelope.b0((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearOsType() {
            copyOnWrite();
            EventEnvelope.f0((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearOsVersion() {
            copyOnWrite();
            EventEnvelope.i0((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearPackageName() {
            copyOnWrite();
            EventEnvelope.l0((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearPayload() {
            copyOnWrite();
            EventEnvelope.h((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearPropertiesJson() {
            copyOnWrite();
            EventEnvelope.s0((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearSchemaVersion() {
            copyOnWrite();
            EventEnvelope.T((EventEnvelope) this.instance);
            return this;
        }

        public Builder clearSubEventName() {
            copyOnWrite();
            EventEnvelope.o0((EventEnvelope) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getAdId() {
            return ((EventEnvelope) this.instance).getAdId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getAdIdBytes() {
            return ((EventEnvelope) this.instance).getAdIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getAppActivateId() {
            return ((EventEnvelope) this.instance).getAppActivateId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getAppActivateIdBytes() {
            return ((EventEnvelope) this.instance).getAppActivateIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getAppChannelId() {
            return ((EventEnvelope) this.instance).getAppChannelId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getAppChannelIdBytes() {
            return ((EventEnvelope) this.instance).getAppChannelIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getAppId() {
            return ((EventEnvelope) this.instance).getAppId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getAppIdBytes() {
            return ((EventEnvelope) this.instance).getAppIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getAppInstallId() {
            return ((EventEnvelope) this.instance).getAppInstallId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getAppInstallIdBytes() {
            return ((EventEnvelope) this.instance).getAppInstallIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getAppLang() {
            return ((EventEnvelope) this.instance).getAppLang();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getAppLangBytes() {
            return ((EventEnvelope) this.instance).getAppLangBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getAppUserId() {
            return ((EventEnvelope) this.instance).getAppUserId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getAppUserIdBytes() {
            return ((EventEnvelope) this.instance).getAppUserIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getAppVersion() {
            return ((EventEnvelope) this.instance).getAppVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getAppVersionBytes() {
            return ((EventEnvelope) this.instance).getAppVersionBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getDeviceBrand() {
            return ((EventEnvelope) this.instance).getDeviceBrand();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getDeviceBrandBytes() {
            return ((EventEnvelope) this.instance).getDeviceBrandBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getDeviceId() {
            return ((EventEnvelope) this.instance).getDeviceId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getDeviceIdBytes() {
            return ((EventEnvelope) this.instance).getDeviceIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getDeviceModel() {
            return ((EventEnvelope) this.instance).getDeviceModel();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getDeviceModelBytes() {
            return ((EventEnvelope) this.instance).getDeviceModelBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public int getDeviceNetworkType() {
            return ((EventEnvelope) this.instance).getDeviceNetworkType();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getEventId() {
            return ((EventEnvelope) this.instance).getEventId();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getEventIdBytes() {
            return ((EventEnvelope) this.instance).getEventIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getEventName() {
            return ((EventEnvelope) this.instance).getEventName();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getEventNameBytes() {
            return ((EventEnvelope) this.instance).getEventNameBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public long getEventTimeUnixMs() {
            return ((EventEnvelope) this.instance).getEventTimeUnixMs();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public EventType getEventType() {
            return ((EventEnvelope) this.instance).getEventType();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public int getEventTypeValue() {
            return ((EventEnvelope) this.instance).getEventTypeValue();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public long getIdentifier() {
            return ((EventEnvelope) this.instance).getIdentifier();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getIdfv() {
            return ((EventEnvelope) this.instance).getIdfv();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getIdfvBytes() {
            return ((EventEnvelope) this.instance).getIdfvBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getOsTimezoneOffset() {
            return ((EventEnvelope) this.instance).getOsTimezoneOffset();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getOsTimezoneOffsetBytes() {
            return ((EventEnvelope) this.instance).getOsTimezoneOffsetBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getOsType() {
            return ((EventEnvelope) this.instance).getOsType();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getOsTypeBytes() {
            return ((EventEnvelope) this.instance).getOsTypeBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getOsVersion() {
            return ((EventEnvelope) this.instance).getOsVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getOsVersionBytes() {
            return ((EventEnvelope) this.instance).getOsVersionBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getPackageName() {
            return ((EventEnvelope) this.instance).getPackageName();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getPackageNameBytes() {
            return ((EventEnvelope) this.instance).getPackageNameBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getPayload() {
            return ((EventEnvelope) this.instance).getPayload();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getPropertiesJson() {
            return ((EventEnvelope) this.instance).getPropertiesJson();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getPropertiesJsonBytes() {
            return ((EventEnvelope) this.instance).getPropertiesJsonBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public int getSchemaVersion() {
            return ((EventEnvelope) this.instance).getSchemaVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public String getSubEventName() {
            return ((EventEnvelope) this.instance).getSubEventName();
        }

        @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
        public ByteString getSubEventNameBytes() {
            return ((EventEnvelope) this.instance).getSubEventNameBytes();
        }

        public Builder setAdId(String str) {
            copyOnWrite();
            EventEnvelope.i((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setAdIdBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.k((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setAppActivateId(String str) {
            copyOnWrite();
            EventEnvelope.l((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setAppActivateIdBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.o((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setAppChannelId(String str) {
            copyOnWrite();
            EventEnvelope.p((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setAppChannelIdBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.r((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setAppId(String str) {
            copyOnWrite();
            EventEnvelope.e0((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setAppIdBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.u0((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setAppInstallId(String str) {
            copyOnWrite();
            EventEnvelope.s((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setAppInstallIdBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.u((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setAppLang(String str) {
            copyOnWrite();
            EventEnvelope.v((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setAppLangBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.y((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setAppUserId(String str) {
            copyOnWrite();
            EventEnvelope.z((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setAppUserIdBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.B((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setAppVersion(String str) {
            copyOnWrite();
            EventEnvelope.C((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setAppVersionBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.E((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setDeviceBrand(String str) {
            copyOnWrite();
            EventEnvelope.F((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setDeviceBrandBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.H((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setDeviceId(String str) {
            copyOnWrite();
            EventEnvelope.J((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setDeviceIdBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.L((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setDeviceModel(String str) {
            copyOnWrite();
            EventEnvelope.M((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setDeviceModelBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.O((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setDeviceNetworkType(int i2) {
            copyOnWrite();
            EventEnvelope.P(i2, (EventEnvelope) this.instance);
            return this;
        }

        public Builder setEventId(String str) {
            copyOnWrite();
            EventEnvelope.b((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setEventIdBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.x((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setEventName(String str) {
            copyOnWrite();
            EventEnvelope.R((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setEventNameBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.U((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setEventTimeUnixMs(long j) {
            copyOnWrite();
            EventEnvelope.v0((EventEnvelope) this.instance, j);
            return this;
        }

        public Builder setEventType(EventType eventType) {
            copyOnWrite();
            EventEnvelope.e((EventEnvelope) this.instance, eventType);
            return this;
        }

        public Builder setEventTypeValue(int i2) {
            copyOnWrite();
            EventEnvelope.d(i2, (EventEnvelope) this.instance);
            return this;
        }

        public Builder setIdentifier(long j) {
            copyOnWrite();
            EventEnvelope.Y((EventEnvelope) this.instance, j);
            return this;
        }

        public Builder setIdfv(String str) {
            copyOnWrite();
            EventEnvelope.V((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setIdfvBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.X((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setOsTimezoneOffset(String str) {
            copyOnWrite();
            EventEnvelope.a0((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setOsTimezoneOffsetBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.c0((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setOsType(String str) {
            copyOnWrite();
            EventEnvelope.d0((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setOsTypeBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.g0((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setOsVersion(String str) {
            copyOnWrite();
            EventEnvelope.h0((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setOsVersionBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.j0((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setPackageName(String str) {
            copyOnWrite();
            EventEnvelope.k0((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setPackageNameBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.m0((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setPayload(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.g((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setPropertiesJson(String str) {
            copyOnWrite();
            EventEnvelope.r0((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setPropertiesJsonBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.t0((EventEnvelope) this.instance, byteString);
            return this;
        }

        public Builder setSchemaVersion(int i2) {
            copyOnWrite();
            EventEnvelope.I(i2, (EventEnvelope) this.instance);
            return this;
        }

        public Builder setSubEventName(String str) {
            copyOnWrite();
            EventEnvelope.n0((EventEnvelope) this.instance, str);
            return this;
        }

        public Builder setSubEventNameBytes(ByteString byteString) {
            copyOnWrite();
            EventEnvelope.q0((EventEnvelope) this.instance, byteString);
            return this;
        }
    }

    static {
        EventEnvelope eventEnvelope = new EventEnvelope();
        DEFAULT_INSTANCE = eventEnvelope;
        GeneratedMessageLite.registerDefaultInstance(EventEnvelope.class, eventEnvelope);
    }

    public static void A(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.appUserId_ = getDefaultInstance().getAppUserId();
    }

    public static void B(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.appUserId_ = y02.k(eventEnvelope, byteString);
    }

    public static void C(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.appVersion_ = str;
    }

    public static void D(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.appVersion_ = getDefaultInstance().getAppVersion();
    }

    public static void E(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.appVersion_ = y02.k(eventEnvelope, byteString);
    }

    public static void F(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.deviceBrand_ = str;
    }

    public static void G(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.deviceBrand_ = getDefaultInstance().getDeviceBrand();
    }

    public static void H(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.deviceBrand_ = y02.k(eventEnvelope, byteString);
    }

    public static void I(int i2, EventEnvelope eventEnvelope) {
        eventEnvelope.schemaVersion_ = i2;
    }

    public static void J(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.deviceId_ = str;
    }

    public static void K(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.deviceId_ = getDefaultInstance().getDeviceId();
    }

    public static void L(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.deviceId_ = y02.k(eventEnvelope, byteString);
    }

    public static void M(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.deviceModel_ = str;
    }

    public static void N(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.deviceModel_ = getDefaultInstance().getDeviceModel();
    }

    public static void O(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.deviceModel_ = y02.k(eventEnvelope, byteString);
    }

    public static void P(int i2, EventEnvelope eventEnvelope) {
        eventEnvelope.deviceNetworkType_ = i2;
    }

    public static void Q(EventEnvelope eventEnvelope) {
        eventEnvelope.deviceNetworkType_ = 0;
    }

    public static void R(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.eventName_ = str;
    }

    public static void S(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.eventName_ = getDefaultInstance().getEventName();
    }

    public static void T(EventEnvelope eventEnvelope) {
        eventEnvelope.schemaVersion_ = 0;
    }

    public static void U(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.eventName_ = y02.k(eventEnvelope, byteString);
    }

    public static void V(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.idfv_ = str;
    }

    public static void W(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.idfv_ = getDefaultInstance().getIdfv();
    }

    public static void X(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.idfv_ = y02.k(eventEnvelope, byteString);
    }

    public static void Y(EventEnvelope eventEnvelope, long j) {
        eventEnvelope.identifier_ = j;
    }

    public static void Z(EventEnvelope eventEnvelope) {
        eventEnvelope.identifier_ = 0L;
    }

    public static void a0(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.osTimezoneOffset_ = str;
    }

    public static void b(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.eventId_ = str;
    }

    public static void b0(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.osTimezoneOffset_ = getDefaultInstance().getOsTimezoneOffset();
    }

    public static void c(EventEnvelope eventEnvelope) {
        eventEnvelope.eventTimeUnixMs_ = 0L;
    }

    public static void c0(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.osTimezoneOffset_ = y02.k(eventEnvelope, byteString);
    }

    public static void d(int i2, EventEnvelope eventEnvelope) {
        eventEnvelope.eventType_ = i2;
    }

    public static void d0(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.osType_ = str;
    }

    public static void e(EventEnvelope eventEnvelope, EventType eventType) {
        eventEnvelope.getClass();
        eventEnvelope.eventType_ = eventType.getNumber();
    }

    public static void e0(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.appId_ = str;
    }

    public static void f(EventEnvelope eventEnvelope) {
        eventEnvelope.eventType_ = 0;
    }

    public static void f0(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.osType_ = getDefaultInstance().getOsType();
    }

    public static void g(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.getClass();
        byteString.getClass();
        eventEnvelope.payload_ = byteString;
    }

    public static void g0(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.osType_ = y02.k(eventEnvelope, byteString);
    }

    public static EventEnvelope getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.payload_ = getDefaultInstance().getPayload();
    }

    public static void h0(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.osVersion_ = str;
    }

    public static void i(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.adId_ = str;
    }

    public static void i0(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.osVersion_ = getDefaultInstance().getOsVersion();
    }

    public static void j(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.adId_ = getDefaultInstance().getAdId();
    }

    public static void j0(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.osVersion_ = y02.k(eventEnvelope, byteString);
    }

    public static void k(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.adId_ = y02.k(eventEnvelope, byteString);
    }

    public static void k0(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.packageName_ = str;
    }

    public static void l(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.appActivateId_ = str;
    }

    public static void l0(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.packageName_ = getDefaultInstance().getPackageName();
    }

    public static void m(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.eventId_ = getDefaultInstance().getEventId();
    }

    public static void m0(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.packageName_ = y02.k(eventEnvelope, byteString);
    }

    public static void n(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.appActivateId_ = getDefaultInstance().getAppActivateId();
    }

    public static void n0(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.subEventName_ = str;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.appActivateId_ = y02.k(eventEnvelope, byteString);
    }

    public static void o0(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.subEventName_ = getDefaultInstance().getSubEventName();
    }

    public static void p(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.appChannelId_ = str;
    }

    public static void p0(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.appId_ = getDefaultInstance().getAppId();
    }

    public static EventEnvelope parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (EventEnvelope) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EventEnvelope parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<EventEnvelope> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.appChannelId_ = getDefaultInstance().getAppChannelId();
    }

    public static void q0(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.subEventName_ = y02.k(eventEnvelope, byteString);
    }

    public static void r(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.appChannelId_ = y02.k(eventEnvelope, byteString);
    }

    public static void r0(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.propertiesJson_ = str;
    }

    public static void s(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.appInstallId_ = str;
    }

    public static void s0(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.propertiesJson_ = getDefaultInstance().getPropertiesJson();
    }

    public static void t(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.appInstallId_ = getDefaultInstance().getAppInstallId();
    }

    public static void t0(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.propertiesJson_ = y02.k(eventEnvelope, byteString);
    }

    public static void u(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.appInstallId_ = y02.k(eventEnvelope, byteString);
    }

    public static void u0(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.appId_ = y02.k(eventEnvelope, byteString);
    }

    public static void v(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.appLang_ = str;
    }

    public static void v0(EventEnvelope eventEnvelope, long j) {
        eventEnvelope.eventTimeUnixMs_ = j;
    }

    public static void w(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        eventEnvelope.appLang_ = getDefaultInstance().getAppLang();
    }

    public static void x(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.eventId_ = y02.k(eventEnvelope, byteString);
    }

    public static void y(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.appLang_ = y02.k(eventEnvelope, byteString);
    }

    public static void z(EventEnvelope eventEnvelope, String str) {
        eventEnvelope.getClass();
        str.getClass();
        eventEnvelope.appUserId_ = str;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (hc3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new EventEnvelope();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u001a\u0000\u0000\u0001\u001a\u001a\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003Ȉ\u0004\u0002\u0005\f\u0006\n\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\fȈ\rȈ\u000eȈ\u000fȈ\u0010Ȉ\u0011\u0004\u0012Ȉ\u0013Ȉ\u0014\u0002\u0015Ȉ\u0016Ȉ\u0017Ȉ\u0018Ȉ\u0019Ȉ\u001aȈ", new Object[]{"eventId_", "schemaVersion_", "appId_", "eventTimeUnixMs_", "eventType_", "payload_", "adId_", "appActivateId_", "appChannelId_", "appInstallId_", "appLang_", "appUserId_", "appVersion_", "deviceBrand_", "deviceId_", "deviceModel_", "deviceNetworkType_", "eventName_", "idfv_", "identifier_", "osTimezoneOffset_", "osType_", "osVersion_", "packageName_", "subEventName_", "propertiesJson_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<EventEnvelope> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (EventEnvelope.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                cp.g();
            case 7:
                return null;
        }
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getAdId() {
        return this.adId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getAdIdBytes() {
        return ByteString.copyFromUtf8(this.adId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getAppActivateId() {
        return this.appActivateId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getAppActivateIdBytes() {
        return ByteString.copyFromUtf8(this.appActivateId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getAppChannelId() {
        return this.appChannelId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getAppChannelIdBytes() {
        return ByteString.copyFromUtf8(this.appChannelId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getAppId() {
        return this.appId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getAppIdBytes() {
        return ByteString.copyFromUtf8(this.appId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getAppInstallId() {
        return this.appInstallId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getAppInstallIdBytes() {
        return ByteString.copyFromUtf8(this.appInstallId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getAppLang() {
        return this.appLang_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getAppLangBytes() {
        return ByteString.copyFromUtf8(this.appLang_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getAppUserId() {
        return this.appUserId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getAppUserIdBytes() {
        return ByteString.copyFromUtf8(this.appUserId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getAppVersion() {
        return this.appVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getAppVersionBytes() {
        return ByteString.copyFromUtf8(this.appVersion_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getDeviceBrand() {
        return this.deviceBrand_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getDeviceBrandBytes() {
        return ByteString.copyFromUtf8(this.deviceBrand_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getDeviceId() {
        return this.deviceId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getDeviceIdBytes() {
        return ByteString.copyFromUtf8(this.deviceId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getDeviceModel() {
        return this.deviceModel_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getDeviceModelBytes() {
        return ByteString.copyFromUtf8(this.deviceModel_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public int getDeviceNetworkType() {
        return this.deviceNetworkType_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getEventId() {
        return this.eventId_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getEventIdBytes() {
        return ByteString.copyFromUtf8(this.eventId_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getEventName() {
        return this.eventName_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getEventNameBytes() {
        return ByteString.copyFromUtf8(this.eventName_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public long getEventTimeUnixMs() {
        return this.eventTimeUnixMs_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public EventType getEventType() {
        EventType eventTypeForNumber = EventType.forNumber(this.eventType_);
        return eventTypeForNumber == null ? EventType.UNRECOGNIZED : eventTypeForNumber;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public int getEventTypeValue() {
        return this.eventType_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public long getIdentifier() {
        return this.identifier_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getIdfv() {
        return this.idfv_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getIdfvBytes() {
        return ByteString.copyFromUtf8(this.idfv_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getOsTimezoneOffset() {
        return this.osTimezoneOffset_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getOsTimezoneOffsetBytes() {
        return ByteString.copyFromUtf8(this.osTimezoneOffset_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getOsType() {
        return this.osType_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getOsTypeBytes() {
        return ByteString.copyFromUtf8(this.osType_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getOsVersion() {
        return this.osVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getOsVersionBytes() {
        return ByteString.copyFromUtf8(this.osVersion_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getPackageName() {
        return this.packageName_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getPackageNameBytes() {
        return ByteString.copyFromUtf8(this.packageName_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getPayload() {
        return this.payload_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getPropertiesJson() {
        return this.propertiesJson_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getPropertiesJsonBytes() {
        return ByteString.copyFromUtf8(this.propertiesJson_);
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public int getSchemaVersion() {
        return this.schemaVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public String getSubEventName() {
        return this.subEventName_;
    }

    @Override // com.crazymaple.eventtracking.apm.EventEnvelopeOrBuilder
    public ByteString getSubEventNameBytes() {
        return ByteString.copyFromUtf8(this.subEventName_);
    }

    public static Builder newBuilder(EventEnvelope eventEnvelope) {
        return DEFAULT_INSTANCE.createBuilder(eventEnvelope);
    }

    public static EventEnvelope parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventEnvelope) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EventEnvelope parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static EventEnvelope parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static EventEnvelope parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static EventEnvelope parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static EventEnvelope parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static EventEnvelope parseFrom(InputStream inputStream) throws IOException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EventEnvelope parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EventEnvelope parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static EventEnvelope parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EventEnvelope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

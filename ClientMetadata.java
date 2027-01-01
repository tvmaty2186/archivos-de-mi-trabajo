package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.y91;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ClientMetadata extends GeneratedMessageLite<ClientMetadata, Builder> implements ClientMetadataOrBuilder {
    public static final int CHANNEL_ID_FIELD_NUMBER = 1;
    public static final int CLIENT_TRACE_ID_FIELD_NUMBER = 8;
    public static final int CLIENT_VERSION_FIELD_NUMBER = 2;
    private static final ClientMetadata DEFAULT_INSTANCE;
    public static final int DEVICE_ID_FIELD_NUMBER = 6;
    public static final int DEVICE_VERSION_FIELD_NUMBER = 5;
    public static final int LANGUAGE_FIELD_NUMBER = 7;
    public static final int OS_TYPE_FIELD_NUMBER = 4;
    private static volatile Parser<ClientMetadata> PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 3;
    private String channelId_ = "";
    private String clientVersion_ = "";
    private String sdkVersion_ = "";
    private String osType_ = "";
    private String deviceVersion_ = "";
    private String deviceId_ = "";
    private String language_ = "";
    private String clientTraceId_ = "";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<ClientMetadata, Builder> implements ClientMetadataOrBuilder {
        public Builder clearChannelId() {
            copyOnWrite();
            ClientMetadata.m((ClientMetadata) this.instance);
            return this;
        }

        public Builder clearClientTraceId() {
            copyOnWrite();
            ClientMetadata.q((ClientMetadata) this.instance);
            return this;
        }

        public Builder clearClientVersion() {
            copyOnWrite();
            ClientMetadata.u((ClientMetadata) this.instance);
            return this;
        }

        public Builder clearDeviceId() {
            copyOnWrite();
            ClientMetadata.j((ClientMetadata) this.instance);
            return this;
        }

        public Builder clearDeviceVersion() {
            copyOnWrite();
            ClientMetadata.g((ClientMetadata) this.instance);
            return this;
        }

        public Builder clearLanguage() {
            copyOnWrite();
            ClientMetadata.n((ClientMetadata) this.instance);
            return this;
        }

        public Builder clearOsType() {
            copyOnWrite();
            ClientMetadata.d((ClientMetadata) this.instance);
            return this;
        }

        public Builder clearSdkVersion() {
            copyOnWrite();
            ClientMetadata.x((ClientMetadata) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public String getChannelId() {
            return ((ClientMetadata) this.instance).getChannelId();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public ByteString getChannelIdBytes() {
            return ((ClientMetadata) this.instance).getChannelIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public String getClientTraceId() {
            return ((ClientMetadata) this.instance).getClientTraceId();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public ByteString getClientTraceIdBytes() {
            return ((ClientMetadata) this.instance).getClientTraceIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public String getClientVersion() {
            return ((ClientMetadata) this.instance).getClientVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public ByteString getClientVersionBytes() {
            return ((ClientMetadata) this.instance).getClientVersionBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public String getDeviceId() {
            return ((ClientMetadata) this.instance).getDeviceId();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public ByteString getDeviceIdBytes() {
            return ((ClientMetadata) this.instance).getDeviceIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public String getDeviceVersion() {
            return ((ClientMetadata) this.instance).getDeviceVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public ByteString getDeviceVersionBytes() {
            return ((ClientMetadata) this.instance).getDeviceVersionBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public String getLanguage() {
            return ((ClientMetadata) this.instance).getLanguage();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public ByteString getLanguageBytes() {
            return ((ClientMetadata) this.instance).getLanguageBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public String getOsType() {
            return ((ClientMetadata) this.instance).getOsType();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public ByteString getOsTypeBytes() {
            return ((ClientMetadata) this.instance).getOsTypeBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public String getSdkVersion() {
            return ((ClientMetadata) this.instance).getSdkVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
        public ByteString getSdkVersionBytes() {
            return ((ClientMetadata) this.instance).getSdkVersionBytes();
        }

        public Builder setChannelId(String str) {
            copyOnWrite();
            ClientMetadata.b((ClientMetadata) this.instance, str);
            return this;
        }

        public Builder setChannelIdBytes(ByteString byteString) {
            copyOnWrite();
            ClientMetadata.s((ClientMetadata) this.instance, byteString);
            return this;
        }

        public Builder setClientTraceId(String str) {
            copyOnWrite();
            ClientMetadata.p((ClientMetadata) this.instance, str);
            return this;
        }

        public Builder setClientTraceIdBytes(ByteString byteString) {
            copyOnWrite();
            ClientMetadata.r((ClientMetadata) this.instance, byteString);
            return this;
        }

        public Builder setClientVersion(String str) {
            copyOnWrite();
            ClientMetadata.t((ClientMetadata) this.instance, str);
            return this;
        }

        public Builder setClientVersionBytes(ByteString byteString) {
            copyOnWrite();
            ClientMetadata.v((ClientMetadata) this.instance, byteString);
            return this;
        }

        public Builder setDeviceId(String str) {
            copyOnWrite();
            ClientMetadata.i((ClientMetadata) this.instance, str);
            return this;
        }

        public Builder setDeviceIdBytes(ByteString byteString) {
            copyOnWrite();
            ClientMetadata.k((ClientMetadata) this.instance, byteString);
            return this;
        }

        public Builder setDeviceVersion(String str) {
            copyOnWrite();
            ClientMetadata.f((ClientMetadata) this.instance, str);
            return this;
        }

        public Builder setDeviceVersionBytes(ByteString byteString) {
            copyOnWrite();
            ClientMetadata.h((ClientMetadata) this.instance, byteString);
            return this;
        }

        public Builder setLanguage(String str) {
            copyOnWrite();
            ClientMetadata.l((ClientMetadata) this.instance, str);
            return this;
        }

        public Builder setLanguageBytes(ByteString byteString) {
            copyOnWrite();
            ClientMetadata.o((ClientMetadata) this.instance, byteString);
            return this;
        }

        public Builder setOsType(String str) {
            copyOnWrite();
            ClientMetadata.c((ClientMetadata) this.instance, str);
            return this;
        }

        public Builder setOsTypeBytes(ByteString byteString) {
            copyOnWrite();
            ClientMetadata.e((ClientMetadata) this.instance, byteString);
            return this;
        }

        public Builder setSdkVersion(String str) {
            copyOnWrite();
            ClientMetadata.w((ClientMetadata) this.instance, str);
            return this;
        }

        public Builder setSdkVersionBytes(ByteString byteString) {
            copyOnWrite();
            ClientMetadata.y((ClientMetadata) this.instance, byteString);
            return this;
        }
    }

    static {
        ClientMetadata clientMetadata = new ClientMetadata();
        DEFAULT_INSTANCE = clientMetadata;
        GeneratedMessageLite.registerDefaultInstance(ClientMetadata.class, clientMetadata);
    }

    public static void b(ClientMetadata clientMetadata, String str) {
        clientMetadata.getClass();
        str.getClass();
        clientMetadata.channelId_ = str;
    }

    public static void c(ClientMetadata clientMetadata, String str) {
        clientMetadata.getClass();
        str.getClass();
        clientMetadata.osType_ = str;
    }

    public static void d(ClientMetadata clientMetadata) {
        clientMetadata.getClass();
        clientMetadata.osType_ = getDefaultInstance().getOsType();
    }

    public static void e(ClientMetadata clientMetadata, ByteString byteString) {
        clientMetadata.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientMetadata.osType_ = byteString.toStringUtf8();
    }

    public static void f(ClientMetadata clientMetadata, String str) {
        clientMetadata.getClass();
        str.getClass();
        clientMetadata.deviceVersion_ = str;
    }

    public static void g(ClientMetadata clientMetadata) {
        clientMetadata.getClass();
        clientMetadata.deviceVersion_ = getDefaultInstance().getDeviceVersion();
    }

    public static ClientMetadata getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(ClientMetadata clientMetadata, ByteString byteString) {
        clientMetadata.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientMetadata.deviceVersion_ = byteString.toStringUtf8();
    }

    public static void i(ClientMetadata clientMetadata, String str) {
        clientMetadata.getClass();
        str.getClass();
        clientMetadata.deviceId_ = str;
    }

    public static void j(ClientMetadata clientMetadata) {
        clientMetadata.getClass();
        clientMetadata.deviceId_ = getDefaultInstance().getDeviceId();
    }

    public static void k(ClientMetadata clientMetadata, ByteString byteString) {
        clientMetadata.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientMetadata.deviceId_ = byteString.toStringUtf8();
    }

    public static void l(ClientMetadata clientMetadata, String str) {
        clientMetadata.getClass();
        str.getClass();
        clientMetadata.language_ = str;
    }

    public static void m(ClientMetadata clientMetadata) {
        clientMetadata.getClass();
        clientMetadata.channelId_ = getDefaultInstance().getChannelId();
    }

    public static void n(ClientMetadata clientMetadata) {
        clientMetadata.getClass();
        clientMetadata.language_ = getDefaultInstance().getLanguage();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(ClientMetadata clientMetadata, ByteString byteString) {
        clientMetadata.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientMetadata.language_ = byteString.toStringUtf8();
    }

    public static void p(ClientMetadata clientMetadata, String str) {
        clientMetadata.getClass();
        str.getClass();
        clientMetadata.clientTraceId_ = str;
    }

    public static ClientMetadata parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClientMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientMetadata parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ClientMetadata> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(ClientMetadata clientMetadata) {
        clientMetadata.getClass();
        clientMetadata.clientTraceId_ = getDefaultInstance().getClientTraceId();
    }

    public static void r(ClientMetadata clientMetadata, ByteString byteString) {
        clientMetadata.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientMetadata.clientTraceId_ = byteString.toStringUtf8();
    }

    public static void s(ClientMetadata clientMetadata, ByteString byteString) {
        clientMetadata.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientMetadata.channelId_ = byteString.toStringUtf8();
    }

    public static void t(ClientMetadata clientMetadata, String str) {
        clientMetadata.getClass();
        str.getClass();
        clientMetadata.clientVersion_ = str;
    }

    public static void u(ClientMetadata clientMetadata) {
        clientMetadata.getClass();
        clientMetadata.clientVersion_ = getDefaultInstance().getClientVersion();
    }

    public static void v(ClientMetadata clientMetadata, ByteString byteString) {
        clientMetadata.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientMetadata.clientVersion_ = byteString.toStringUtf8();
    }

    public static void w(ClientMetadata clientMetadata, String str) {
        clientMetadata.getClass();
        str.getClass();
        clientMetadata.sdkVersion_ = str;
    }

    public static void x(ClientMetadata clientMetadata) {
        clientMetadata.getClass();
        clientMetadata.sdkVersion_ = getDefaultInstance().getSdkVersion();
    }

    public static void y(ClientMetadata clientMetadata, ByteString byteString) {
        clientMetadata.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientMetadata.sdkVersion_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (y91.a[methodToInvoke.ordinal()]) {
            case 1:
                return new ClientMetadata();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ", new Object[]{"channelId_", "clientVersion_", "sdkVersion_", "osType_", "deviceVersion_", "deviceId_", "language_", "clientTraceId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClientMetadata> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ClientMetadata.class) {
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

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public String getChannelId() {
        return this.channelId_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public ByteString getChannelIdBytes() {
        return ByteString.copyFromUtf8(this.channelId_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public String getClientTraceId() {
        return this.clientTraceId_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public ByteString getClientTraceIdBytes() {
        return ByteString.copyFromUtf8(this.clientTraceId_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public String getClientVersion() {
        return this.clientVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public ByteString getClientVersionBytes() {
        return ByteString.copyFromUtf8(this.clientVersion_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public String getDeviceId() {
        return this.deviceId_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public ByteString getDeviceIdBytes() {
        return ByteString.copyFromUtf8(this.deviceId_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public String getDeviceVersion() {
        return this.deviceVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public ByteString getDeviceVersionBytes() {
        return ByteString.copyFromUtf8(this.deviceVersion_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public String getLanguage() {
        return this.language_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public ByteString getLanguageBytes() {
        return ByteString.copyFromUtf8(this.language_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public String getOsType() {
        return this.osType_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public ByteString getOsTypeBytes() {
        return ByteString.copyFromUtf8(this.osType_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public String getSdkVersion() {
        return this.sdkVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientMetadataOrBuilder
    public ByteString getSdkVersionBytes() {
        return ByteString.copyFromUtf8(this.sdkVersion_);
    }

    public static Builder newBuilder(ClientMetadata clientMetadata) {
        return DEFAULT_INSTANCE.createBuilder(clientMetadata);
    }

    public static ClientMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ClientMetadata parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ClientMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ClientMetadata parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ClientMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ClientMetadata parseFrom(InputStream inputStream) throws IOException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientMetadata parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ClientMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

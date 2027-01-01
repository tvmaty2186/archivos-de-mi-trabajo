package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.v91;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ClientConfigResult extends GeneratedMessageLite<ClientConfigResult, Builder> implements ClientConfigResultOrBuilder {
    public static final int CONFIG_FIELD_NUMBER = 4;
    public static final int CONFIG_VERSION_FIELD_NUMBER = 2;
    private static final ClientConfigResult DEFAULT_INSTANCE;
    public static final int NOT_MODIFIED_FIELD_NUMBER = 1;
    private static volatile Parser<ClientConfigResult> PARSER = null;
    public static final int REFRESH_INTERVAL_SECONDS_FIELD_NUMBER = 3;
    private int bitField0_;
    private String configVersion_ = "";
    private ClientAPMConfig config_;
    private boolean notModified_;
    private int refreshIntervalSeconds_;

    static {
        ClientConfigResult clientConfigResult = new ClientConfigResult();
        DEFAULT_INSTANCE = clientConfigResult;
        GeneratedMessageLite.registerDefaultInstance(ClientConfigResult.class, clientConfigResult);
    }

    public static void b(ClientConfigResult clientConfigResult, boolean z) {
        clientConfigResult.notModified_ = z;
    }

    public static void c(ClientConfigResult clientConfigResult) {
        clientConfigResult.config_ = null;
        clientConfigResult.bitField0_ &= -2;
    }

    public static void d(ClientConfigResult clientConfigResult) {
        clientConfigResult.notModified_ = false;
    }

    public static void e(ClientConfigResult clientConfigResult, String str) {
        clientConfigResult.getClass();
        str.getClass();
        clientConfigResult.configVersion_ = str;
    }

    public static void f(ClientConfigResult clientConfigResult) {
        clientConfigResult.getClass();
        clientConfigResult.configVersion_ = getDefaultInstance().getConfigVersion();
    }

    public static void g(ClientConfigResult clientConfigResult, ByteString byteString) {
        clientConfigResult.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientConfigResult.configVersion_ = byteString.toStringUtf8();
    }

    public static ClientConfigResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(ClientConfigResult clientConfigResult, int i2) {
        clientConfigResult.refreshIntervalSeconds_ = i2;
    }

    public static void i(ClientConfigResult clientConfigResult) {
        clientConfigResult.refreshIntervalSeconds_ = 0;
    }

    public static void j(ClientConfigResult clientConfigResult, ClientAPMConfig clientAPMConfig) {
        clientConfigResult.getClass();
        clientAPMConfig.getClass();
        clientConfigResult.config_ = clientAPMConfig;
        clientConfigResult.bitField0_ |= 1;
    }

    public static void k(ClientConfigResult clientConfigResult, ClientAPMConfig clientAPMConfig) {
        clientConfigResult.getClass();
        clientAPMConfig.getClass();
        ClientAPMConfig clientAPMConfig2 = clientConfigResult.config_;
        if (clientAPMConfig2 == null || clientAPMConfig2 == ClientAPMConfig.getDefaultInstance()) {
            clientConfigResult.config_ = clientAPMConfig;
        } else {
            clientConfigResult.config_ = ClientAPMConfig.newBuilder(clientConfigResult.config_).mergeFrom(clientAPMConfig).buildPartial();
        }
        clientConfigResult.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ClientConfigResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClientConfigResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientConfigResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ClientConfigResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (v91.a[methodToInvoke.ordinal()]) {
            case 1:
                return new ClientConfigResult();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002Ȉ\u0003\u000b\u0004ဉ\u0000", new Object[]{"bitField0_", "notModified_", "configVersion_", "refreshIntervalSeconds_", "config_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClientConfigResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ClientConfigResult.class) {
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

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
    public ClientAPMConfig getConfig() {
        ClientAPMConfig clientAPMConfig = this.config_;
        return clientAPMConfig == null ? ClientAPMConfig.getDefaultInstance() : clientAPMConfig;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
    public String getConfigVersion() {
        return this.configVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
    public ByteString getConfigVersionBytes() {
        return ByteString.copyFromUtf8(this.configVersion_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
    public boolean getNotModified() {
        return this.notModified_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
    public int getRefreshIntervalSeconds() {
        return this.refreshIntervalSeconds_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
    public boolean hasConfig() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(ClientConfigResult clientConfigResult) {
        return DEFAULT_INSTANCE.createBuilder(clientConfigResult);
    }

    public static ClientConfigResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientConfigResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ClientConfigResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ClientConfigResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ClientConfigResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ClientConfigResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ClientConfigResult parseFrom(InputStream inputStream) throws IOException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientConfigResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<ClientConfigResult, Builder> implements ClientConfigResultOrBuilder {
        public Builder clearConfig() {
            copyOnWrite();
            ClientConfigResult.c((ClientConfigResult) this.instance);
            return this;
        }

        public Builder clearConfigVersion() {
            copyOnWrite();
            ClientConfigResult.f((ClientConfigResult) this.instance);
            return this;
        }

        public Builder clearNotModified() {
            copyOnWrite();
            ClientConfigResult.d((ClientConfigResult) this.instance);
            return this;
        }

        public Builder clearRefreshIntervalSeconds() {
            copyOnWrite();
            ClientConfigResult.i((ClientConfigResult) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
        public ClientAPMConfig getConfig() {
            return ((ClientConfigResult) this.instance).getConfig();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
        public String getConfigVersion() {
            return ((ClientConfigResult) this.instance).getConfigVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
        public ByteString getConfigVersionBytes() {
            return ((ClientConfigResult) this.instance).getConfigVersionBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
        public boolean getNotModified() {
            return ((ClientConfigResult) this.instance).getNotModified();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
        public int getRefreshIntervalSeconds() {
            return ((ClientConfigResult) this.instance).getRefreshIntervalSeconds();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResultOrBuilder
        public boolean hasConfig() {
            return ((ClientConfigResult) this.instance).hasConfig();
        }

        public Builder mergeConfig(ClientAPMConfig clientAPMConfig) {
            copyOnWrite();
            ClientConfigResult.k((ClientConfigResult) this.instance, clientAPMConfig);
            return this;
        }

        public Builder setConfig(ClientAPMConfig.Builder builder) {
            copyOnWrite();
            ClientConfigResult.j((ClientConfigResult) this.instance, builder.build());
            return this;
        }

        public Builder setConfigVersion(String str) {
            copyOnWrite();
            ClientConfigResult.e((ClientConfigResult) this.instance, str);
            return this;
        }

        public Builder setConfigVersionBytes(ByteString byteString) {
            copyOnWrite();
            ClientConfigResult.g((ClientConfigResult) this.instance, byteString);
            return this;
        }

        public Builder setNotModified(boolean z) {
            copyOnWrite();
            ClientConfigResult.b((ClientConfigResult) this.instance, z);
            return this;
        }

        public Builder setRefreshIntervalSeconds(int i2) {
            copyOnWrite();
            ClientConfigResult.h((ClientConfigResult) this.instance, i2);
            return this;
        }

        public Builder setConfig(ClientAPMConfig clientAPMConfig) {
            copyOnWrite();
            ClientConfigResult.j((ClientConfigResult) this.instance, clientAPMConfig);
            return this;
        }
    }

    public static ClientConfigResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ClientConfigResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

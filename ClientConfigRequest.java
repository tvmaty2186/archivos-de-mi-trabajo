package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.t91;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ClientConfigRequest extends GeneratedMessageLite<ClientConfigRequest, Builder> implements ClientConfigRequestOrBuilder {
    public static final int CURRENT_CONFIG_VERSION_FIELD_NUMBER = 1;
    private static final ClientConfigRequest DEFAULT_INSTANCE;
    private static volatile Parser<ClientConfigRequest> PARSER;
    private String currentConfigVersion_ = "";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<ClientConfigRequest, Builder> implements ClientConfigRequestOrBuilder {
        public Builder clearCurrentConfigVersion() {
            copyOnWrite();
            ClientConfigRequest.c((ClientConfigRequest) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigRequestOrBuilder
        public String getCurrentConfigVersion() {
            return ((ClientConfigRequest) this.instance).getCurrentConfigVersion();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigRequestOrBuilder
        public ByteString getCurrentConfigVersionBytes() {
            return ((ClientConfigRequest) this.instance).getCurrentConfigVersionBytes();
        }

        public Builder setCurrentConfigVersion(String str) {
            copyOnWrite();
            ClientConfigRequest.b((ClientConfigRequest) this.instance, str);
            return this;
        }

        public Builder setCurrentConfigVersionBytes(ByteString byteString) {
            copyOnWrite();
            ClientConfigRequest.d((ClientConfigRequest) this.instance, byteString);
            return this;
        }
    }

    static {
        ClientConfigRequest clientConfigRequest = new ClientConfigRequest();
        DEFAULT_INSTANCE = clientConfigRequest;
        GeneratedMessageLite.registerDefaultInstance(ClientConfigRequest.class, clientConfigRequest);
    }

    public static void b(ClientConfigRequest clientConfigRequest, String str) {
        clientConfigRequest.getClass();
        str.getClass();
        clientConfigRequest.currentConfigVersion_ = str;
    }

    public static void c(ClientConfigRequest clientConfigRequest) {
        clientConfigRequest.getClass();
        clientConfigRequest.currentConfigVersion_ = getDefaultInstance().getCurrentConfigVersion();
    }

    public static void d(ClientConfigRequest clientConfigRequest, ByteString byteString) {
        clientConfigRequest.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientConfigRequest.currentConfigVersion_ = byteString.toStringUtf8();
    }

    public static ClientConfigRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ClientConfigRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClientConfigRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientConfigRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ClientConfigRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (t91.a[methodToInvoke.ordinal()]) {
            case 1:
                return new ClientConfigRequest();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"currentConfigVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClientConfigRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ClientConfigRequest.class) {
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

    @Override // com.crazymaple.eventtracking.apm.ClientConfigRequestOrBuilder
    public String getCurrentConfigVersion() {
        return this.currentConfigVersion_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigRequestOrBuilder
    public ByteString getCurrentConfigVersionBytes() {
        return ByteString.copyFromUtf8(this.currentConfigVersion_);
    }

    public static Builder newBuilder(ClientConfigRequest clientConfigRequest) {
        return DEFAULT_INSTANCE.createBuilder(clientConfigRequest);
    }

    public static ClientConfigRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientConfigRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ClientConfigRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ClientConfigRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ClientConfigRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ClientConfigRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ClientConfigRequest parseFrom(InputStream inputStream) throws IOException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientConfigRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientConfigRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ClientConfigRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

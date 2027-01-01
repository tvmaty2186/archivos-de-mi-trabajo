package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.u91;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ClientConfigResponse extends GeneratedMessageLite<ClientConfigResponse, Builder> implements ClientConfigResponseOrBuilder {
    public static final int CLIENT_TRACE_ID_FIELD_NUMBER = 5;
    public static final int CODE_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 6;
    private static final ClientConfigResponse DEFAULT_INSTANCE;
    public static final int MARK_FIELD_NUMBER = 2;
    public static final int MSG_FIELD_NUMBER = 3;
    private static volatile Parser<ClientConfigResponse> PARSER = null;
    public static final int SERVER_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private int code_;
    private ClientConfigResult data_;
    private int serverTime_;
    private String mark_ = "";
    private String msg_ = "";
    private String clientTraceId_ = "";

    static {
        ClientConfigResponse clientConfigResponse = new ClientConfigResponse();
        DEFAULT_INSTANCE = clientConfigResponse;
        GeneratedMessageLite.registerDefaultInstance(ClientConfigResponse.class, clientConfigResponse);
    }

    public static void b(ClientConfigResponse clientConfigResponse, int i2) {
        clientConfigResponse.code_ = i2;
    }

    public static void c(ClientConfigResponse clientConfigResponse) {
        clientConfigResponse.serverTime_ = 0;
    }

    public static void d(ClientConfigResponse clientConfigResponse, String str) {
        clientConfigResponse.getClass();
        str.getClass();
        clientConfigResponse.clientTraceId_ = str;
    }

    public static void e(ClientConfigResponse clientConfigResponse) {
        clientConfigResponse.getClass();
        clientConfigResponse.clientTraceId_ = getDefaultInstance().getClientTraceId();
    }

    public static void f(ClientConfigResponse clientConfigResponse, ByteString byteString) {
        clientConfigResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientConfigResponse.clientTraceId_ = byteString.toStringUtf8();
    }

    public static void g(ClientConfigResponse clientConfigResponse, ClientConfigResult clientConfigResult) {
        clientConfigResponse.getClass();
        clientConfigResult.getClass();
        clientConfigResponse.data_ = clientConfigResult;
        clientConfigResponse.bitField0_ |= 1;
    }

    public static ClientConfigResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(ClientConfigResponse clientConfigResponse, ClientConfigResult clientConfigResult) {
        clientConfigResponse.getClass();
        clientConfigResult.getClass();
        ClientConfigResult clientConfigResult2 = clientConfigResponse.data_;
        if (clientConfigResult2 == null || clientConfigResult2 == ClientConfigResult.getDefaultInstance()) {
            clientConfigResponse.data_ = clientConfigResult;
        } else {
            clientConfigResponse.data_ = ClientConfigResult.newBuilder(clientConfigResponse.data_).mergeFrom(clientConfigResult).buildPartial();
        }
        clientConfigResponse.bitField0_ |= 1;
    }

    public static void i(ClientConfigResponse clientConfigResponse) {
        clientConfigResponse.data_ = null;
        clientConfigResponse.bitField0_ &= -2;
    }

    public static void j(ClientConfigResponse clientConfigResponse) {
        clientConfigResponse.code_ = 0;
    }

    public static void k(ClientConfigResponse clientConfigResponse, String str) {
        clientConfigResponse.getClass();
        str.getClass();
        clientConfigResponse.mark_ = str;
    }

    public static void l(ClientConfigResponse clientConfigResponse) {
        clientConfigResponse.getClass();
        clientConfigResponse.mark_ = getDefaultInstance().getMark();
    }

    public static void m(ClientConfigResponse clientConfigResponse, ByteString byteString) {
        clientConfigResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientConfigResponse.mark_ = byteString.toStringUtf8();
    }

    public static void n(ClientConfigResponse clientConfigResponse, String str) {
        clientConfigResponse.getClass();
        str.getClass();
        clientConfigResponse.msg_ = str;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(ClientConfigResponse clientConfigResponse) {
        clientConfigResponse.getClass();
        clientConfigResponse.msg_ = getDefaultInstance().getMsg();
    }

    public static void p(ClientConfigResponse clientConfigResponse, ByteString byteString) {
        clientConfigResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        clientConfigResponse.msg_ = byteString.toStringUtf8();
    }

    public static ClientConfigResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClientConfigResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientConfigResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ClientConfigResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(ClientConfigResponse clientConfigResponse, int i2) {
        clientConfigResponse.serverTime_ = i2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (u91.a[methodToInvoke.ordinal()]) {
            case 1:
                return new ClientConfigResponse();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004\u000b\u0005Ȉ\u0006ဉ\u0000", new Object[]{"bitField0_", "code_", "mark_", "msg_", "serverTime_", "clientTraceId_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClientConfigResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ClientConfigResponse.class) {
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

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public String getClientTraceId() {
        return this.clientTraceId_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public ByteString getClientTraceIdBytes() {
        return ByteString.copyFromUtf8(this.clientTraceId_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public ClientConfigResult getData() {
        ClientConfigResult clientConfigResult = this.data_;
        return clientConfigResult == null ? ClientConfigResult.getDefaultInstance() : clientConfigResult;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public String getMark() {
        return this.mark_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public ByteString getMarkBytes() {
        return ByteString.copyFromUtf8(this.mark_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public String getMsg() {
        return this.msg_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public ByteString getMsgBytes() {
        return ByteString.copyFromUtf8(this.msg_);
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public int getServerTime() {
        return this.serverTime_;
    }

    @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
    public boolean hasData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(ClientConfigResponse clientConfigResponse) {
        return DEFAULT_INSTANCE.createBuilder(clientConfigResponse);
    }

    public static ClientConfigResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ClientConfigResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ClientConfigResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ClientConfigResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ClientConfigResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ClientConfigResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ClientConfigResponse parseFrom(InputStream inputStream) throws IOException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ClientConfigResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<ClientConfigResponse, Builder> implements ClientConfigResponseOrBuilder {
        public Builder clearClientTraceId() {
            copyOnWrite();
            ClientConfigResponse.e((ClientConfigResponse) this.instance);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ClientConfigResponse.j((ClientConfigResponse) this.instance);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ClientConfigResponse.i((ClientConfigResponse) this.instance);
            return this;
        }

        public Builder clearMark() {
            copyOnWrite();
            ClientConfigResponse.l((ClientConfigResponse) this.instance);
            return this;
        }

        public Builder clearMsg() {
            copyOnWrite();
            ClientConfigResponse.o((ClientConfigResponse) this.instance);
            return this;
        }

        public Builder clearServerTime() {
            copyOnWrite();
            ClientConfigResponse.c((ClientConfigResponse) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public String getClientTraceId() {
            return ((ClientConfigResponse) this.instance).getClientTraceId();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public ByteString getClientTraceIdBytes() {
            return ((ClientConfigResponse) this.instance).getClientTraceIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public int getCode() {
            return ((ClientConfigResponse) this.instance).getCode();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public ClientConfigResult getData() {
            return ((ClientConfigResponse) this.instance).getData();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public String getMark() {
            return ((ClientConfigResponse) this.instance).getMark();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public ByteString getMarkBytes() {
            return ((ClientConfigResponse) this.instance).getMarkBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public String getMsg() {
            return ((ClientConfigResponse) this.instance).getMsg();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public ByteString getMsgBytes() {
            return ((ClientConfigResponse) this.instance).getMsgBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public int getServerTime() {
            return ((ClientConfigResponse) this.instance).getServerTime();
        }

        @Override // com.crazymaple.eventtracking.apm.ClientConfigResponseOrBuilder
        public boolean hasData() {
            return ((ClientConfigResponse) this.instance).hasData();
        }

        public Builder mergeData(ClientConfigResult clientConfigResult) {
            copyOnWrite();
            ClientConfigResponse.h((ClientConfigResponse) this.instance, clientConfigResult);
            return this;
        }

        public Builder setClientTraceId(String str) {
            copyOnWrite();
            ClientConfigResponse.d((ClientConfigResponse) this.instance, str);
            return this;
        }

        public Builder setClientTraceIdBytes(ByteString byteString) {
            copyOnWrite();
            ClientConfigResponse.f((ClientConfigResponse) this.instance, byteString);
            return this;
        }

        public Builder setCode(int i2) {
            copyOnWrite();
            ClientConfigResponse.b((ClientConfigResponse) this.instance, i2);
            return this;
        }

        public Builder setData(ClientConfigResult.Builder builder) {
            copyOnWrite();
            ClientConfigResponse.g((ClientConfigResponse) this.instance, builder.build());
            return this;
        }

        public Builder setMark(String str) {
            copyOnWrite();
            ClientConfigResponse.k((ClientConfigResponse) this.instance, str);
            return this;
        }

        public Builder setMarkBytes(ByteString byteString) {
            copyOnWrite();
            ClientConfigResponse.m((ClientConfigResponse) this.instance, byteString);
            return this;
        }

        public Builder setMsg(String str) {
            copyOnWrite();
            ClientConfigResponse.n((ClientConfigResponse) this.instance, str);
            return this;
        }

        public Builder setMsgBytes(ByteString byteString) {
            copyOnWrite();
            ClientConfigResponse.p((ClientConfigResponse) this.instance, byteString);
            return this;
        }

        public Builder setServerTime(int i2) {
            copyOnWrite();
            ClientConfigResponse.q((ClientConfigResponse) this.instance, i2);
            return this;
        }

        public Builder setData(ClientConfigResult clientConfigResult) {
            copyOnWrite();
            ClientConfigResponse.g((ClientConfigResponse) this.instance, clientConfigResult);
            return this;
        }
    }

    public static ClientConfigResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ClientConfigResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ClientConfigResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

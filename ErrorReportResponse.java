package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.mb3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ErrorReportResponse extends GeneratedMessageLite<ErrorReportResponse, Builder> implements ErrorReportResponseOrBuilder {
    public static final int CLIENT_TRACE_ID_FIELD_NUMBER = 5;
    public static final int CODE_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 6;
    private static final ErrorReportResponse DEFAULT_INSTANCE;
    public static final int MARK_FIELD_NUMBER = 2;
    public static final int MSG_FIELD_NUMBER = 3;
    private static volatile Parser<ErrorReportResponse> PARSER = null;
    public static final int SERVER_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private int code_;
    private ErrorResponse data_;
    private int serverTime_;
    private String mark_ = "";
    private String msg_ = "";
    private String clientTraceId_ = "";

    static {
        ErrorReportResponse errorReportResponse = new ErrorReportResponse();
        DEFAULT_INSTANCE = errorReportResponse;
        GeneratedMessageLite.registerDefaultInstance(ErrorReportResponse.class, errorReportResponse);
    }

    public static void b(ErrorReportResponse errorReportResponse, int i2) {
        errorReportResponse.code_ = i2;
    }

    public static void c(ErrorReportResponse errorReportResponse) {
        errorReportResponse.serverTime_ = 0;
    }

    public static void d(ErrorReportResponse errorReportResponse, String str) {
        errorReportResponse.getClass();
        str.getClass();
        errorReportResponse.clientTraceId_ = str;
    }

    public static void e(ErrorReportResponse errorReportResponse) {
        errorReportResponse.getClass();
        errorReportResponse.clientTraceId_ = getDefaultInstance().getClientTraceId();
    }

    public static void f(ErrorReportResponse errorReportResponse, ByteString byteString) {
        errorReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        errorReportResponse.clientTraceId_ = byteString.toStringUtf8();
    }

    public static void g(ErrorReportResponse errorReportResponse, ErrorResponse errorResponse) {
        errorReportResponse.getClass();
        errorResponse.getClass();
        errorReportResponse.data_ = errorResponse;
        errorReportResponse.bitField0_ |= 1;
    }

    public static ErrorReportResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(ErrorReportResponse errorReportResponse, ErrorResponse errorResponse) {
        errorReportResponse.getClass();
        errorResponse.getClass();
        ErrorResponse errorResponse2 = errorReportResponse.data_;
        if (errorResponse2 == null || errorResponse2 == ErrorResponse.getDefaultInstance()) {
            errorReportResponse.data_ = errorResponse;
        } else {
            errorReportResponse.data_ = ErrorResponse.newBuilder(errorReportResponse.data_).mergeFrom(errorResponse).buildPartial();
        }
        errorReportResponse.bitField0_ |= 1;
    }

    public static void i(ErrorReportResponse errorReportResponse) {
        errorReportResponse.data_ = null;
        errorReportResponse.bitField0_ &= -2;
    }

    public static void j(ErrorReportResponse errorReportResponse) {
        errorReportResponse.code_ = 0;
    }

    public static void k(ErrorReportResponse errorReportResponse, String str) {
        errorReportResponse.getClass();
        str.getClass();
        errorReportResponse.mark_ = str;
    }

    public static void l(ErrorReportResponse errorReportResponse) {
        errorReportResponse.getClass();
        errorReportResponse.mark_ = getDefaultInstance().getMark();
    }

    public static void m(ErrorReportResponse errorReportResponse, ByteString byteString) {
        errorReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        errorReportResponse.mark_ = byteString.toStringUtf8();
    }

    public static void n(ErrorReportResponse errorReportResponse, String str) {
        errorReportResponse.getClass();
        str.getClass();
        errorReportResponse.msg_ = str;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(ErrorReportResponse errorReportResponse) {
        errorReportResponse.getClass();
        errorReportResponse.msg_ = getDefaultInstance().getMsg();
    }

    public static void p(ErrorReportResponse errorReportResponse, ByteString byteString) {
        errorReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        errorReportResponse.msg_ = byteString.toStringUtf8();
    }

    public static ErrorReportResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ErrorReportResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ErrorReportResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ErrorReportResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(ErrorReportResponse errorReportResponse, int i2) {
        errorReportResponse.serverTime_ = i2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (mb3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new ErrorReportResponse();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004\u000b\u0005Ȉ\u0006ဉ\u0000", new Object[]{"bitField0_", "code_", "mark_", "msg_", "serverTime_", "clientTraceId_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ErrorReportResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ErrorReportResponse.class) {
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

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public String getClientTraceId() {
        return this.clientTraceId_;
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public ByteString getClientTraceIdBytes() {
        return ByteString.copyFromUtf8(this.clientTraceId_);
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public ErrorResponse getData() {
        ErrorResponse errorResponse = this.data_;
        return errorResponse == null ? ErrorResponse.getDefaultInstance() : errorResponse;
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public String getMark() {
        return this.mark_;
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public ByteString getMarkBytes() {
        return ByteString.copyFromUtf8(this.mark_);
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public String getMsg() {
        return this.msg_;
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public ByteString getMsgBytes() {
        return ByteString.copyFromUtf8(this.msg_);
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public int getServerTime() {
        return this.serverTime_;
    }

    @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
    public boolean hasData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(ErrorReportResponse errorReportResponse) {
        return DEFAULT_INSTANCE.createBuilder(errorReportResponse);
    }

    public static ErrorReportResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ErrorReportResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ErrorReportResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ErrorReportResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ErrorReportResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ErrorReportResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ErrorReportResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ErrorReportResponse parseFrom(InputStream inputStream) throws IOException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ErrorReportResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<ErrorReportResponse, Builder> implements ErrorReportResponseOrBuilder {
        public Builder clearClientTraceId() {
            copyOnWrite();
            ErrorReportResponse.e((ErrorReportResponse) this.instance);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ErrorReportResponse.j((ErrorReportResponse) this.instance);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ErrorReportResponse.i((ErrorReportResponse) this.instance);
            return this;
        }

        public Builder clearMark() {
            copyOnWrite();
            ErrorReportResponse.l((ErrorReportResponse) this.instance);
            return this;
        }

        public Builder clearMsg() {
            copyOnWrite();
            ErrorReportResponse.o((ErrorReportResponse) this.instance);
            return this;
        }

        public Builder clearServerTime() {
            copyOnWrite();
            ErrorReportResponse.c((ErrorReportResponse) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public String getClientTraceId() {
            return ((ErrorReportResponse) this.instance).getClientTraceId();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public ByteString getClientTraceIdBytes() {
            return ((ErrorReportResponse) this.instance).getClientTraceIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public int getCode() {
            return ((ErrorReportResponse) this.instance).getCode();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public ErrorResponse getData() {
            return ((ErrorReportResponse) this.instance).getData();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public String getMark() {
            return ((ErrorReportResponse) this.instance).getMark();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public ByteString getMarkBytes() {
            return ((ErrorReportResponse) this.instance).getMarkBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public String getMsg() {
            return ((ErrorReportResponse) this.instance).getMsg();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public ByteString getMsgBytes() {
            return ((ErrorReportResponse) this.instance).getMsgBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public int getServerTime() {
            return ((ErrorReportResponse) this.instance).getServerTime();
        }

        @Override // com.crazymaple.eventtracking.apm.ErrorReportResponseOrBuilder
        public boolean hasData() {
            return ((ErrorReportResponse) this.instance).hasData();
        }

        public Builder mergeData(ErrorResponse errorResponse) {
            copyOnWrite();
            ErrorReportResponse.h((ErrorReportResponse) this.instance, errorResponse);
            return this;
        }

        public Builder setClientTraceId(String str) {
            copyOnWrite();
            ErrorReportResponse.d((ErrorReportResponse) this.instance, str);
            return this;
        }

        public Builder setClientTraceIdBytes(ByteString byteString) {
            copyOnWrite();
            ErrorReportResponse.f((ErrorReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setCode(int i2) {
            copyOnWrite();
            ErrorReportResponse.b((ErrorReportResponse) this.instance, i2);
            return this;
        }

        public Builder setData(ErrorResponse.Builder builder) {
            copyOnWrite();
            ErrorReportResponse.g((ErrorReportResponse) this.instance, builder.build());
            return this;
        }

        public Builder setMark(String str) {
            copyOnWrite();
            ErrorReportResponse.k((ErrorReportResponse) this.instance, str);
            return this;
        }

        public Builder setMarkBytes(ByteString byteString) {
            copyOnWrite();
            ErrorReportResponse.m((ErrorReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setMsg(String str) {
            copyOnWrite();
            ErrorReportResponse.n((ErrorReportResponse) this.instance, str);
            return this;
        }

        public Builder setMsgBytes(ByteString byteString) {
            copyOnWrite();
            ErrorReportResponse.p((ErrorReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setServerTime(int i2) {
            copyOnWrite();
            ErrorReportResponse.q((ErrorReportResponse) this.instance, i2);
            return this;
        }

        public Builder setData(ErrorResponse errorResponse) {
            copyOnWrite();
            ErrorReportResponse.g((ErrorReportResponse) this.instance, errorResponse);
            return this;
        }
    }

    public static ErrorReportResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ErrorReportResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ErrorReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

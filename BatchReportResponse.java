package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.ji0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class BatchReportResponse extends GeneratedMessageLite<BatchReportResponse, Builder> implements BatchReportResponseOrBuilder {
    public static final int CLIENT_TRACE_ID_FIELD_NUMBER = 5;
    public static final int CODE_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 6;
    private static final BatchReportResponse DEFAULT_INSTANCE;
    public static final int MARK_FIELD_NUMBER = 2;
    public static final int MSG_FIELD_NUMBER = 3;
    private static volatile Parser<BatchReportResponse> PARSER = null;
    public static final int SERVER_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private int code_;
    private BatchUploadResponse data_;
    private int serverTime_;
    private String mark_ = "";
    private String msg_ = "";
    private String clientTraceId_ = "";

    static {
        BatchReportResponse batchReportResponse = new BatchReportResponse();
        DEFAULT_INSTANCE = batchReportResponse;
        GeneratedMessageLite.registerDefaultInstance(BatchReportResponse.class, batchReportResponse);
    }

    public static void b(BatchReportResponse batchReportResponse, int i2) {
        batchReportResponse.code_ = i2;
    }

    public static void c(BatchReportResponse batchReportResponse) {
        batchReportResponse.serverTime_ = 0;
    }

    public static void d(BatchReportResponse batchReportResponse, String str) {
        batchReportResponse.getClass();
        str.getClass();
        batchReportResponse.clientTraceId_ = str;
    }

    public static void e(BatchReportResponse batchReportResponse) {
        batchReportResponse.getClass();
        batchReportResponse.clientTraceId_ = getDefaultInstance().getClientTraceId();
    }

    public static void f(BatchReportResponse batchReportResponse, ByteString byteString) {
        batchReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        batchReportResponse.clientTraceId_ = byteString.toStringUtf8();
    }

    public static void g(BatchReportResponse batchReportResponse, BatchUploadResponse batchUploadResponse) {
        batchReportResponse.getClass();
        batchUploadResponse.getClass();
        batchReportResponse.data_ = batchUploadResponse;
        batchReportResponse.bitField0_ |= 1;
    }

    public static BatchReportResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(BatchReportResponse batchReportResponse, BatchUploadResponse batchUploadResponse) {
        batchReportResponse.getClass();
        batchUploadResponse.getClass();
        BatchUploadResponse batchUploadResponse2 = batchReportResponse.data_;
        if (batchUploadResponse2 == null || batchUploadResponse2 == BatchUploadResponse.getDefaultInstance()) {
            batchReportResponse.data_ = batchUploadResponse;
        } else {
            batchReportResponse.data_ = BatchUploadResponse.newBuilder(batchReportResponse.data_).mergeFrom(batchUploadResponse).buildPartial();
        }
        batchReportResponse.bitField0_ |= 1;
    }

    public static void i(BatchReportResponse batchReportResponse) {
        batchReportResponse.data_ = null;
        batchReportResponse.bitField0_ &= -2;
    }

    public static void j(BatchReportResponse batchReportResponse) {
        batchReportResponse.code_ = 0;
    }

    public static void k(BatchReportResponse batchReportResponse, String str) {
        batchReportResponse.getClass();
        str.getClass();
        batchReportResponse.mark_ = str;
    }

    public static void l(BatchReportResponse batchReportResponse) {
        batchReportResponse.getClass();
        batchReportResponse.mark_ = getDefaultInstance().getMark();
    }

    public static void m(BatchReportResponse batchReportResponse, ByteString byteString) {
        batchReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        batchReportResponse.mark_ = byteString.toStringUtf8();
    }

    public static void n(BatchReportResponse batchReportResponse, String str) {
        batchReportResponse.getClass();
        str.getClass();
        batchReportResponse.msg_ = str;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(BatchReportResponse batchReportResponse) {
        batchReportResponse.getClass();
        batchReportResponse.msg_ = getDefaultInstance().getMsg();
    }

    public static void p(BatchReportResponse batchReportResponse, ByteString byteString) {
        batchReportResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        batchReportResponse.msg_ = byteString.toStringUtf8();
    }

    public static BatchReportResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BatchReportResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchReportResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BatchReportResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(BatchReportResponse batchReportResponse, int i2) {
        batchReportResponse.serverTime_ = i2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (ji0.a[methodToInvoke.ordinal()]) {
            case 1:
                return new BatchReportResponse();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004\u000b\u0005Ȉ\u0006ဉ\u0000", new Object[]{"bitField0_", "code_", "mark_", "msg_", "serverTime_", "clientTraceId_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BatchReportResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BatchReportResponse.class) {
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

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public String getClientTraceId() {
        return this.clientTraceId_;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public ByteString getClientTraceIdBytes() {
        return ByteString.copyFromUtf8(this.clientTraceId_);
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public BatchUploadResponse getData() {
        BatchUploadResponse batchUploadResponse = this.data_;
        return batchUploadResponse == null ? BatchUploadResponse.getDefaultInstance() : batchUploadResponse;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public String getMark() {
        return this.mark_;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public ByteString getMarkBytes() {
        return ByteString.copyFromUtf8(this.mark_);
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public String getMsg() {
        return this.msg_;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public ByteString getMsgBytes() {
        return ByteString.copyFromUtf8(this.msg_);
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public int getServerTime() {
        return this.serverTime_;
    }

    @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
    public boolean hasData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(BatchReportResponse batchReportResponse) {
        return DEFAULT_INSTANCE.createBuilder(batchReportResponse);
    }

    public static BatchReportResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchReportResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchReportResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BatchReportResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BatchReportResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BatchReportResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BatchReportResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BatchReportResponse parseFrom(InputStream inputStream) throws IOException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchReportResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<BatchReportResponse, Builder> implements BatchReportResponseOrBuilder {
        public Builder clearClientTraceId() {
            copyOnWrite();
            BatchReportResponse.e((BatchReportResponse) this.instance);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            BatchReportResponse.j((BatchReportResponse) this.instance);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            BatchReportResponse.i((BatchReportResponse) this.instance);
            return this;
        }

        public Builder clearMark() {
            copyOnWrite();
            BatchReportResponse.l((BatchReportResponse) this.instance);
            return this;
        }

        public Builder clearMsg() {
            copyOnWrite();
            BatchReportResponse.o((BatchReportResponse) this.instance);
            return this;
        }

        public Builder clearServerTime() {
            copyOnWrite();
            BatchReportResponse.c((BatchReportResponse) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public String getClientTraceId() {
            return ((BatchReportResponse) this.instance).getClientTraceId();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public ByteString getClientTraceIdBytes() {
            return ((BatchReportResponse) this.instance).getClientTraceIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public int getCode() {
            return ((BatchReportResponse) this.instance).getCode();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public BatchUploadResponse getData() {
            return ((BatchReportResponse) this.instance).getData();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public String getMark() {
            return ((BatchReportResponse) this.instance).getMark();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public ByteString getMarkBytes() {
            return ((BatchReportResponse) this.instance).getMarkBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public String getMsg() {
            return ((BatchReportResponse) this.instance).getMsg();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public ByteString getMsgBytes() {
            return ((BatchReportResponse) this.instance).getMsgBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public int getServerTime() {
            return ((BatchReportResponse) this.instance).getServerTime();
        }

        @Override // com.crazymaple.eventtracking.apm.BatchReportResponseOrBuilder
        public boolean hasData() {
            return ((BatchReportResponse) this.instance).hasData();
        }

        public Builder mergeData(BatchUploadResponse batchUploadResponse) {
            copyOnWrite();
            BatchReportResponse.h((BatchReportResponse) this.instance, batchUploadResponse);
            return this;
        }

        public Builder setClientTraceId(String str) {
            copyOnWrite();
            BatchReportResponse.d((BatchReportResponse) this.instance, str);
            return this;
        }

        public Builder setClientTraceIdBytes(ByteString byteString) {
            copyOnWrite();
            BatchReportResponse.f((BatchReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setCode(int i2) {
            copyOnWrite();
            BatchReportResponse.b((BatchReportResponse) this.instance, i2);
            return this;
        }

        public Builder setData(BatchUploadResponse.Builder builder) {
            copyOnWrite();
            BatchReportResponse.g((BatchReportResponse) this.instance, builder.build());
            return this;
        }

        public Builder setMark(String str) {
            copyOnWrite();
            BatchReportResponse.k((BatchReportResponse) this.instance, str);
            return this;
        }

        public Builder setMarkBytes(ByteString byteString) {
            copyOnWrite();
            BatchReportResponse.m((BatchReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setMsg(String str) {
            copyOnWrite();
            BatchReportResponse.n((BatchReportResponse) this.instance, str);
            return this;
        }

        public Builder setMsgBytes(ByteString byteString) {
            copyOnWrite();
            BatchReportResponse.p((BatchReportResponse) this.instance, byteString);
            return this;
        }

        public Builder setServerTime(int i2) {
            copyOnWrite();
            BatchReportResponse.q((BatchReportResponse) this.instance, i2);
            return this;
        }

        public Builder setData(BatchUploadResponse batchUploadResponse) {
            copyOnWrite();
            BatchReportResponse.g((BatchReportResponse) this.instance, batchUploadResponse);
            return this;
        }
    }

    public static BatchReportResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BatchReportResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchReportResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

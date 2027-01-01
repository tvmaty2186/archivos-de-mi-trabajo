package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.qm3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class FileUploadResponse extends GeneratedMessageLite<FileUploadResponse, Builder> implements FileUploadResponseOrBuilder {
    public static final int CLIENT_TRACE_ID_FIELD_NUMBER = 5;
    public static final int CODE_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 6;
    private static final FileUploadResponse DEFAULT_INSTANCE;
    public static final int MARK_FIELD_NUMBER = 2;
    public static final int MSG_FIELD_NUMBER = 3;
    private static volatile Parser<FileUploadResponse> PARSER = null;
    public static final int SERVER_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private int code_;
    private FileUploadResult data_;
    private int serverTime_;
    private String mark_ = "";
    private String msg_ = "";
    private String clientTraceId_ = "";

    static {
        FileUploadResponse fileUploadResponse = new FileUploadResponse();
        DEFAULT_INSTANCE = fileUploadResponse;
        GeneratedMessageLite.registerDefaultInstance(FileUploadResponse.class, fileUploadResponse);
    }

    public static void b(FileUploadResponse fileUploadResponse, int i2) {
        fileUploadResponse.code_ = i2;
    }

    public static void c(FileUploadResponse fileUploadResponse) {
        fileUploadResponse.serverTime_ = 0;
    }

    public static void d(FileUploadResponse fileUploadResponse, String str) {
        fileUploadResponse.getClass();
        str.getClass();
        fileUploadResponse.clientTraceId_ = str;
    }

    public static void e(FileUploadResponse fileUploadResponse) {
        fileUploadResponse.getClass();
        fileUploadResponse.clientTraceId_ = getDefaultInstance().getClientTraceId();
    }

    public static void f(FileUploadResponse fileUploadResponse, ByteString byteString) {
        fileUploadResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        fileUploadResponse.clientTraceId_ = byteString.toStringUtf8();
    }

    public static void g(FileUploadResponse fileUploadResponse, FileUploadResult fileUploadResult) {
        fileUploadResponse.getClass();
        fileUploadResult.getClass();
        fileUploadResponse.data_ = fileUploadResult;
        fileUploadResponse.bitField0_ |= 1;
    }

    public static FileUploadResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(FileUploadResponse fileUploadResponse, FileUploadResult fileUploadResult) {
        fileUploadResponse.getClass();
        fileUploadResult.getClass();
        FileUploadResult fileUploadResult2 = fileUploadResponse.data_;
        if (fileUploadResult2 == null || fileUploadResult2 == FileUploadResult.getDefaultInstance()) {
            fileUploadResponse.data_ = fileUploadResult;
        } else {
            fileUploadResponse.data_ = FileUploadResult.newBuilder(fileUploadResponse.data_).mergeFrom(fileUploadResult).buildPartial();
        }
        fileUploadResponse.bitField0_ |= 1;
    }

    public static void i(FileUploadResponse fileUploadResponse) {
        fileUploadResponse.data_ = null;
        fileUploadResponse.bitField0_ &= -2;
    }

    public static void j(FileUploadResponse fileUploadResponse) {
        fileUploadResponse.code_ = 0;
    }

    public static void k(FileUploadResponse fileUploadResponse, String str) {
        fileUploadResponse.getClass();
        str.getClass();
        fileUploadResponse.mark_ = str;
    }

    public static void l(FileUploadResponse fileUploadResponse) {
        fileUploadResponse.getClass();
        fileUploadResponse.mark_ = getDefaultInstance().getMark();
    }

    public static void m(FileUploadResponse fileUploadResponse, ByteString byteString) {
        fileUploadResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        fileUploadResponse.mark_ = byteString.toStringUtf8();
    }

    public static void n(FileUploadResponse fileUploadResponse, String str) {
        fileUploadResponse.getClass();
        str.getClass();
        fileUploadResponse.msg_ = str;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(FileUploadResponse fileUploadResponse) {
        fileUploadResponse.getClass();
        fileUploadResponse.msg_ = getDefaultInstance().getMsg();
    }

    public static void p(FileUploadResponse fileUploadResponse, ByteString byteString) {
        fileUploadResponse.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        fileUploadResponse.msg_ = byteString.toStringUtf8();
    }

    public static FileUploadResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FileUploadResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(FileUploadResponse fileUploadResponse, int i2) {
        fileUploadResponse.serverTime_ = i2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (qm3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new FileUploadResponse();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004\u000b\u0005Ȉ\u0006ဉ\u0000", new Object[]{"bitField0_", "code_", "mark_", "msg_", "serverTime_", "clientTraceId_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FileUploadResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FileUploadResponse.class) {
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

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public String getClientTraceId() {
        return this.clientTraceId_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public ByteString getClientTraceIdBytes() {
        return ByteString.copyFromUtf8(this.clientTraceId_);
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public FileUploadResult getData() {
        FileUploadResult fileUploadResult = this.data_;
        return fileUploadResult == null ? FileUploadResult.getDefaultInstance() : fileUploadResult;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public String getMark() {
        return this.mark_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public ByteString getMarkBytes() {
        return ByteString.copyFromUtf8(this.mark_);
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public String getMsg() {
        return this.msg_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public ByteString getMsgBytes() {
        return ByteString.copyFromUtf8(this.msg_);
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public int getServerTime() {
        return this.serverTime_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
    public boolean hasData() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(FileUploadResponse fileUploadResponse) {
        return DEFAULT_INSTANCE.createBuilder(fileUploadResponse);
    }

    public static FileUploadResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FileUploadResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FileUploadResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FileUploadResponse parseFrom(InputStream inputStream) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<FileUploadResponse, Builder> implements FileUploadResponseOrBuilder {
        public Builder clearClientTraceId() {
            copyOnWrite();
            FileUploadResponse.e((FileUploadResponse) this.instance);
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            FileUploadResponse.j((FileUploadResponse) this.instance);
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            FileUploadResponse.i((FileUploadResponse) this.instance);
            return this;
        }

        public Builder clearMark() {
            copyOnWrite();
            FileUploadResponse.l((FileUploadResponse) this.instance);
            return this;
        }

        public Builder clearMsg() {
            copyOnWrite();
            FileUploadResponse.o((FileUploadResponse) this.instance);
            return this;
        }

        public Builder clearServerTime() {
            copyOnWrite();
            FileUploadResponse.c((FileUploadResponse) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public String getClientTraceId() {
            return ((FileUploadResponse) this.instance).getClientTraceId();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public ByteString getClientTraceIdBytes() {
            return ((FileUploadResponse) this.instance).getClientTraceIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public int getCode() {
            return ((FileUploadResponse) this.instance).getCode();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public FileUploadResult getData() {
            return ((FileUploadResponse) this.instance).getData();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public String getMark() {
            return ((FileUploadResponse) this.instance).getMark();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public ByteString getMarkBytes() {
            return ((FileUploadResponse) this.instance).getMarkBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public String getMsg() {
            return ((FileUploadResponse) this.instance).getMsg();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public ByteString getMsgBytes() {
            return ((FileUploadResponse) this.instance).getMsgBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public int getServerTime() {
            return ((FileUploadResponse) this.instance).getServerTime();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResponseOrBuilder
        public boolean hasData() {
            return ((FileUploadResponse) this.instance).hasData();
        }

        public Builder mergeData(FileUploadResult fileUploadResult) {
            copyOnWrite();
            FileUploadResponse.h((FileUploadResponse) this.instance, fileUploadResult);
            return this;
        }

        public Builder setClientTraceId(String str) {
            copyOnWrite();
            FileUploadResponse.d((FileUploadResponse) this.instance, str);
            return this;
        }

        public Builder setClientTraceIdBytes(ByteString byteString) {
            copyOnWrite();
            FileUploadResponse.f((FileUploadResponse) this.instance, byteString);
            return this;
        }

        public Builder setCode(int i2) {
            copyOnWrite();
            FileUploadResponse.b((FileUploadResponse) this.instance, i2);
            return this;
        }

        public Builder setData(FileUploadResult.Builder builder) {
            copyOnWrite();
            FileUploadResponse.g((FileUploadResponse) this.instance, builder.build());
            return this;
        }

        public Builder setMark(String str) {
            copyOnWrite();
            FileUploadResponse.k((FileUploadResponse) this.instance, str);
            return this;
        }

        public Builder setMarkBytes(ByteString byteString) {
            copyOnWrite();
            FileUploadResponse.m((FileUploadResponse) this.instance, byteString);
            return this;
        }

        public Builder setMsg(String str) {
            copyOnWrite();
            FileUploadResponse.n((FileUploadResponse) this.instance, str);
            return this;
        }

        public Builder setMsgBytes(ByteString byteString) {
            copyOnWrite();
            FileUploadResponse.p((FileUploadResponse) this.instance, byteString);
            return this;
        }

        public Builder setServerTime(int i2) {
            copyOnWrite();
            FileUploadResponse.q((FileUploadResponse) this.instance, i2);
            return this;
        }

        public Builder setData(FileUploadResult fileUploadResult) {
            copyOnWrite();
            FileUploadResponse.g((FileUploadResponse) this.instance, fileUploadResult);
            return this;
        }
    }

    public static FileUploadResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FileUploadResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

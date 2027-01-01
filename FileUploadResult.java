package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.rm3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class FileUploadResult extends GeneratedMessageLite<FileUploadResult, Builder> implements FileUploadResultOrBuilder {
    private static final FileUploadResult DEFAULT_INSTANCE;
    public static final int EVENT_ID_FIELD_NUMBER = 2;
    public static final int FILE_ID_FIELD_NUMBER = 1;
    public static final int FILE_TYPE_FIELD_NUMBER = 3;
    private static volatile Parser<FileUploadResult> PARSER = null;
    public static final int SHA256_FIELD_NUMBER = 5;
    public static final int SIZE_BYTES_FIELD_NUMBER = 4;
    public static final int UPLOADED_AT_UNIX_MS_FIELD_NUMBER = 6;
    private int fileType_;
    private long sizeBytes_;
    private long uploadedAtUnixMs_;
    private String fileId_ = "";
    private String eventId_ = "";
    private String sha256_ = "";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends GeneratedMessageLite.Builder<FileUploadResult, Builder> implements FileUploadResultOrBuilder {
        public Builder clearEventId() {
            copyOnWrite();
            FileUploadResult.m((FileUploadResult) this.instance);
            return this;
        }

        public Builder clearFileId() {
            copyOnWrite();
            FileUploadResult.j((FileUploadResult) this.instance);
            return this;
        }

        public Builder clearFileType() {
            copyOnWrite();
            FileUploadResult.q((FileUploadResult) this.instance);
            return this;
        }

        public Builder clearSha256() {
            copyOnWrite();
            FileUploadResult.f((FileUploadResult) this.instance);
            return this;
        }

        public Builder clearSizeBytes() {
            copyOnWrite();
            FileUploadResult.d((FileUploadResult) this.instance);
            return this;
        }

        public Builder clearUploadedAtUnixMs() {
            copyOnWrite();
            FileUploadResult.i((FileUploadResult) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public String getEventId() {
            return ((FileUploadResult) this.instance).getEventId();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public ByteString getEventIdBytes() {
            return ((FileUploadResult) this.instance).getEventIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public String getFileId() {
            return ((FileUploadResult) this.instance).getFileId();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public ByteString getFileIdBytes() {
            return ((FileUploadResult) this.instance).getFileIdBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public DiagnosticFileType getFileType() {
            return ((FileUploadResult) this.instance).getFileType();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public int getFileTypeValue() {
            return ((FileUploadResult) this.instance).getFileTypeValue();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public String getSha256() {
            return ((FileUploadResult) this.instance).getSha256();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public ByteString getSha256Bytes() {
            return ((FileUploadResult) this.instance).getSha256Bytes();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public long getSizeBytes() {
            return ((FileUploadResult) this.instance).getSizeBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
        public long getUploadedAtUnixMs() {
            return ((FileUploadResult) this.instance).getUploadedAtUnixMs();
        }

        public Builder setEventId(String str) {
            copyOnWrite();
            FileUploadResult.l((FileUploadResult) this.instance, str);
            return this;
        }

        public Builder setEventIdBytes(ByteString byteString) {
            copyOnWrite();
            FileUploadResult.n((FileUploadResult) this.instance, byteString);
            return this;
        }

        public Builder setFileId(String str) {
            copyOnWrite();
            FileUploadResult.b((FileUploadResult) this.instance, str);
            return this;
        }

        public Builder setFileIdBytes(ByteString byteString) {
            copyOnWrite();
            FileUploadResult.k((FileUploadResult) this.instance, byteString);
            return this;
        }

        public Builder setFileType(DiagnosticFileType diagnosticFileType) {
            copyOnWrite();
            FileUploadResult.p((FileUploadResult) this.instance, diagnosticFileType);
            return this;
        }

        public Builder setFileTypeValue(int i2) {
            copyOnWrite();
            FileUploadResult.o((FileUploadResult) this.instance, i2);
            return this;
        }

        public Builder setSha256(String str) {
            copyOnWrite();
            FileUploadResult.e((FileUploadResult) this.instance, str);
            return this;
        }

        public Builder setSha256Bytes(ByteString byteString) {
            copyOnWrite();
            FileUploadResult.g((FileUploadResult) this.instance, byteString);
            return this;
        }

        public Builder setSizeBytes(long j) {
            copyOnWrite();
            FileUploadResult.c((FileUploadResult) this.instance, j);
            return this;
        }

        public Builder setUploadedAtUnixMs(long j) {
            copyOnWrite();
            FileUploadResult.h((FileUploadResult) this.instance, j);
            return this;
        }
    }

    static {
        FileUploadResult fileUploadResult = new FileUploadResult();
        DEFAULT_INSTANCE = fileUploadResult;
        GeneratedMessageLite.registerDefaultInstance(FileUploadResult.class, fileUploadResult);
    }

    public static void b(FileUploadResult fileUploadResult, String str) {
        fileUploadResult.getClass();
        str.getClass();
        fileUploadResult.fileId_ = str;
    }

    public static void c(FileUploadResult fileUploadResult, long j) {
        fileUploadResult.sizeBytes_ = j;
    }

    public static void d(FileUploadResult fileUploadResult) {
        fileUploadResult.sizeBytes_ = 0L;
    }

    public static void e(FileUploadResult fileUploadResult, String str) {
        fileUploadResult.getClass();
        str.getClass();
        fileUploadResult.sha256_ = str;
    }

    public static void f(FileUploadResult fileUploadResult) {
        fileUploadResult.getClass();
        fileUploadResult.sha256_ = getDefaultInstance().getSha256();
    }

    public static void g(FileUploadResult fileUploadResult, ByteString byteString) {
        fileUploadResult.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        fileUploadResult.sha256_ = byteString.toStringUtf8();
    }

    public static FileUploadResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(FileUploadResult fileUploadResult, long j) {
        fileUploadResult.uploadedAtUnixMs_ = j;
    }

    public static void i(FileUploadResult fileUploadResult) {
        fileUploadResult.uploadedAtUnixMs_ = 0L;
    }

    public static void j(FileUploadResult fileUploadResult) {
        fileUploadResult.getClass();
        fileUploadResult.fileId_ = getDefaultInstance().getFileId();
    }

    public static void k(FileUploadResult fileUploadResult, ByteString byteString) {
        fileUploadResult.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        fileUploadResult.fileId_ = byteString.toStringUtf8();
    }

    public static void l(FileUploadResult fileUploadResult, String str) {
        fileUploadResult.getClass();
        str.getClass();
        fileUploadResult.eventId_ = str;
    }

    public static void m(FileUploadResult fileUploadResult) {
        fileUploadResult.getClass();
        fileUploadResult.eventId_ = getDefaultInstance().getEventId();
    }

    public static void n(FileUploadResult fileUploadResult, ByteString byteString) {
        fileUploadResult.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        fileUploadResult.eventId_ = byteString.toStringUtf8();
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static void o(FileUploadResult fileUploadResult, int i2) {
        fileUploadResult.fileType_ = i2;
    }

    public static void p(FileUploadResult fileUploadResult, DiagnosticFileType diagnosticFileType) {
        fileUploadResult.getClass();
        fileUploadResult.fileType_ = diagnosticFileType.getNumber();
    }

    public static FileUploadResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FileUploadResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FileUploadResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public static void q(FileUploadResult fileUploadResult) {
        fileUploadResult.fileType_ = 0;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (rm3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new FileUploadResult();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004\u0003\u0005Ȉ\u0006\u0002", new Object[]{"fileId_", "eventId_", "fileType_", "sizeBytes_", "sha256_", "uploadedAtUnixMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FileUploadResult> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FileUploadResult.class) {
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

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public String getEventId() {
        return this.eventId_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public ByteString getEventIdBytes() {
        return ByteString.copyFromUtf8(this.eventId_);
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public String getFileId() {
        return this.fileId_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public ByteString getFileIdBytes() {
        return ByteString.copyFromUtf8(this.fileId_);
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public DiagnosticFileType getFileType() {
        DiagnosticFileType diagnosticFileTypeForNumber = DiagnosticFileType.forNumber(this.fileType_);
        return diagnosticFileTypeForNumber == null ? DiagnosticFileType.UNRECOGNIZED : diagnosticFileTypeForNumber;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public int getFileTypeValue() {
        return this.fileType_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public String getSha256() {
        return this.sha256_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public ByteString getSha256Bytes() {
        return ByteString.copyFromUtf8(this.sha256_);
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public long getSizeBytes() {
        return this.sizeBytes_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadResultOrBuilder
    public long getUploadedAtUnixMs() {
        return this.uploadedAtUnixMs_;
    }

    public static Builder newBuilder(FileUploadResult fileUploadResult) {
        return DEFAULT_INSTANCE.createBuilder(fileUploadResult);
    }

    public static FileUploadResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FileUploadResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FileUploadResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FileUploadResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FileUploadResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FileUploadResult parseFrom(InputStream inputStream) throws IOException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FileUploadResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

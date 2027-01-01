package com.crazymaple.eventtracking.apm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import defpackage.cp;
import defpackage.pm3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class FileUploadConfig extends GeneratedMessageLite<FileUploadConfig, Builder> implements FileUploadConfigOrBuilder {
    public static final int COMPRESSION_TYPES_FIELD_NUMBER = 3;
    private static final FileUploadConfig DEFAULT_INSTANCE;
    public static final int ENABLED_FIELD_NUMBER = 1;
    public static final int MAX_FILE_BYTES_FIELD_NUMBER = 2;
    private static volatile Parser<FileUploadConfig> PARSER = null;
    public static final int UPLOAD_PATH_FIELD_NUMBER = 4;
    private boolean enabled_;
    private long maxFileBytes_;
    private Internal.ProtobufList<String> compressionTypes_ = GeneratedMessageLite.emptyProtobufList();
    private String uploadPath_ = "";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<FileUploadConfig, Builder> implements FileUploadConfigOrBuilder {
        public Builder(int i2) {
            super(FileUploadConfig.DEFAULT_INSTANCE);
        }

        public Builder addAllCompressionTypes(Iterable<String> iterable) {
            copyOnWrite();
            FileUploadConfig.k((FileUploadConfig) this.instance, iterable);
            return this;
        }

        public Builder addCompressionTypes(String str) {
            copyOnWrite();
            FileUploadConfig.j((FileUploadConfig) this.instance, str);
            return this;
        }

        public Builder addCompressionTypesBytes(ByteString byteString) {
            copyOnWrite();
            FileUploadConfig.m((FileUploadConfig) this.instance, byteString);
            return this;
        }

        public Builder clearCompressionTypes() {
            copyOnWrite();
            FileUploadConfig.l((FileUploadConfig) this.instance);
            return this;
        }

        public Builder clearEnabled() {
            copyOnWrite();
            FileUploadConfig.f((FileUploadConfig) this.instance);
            return this;
        }

        public Builder clearMaxFileBytes() {
            copyOnWrite();
            FileUploadConfig.h((FileUploadConfig) this.instance);
            return this;
        }

        public Builder clearUploadPath() {
            copyOnWrite();
            FileUploadConfig.d((FileUploadConfig) this.instance);
            return this;
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
        public String getCompressionTypes(int i2) {
            return ((FileUploadConfig) this.instance).getCompressionTypes(i2);
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
        public ByteString getCompressionTypesBytes(int i2) {
            return ((FileUploadConfig) this.instance).getCompressionTypesBytes(i2);
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
        public int getCompressionTypesCount() {
            return ((FileUploadConfig) this.instance).getCompressionTypesCount();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
        public List<String> getCompressionTypesList() {
            return Collections.unmodifiableList(((FileUploadConfig) this.instance).getCompressionTypesList());
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
        public boolean getEnabled() {
            return ((FileUploadConfig) this.instance).getEnabled();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
        public long getMaxFileBytes() {
            return ((FileUploadConfig) this.instance).getMaxFileBytes();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
        public String getUploadPath() {
            return ((FileUploadConfig) this.instance).getUploadPath();
        }

        @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
        public ByteString getUploadPathBytes() {
            return ((FileUploadConfig) this.instance).getUploadPathBytes();
        }

        public Builder setCompressionTypes(int i2, String str) {
            copyOnWrite();
            FileUploadConfig.i((FileUploadConfig) this.instance, i2, str);
            return this;
        }

        public Builder setEnabled(boolean z) {
            copyOnWrite();
            FileUploadConfig.b((FileUploadConfig) this.instance, z);
            return this;
        }

        public Builder setMaxFileBytes(long j) {
            copyOnWrite();
            FileUploadConfig.g((FileUploadConfig) this.instance, j);
            return this;
        }

        public Builder setUploadPath(String str) {
            copyOnWrite();
            FileUploadConfig.c((FileUploadConfig) this.instance, str);
            return this;
        }

        public Builder setUploadPathBytes(ByteString byteString) {
            copyOnWrite();
            FileUploadConfig.e((FileUploadConfig) this.instance, byteString);
            return this;
        }
    }

    static {
        FileUploadConfig fileUploadConfig = new FileUploadConfig();
        DEFAULT_INSTANCE = fileUploadConfig;
        GeneratedMessageLite.registerDefaultInstance(FileUploadConfig.class, fileUploadConfig);
    }

    public static void b(FileUploadConfig fileUploadConfig, boolean z) {
        fileUploadConfig.enabled_ = z;
    }

    public static void c(FileUploadConfig fileUploadConfig, String str) {
        fileUploadConfig.getClass();
        str.getClass();
        fileUploadConfig.uploadPath_ = str;
    }

    public static void d(FileUploadConfig fileUploadConfig) {
        fileUploadConfig.getClass();
        fileUploadConfig.uploadPath_ = getDefaultInstance().getUploadPath();
    }

    public static void e(FileUploadConfig fileUploadConfig, ByteString byteString) {
        fileUploadConfig.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        fileUploadConfig.uploadPath_ = byteString.toStringUtf8();
    }

    public static void f(FileUploadConfig fileUploadConfig) {
        fileUploadConfig.enabled_ = false;
    }

    public static void g(FileUploadConfig fileUploadConfig, long j) {
        fileUploadConfig.maxFileBytes_ = j;
    }

    public static FileUploadConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static void h(FileUploadConfig fileUploadConfig) {
        fileUploadConfig.maxFileBytes_ = 0L;
    }

    public static void i(FileUploadConfig fileUploadConfig, int i2, String str) {
        fileUploadConfig.getClass();
        str.getClass();
        fileUploadConfig.n();
        fileUploadConfig.compressionTypes_.set(i2, str);
    }

    public static void j(FileUploadConfig fileUploadConfig, String str) {
        fileUploadConfig.getClass();
        str.getClass();
        fileUploadConfig.n();
        fileUploadConfig.compressionTypes_.add(str);
    }

    public static void k(FileUploadConfig fileUploadConfig, Iterable iterable) {
        fileUploadConfig.n();
        AbstractMessageLite.addAll(iterable, (List) fileUploadConfig.compressionTypes_);
    }

    public static void l(FileUploadConfig fileUploadConfig) {
        fileUploadConfig.getClass();
        fileUploadConfig.compressionTypes_ = GeneratedMessageLite.emptyProtobufList();
    }

    public static void m(FileUploadConfig fileUploadConfig, ByteString byteString) {
        fileUploadConfig.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        fileUploadConfig.n();
        fileUploadConfig.compressionTypes_.add(byteString.toStringUtf8());
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FileUploadConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FileUploadConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FileUploadConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (pm3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new FileUploadConfig();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0007\u0002\u0003\u0003Ț\u0004Ȉ", new Object[]{"enabled_", "maxFileBytes_", "compressionTypes_", "uploadPath_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FileUploadConfig> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FileUploadConfig.class) {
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

    @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
    public String getCompressionTypes(int i2) {
        return this.compressionTypes_.get(i2);
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
    public ByteString getCompressionTypesBytes(int i2) {
        return ByteString.copyFromUtf8(this.compressionTypes_.get(i2));
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
    public int getCompressionTypesCount() {
        return this.compressionTypes_.size();
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
    public List<String> getCompressionTypesList() {
        return this.compressionTypes_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
    public boolean getEnabled() {
        return this.enabled_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
    public long getMaxFileBytes() {
        return this.maxFileBytes_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
    public String getUploadPath() {
        return this.uploadPath_;
    }

    @Override // com.crazymaple.eventtracking.apm.FileUploadConfigOrBuilder
    public ByteString getUploadPathBytes() {
        return ByteString.copyFromUtf8(this.uploadPath_);
    }

    public final void n() {
        Internal.ProtobufList<String> protobufList = this.compressionTypes_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.compressionTypes_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static Builder newBuilder(FileUploadConfig fileUploadConfig) {
        return DEFAULT_INSTANCE.createBuilder(fileUploadConfig);
    }

    public static FileUploadConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadConfig) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FileUploadConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FileUploadConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FileUploadConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FileUploadConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FileUploadConfig parseFrom(InputStream inputStream) throws IOException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FileUploadConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FileUploadConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FileUploadConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FileUploadConfig) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

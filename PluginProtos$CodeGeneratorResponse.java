package com.explorestack.protobuf.compiler;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.DescriptorProtos$GeneratedCodeInfo;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.p4;
import com.explorestack.protobuf.t0;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.u0;
import com.explorestack.protobuf.w3;
import defpackage.il7;
import defpackage.k5c;
import defpackage.n18;
import defpackage.o18;
import defpackage.s18;
import defpackage.v64;
import defpackage.w35;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class PluginProtos$CodeGeneratorResponse extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final int ERROR_FIELD_NUMBER = 1;
    public static final int FILE_FIELD_NUMBER = 15;
    public static final int SUPPORTED_FEATURES_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object error_;
    private List<File> file_;
    private byte memoizedIsInitialized;
    private long supportedFeatures_;
    private static final PluginProtos$CodeGeneratorResponse DEFAULT_INSTANCE = new PluginProtos$CodeGeneratorResponse();

    @Deprecated
    public static final il7 PARSER = new n18();

    private PluginProtos$CodeGeneratorResponse(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            ByteString byteStringM = jVar.m();
                            this.bitField0_ = 1 | this.bitField0_;
                            this.error_ = byteStringM;
                        } else if (iF == 16) {
                            this.bitField0_ |= 2;
                            this.supportedFeatures_ = jVar.H();
                        } else if (iF == 122) {
                            if ((c & 4) == 0) {
                                this.file_ = new ArrayList();
                                c = 4;
                            }
                            this.file_.add((File) jVar.v(File.PARSER, a2Var));
                        } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                        }
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((c & 4) != 0) {
                    this.file_ = Collections.unmodifiableList(this.file_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((c & 4) != 0) {
            this.file_ = Collections.unmodifiableList(this.file_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static PluginProtos$CodeGeneratorResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return s18.e;
    }

    public static a newBuilder(PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponse) {
        a builder = DEFAULT_INSTANCE.toBuilder();
        builder.g(pluginProtos$CodeGeneratorResponse);
        return builder;
    }

    public static PluginProtos$CodeGeneratorResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PluginProtos$CodeGeneratorResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorResponse) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PluginProtos$CodeGeneratorResponse)) {
            return super.equals(obj);
        }
        PluginProtos$CodeGeneratorResponse pluginProtos$CodeGeneratorResponse = (PluginProtos$CodeGeneratorResponse) obj;
        if (hasError() != pluginProtos$CodeGeneratorResponse.hasError()) {
            return false;
        }
        if ((!hasError() || getError().equals(pluginProtos$CodeGeneratorResponse.getError())) && hasSupportedFeatures() == pluginProtos$CodeGeneratorResponse.hasSupportedFeatures()) {
            return (!hasSupportedFeatures() || getSupportedFeatures() == pluginProtos$CodeGeneratorResponse.getSupportedFeatures()) && getFileList().equals(pluginProtos$CodeGeneratorResponse.getFileList()) && this.unknownFields.equals(pluginProtos$CodeGeneratorResponse.unknownFields);
        }
        return false;
    }

    public String getError() {
        Object obj = this.error_;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.error_ = stringUtf8;
        }
        return stringUtf8;
    }

    public ByteString getErrorBytes() {
        Object obj = this.error_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.error_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public File getFile(int i2) {
        return this.file_.get(i2);
    }

    public int getFileCount() {
        return this.file_.size();
    }

    public List<File> getFileList() {
        return this.file_;
    }

    public o18 getFileOrBuilder(int i2) {
        return this.file_.get(i2);
    }

    public List<? extends o18> getFileOrBuilderList() {
        return this.file_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? GeneratedMessageV3.computeStringSize(1, this.error_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += n.w(2, this.supportedFeatures_);
        }
        for (int i3 = 0; i3 < this.file_.size(); i3++) {
            iComputeStringSize += n.o(15, this.file_.get(i3));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public long getSupportedFeatures() {
        return this.supportedFeatures_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasError() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasSupportedFeatures() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasError()) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getError().hashCode();
        }
        if (hasSupportedFeatures()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + w3.d(getSupportedFeatures());
        }
        if (getFileCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 15, 53) + getFileList().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = s18.f;
        t3Var.c(PluginProtos$CodeGeneratorResponse.class, a.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public a newBuilderForType(e3 e3Var) {
        a aVar = new a(e3Var);
        aVar.b = "";
        aVar.d = Collections.EMPTY_LIST;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            aVar.f();
        }
        return aVar;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new PluginProtos$CodeGeneratorResponse();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new a();
        }
        a aVar = new a();
        aVar.g(this);
        return aVar;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(nVar, 1, this.error_);
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.W(2, this.supportedFeatures_);
        }
        for (int i2 = 0; i2 < this.file_.size(); i2++) {
            nVar.N(15, this.file_.get(i2));
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class File extends GeneratedMessageV3 implements o18 {
        public static final int CONTENT_FIELD_NUMBER = 15;
        public static final int GENERATED_CODE_INFO_FIELD_NUMBER = 16;
        public static final int INSERTION_POINT_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object content_;
        private DescriptorProtos$GeneratedCodeInfo generatedCodeInfo_;
        private volatile Object insertionPoint_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final File DEFAULT_INSTANCE = new File();

        @Deprecated
        public static final il7 PARSER = new c();

        private File(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                ByteString byteStringM = jVar.m();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.name_ = byteStringM;
                            } else if (iF == 18) {
                                ByteString byteStringM2 = jVar.m();
                                this.bitField0_ |= 2;
                                this.insertionPoint_ = byteStringM2;
                            } else if (iF == 122) {
                                ByteString byteStringM3 = jVar.m();
                                this.bitField0_ |= 4;
                                this.content_ = byteStringM3;
                            } else if (iF == 130) {
                                t0 builder = (this.bitField0_ & 8) != 0 ? this.generatedCodeInfo_.toBuilder() : null;
                                DescriptorProtos$GeneratedCodeInfo descriptorProtos$GeneratedCodeInfo = (DescriptorProtos$GeneratedCodeInfo) jVar.v(DescriptorProtos$GeneratedCodeInfo.PARSER, a2Var);
                                this.generatedCodeInfo_ = descriptorProtos$GeneratedCodeInfo;
                                if (builder != null) {
                                    builder.g(descriptorProtos$GeneratedCodeInfo);
                                    this.generatedCodeInfo_ = builder.buildPartial();
                                }
                                this.bitField0_ |= 8;
                            } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (IOException e2) {
                        throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } catch (Throwable th) {
                    this.unknownFields = i5VarB.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            this.unknownFields = i5VarB.build();
            makeExtensionsImmutable();
        }

        public static File getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return s18.g;
        }

        public static d newBuilder(File file) {
            d builder = DEFAULT_INSTANCE.toBuilder();
            builder.g(file);
            return builder;
        }

        public static File parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (File) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static File parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (File) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof File)) {
                return super.equals(obj);
            }
            File file = (File) obj;
            if (hasName() != file.hasName()) {
                return false;
            }
            if ((hasName() && !getName().equals(file.getName())) || hasInsertionPoint() != file.hasInsertionPoint()) {
                return false;
            }
            if ((hasInsertionPoint() && !getInsertionPoint().equals(file.getInsertionPoint())) || hasContent() != file.hasContent()) {
                return false;
            }
            if ((!hasContent() || getContent().equals(file.getContent())) && hasGeneratedCodeInfo() == file.hasGeneratedCodeInfo()) {
                return (!hasGeneratedCodeInfo() || getGeneratedCodeInfo().equals(file.getGeneratedCodeInfo())) && this.unknownFields.equals(file.unknownFields);
            }
            return false;
        }

        public String getContent() {
            Object obj = this.content_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.content_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getContentBytes() {
            Object obj = this.content_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.content_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public DescriptorProtos$GeneratedCodeInfo getGeneratedCodeInfo() {
            DescriptorProtos$GeneratedCodeInfo descriptorProtos$GeneratedCodeInfo = this.generatedCodeInfo_;
            return descriptorProtos$GeneratedCodeInfo == null ? DescriptorProtos$GeneratedCodeInfo.getDefaultInstance() : descriptorProtos$GeneratedCodeInfo;
        }

        public u0 getGeneratedCodeInfoOrBuilder() {
            DescriptorProtos$GeneratedCodeInfo descriptorProtos$GeneratedCodeInfo = this.generatedCodeInfo_;
            return descriptorProtos$GeneratedCodeInfo == null ? DescriptorProtos$GeneratedCodeInfo.getDefaultInstance() : descriptorProtos$GeneratedCodeInfo;
        }

        public String getInsertionPoint() {
            Object obj = this.insertionPoint_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.insertionPoint_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getInsertionPointBytes() {
            Object obj = this.insertionPoint_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.insertionPoint_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.name_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.name_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public il7 getParserForType() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeStringSize = (this.bitField0_ & 1) != 0 ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.insertionPoint_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(15, this.content_);
            }
            if ((this.bitField0_ & 8) != 0) {
                iComputeStringSize += n.o(16, getGeneratedCodeInfo());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasContent() {
            return (this.bitField0_ & 4) != 0;
        }

        public boolean hasGeneratedCodeInfo() {
            return (this.bitField0_ & 8) != 0;
        }

        public boolean hasInsertionPoint() {
            return (this.bitField0_ & 2) != 0;
        }

        public boolean hasName() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasName()) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getName().hashCode();
            }
            if (hasInsertionPoint()) {
                iHashCode = k5c.b(iHashCode, 37, 2, 53) + getInsertionPoint().hashCode();
            }
            if (hasContent()) {
                iHashCode = k5c.b(iHashCode, 37, 15, 53) + getContent().hashCode();
            }
            if (hasGeneratedCodeInfo()) {
                iHashCode = k5c.b(iHashCode, 37, 16, 53) + getGeneratedCodeInfo().hashCode();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = s18.f4087h;
            t3Var.c(File.class, d.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public d newBuilderForType(e3 e3Var) {
            d dVar = new d(e3Var);
            dVar.b = "";
            dVar.c = "";
            dVar.d = "";
            dVar.f();
            return dVar;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Object newInstance(v64 v64Var) {
            return new File();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public d toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new d();
            }
            d dVar = new d();
            dVar.g(this);
            return dVar;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                GeneratedMessageV3.writeString(nVar, 1, this.name_);
            }
            if ((this.bitField0_ & 2) != 0) {
                GeneratedMessageV3.writeString(nVar, 2, this.insertionPoint_);
            }
            if ((this.bitField0_ & 4) != 0) {
                GeneratedMessageV3.writeString(nVar, 15, this.content_);
            }
            if ((this.bitField0_ & 8) != 0) {
                nVar.N(16, getGeneratedCodeInfo());
            }
            this.unknownFields.writeTo(nVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public File mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static File parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (File) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static File parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (File) PARSER.parseFrom(byteBuffer, a2Var);
        }

        public static d newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static File parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (File) PARSER.parseFrom(byteString);
        }

        public static File parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (File) PARSER.parseFrom(byteString, a2Var);
        }

        public static File parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (File) PARSER.parseFrom(bArr);
        }

        public static File parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (File) PARSER.parseFrom(bArr, a2Var);
        }

        public static File parseFrom(InputStream inputStream) throws IOException {
            return (File) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static File parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (File) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static File parseFrom(j jVar) throws IOException {
            return (File) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public d newBuilderForType() {
            return newBuilder();
        }

        public static File parseFrom(j jVar, a2 a2Var) throws IOException {
            return (File) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private File(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private File() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.insertionPoint_ = "";
            this.content_ = "";
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public PluginProtos$CodeGeneratorResponse mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static PluginProtos$CodeGeneratorResponse parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (PluginProtos$CodeGeneratorResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorResponse) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static a newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorResponse) PARSER.parseFrom(byteString);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorResponse) PARSER.parseFrom(byteString, a2Var);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorResponse) PARSER.parseFrom(bArr);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorResponse) PARSER.parseFrom(bArr, a2Var);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(InputStream inputStream) throws IOException {
        return (PluginProtos$CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (PluginProtos$CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(j jVar) throws IOException {
        return (PluginProtos$CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static PluginProtos$CodeGeneratorResponse parseFrom(j jVar, a2 a2Var) throws IOException {
        return (PluginProtos$CodeGeneratorResponse) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum Feature implements p4 {
        FEATURE_NONE(0),
        FEATURE_PROTO3_OPTIONAL(1);

        public static final int FEATURE_NONE_VALUE = 0;
        public static final int FEATURE_PROTO3_OPTIONAL_VALUE = 1;
        private final int value;
        private static final w35 internalValueMap = new b();
        private static final Feature[] VALUES = values();

        Feature(int i2) {
            this.value = i2;
        }

        public static Feature forNumber(int i2) {
            if (i2 == 0) {
                return FEATURE_NONE;
            }
            if (i2 != 1) {
                return null;
            }
            return FEATURE_PROTO3_OPTIONAL;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return PluginProtos$CodeGeneratorResponse.getDescriptor().getEnumTypes().get(0);
        }

        public static w35 internalGetValueMap() {
            return internalValueMap;
        }

        public static Feature valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return VALUES[enumValueDescriptor.getIndex()];
            }
            zg0.p("EnumValueDescriptor is not for this type.");
            return null;
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        @Override // defpackage.u35
        public final int getNumber() {
            return this.value;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            return getDescriptor().getValues().get(ordinal());
        }

        @Deprecated
        public static Feature valueOf(int i2) {
            return forNumber(i2);
        }
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a newBuilderForType() {
        return newBuilder();
    }

    private PluginProtos$CodeGeneratorResponse(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private PluginProtos$CodeGeneratorResponse() {
        this.memoizedIsInitialized = (byte) -1;
        this.error_ = "";
        this.file_ = Collections.EMPTY_LIST;
    }
}

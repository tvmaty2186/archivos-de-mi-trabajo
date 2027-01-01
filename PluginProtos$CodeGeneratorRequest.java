package com.explorestack.protobuf.compiler;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.DescriptorProtos$FileDescriptorProto;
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
import com.explorestack.protobuf.t3;
import defpackage.bg2;
import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.l18;
import defpackage.m18;
import defpackage.ob8;
import defpackage.q18;
import defpackage.r18;
import defpackage.s18;
import defpackage.v64;
import defpackage.y02;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class PluginProtos$CodeGeneratorRequest extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final int COMPILER_VERSION_FIELD_NUMBER = 3;
    public static final int FILE_TO_GENERATE_FIELD_NUMBER = 1;
    public static final int PARAMETER_FIELD_NUMBER = 2;
    public static final int PROTO_FILE_FIELD_NUMBER = 15;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private PluginProtos$Version compilerVersion_;
    private iq5 fileToGenerate_;
    private byte memoizedIsInitialized;
    private volatile Object parameter_;
    private List<DescriptorProtos$FileDescriptorProto> protoFile_;
    private static final PluginProtos$CodeGeneratorRequest DEFAULT_INSTANCE = new PluginProtos$CodeGeneratorRequest();

    @Deprecated
    public static final il7 PARSER = new l18();

    private PluginProtos$CodeGeneratorRequest(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            ByteString byteStringM = jVar.m();
                            if ((i2 & 1) == 0) {
                                this.fileToGenerate_ = new hq5();
                                i2 |= 1;
                            }
                            this.fileToGenerate_.a(byteStringM);
                        } else if (iF == 18) {
                            ByteString byteStringM2 = jVar.m();
                            this.bitField0_ = 1 | this.bitField0_;
                            this.parameter_ = byteStringM2;
                        } else if (iF == 26) {
                            q18 builder = (this.bitField0_ & 2) != 0 ? this.compilerVersion_.toBuilder() : null;
                            PluginProtos$Version pluginProtos$Version = (PluginProtos$Version) jVar.v(PluginProtos$Version.PARSER, a2Var);
                            this.compilerVersion_ = pluginProtos$Version;
                            if (builder != null) {
                                builder.f(pluginProtos$Version);
                                this.compilerVersion_ = builder.buildPartial();
                            }
                            this.bitField0_ |= 2;
                        } else if (iF == 122) {
                            if ((i2 & 4) == 0) {
                                this.protoFile_ = new ArrayList();
                                i2 |= 4;
                            }
                            this.protoFile_.add((DescriptorProtos$FileDescriptorProto) jVar.v(DescriptorProtos$FileDescriptorProto.PARSER, a2Var));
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
                if ((i2 & 1) != 0) {
                    this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
                }
                if ((i2 & 4) != 0) {
                    this.protoFile_ = Collections.unmodifiableList(this.protoFile_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i2 & 1) != 0) {
            this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
        }
        if ((i2 & 4) != 0) {
            this.protoFile_ = Collections.unmodifiableList(this.protoFile_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static PluginProtos$CodeGeneratorRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return s18.c;
    }

    public static m18 newBuilder(PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequest) {
        m18 builder = DEFAULT_INSTANCE.toBuilder();
        builder.h(pluginProtos$CodeGeneratorRequest);
        return builder;
    }

    public static PluginProtos$CodeGeneratorRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PluginProtos$CodeGeneratorRequest) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorRequest) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PluginProtos$CodeGeneratorRequest)) {
            return super.equals(obj);
        }
        PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequest = (PluginProtos$CodeGeneratorRequest) obj;
        if (!getFileToGenerateList().equals(pluginProtos$CodeGeneratorRequest.getFileToGenerateList()) || hasParameter() != pluginProtos$CodeGeneratorRequest.hasParameter()) {
            return false;
        }
        if ((!hasParameter() || getParameter().equals(pluginProtos$CodeGeneratorRequest.getParameter())) && getProtoFileList().equals(pluginProtos$CodeGeneratorRequest.getProtoFileList()) && hasCompilerVersion() == pluginProtos$CodeGeneratorRequest.hasCompilerVersion()) {
            return (!hasCompilerVersion() || getCompilerVersion().equals(pluginProtos$CodeGeneratorRequest.getCompilerVersion())) && this.unknownFields.equals(pluginProtos$CodeGeneratorRequest.unknownFields);
        }
        return false;
    }

    public PluginProtos$Version getCompilerVersion() {
        PluginProtos$Version pluginProtos$Version = this.compilerVersion_;
        return pluginProtos$Version == null ? PluginProtos$Version.getDefaultInstance() : pluginProtos$Version;
    }

    public r18 getCompilerVersionOrBuilder() {
        PluginProtos$Version pluginProtos$Version = this.compilerVersion_;
        return pluginProtos$Version == null ? PluginProtos$Version.getDefaultInstance() : pluginProtos$Version;
    }

    public String getFileToGenerate(int i2) {
        return (String) this.fileToGenerate_.get(i2);
    }

    public ByteString getFileToGenerateBytes(int i2) {
        return this.fileToGenerate_.getByteString(i2);
    }

    public int getFileToGenerateCount() {
        return this.fileToGenerate_.size();
    }

    public String getParameter() {
        Object obj = this.parameter_;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.parameter_ = stringUtf8;
        }
        return stringUtf8;
    }

    public ByteString getParameterBytes() {
        Object obj = this.parameter_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.parameter_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    public DescriptorProtos$FileDescriptorProto getProtoFile(int i2) {
        return this.protoFile_.get(i2);
    }

    public int getProtoFileCount() {
        return this.protoFile_.size();
    }

    public List<DescriptorProtos$FileDescriptorProto> getProtoFileList() {
        return this.protoFile_;
    }

    public bg2 getProtoFileOrBuilder(int i2) {
        return this.protoFile_.get(i2);
    }

    public List<? extends bg2> getProtoFileOrBuilderList() {
        return this.protoFile_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iE = 0;
        for (int i3 = 0; i3 < this.fileToGenerate_.size(); i3++) {
            iE = y02.e(this.fileToGenerate_, i3, iE);
        }
        int size = getFileToGenerateList().size() + iE;
        if ((this.bitField0_ & 1) != 0) {
            size += GeneratedMessageV3.computeStringSize(2, this.parameter_);
        }
        if ((this.bitField0_ & 2) != 0) {
            size += n.o(3, getCompilerVersion());
        }
        for (int i4 = 0; i4 < this.protoFile_.size(); i4++) {
            size += n.o(15, this.protoFile_.get(i4));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasCompilerVersion() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean hasParameter() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getFileToGenerateCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getFileToGenerateList().hashCode();
        }
        if (hasParameter()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getParameter().hashCode();
        }
        if (getProtoFileCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 15, 53) + getProtoFileList().hashCode();
        }
        if (hasCompilerVersion()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getCompilerVersion().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = s18.d;
        t3Var.c(PluginProtos$CodeGeneratorRequest.class, m18.class);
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
        for (int i2 = 0; i2 < getProtoFileCount(); i2++) {
            if (!getProtoFile(i2).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public m18 newBuilderForType(e3 e3Var) {
        m18 m18Var = new m18(e3Var);
        m18Var.b = hq5.c;
        m18Var.c = "";
        m18Var.d = Collections.EMPTY_LIST;
        m18Var.g();
        return m18Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new PluginProtos$CodeGeneratorRequest();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public m18 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new m18();
        }
        m18 m18Var = new m18();
        m18Var.h(this);
        return m18Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        int iF = 0;
        while (iF < this.fileToGenerate_.size()) {
            iF = y02.f(this.fileToGenerate_, iF, nVar, 1, iF, 1);
        }
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(nVar, 2, this.parameter_);
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.N(3, getCompilerVersion());
        }
        for (int i2 = 0; i2 < this.protoFile_.size(); i2++) {
            nVar.N(15, this.protoFile_.get(i2));
        }
        this.unknownFields.writeTo(nVar);
    }

    public ob8 getFileToGenerateList() {
        return this.fileToGenerate_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public PluginProtos$CodeGeneratorRequest mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static PluginProtos$CodeGeneratorRequest parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (PluginProtos$CodeGeneratorRequest) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorRequest) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static m18 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorRequest) PARSER.parseFrom(byteString);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorRequest) PARSER.parseFrom(byteString, a2Var);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorRequest) PARSER.parseFrom(bArr);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$CodeGeneratorRequest) PARSER.parseFrom(bArr, a2Var);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(InputStream inputStream) throws IOException {
        return (PluginProtos$CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (PluginProtos$CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(j jVar) throws IOException {
        return (PluginProtos$CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static PluginProtos$CodeGeneratorRequest parseFrom(j jVar, a2 a2Var) throws IOException {
        return (PluginProtos$CodeGeneratorRequest) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public m18 newBuilderForType() {
        return newBuilder();
    }

    private PluginProtos$CodeGeneratorRequest(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private PluginProtos$CodeGeneratorRequest() {
        this.memoizedIsInitialized = (byte) -1;
        this.fileToGenerate_ = hq5.c;
        this.parameter_ = "";
        this.protoFile_ = Collections.EMPTY_LIST;
    }
}

package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.jg2;
import defpackage.k5c;
import defpackage.pg2;
import defpackage.qg2;
import defpackage.sg2;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class DescriptorProtos$ServiceDescriptorProto extends GeneratedMessageV3 implements qg2 {
    public static final int METHOD_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private List<DescriptorProtos$MethodDescriptorProto> method_;
    private volatile Object name_;
    private DescriptorProtos$ServiceOptions options_;
    private static final DescriptorProtos$ServiceDescriptorProto DEFAULT_INSTANCE = new DescriptorProtos$ServiceDescriptorProto();

    @Deprecated
    public static final il7 PARSER = new pg2();

    private DescriptorProtos$ServiceDescriptorProto(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                            this.name_ = byteStringM;
                        } else if (iF == 18) {
                            if ((c & 2) == 0) {
                                this.method_ = new ArrayList();
                                c = 2;
                            }
                            this.method_.add((DescriptorProtos$MethodDescriptorProto) jVar.v(DescriptorProtos$MethodDescriptorProto.PARSER, a2Var));
                        } else if (iF == 26) {
                            d1 builder = (this.bitField0_ & 2) != 0 ? this.options_.toBuilder() : null;
                            DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions = (DescriptorProtos$ServiceOptions) jVar.v(DescriptorProtos$ServiceOptions.PARSER, a2Var);
                            this.options_ = descriptorProtos$ServiceOptions;
                            if (builder != null) {
                                builder.q(descriptorProtos$ServiceOptions);
                                this.options_ = builder.buildPartial();
                            }
                            this.bitField0_ |= 2;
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
                if ((c & 2) != 0) {
                    this.method_ = Collections.unmodifiableList(this.method_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((c & 2) != 0) {
            this.method_ = Collections.unmodifiableList(this.method_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static DescriptorProtos$ServiceDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.w;
    }

    public static c1 newBuilder(DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto) {
        c1 builder = DEFAULT_INSTANCE.toBuilder();
        builder.h(descriptorProtos$ServiceDescriptorProto);
        return builder;
    }

    public static DescriptorProtos$ServiceDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$ServiceDescriptorProto)) {
            return super.equals(obj);
        }
        DescriptorProtos$ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto = (DescriptorProtos$ServiceDescriptorProto) obj;
        if (hasName() != descriptorProtos$ServiceDescriptorProto.hasName()) {
            return false;
        }
        if ((!hasName() || getName().equals(descriptorProtos$ServiceDescriptorProto.getName())) && getMethodList().equals(descriptorProtos$ServiceDescriptorProto.getMethodList()) && hasOptions() == descriptorProtos$ServiceDescriptorProto.hasOptions()) {
            return (!hasOptions() || getOptions().equals(descriptorProtos$ServiceDescriptorProto.getOptions())) && this.unknownFields.equals(descriptorProtos$ServiceDescriptorProto.unknownFields);
        }
        return false;
    }

    public DescriptorProtos$MethodDescriptorProto getMethod(int i2) {
        return this.method_.get(i2);
    }

    public int getMethodCount() {
        return this.method_.size();
    }

    public List<DescriptorProtos$MethodDescriptorProto> getMethodList() {
        return this.method_;
    }

    public jg2 getMethodOrBuilder(int i2) {
        return this.method_.get(i2);
    }

    public List<? extends jg2> getMethodOrBuilderList() {
        return this.method_;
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

    public DescriptorProtos$ServiceOptions getOptions() {
        DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions = this.options_;
        return descriptorProtos$ServiceOptions == null ? DescriptorProtos$ServiceOptions.getDefaultInstance() : descriptorProtos$ServiceOptions;
    }

    public sg2 getOptionsOrBuilder() {
        DescriptorProtos$ServiceOptions descriptorProtos$ServiceOptions = this.options_;
        return descriptorProtos$ServiceOptions == null ? DescriptorProtos$ServiceOptions.getDefaultInstance() : descriptorProtos$ServiceOptions;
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
        for (int i3 = 0; i3 < this.method_.size(); i3++) {
            iComputeStringSize += n.o(2, this.method_.get(i3));
        }
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += n.o(3, getOptions());
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasOptions() {
        return (this.bitField0_ & 2) != 0;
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
        if (getMethodCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getMethodList().hashCode();
        }
        if (hasOptions()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getOptions().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.x;
        t3Var.c(DescriptorProtos$ServiceDescriptorProto.class, c1.class);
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
        for (int i2 = 0; i2 < getMethodCount(); i2++) {
            if (!getMethod(i2).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (!hasOptions() || getOptions().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public c1 newBuilderForType(e3 e3Var) {
        c1 c1Var = new c1(e3Var);
        c1Var.b = "";
        c1Var.c = Collections.EMPTY_LIST;
        c1Var.g();
        return c1Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$ServiceDescriptorProto();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public c1 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new c1();
        }
        c1 c1Var = new c1();
        c1Var.h(this);
        return c1Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(nVar, 1, this.name_);
        }
        for (int i2 = 0; i2 < this.method_.size(); i2++) {
            nVar.N(2, this.method_.get(i2));
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.N(3, getOptions());
        }
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$ServiceDescriptorProto mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$ServiceDescriptorProto parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static c1 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$ServiceDescriptorProto) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public c1 newBuilderForType() {
        return newBuilder();
    }

    public static DescriptorProtos$ServiceDescriptorProto parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$ServiceDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private DescriptorProtos$ServiceDescriptorProto(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$ServiceDescriptorProto() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.method_ = Collections.EMPTY_LIST;
    }
}

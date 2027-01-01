package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.k5c;
import defpackage.sf2;
import defpackage.tf2;
import defpackage.v64;
import defpackage.vf2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class DescriptorProtos$EnumValueDescriptorProto extends GeneratedMessageV3 implements tf2 {
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NUMBER_FIELD_NUMBER = 2;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private int number_;
    private DescriptorProtos$EnumValueOptions options_;
    private static final DescriptorProtos$EnumValueDescriptorProto DEFAULT_INSTANCE = new DescriptorProtos$EnumValueDescriptorProto();

    @Deprecated
    public static final il7 PARSER = new sf2();

    private DescriptorProtos$EnumValueDescriptorProto(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                        } else if (iF == 16) {
                            this.bitField0_ |= 2;
                            this.number_ = jVar.t();
                        } else if (iF == 26) {
                            c0 builder = (this.bitField0_ & 4) != 0 ? this.options_.toBuilder() : null;
                            DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions = (DescriptorProtos$EnumValueOptions) jVar.v(DescriptorProtos$EnumValueOptions.PARSER, a2Var);
                            this.options_ = descriptorProtos$EnumValueOptions;
                            if (builder != null) {
                                builder.q(descriptorProtos$EnumValueOptions);
                                this.options_ = builder.buildPartial();
                            }
                            this.bitField0_ |= 4;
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

    public static DescriptorProtos$EnumValueDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.u;
    }

    public static b0 newBuilder(DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto) {
        b0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.g(descriptorProtos$EnumValueDescriptorProto);
        return builder;
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$EnumValueDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumValueDescriptorProto) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$EnumValueDescriptorProto)) {
            return super.equals(obj);
        }
        DescriptorProtos$EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto = (DescriptorProtos$EnumValueDescriptorProto) obj;
        if (hasName() != descriptorProtos$EnumValueDescriptorProto.hasName()) {
            return false;
        }
        if ((hasName() && !getName().equals(descriptorProtos$EnumValueDescriptorProto.getName())) || hasNumber() != descriptorProtos$EnumValueDescriptorProto.hasNumber()) {
            return false;
        }
        if ((!hasNumber() || getNumber() == descriptorProtos$EnumValueDescriptorProto.getNumber()) && hasOptions() == descriptorProtos$EnumValueDescriptorProto.hasOptions()) {
            return (!hasOptions() || getOptions().equals(descriptorProtos$EnumValueDescriptorProto.getOptions())) && this.unknownFields.equals(descriptorProtos$EnumValueDescriptorProto.unknownFields);
        }
        return false;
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

    public int getNumber() {
        return this.number_;
    }

    public DescriptorProtos$EnumValueOptions getOptions() {
        DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions = this.options_;
        return descriptorProtos$EnumValueOptions == null ? DescriptorProtos$EnumValueOptions.getDefaultInstance() : descriptorProtos$EnumValueOptions;
    }

    public vf2 getOptionsOrBuilder() {
        DescriptorProtos$EnumValueOptions descriptorProtos$EnumValueOptions = this.options_;
        return descriptorProtos$EnumValueOptions == null ? DescriptorProtos$EnumValueOptions.getDefaultInstance() : descriptorProtos$EnumValueOptions;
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
            iComputeStringSize += n.l(2, this.number_);
        }
        if ((this.bitField0_ & 4) != 0) {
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

    public boolean hasNumber() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean hasOptions() {
        return (this.bitField0_ & 4) != 0;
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
        if (hasNumber()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getNumber();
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
        t3 t3Var = m1.v;
        t3Var.c(DescriptorProtos$EnumValueDescriptorProto.class, b0.class);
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
        if (!hasOptions() || getOptions().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public b0 newBuilderForType(e3 e3Var) {
        b0 b0Var = new b0(e3Var);
        b0Var.b = "";
        b0Var.f();
        return b0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$EnumValueDescriptorProto();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public b0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new b0();
        }
        b0 b0Var = new b0();
        b0Var.g(this);
        return b0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(nVar, 1, this.name_);
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.L(2, this.number_);
        }
        if ((this.bitField0_ & 4) != 0) {
            nVar.N(3, getOptions());
        }
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$EnumValueDescriptorProto mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumValueDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumValueDescriptorProto) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static b0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumValueDescriptorProto) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumValueDescriptorProto) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumValueDescriptorProto) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumValueDescriptorProto) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$EnumValueDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public b0 newBuilderForType() {
        return newBuilder();
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumValueDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$EnumValueDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static DescriptorProtos$EnumValueDescriptorProto parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumValueDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private DescriptorProtos$EnumValueDescriptorProto(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$EnumValueDescriptorProto() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
    }
}

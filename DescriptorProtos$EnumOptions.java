package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.k5c;
import defpackage.qf2;
import defpackage.rf2;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class DescriptorProtos$EnumOptions extends GeneratedMessageV3.ExtendableMessage<DescriptorProtos$EnumOptions> implements rf2 {
    public static final int ALLOW_ALIAS_FIELD_NUMBER = 2;
    public static final int DEPRECATED_FIELD_NUMBER = 3;
    public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
    private static final long serialVersionUID = 0;
    private boolean allowAlias_;
    private int bitField0_;
    private boolean deprecated_;
    private byte memoizedIsInitialized;
    private List<DescriptorProtos$UninterpretedOption> uninterpretedOption_;
    private static final DescriptorProtos$EnumOptions DEFAULT_INSTANCE = new DescriptorProtos$EnumOptions();

    @Deprecated
    public static final il7 PARSER = new qf2();

    private DescriptorProtos$EnumOptions(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                        if (iF == 16) {
                            this.bitField0_ |= 1;
                            this.allowAlias_ = jVar.l();
                        } else if (iF == 24) {
                            this.bitField0_ |= 2;
                            this.deprecated_ = jVar.l();
                        } else if (iF == 7994) {
                            if ((c & 4) == 0) {
                                this.uninterpretedOption_ = new ArrayList();
                                c = 4;
                            }
                            this.uninterpretedOption_.add((DescriptorProtos$UninterpretedOption) jVar.v(DescriptorProtos$UninterpretedOption.PARSER, a2Var));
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
                    this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((c & 4) != 0) {
            this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static DescriptorProtos$EnumOptions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.I;
    }

    public static a0 newBuilder(DescriptorProtos$EnumOptions descriptorProtos$EnumOptions) {
        a0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.q(descriptorProtos$EnumOptions);
        return builder;
    }

    public static DescriptorProtos$EnumOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$EnumOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$EnumOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumOptions) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$EnumOptions)) {
            return super.equals(obj);
        }
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptions = (DescriptorProtos$EnumOptions) obj;
        if (hasAllowAlias() != descriptorProtos$EnumOptions.hasAllowAlias()) {
            return false;
        }
        if ((!hasAllowAlias() || getAllowAlias() == descriptorProtos$EnumOptions.getAllowAlias()) && hasDeprecated() == descriptorProtos$EnumOptions.hasDeprecated()) {
            return (!hasDeprecated() || getDeprecated() == descriptorProtos$EnumOptions.getDeprecated()) && getUninterpretedOptionList().equals(descriptorProtos$EnumOptions.getUninterpretedOptionList()) && this.unknownFields.equals(descriptorProtos$EnumOptions.unknownFields) && getExtensionFields().equals(descriptorProtos$EnumOptions.getExtensionFields());
        }
        return false;
    }

    public boolean getAllowAlias() {
        return this.allowAlias_;
    }

    public boolean getDeprecated() {
        return this.deprecated_;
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
        int iC = (this.bitField0_ & 1) != 0 ? n.c(2) : 0;
        if ((2 & this.bitField0_) != 0) {
            iC += n.c(3);
        }
        for (int i3 = 0; i3 < this.uninterpretedOption_.size(); i3++) {
            iC += n.o(999, this.uninterpretedOption_.get(i3));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + extensionsSerializedSize() + iC;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public DescriptorProtos$UninterpretedOption getUninterpretedOption(int i2) {
        return this.uninterpretedOption_.get(i2);
    }

    public int getUninterpretedOptionCount() {
        return this.uninterpretedOption_.size();
    }

    public List<DescriptorProtos$UninterpretedOption> getUninterpretedOptionList() {
        return this.uninterpretedOption_;
    }

    public l1 getUninterpretedOptionOrBuilder(int i2) {
        return this.uninterpretedOption_.get(i2);
    }

    public List<? extends l1> getUninterpretedOptionOrBuilderList() {
        return this.uninterpretedOption_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasAllowAlias() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasDeprecated() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasAllowAlias()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + w3.c(getAllowAlias());
        }
        if (hasDeprecated()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + w3.c(getDeprecated());
        }
        if (getUninterpretedOptionCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 999, 53) + getUninterpretedOptionList().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (AbstractMessage.hashFields(iHashCode, getExtensionFields()) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.J;
        t3Var.c(DescriptorProtos$EnumOptions.class, a0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3.ExtendableMessage, com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i2 = 0; i2 < getUninterpretedOptionCount(); i2++) {
            if (!getUninterpretedOption(i2).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (extensionsAreInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public a0 newBuilderForType(e3 e3Var) {
        a0 a0Var = new a0(e3Var);
        a0Var.e = Collections.EMPTY_LIST;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            a0Var.p();
        }
        return a0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$EnumOptions();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new a0();
        }
        a0 a0Var = new a0();
        a0Var.q(this);
        return a0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        g3 g3VarNewExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 1) != 0) {
            nVar.B(2, this.allowAlias_);
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.B(3, this.deprecated_);
        }
        for (int i2 = 0; i2 < this.uninterpretedOption_.size(); i2++) {
            nVar.N(999, this.uninterpretedOption_.get(i2));
        }
        g3VarNewExtensionWriter.a(nVar);
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3.ExtendableMessage, com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$EnumOptions mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$EnumOptions parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$EnumOptions parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumOptions) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static a0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$EnumOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumOptions) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$EnumOptions parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumOptions) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$EnumOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumOptions) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$EnumOptions parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumOptions) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$EnumOptions parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$EnumOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$EnumOptions parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$EnumOptions parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$EnumOptions) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public a0 newBuilderForType() {
        return newBuilder();
    }

    public static DescriptorProtos$EnumOptions parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumOptions) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private DescriptorProtos$EnumOptions(f3 f3Var) {
        super(f3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$EnumOptions() {
        this.memoizedIsInitialized = (byte) -1;
        this.uninterpretedOption_ = Collections.EMPTY_LIST;
    }
}

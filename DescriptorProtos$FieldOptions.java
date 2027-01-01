package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.k5c;
import defpackage.v64;
import defpackage.w35;
import defpackage.zf2;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class DescriptorProtos$FieldOptions extends GeneratedMessageV3.ExtendableMessage<DescriptorProtos$FieldOptions> implements l0 {
    public static final int CTYPE_FIELD_NUMBER = 1;
    public static final int DEPRECATED_FIELD_NUMBER = 3;
    public static final int JSTYPE_FIELD_NUMBER = 6;
    public static final int LAZY_FIELD_NUMBER = 5;
    public static final int PACKED_FIELD_NUMBER = 2;
    public static final int UNINTERPRETED_OPTION_FIELD_NUMBER = 999;
    public static final int WEAK_FIELD_NUMBER = 10;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int ctype_;
    private boolean deprecated_;
    private int jstype_;
    private boolean lazy_;
    private byte memoizedIsInitialized;
    private boolean packed_;
    private List<DescriptorProtos$UninterpretedOption> uninterpretedOption_;
    private boolean weak_;
    private static final DescriptorProtos$FieldOptions DEFAULT_INSTANCE = new DescriptorProtos$FieldOptions();

    @Deprecated
    public static final il7 PARSER = new zf2();

    private DescriptorProtos$FieldOptions(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                int iO = jVar.o();
                                if (CType.valueOf(iO) == null) {
                                    i5VarB.k(1, iO);
                                } else {
                                    this.bitField0_ = 1 | this.bitField0_;
                                    this.ctype_ = iO;
                                }
                            } else if (iF == 16) {
                                this.bitField0_ |= 2;
                                this.packed_ = jVar.l();
                            } else if (iF == 24) {
                                this.bitField0_ |= 16;
                                this.deprecated_ = jVar.l();
                            } else if (iF == 40) {
                                this.bitField0_ |= 8;
                                this.lazy_ = jVar.l();
                            } else if (iF == 48) {
                                int iO2 = jVar.o();
                                if (JSType.valueOf(iO2) == null) {
                                    i5VarB.k(6, iO2);
                                } else {
                                    this.bitField0_ |= 4;
                                    this.jstype_ = iO2;
                                }
                            } else if (iF == 80) {
                                this.bitField0_ |= 32;
                                this.weak_ = jVar.l();
                            } else if (iF == 7994) {
                                if ((c & '@') == 0) {
                                    this.uninterpretedOption_ = new ArrayList();
                                    c = '@';
                                }
                                this.uninterpretedOption_.add((DescriptorProtos$UninterpretedOption) jVar.v(DescriptorProtos$UninterpretedOption.PARSER, a2Var));
                            } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    }
                } catch (InvalidProtocolBufferException e2) {
                    throw e2.setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((c & '@') != 0) {
                    this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((c & '@') != 0) {
            this.uninterpretedOption_ = Collections.unmodifiableList(this.uninterpretedOption_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static DescriptorProtos$FieldOptions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.E;
    }

    public static i0 newBuilder(DescriptorProtos$FieldOptions descriptorProtos$FieldOptions) {
        i0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.q(descriptorProtos$FieldOptions);
        return builder;
    }

    public static DescriptorProtos$FieldOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$FieldOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$FieldOptions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldOptions) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$FieldOptions)) {
            return super.equals(obj);
        }
        DescriptorProtos$FieldOptions descriptorProtos$FieldOptions = (DescriptorProtos$FieldOptions) obj;
        if (hasCtype() != descriptorProtos$FieldOptions.hasCtype()) {
            return false;
        }
        if ((hasCtype() && this.ctype_ != descriptorProtos$FieldOptions.ctype_) || hasPacked() != descriptorProtos$FieldOptions.hasPacked()) {
            return false;
        }
        if ((hasPacked() && getPacked() != descriptorProtos$FieldOptions.getPacked()) || hasJstype() != descriptorProtos$FieldOptions.hasJstype()) {
            return false;
        }
        if ((hasJstype() && this.jstype_ != descriptorProtos$FieldOptions.jstype_) || hasLazy() != descriptorProtos$FieldOptions.hasLazy()) {
            return false;
        }
        if ((hasLazy() && getLazy() != descriptorProtos$FieldOptions.getLazy()) || hasDeprecated() != descriptorProtos$FieldOptions.hasDeprecated()) {
            return false;
        }
        if ((!hasDeprecated() || getDeprecated() == descriptorProtos$FieldOptions.getDeprecated()) && hasWeak() == descriptorProtos$FieldOptions.hasWeak()) {
            return (!hasWeak() || getWeak() == descriptorProtos$FieldOptions.getWeak()) && getUninterpretedOptionList().equals(descriptorProtos$FieldOptions.getUninterpretedOptionList()) && this.unknownFields.equals(descriptorProtos$FieldOptions.unknownFields) && getExtensionFields().equals(descriptorProtos$FieldOptions.getExtensionFields());
        }
        return false;
    }

    public CType getCtype() {
        CType cTypeValueOf = CType.valueOf(this.ctype_);
        return cTypeValueOf == null ? CType.STRING : cTypeValueOf;
    }

    public boolean getDeprecated() {
        return this.deprecated_;
    }

    public JSType getJstype() {
        JSType jSTypeValueOf = JSType.valueOf(this.jstype_);
        return jSTypeValueOf == null ? JSType.JS_NORMAL : jSTypeValueOf;
    }

    public boolean getLazy() {
        return this.lazy_;
    }

    public boolean getPacked() {
        return this.packed_;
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
        int iG = (this.bitField0_ & 1) != 0 ? n.g(1, this.ctype_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iG += n.c(2);
        }
        if ((this.bitField0_ & 16) != 0) {
            iG += n.c(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iG += n.c(5);
        }
        if ((this.bitField0_ & 4) != 0) {
            iG += n.g(6, this.jstype_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iG += n.c(10);
        }
        for (int i3 = 0; i3 < this.uninterpretedOption_.size(); i3++) {
            iG += n.o(999, this.uninterpretedOption_.get(i3));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + extensionsSerializedSize() + iG;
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

    public boolean getWeak() {
        return this.weak_;
    }

    public boolean hasCtype() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasDeprecated() {
        return (this.bitField0_ & 16) != 0;
    }

    public boolean hasJstype() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean hasLazy() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean hasPacked() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean hasWeak() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasCtype()) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + this.ctype_;
        }
        if (hasPacked()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + w3.c(getPacked());
        }
        if (hasJstype()) {
            iHashCode = k5c.b(iHashCode, 37, 6, 53) + this.jstype_;
        }
        if (hasLazy()) {
            iHashCode = k5c.b(iHashCode, 37, 5, 53) + w3.c(getLazy());
        }
        if (hasDeprecated()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + w3.c(getDeprecated());
        }
        if (hasWeak()) {
            iHashCode = k5c.b(iHashCode, 37, 10, 53) + w3.c(getWeak());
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
        t3 t3Var = m1.F;
        t3Var.c(DescriptorProtos$FieldOptions.class, i0.class);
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
    public i0 newBuilderForType(e3 e3Var) {
        i0 i0Var = new i0(e3Var);
        i0Var.c = 0;
        i0Var.e = 0;
        i0Var.f854i = Collections.EMPTY_LIST;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            i0Var.p();
        }
        return i0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$FieldOptions();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public i0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new i0();
        }
        i0 i0Var = new i0();
        i0Var.q(this);
        return i0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        g3 g3VarNewExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 1) != 0) {
            nVar.L(1, this.ctype_);
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.B(2, this.packed_);
        }
        if ((this.bitField0_ & 16) != 0) {
            nVar.B(3, this.deprecated_);
        }
        if ((this.bitField0_ & 8) != 0) {
            nVar.B(5, this.lazy_);
        }
        if ((this.bitField0_ & 4) != 0) {
            nVar.L(6, this.jstype_);
        }
        if ((this.bitField0_ & 32) != 0) {
            nVar.B(10, this.weak_);
        }
        for (int i2 = 0; i2 < this.uninterpretedOption_.size(); i2++) {
            nVar.N(999, this.uninterpretedOption_.get(i2));
        }
        g3VarNewExtensionWriter.a(nVar);
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3.ExtendableMessage, com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$FieldOptions mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$FieldOptions parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$FieldOptions) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$FieldOptions parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldOptions) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static i0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$FieldOptions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldOptions) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$FieldOptions parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldOptions) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$FieldOptions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldOptions) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$FieldOptions parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FieldOptions) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$FieldOptions parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$FieldOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$FieldOptions parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$FieldOptions) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$FieldOptions parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$FieldOptions) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static DescriptorProtos$FieldOptions parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$FieldOptions) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public i0 newBuilderForType() {
        return newBuilder();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum CType implements p4 {
        STRING(0),
        CORD(1),
        STRING_PIECE(2);

        public static final int CORD_VALUE = 1;
        public static final int STRING_PIECE_VALUE = 2;
        public static final int STRING_VALUE = 0;
        private final int value;
        private static final w35 internalValueMap = new j0();
        private static final CType[] VALUES = values();

        CType(int i2) {
            this.value = i2;
        }

        public static CType forNumber(int i2) {
            if (i2 == 0) {
                return STRING;
            }
            if (i2 == 1) {
                return CORD;
            }
            if (i2 != 2) {
                return null;
            }
            return STRING_PIECE;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return DescriptorProtos$FieldOptions.getDescriptor().getEnumTypes().get(0);
        }

        public static w35 internalGetValueMap() {
            return internalValueMap;
        }

        public static CType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
        public static CType valueOf(int i2) {
            return forNumber(i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum JSType implements p4 {
        JS_NORMAL(0),
        JS_STRING(1),
        JS_NUMBER(2);

        public static final int JS_NORMAL_VALUE = 0;
        public static final int JS_NUMBER_VALUE = 2;
        public static final int JS_STRING_VALUE = 1;
        private final int value;
        private static final w35 internalValueMap = new k0();
        private static final JSType[] VALUES = values();

        JSType(int i2) {
            this.value = i2;
        }

        public static JSType forNumber(int i2) {
            if (i2 == 0) {
                return JS_NORMAL;
            }
            if (i2 == 1) {
                return JS_STRING;
            }
            if (i2 != 2) {
                return null;
            }
            return JS_NUMBER;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return DescriptorProtos$FieldOptions.getDescriptor().getEnumTypes().get(1);
        }

        public static w35 internalGetValueMap() {
            return internalValueMap;
        }

        public static JSType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
        public static JSType valueOf(int i2) {
            return forNumber(i2);
        }
    }

    private DescriptorProtos$FieldOptions(f3 f3Var) {
        super(f3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$FieldOptions() {
        this.memoizedIsInitialized = (byte) -1;
        this.ctype_ = 0;
        this.jstype_ = 0;
        this.uninterpretedOption_ = Collections.EMPTY_LIST;
    }
}

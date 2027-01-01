package com.explorestack.protobuf;

import defpackage.hg2;
import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.kf2;
import defpackage.lf2;
import defpackage.mf2;
import defpackage.mg2;
import defpackage.ob8;
import defpackage.v64;
import defpackage.xf2;
import defpackage.y02;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class DescriptorProtos$DescriptorProto extends GeneratedMessageV3 implements v {
    public static final int ENUM_TYPE_FIELD_NUMBER = 4;
    public static final int EXTENSION_FIELD_NUMBER = 6;
    public static final int EXTENSION_RANGE_FIELD_NUMBER = 5;
    public static final int FIELD_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NESTED_TYPE_FIELD_NUMBER = 3;
    public static final int ONEOF_DECL_FIELD_NUMBER = 8;
    public static final int OPTIONS_FIELD_NUMBER = 7;
    public static final int RESERVED_NAME_FIELD_NUMBER = 10;
    public static final int RESERVED_RANGE_FIELD_NUMBER = 9;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private List<DescriptorProtos$EnumDescriptorProto> enumType_;
    private List<ExtensionRange> extensionRange_;
    private List<DescriptorProtos$FieldDescriptorProto> extension_;
    private List<DescriptorProtos$FieldDescriptorProto> field_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private List<DescriptorProtos$DescriptorProto> nestedType_;
    private List<DescriptorProtos$OneofDescriptorProto> oneofDecl_;
    private DescriptorProtos$MessageOptions options_;
    private iq5 reservedName_;
    private List<ReservedRange> reservedRange_;
    private static final DescriptorProtos$DescriptorProto DEFAULT_INSTANCE = new DescriptorProtos$DescriptorProto();

    @Deprecated
    public static final il7 PARSER = new kf2();

    private DescriptorProtos$DescriptorProto(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    switch (iF) {
                        case 0:
                            break;
                        case 10:
                            ByteString byteStringM = jVar.m();
                            this.bitField0_ = 1 | this.bitField0_;
                            this.name_ = byteStringM;
                            continue;
                        case 18:
                            if ((i2 & 2) == 0) {
                                this.field_ = new ArrayList();
                                i2 |= 2;
                            }
                            this.field_.add((DescriptorProtos$FieldDescriptorProto) jVar.v(DescriptorProtos$FieldDescriptorProto.PARSER, a2Var));
                            continue;
                        case 26:
                            if ((i2 & 8) == 0) {
                                this.nestedType_ = new ArrayList();
                                i2 |= 8;
                            }
                            this.nestedType_.add((DescriptorProtos$DescriptorProto) jVar.v(PARSER, a2Var));
                            continue;
                        case 34:
                            if ((i2 & 16) == 0) {
                                this.enumType_ = new ArrayList();
                                i2 |= 16;
                            }
                            this.enumType_.add((DescriptorProtos$EnumDescriptorProto) jVar.v(DescriptorProtos$EnumDescriptorProto.PARSER, a2Var));
                            continue;
                        case 42:
                            if ((i2 & 32) == 0) {
                                this.extensionRange_ = new ArrayList();
                                i2 |= 32;
                            }
                            this.extensionRange_.add((ExtensionRange) jVar.v(ExtensionRange.PARSER, a2Var));
                            continue;
                        case 50:
                            if ((i2 & 4) == 0) {
                                this.extension_ = new ArrayList();
                                i2 |= 4;
                            }
                            this.extension_.add((DescriptorProtos$FieldDescriptorProto) jVar.v(DescriptorProtos$FieldDescriptorProto.PARSER, a2Var));
                            continue;
                        case 58:
                            v0 builder = (this.bitField0_ & 2) != 0 ? this.options_.toBuilder() : null;
                            DescriptorProtos$MessageOptions descriptorProtos$MessageOptions = (DescriptorProtos$MessageOptions) jVar.v(DescriptorProtos$MessageOptions.PARSER, a2Var);
                            this.options_ = descriptorProtos$MessageOptions;
                            if (builder != null) {
                                builder.q(descriptorProtos$MessageOptions);
                                this.options_ = builder.buildPartial();
                            }
                            this.bitField0_ |= 2;
                            continue;
                        case 66:
                            if ((i2 & 64) == 0) {
                                this.oneofDecl_ = new ArrayList();
                                i2 |= 64;
                            }
                            this.oneofDecl_.add((DescriptorProtos$OneofDescriptorProto) jVar.v(DescriptorProtos$OneofDescriptorProto.PARSER, a2Var));
                            continue;
                        case 74:
                            if ((i2 & 256) == 0) {
                                this.reservedRange_ = new ArrayList();
                                i2 |= 256;
                            }
                            this.reservedRange_.add((ReservedRange) jVar.v(ReservedRange.PARSER, a2Var));
                            continue;
                        case 82:
                            ByteString byteStringM2 = jVar.m();
                            if ((i2 & 512) == 0) {
                                this.reservedName_ = new hq5();
                                i2 |= 512;
                            }
                            this.reservedName_.a(byteStringM2);
                            continue;
                        default:
                            if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                break;
                            }
                            break;
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((i2 & 2) != 0) {
                    this.field_ = Collections.unmodifiableList(this.field_);
                }
                if ((i2 & 8) != 0) {
                    this.nestedType_ = Collections.unmodifiableList(this.nestedType_);
                }
                if ((i2 & 16) != 0) {
                    this.enumType_ = Collections.unmodifiableList(this.enumType_);
                }
                if ((i2 & 32) != 0) {
                    this.extensionRange_ = Collections.unmodifiableList(this.extensionRange_);
                }
                if ((i2 & 4) != 0) {
                    this.extension_ = Collections.unmodifiableList(this.extension_);
                }
                if ((i2 & 64) != 0) {
                    this.oneofDecl_ = Collections.unmodifiableList(this.oneofDecl_);
                }
                if ((i2 & 256) != 0) {
                    this.reservedRange_ = Collections.unmodifiableList(this.reservedRange_);
                }
                if ((i2 & 512) != 0) {
                    this.reservedName_ = this.reservedName_.getUnmodifiableView();
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i2 & 2) != 0) {
            this.field_ = Collections.unmodifiableList(this.field_);
        }
        if ((i2 & 8) != 0) {
            this.nestedType_ = Collections.unmodifiableList(this.nestedType_);
        }
        if ((i2 & 16) != 0) {
            this.enumType_ = Collections.unmodifiableList(this.enumType_);
        }
        if ((i2 & 32) != 0) {
            this.extensionRange_ = Collections.unmodifiableList(this.extensionRange_);
        }
        if ((i2 & 4) != 0) {
            this.extension_ = Collections.unmodifiableList(this.extension_);
        }
        if ((i2 & 64) != 0) {
            this.oneofDecl_ = Collections.unmodifiableList(this.oneofDecl_);
        }
        if ((i2 & 256) != 0) {
            this.reservedRange_ = Collections.unmodifiableList(this.reservedRange_);
        }
        if ((i2 & 512) != 0) {
            this.reservedName_ = this.reservedName_.getUnmodifiableView();
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static DescriptorProtos$DescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.e;
    }

    public static q newBuilder(DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        q builder = DEFAULT_INSTANCE.toBuilder();
        builder.o(descriptorProtos$DescriptorProto);
        return builder;
    }

    public static DescriptorProtos$DescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$DescriptorProto)) {
            return super.equals(obj);
        }
        DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto = (DescriptorProtos$DescriptorProto) obj;
        if (hasName() != descriptorProtos$DescriptorProto.hasName()) {
            return false;
        }
        if ((!hasName() || getName().equals(descriptorProtos$DescriptorProto.getName())) && getFieldList().equals(descriptorProtos$DescriptorProto.getFieldList()) && getExtensionList().equals(descriptorProtos$DescriptorProto.getExtensionList()) && getNestedTypeList().equals(descriptorProtos$DescriptorProto.getNestedTypeList()) && getEnumTypeList().equals(descriptorProtos$DescriptorProto.getEnumTypeList()) && getExtensionRangeList().equals(descriptorProtos$DescriptorProto.getExtensionRangeList()) && getOneofDeclList().equals(descriptorProtos$DescriptorProto.getOneofDeclList()) && hasOptions() == descriptorProtos$DescriptorProto.hasOptions()) {
            return (!hasOptions() || getOptions().equals(descriptorProtos$DescriptorProto.getOptions())) && getReservedRangeList().equals(descriptorProtos$DescriptorProto.getReservedRangeList()) && getReservedNameList().equals(descriptorProtos$DescriptorProto.getReservedNameList()) && this.unknownFields.equals(descriptorProtos$DescriptorProto.unknownFields);
        }
        return false;
    }

    public DescriptorProtos$EnumDescriptorProto getEnumType(int i2) {
        return this.enumType_.get(i2);
    }

    public int getEnumTypeCount() {
        return this.enumType_.size();
    }

    public List<DescriptorProtos$EnumDescriptorProto> getEnumTypeList() {
        return this.enumType_;
    }

    public z getEnumTypeOrBuilder(int i2) {
        return this.enumType_.get(i2);
    }

    public List<? extends z> getEnumTypeOrBuilderList() {
        return this.enumType_;
    }

    public DescriptorProtos$FieldDescriptorProto getExtension(int i2) {
        return this.extension_.get(i2);
    }

    public int getExtensionCount() {
        return this.extension_.size();
    }

    public List<DescriptorProtos$FieldDescriptorProto> getExtensionList() {
        return this.extension_;
    }

    public h0 getExtensionOrBuilder(int i2) {
        return this.extension_.get(i2);
    }

    public List<? extends h0> getExtensionOrBuilderList() {
        return this.extension_;
    }

    public ExtensionRange getExtensionRange(int i2) {
        return this.extensionRange_.get(i2);
    }

    public int getExtensionRangeCount() {
        return this.extensionRange_.size();
    }

    public List<ExtensionRange> getExtensionRangeList() {
        return this.extensionRange_;
    }

    public lf2 getExtensionRangeOrBuilder(int i2) {
        return this.extensionRange_.get(i2);
    }

    public List<? extends lf2> getExtensionRangeOrBuilderList() {
        return this.extensionRange_;
    }

    public DescriptorProtos$FieldDescriptorProto getField(int i2) {
        return this.field_.get(i2);
    }

    public int getFieldCount() {
        return this.field_.size();
    }

    public List<DescriptorProtos$FieldDescriptorProto> getFieldList() {
        return this.field_;
    }

    public h0 getFieldOrBuilder(int i2) {
        return this.field_.get(i2);
    }

    public List<? extends h0> getFieldOrBuilderList() {
        return this.field_;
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

    public DescriptorProtos$DescriptorProto getNestedType(int i2) {
        return this.nestedType_.get(i2);
    }

    public int getNestedTypeCount() {
        return this.nestedType_.size();
    }

    public List<DescriptorProtos$DescriptorProto> getNestedTypeList() {
        return this.nestedType_;
    }

    public v getNestedTypeOrBuilder(int i2) {
        return this.nestedType_.get(i2);
    }

    public List<? extends v> getNestedTypeOrBuilderList() {
        return this.nestedType_;
    }

    public DescriptorProtos$OneofDescriptorProto getOneofDecl(int i2) {
        return this.oneofDecl_.get(i2);
    }

    public int getOneofDeclCount() {
        return this.oneofDecl_.size();
    }

    public List<DescriptorProtos$OneofDescriptorProto> getOneofDeclList() {
        return this.oneofDecl_;
    }

    public mg2 getOneofDeclOrBuilder(int i2) {
        return this.oneofDecl_.get(i2);
    }

    public List<? extends mg2> getOneofDeclOrBuilderList() {
        return this.oneofDecl_;
    }

    public DescriptorProtos$MessageOptions getOptions() {
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptions = this.options_;
        return descriptorProtos$MessageOptions == null ? DescriptorProtos$MessageOptions.getDefaultInstance() : descriptorProtos$MessageOptions;
    }

    public hg2 getOptionsOrBuilder() {
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptions = this.options_;
        return descriptorProtos$MessageOptions == null ? DescriptorProtos$MessageOptions.getDefaultInstance() : descriptorProtos$MessageOptions;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    public String getReservedName(int i2) {
        return (String) this.reservedName_.get(i2);
    }

    public ByteString getReservedNameBytes(int i2) {
        return this.reservedName_.getByteString(i2);
    }

    public int getReservedNameCount() {
        return this.reservedName_.size();
    }

    public ReservedRange getReservedRange(int i2) {
        return this.reservedRange_.get(i2);
    }

    public int getReservedRangeCount() {
        return this.reservedRange_.size();
    }

    public List<ReservedRange> getReservedRangeList() {
        return this.reservedRange_;
    }

    public mf2 getReservedRangeOrBuilder(int i2) {
        return this.reservedRange_.get(i2);
    }

    public List<? extends mf2> getReservedRangeOrBuilderList() {
        return this.reservedRange_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        for (int i3 = 0; i3 < this.field_.size(); i3++) {
            iComputeStringSize += n.o(2, this.field_.get(i3));
        }
        for (int i4 = 0; i4 < this.nestedType_.size(); i4++) {
            iComputeStringSize += n.o(3, this.nestedType_.get(i4));
        }
        for (int i5 = 0; i5 < this.enumType_.size(); i5++) {
            iComputeStringSize += n.o(4, this.enumType_.get(i5));
        }
        for (int i6 = 0; i6 < this.extensionRange_.size(); i6++) {
            iComputeStringSize += n.o(5, this.extensionRange_.get(i6));
        }
        for (int i7 = 0; i7 < this.extension_.size(); i7++) {
            iComputeStringSize += n.o(6, this.extension_.get(i7));
        }
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += n.o(7, getOptions());
        }
        for (int i8 = 0; i8 < this.oneofDecl_.size(); i8++) {
            iComputeStringSize += n.o(8, this.oneofDecl_.get(i8));
        }
        for (int i9 = 0; i9 < this.reservedRange_.size(); i9++) {
            iComputeStringSize += n.o(9, this.reservedRange_.get(i9));
        }
        int iE = 0;
        for (int i10 = 0; i10 < this.reservedName_.size(); i10++) {
            iE = y02.e(this.reservedName_, i10, iE);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + getReservedNameList().size() + iComputeStringSize + iE;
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
        if (getFieldCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getFieldList().hashCode();
        }
        if (getExtensionCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 6, 53) + getExtensionList().hashCode();
        }
        if (getNestedTypeCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getNestedTypeList().hashCode();
        }
        if (getEnumTypeCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 4, 53) + getEnumTypeList().hashCode();
        }
        if (getExtensionRangeCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 5, 53) + getExtensionRangeList().hashCode();
        }
        if (getOneofDeclCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 8, 53) + getOneofDeclList().hashCode();
        }
        if (hasOptions()) {
            iHashCode = k5c.b(iHashCode, 37, 7, 53) + getOptions().hashCode();
        }
        if (getReservedRangeCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 9, 53) + getReservedRangeList().hashCode();
        }
        if (getReservedNameCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 10, 53) + getReservedNameList().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.f;
        t3Var.c(DescriptorProtos$DescriptorProto.class, q.class);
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
        for (int i2 = 0; i2 < getFieldCount(); i2++) {
            if (!getField(i2).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < getExtensionCount(); i3++) {
            if (!getExtension(i3).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < getNestedTypeCount(); i4++) {
            if (!getNestedType(i4).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < getEnumTypeCount(); i5++) {
            if (!getEnumType(i5).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < getExtensionRangeCount(); i6++) {
            if (!getExtensionRange(i6).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < getOneofDeclCount(); i7++) {
            if (!getOneofDecl(i7).isInitialized()) {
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
    public q newBuilderForType(e3 e3Var) {
        q qVar = new q(e3Var);
        qVar.b = "";
        List list = Collections.EMPTY_LIST;
        qVar.c = list;
        qVar.e = list;
        qVar.g = list;
        qVar.f875i = list;
        qVar.k = list;
        qVar.m = list;
        qVar.q = list;
        qVar.s = hq5.c;
        qVar.n();
        return qVar;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$DescriptorProto();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public q toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new q();
        }
        q qVar = new q();
        qVar.o(this);
        return qVar;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(nVar, 1, this.name_);
        }
        for (int i2 = 0; i2 < this.field_.size(); i2++) {
            nVar.N(2, this.field_.get(i2));
        }
        for (int i3 = 0; i3 < this.nestedType_.size(); i3++) {
            nVar.N(3, this.nestedType_.get(i3));
        }
        for (int i4 = 0; i4 < this.enumType_.size(); i4++) {
            nVar.N(4, this.enumType_.get(i4));
        }
        for (int i5 = 0; i5 < this.extensionRange_.size(); i5++) {
            nVar.N(5, this.extensionRange_.get(i5));
        }
        for (int i6 = 0; i6 < this.extension_.size(); i6++) {
            nVar.N(6, this.extension_.get(i6));
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.N(7, getOptions());
        }
        for (int i7 = 0; i7 < this.oneofDecl_.size(); i7++) {
            nVar.N(8, this.oneofDecl_.get(i7));
        }
        for (int i8 = 0; i8 < this.reservedRange_.size(); i8++) {
            nVar.N(9, this.reservedRange_.get(i8));
        }
        int iF = 0;
        while (iF < this.reservedName_.size()) {
            iF = y02.f(this.reservedName_, iF, nVar, 10, iF, 1);
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ExtensionRange extends GeneratedMessageV3 implements lf2 {
        public static final int END_FIELD_NUMBER = 2;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        public static final int START_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private int end_;
        private byte memoizedIsInitialized;
        private DescriptorProtos$ExtensionRangeOptions options_;
        private int start_;
        private static final ExtensionRange DEFAULT_INSTANCE = new ExtensionRange();

        @Deprecated
        public static final il7 PARSER = new r();

        private ExtensionRange(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                this.bitField0_ |= 1;
                                this.start_ = jVar.t();
                            } else if (iF == 16) {
                                this.bitField0_ |= 2;
                                this.end_ = jVar.t();
                            } else if (iF == 26) {
                                d0 builder = (this.bitField0_ & 4) != 0 ? this.options_.toBuilder() : null;
                                DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions = (DescriptorProtos$ExtensionRangeOptions) jVar.v(DescriptorProtos$ExtensionRangeOptions.PARSER, a2Var);
                                this.options_ = descriptorProtos$ExtensionRangeOptions;
                                if (builder != null) {
                                    builder.q(descriptorProtos$ExtensionRangeOptions);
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

        public static ExtensionRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return m1.g;
        }

        public static s newBuilder(ExtensionRange extensionRange) {
            s builder = DEFAULT_INSTANCE.toBuilder();
            builder.g(extensionRange);
            return builder;
        }

        public static ExtensionRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExtensionRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ExtensionRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExtensionRange) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ExtensionRange)) {
                return super.equals(obj);
            }
            ExtensionRange extensionRange = (ExtensionRange) obj;
            if (hasStart() != extensionRange.hasStart()) {
                return false;
            }
            if ((hasStart() && getStart() != extensionRange.getStart()) || hasEnd() != extensionRange.hasEnd()) {
                return false;
            }
            if ((!hasEnd() || getEnd() == extensionRange.getEnd()) && hasOptions() == extensionRange.hasOptions()) {
                return (!hasOptions() || getOptions().equals(extensionRange.getOptions())) && this.unknownFields.equals(extensionRange.unknownFields);
            }
            return false;
        }

        public int getEnd() {
            return this.end_;
        }

        public DescriptorProtos$ExtensionRangeOptions getOptions() {
            DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions = this.options_;
            return descriptorProtos$ExtensionRangeOptions == null ? DescriptorProtos$ExtensionRangeOptions.getDefaultInstance() : descriptorProtos$ExtensionRangeOptions;
        }

        public xf2 getOptionsOrBuilder() {
            DescriptorProtos$ExtensionRangeOptions descriptorProtos$ExtensionRangeOptions = this.options_;
            return descriptorProtos$ExtensionRangeOptions == null ? DescriptorProtos$ExtensionRangeOptions.getDefaultInstance() : descriptorProtos$ExtensionRangeOptions;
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
            int iL = (this.bitField0_ & 1) != 0 ? n.l(1, this.start_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iL += n.l(2, this.end_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iL += n.o(3, getOptions());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iL;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public int getStart() {
            return this.start_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasEnd() {
            return (this.bitField0_ & 2) != 0;
        }

        public boolean hasOptions() {
            return (this.bitField0_ & 4) != 0;
        }

        public boolean hasStart() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasStart()) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getStart();
            }
            if (hasEnd()) {
                iHashCode = k5c.b(iHashCode, 37, 2, 53) + getEnd();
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
            t3 t3Var = m1.f867h;
            t3Var.c(ExtensionRange.class, s.class);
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
        public s newBuilderForType(e3 e3Var) {
            s sVar = new s(e3Var);
            sVar.f();
            return sVar;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Object newInstance(v64 v64Var) {
            return new ExtensionRange();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public s toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new s();
            }
            s sVar = new s();
            sVar.g(this);
            return sVar;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                nVar.L(1, this.start_);
            }
            if ((this.bitField0_ & 2) != 0) {
                nVar.L(2, this.end_);
            }
            if ((this.bitField0_ & 4) != 0) {
                nVar.N(3, getOptions());
            }
            this.unknownFields.writeTo(nVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public ExtensionRange mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static ExtensionRange parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (ExtensionRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static ExtensionRange parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (ExtensionRange) PARSER.parseFrom(byteBuffer, a2Var);
        }

        public static s newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static ExtensionRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExtensionRange) PARSER.parseFrom(byteString);
        }

        public static ExtensionRange parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (ExtensionRange) PARSER.parseFrom(byteString, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public s newBuilderForType() {
            return newBuilder();
        }

        public static ExtensionRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExtensionRange) PARSER.parseFrom(bArr);
        }

        public static ExtensionRange parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (ExtensionRange) PARSER.parseFrom(bArr, a2Var);
        }

        public static ExtensionRange parseFrom(InputStream inputStream) throws IOException {
            return (ExtensionRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ExtensionRange parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (ExtensionRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static ExtensionRange parseFrom(j jVar) throws IOException {
            return (ExtensionRange) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static ExtensionRange parseFrom(j jVar, a2 a2Var) throws IOException {
            return (ExtensionRange) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private ExtensionRange(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ExtensionRange() {
            this.memoizedIsInitialized = (byte) -1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ReservedRange extends GeneratedMessageV3 implements mf2 {
        public static final int END_FIELD_NUMBER = 2;
        public static final int START_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private int end_;
        private byte memoizedIsInitialized;
        private int start_;
        private static final ReservedRange DEFAULT_INSTANCE = new ReservedRange();

        @Deprecated
        public static final il7 PARSER = new t();

        private ReservedRange(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                this.bitField0_ |= 1;
                                this.start_ = jVar.t();
                            } else if (iF == 16) {
                                this.bitField0_ |= 2;
                                this.end_ = jVar.t();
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

        public static ReservedRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return m1.f868i;
        }

        public static u newBuilder(ReservedRange reservedRange) {
            u builder = DEFAULT_INSTANCE.toBuilder();
            builder.f(reservedRange);
            return builder;
        }

        public static ReservedRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ReservedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ReservedRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ReservedRange) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ReservedRange)) {
                return super.equals(obj);
            }
            ReservedRange reservedRange = (ReservedRange) obj;
            if (hasStart() != reservedRange.hasStart()) {
                return false;
            }
            if ((!hasStart() || getStart() == reservedRange.getStart()) && hasEnd() == reservedRange.hasEnd()) {
                return (!hasEnd() || getEnd() == reservedRange.getEnd()) && this.unknownFields.equals(reservedRange.unknownFields);
            }
            return false;
        }

        public int getEnd() {
            return this.end_;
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
            int iL = (this.bitField0_ & 1) != 0 ? n.l(1, this.start_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iL += n.l(2, this.end_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iL;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public int getStart() {
            return this.start_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasEnd() {
            return (this.bitField0_ & 2) != 0;
        }

        public boolean hasStart() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasStart()) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getStart();
            }
            if (hasEnd()) {
                iHashCode = k5c.b(iHashCode, 37, 2, 53) + getEnd();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = m1.j;
            t3Var.c(ReservedRange.class, u.class);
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
        public u newBuilderForType(e3 e3Var) {
            return new u(e3Var);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Object newInstance(v64 v64Var) {
            return new ReservedRange();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public u toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new u(null);
            }
            u uVar = new u(null);
            uVar.f(this);
            return uVar;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                nVar.L(1, this.start_);
            }
            if ((this.bitField0_ & 2) != 0) {
                nVar.L(2, this.end_);
            }
            this.unknownFields.writeTo(nVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public ReservedRange mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public u newBuilderForType() {
            return newBuilder();
        }

        public static ReservedRange parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (ReservedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static ReservedRange parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (ReservedRange) PARSER.parseFrom(byteBuffer, a2Var);
        }

        public static u newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static ReservedRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ReservedRange) PARSER.parseFrom(byteString);
        }

        public static ReservedRange parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (ReservedRange) PARSER.parseFrom(byteString, a2Var);
        }

        public static ReservedRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ReservedRange) PARSER.parseFrom(bArr);
        }

        public static ReservedRange parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (ReservedRange) PARSER.parseFrom(bArr, a2Var);
        }

        public static ReservedRange parseFrom(InputStream inputStream) throws IOException {
            return (ReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ReservedRange parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (ReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static ReservedRange parseFrom(j jVar) throws IOException {
            return (ReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static ReservedRange parseFrom(j jVar, a2 a2Var) throws IOException {
            return (ReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private ReservedRange(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ReservedRange() {
            this.memoizedIsInitialized = (byte) -1;
        }
    }

    public ob8 getReservedNameList() {
        return this.reservedName_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$DescriptorProto mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$DescriptorProto parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static q newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$DescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$DescriptorProto) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static DescriptorProtos$DescriptorProto parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$DescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public q newBuilderForType() {
        return newBuilder();
    }

    private DescriptorProtos$DescriptorProto(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$DescriptorProto() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        List list = Collections.EMPTY_LIST;
        this.field_ = list;
        this.extension_ = list;
        this.nestedType_ = list;
        this.enumType_ = list;
        this.extensionRange_ = list;
        this.oneofDecl_ = list;
        this.reservedRange_ = list;
        this.reservedName_ = hq5.c;
    }
}

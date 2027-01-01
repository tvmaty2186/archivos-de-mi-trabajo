package com.explorestack.protobuf;

import defpackage.ag2;
import defpackage.b45;
import defpackage.bg2;
import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.ob8;
import defpackage.qg2;
import defpackage.v64;
import defpackage.vz4;
import defpackage.y02;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class DescriptorProtos$FileDescriptorProto extends GeneratedMessageV3 implements bg2 {
    public static final int DEPENDENCY_FIELD_NUMBER = 3;
    public static final int ENUM_TYPE_FIELD_NUMBER = 5;
    public static final int EXTENSION_FIELD_NUMBER = 7;
    public static final int MESSAGE_TYPE_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 8;
    public static final int PACKAGE_FIELD_NUMBER = 2;
    public static final int PUBLIC_DEPENDENCY_FIELD_NUMBER = 10;
    public static final int SERVICE_FIELD_NUMBER = 6;
    public static final int SOURCE_CODE_INFO_FIELD_NUMBER = 9;
    public static final int SYNTAX_FIELD_NUMBER = 12;
    public static final int WEAK_DEPENDENCY_FIELD_NUMBER = 11;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private iq5 dependency_;
    private List<DescriptorProtos$EnumDescriptorProto> enumType_;
    private List<DescriptorProtos$FieldDescriptorProto> extension_;
    private byte memoizedIsInitialized;
    private List<DescriptorProtos$DescriptorProto> messageType_;
    private volatile Object name_;
    private DescriptorProtos$FileOptions options_;
    private volatile Object package_;
    private b45 publicDependency_;
    private List<DescriptorProtos$ServiceDescriptorProto> service_;
    private DescriptorProtos$SourceCodeInfo sourceCodeInfo_;
    private volatile Object syntax_;
    private b45 weakDependency_;
    private static final DescriptorProtos$FileDescriptorProto DEFAULT_INSTANCE = new DescriptorProtos$FileDescriptorProto();

    @Deprecated
    public static final il7 PARSER = new ag2();

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private DescriptorProtos$FileDescriptorProto(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iF = jVar.F();
                        switch (iF) {
                            case 0:
                                break;
                            case 10:
                                ByteString byteStringM = jVar.m();
                                this.bitField0_ |= 1;
                                this.name_ = byteStringM;
                                continue;
                            case 18:
                                ByteString byteStringM2 = jVar.m();
                                this.bitField0_ |= 2;
                                this.package_ = byteStringM2;
                                continue;
                            case 26:
                                ByteString byteStringM3 = jVar.m();
                                int i3 = (i2 == true ? 1 : 0) & 4;
                                i2 = i2;
                                if (i3 == 0) {
                                    this.dependency_ = new hq5();
                                    i2 = (i2 == true ? 1 : 0) | 4;
                                }
                                this.dependency_.a(byteStringM3);
                                continue;
                            case 34:
                                int i4 = (i2 == true ? 1 : 0) & 32;
                                i2 = i2;
                                if (i4 == 0) {
                                    this.messageType_ = new ArrayList();
                                    i2 = (i2 == true ? 1 : 0) | 32;
                                }
                                this.messageType_.add((DescriptorProtos$DescriptorProto) jVar.v(DescriptorProtos$DescriptorProto.PARSER, a2Var));
                                continue;
                            case 42:
                                int i5 = (i2 == true ? 1 : 0) & 64;
                                i2 = i2;
                                if (i5 == 0) {
                                    this.enumType_ = new ArrayList();
                                    i2 = (i2 == true ? 1 : 0) | 64;
                                }
                                this.enumType_.add((DescriptorProtos$EnumDescriptorProto) jVar.v(DescriptorProtos$EnumDescriptorProto.PARSER, a2Var));
                                continue;
                            case 50:
                                int i6 = (i2 == true ? 1 : 0) & 128;
                                i2 = i2;
                                if (i6 == 0) {
                                    this.service_ = new ArrayList();
                                    i2 = (i2 == true ? 1 : 0) | 128;
                                }
                                this.service_.add((DescriptorProtos$ServiceDescriptorProto) jVar.v(DescriptorProtos$ServiceDescriptorProto.PARSER, a2Var));
                                continue;
                            case 58:
                                int i7 = (i2 == true ? 1 : 0) & 256;
                                i2 = i2;
                                if (i7 == 0) {
                                    this.extension_ = new ArrayList();
                                    i2 = (i2 == true ? 1 : 0) | 256;
                                }
                                this.extension_.add((DescriptorProtos$FieldDescriptorProto) jVar.v(DescriptorProtos$FieldDescriptorProto.PARSER, a2Var));
                                continue;
                            case 66:
                                o0 builder = (this.bitField0_ & 4) != 0 ? this.options_.toBuilder() : null;
                                DescriptorProtos$FileOptions descriptorProtos$FileOptions = (DescriptorProtos$FileOptions) jVar.v(DescriptorProtos$FileOptions.PARSER, a2Var);
                                this.options_ = descriptorProtos$FileOptions;
                                if (builder != null) {
                                    builder.q(descriptorProtos$FileOptions);
                                    this.options_ = builder.buildPartial();
                                }
                                this.bitField0_ |= 4;
                                continue;
                            case 74:
                                e1 builder2 = (this.bitField0_ & 8) != 0 ? this.sourceCodeInfo_.toBuilder() : null;
                                DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo = (DescriptorProtos$SourceCodeInfo) jVar.v(DescriptorProtos$SourceCodeInfo.PARSER, a2Var);
                                this.sourceCodeInfo_ = descriptorProtos$SourceCodeInfo;
                                if (builder2 != null) {
                                    builder2.g(descriptorProtos$SourceCodeInfo);
                                    this.sourceCodeInfo_ = builder2.buildPartial();
                                }
                                this.bitField0_ |= 8;
                                continue;
                            case 80:
                                int i8 = (i2 == true ? 1 : 0) & 8;
                                i2 = i2;
                                if (i8 == 0) {
                                    this.publicDependency_ = GeneratedMessageV3.newIntList();
                                    i2 = (i2 == true ? 1 : 0) | 8;
                                }
                                ((vz4) this.publicDependency_).addInt(jVar.t());
                                continue;
                            case 82:
                                int iK = jVar.k(jVar.x());
                                int i9 = (i2 == true ? 1 : 0) & 8;
                                i2 = i2;
                                if (i9 == 0 && jVar.d() > 0) {
                                    i2 = i2;
                                    this.publicDependency_ = GeneratedMessageV3.newIntList();
                                    i2 = (i2 == true ? 1 : 0) | 8;
                                }
                                i2 = i2;
                                while (jVar.d() > 0) {
                                    ((vz4) this.publicDependency_).addInt(jVar.t());
                                }
                                jVar.j(iK);
                                continue;
                            case PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED /* 88 */:
                                int i10 = (i2 == true ? 1 : 0) & 16;
                                i2 = i2;
                                if (i10 == 0) {
                                    this.weakDependency_ = GeneratedMessageV3.newIntList();
                                    i2 = (i2 == true ? 1 : 0) | 16;
                                }
                                ((vz4) this.weakDependency_).addInt(jVar.t());
                                continue;
                            case 90:
                                int iK2 = jVar.k(jVar.x());
                                int i11 = (i2 == true ? 1 : 0) & 16;
                                i2 = i2;
                                if (i11 == 0 && jVar.d() > 0) {
                                    i2 = i2;
                                    this.weakDependency_ = GeneratedMessageV3.newIntList();
                                    i2 = (i2 == true ? 1 : 0) | 16;
                                }
                                i2 = i2;
                                while (jVar.d() > 0) {
                                    ((vz4) this.weakDependency_).addInt(jVar.t());
                                }
                                jVar.j(iK2);
                                continue;
                            case 98:
                                ByteString byteStringM4 = jVar.m();
                                this.bitField0_ |= 16;
                                this.syntax_ = byteStringM4;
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
                    }
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if (((i2 == true ? 1 : 0) & 4) != 0) {
                    this.dependency_ = this.dependency_.getUnmodifiableView();
                }
                if (((i2 == true ? 1 : 0) & 32) != 0) {
                    this.messageType_ = Collections.unmodifiableList(this.messageType_);
                }
                if (((i2 == true ? 1 : 0) & 64) != 0) {
                    this.enumType_ = Collections.unmodifiableList(this.enumType_);
                }
                if (((i2 == true ? 1 : 0) & 128) != 0) {
                    this.service_ = Collections.unmodifiableList(this.service_);
                }
                if (((i2 == true ? 1 : 0) & 256) != 0) {
                    this.extension_ = Collections.unmodifiableList(this.extension_);
                }
                if (((i2 == true ? 1 : 0) & 8) != 0) {
                    ((defpackage.n2) this.publicDependency_).a = false;
                }
                if (((i2 == true ? 1 : 0) & 16) != 0) {
                    ((defpackage.n2) this.weakDependency_).a = false;
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (((i2 == true ? 1 : 0) & 4) != 0) {
            this.dependency_ = this.dependency_.getUnmodifiableView();
        }
        if (((i2 == true ? 1 : 0) & 32) != 0) {
            this.messageType_ = Collections.unmodifiableList(this.messageType_);
        }
        if (((i2 == true ? 1 : 0) & 64) != 0) {
            this.enumType_ = Collections.unmodifiableList(this.enumType_);
        }
        if (((i2 == true ? 1 : 0) & 128) != 0) {
            this.service_ = Collections.unmodifiableList(this.service_);
        }
        if (((i2 == true ? 1 : 0) & 256) != 0) {
            this.extension_ = Collections.unmodifiableList(this.extension_);
        }
        if (((i2 == true ? 1 : 0) & 8) != 0) {
            ((defpackage.n2) this.publicDependency_).a = false;
        }
        if (((i2 == true ? 1 : 0) & 16) != 0) {
            ((defpackage.n2) this.weakDependency_).a = false;
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static DescriptorProtos$FileDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.c;
    }

    public static m0 newBuilder(DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto) {
        m0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.l(descriptorProtos$FileDescriptorProto);
        return builder;
    }

    public static DescriptorProtos$FileDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$FileDescriptorProto)) {
            return super.equals(obj);
        }
        DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto = (DescriptorProtos$FileDescriptorProto) obj;
        if (hasName() != descriptorProtos$FileDescriptorProto.hasName()) {
            return false;
        }
        if ((hasName() && !getName().equals(descriptorProtos$FileDescriptorProto.getName())) || hasPackage() != descriptorProtos$FileDescriptorProto.hasPackage()) {
            return false;
        }
        if ((hasPackage() && !getPackage().equals(descriptorProtos$FileDescriptorProto.getPackage())) || !getDependencyList().equals(descriptorProtos$FileDescriptorProto.getDependencyList()) || !getPublicDependencyList().equals(descriptorProtos$FileDescriptorProto.getPublicDependencyList()) || !getWeakDependencyList().equals(descriptorProtos$FileDescriptorProto.getWeakDependencyList()) || !getMessageTypeList().equals(descriptorProtos$FileDescriptorProto.getMessageTypeList()) || !getEnumTypeList().equals(descriptorProtos$FileDescriptorProto.getEnumTypeList()) || !getServiceList().equals(descriptorProtos$FileDescriptorProto.getServiceList()) || !getExtensionList().equals(descriptorProtos$FileDescriptorProto.getExtensionList()) || hasOptions() != descriptorProtos$FileDescriptorProto.hasOptions()) {
            return false;
        }
        if ((hasOptions() && !getOptions().equals(descriptorProtos$FileDescriptorProto.getOptions())) || hasSourceCodeInfo() != descriptorProtos$FileDescriptorProto.hasSourceCodeInfo()) {
            return false;
        }
        if ((!hasSourceCodeInfo() || getSourceCodeInfo().equals(descriptorProtos$FileDescriptorProto.getSourceCodeInfo())) && hasSyntax() == descriptorProtos$FileDescriptorProto.hasSyntax()) {
            return (!hasSyntax() || getSyntax().equals(descriptorProtos$FileDescriptorProto.getSyntax())) && this.unknownFields.equals(descriptorProtos$FileDescriptorProto.unknownFields);
        }
        return false;
    }

    public String getDependency(int i2) {
        return (String) this.dependency_.get(i2);
    }

    public ByteString getDependencyBytes(int i2) {
        return this.dependency_.getByteString(i2);
    }

    public int getDependencyCount() {
        return this.dependency_.size();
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

    public DescriptorProtos$DescriptorProto getMessageType(int i2) {
        return this.messageType_.get(i2);
    }

    public int getMessageTypeCount() {
        return this.messageType_.size();
    }

    public List<DescriptorProtos$DescriptorProto> getMessageTypeList() {
        return this.messageType_;
    }

    public v getMessageTypeOrBuilder(int i2) {
        return this.messageType_.get(i2);
    }

    public List<? extends v> getMessageTypeOrBuilderList() {
        return this.messageType_;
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

    public DescriptorProtos$FileOptions getOptions() {
        DescriptorProtos$FileOptions descriptorProtos$FileOptions = this.options_;
        return descriptorProtos$FileOptions == null ? DescriptorProtos$FileOptions.getDefaultInstance() : descriptorProtos$FileOptions;
    }

    public q0 getOptionsOrBuilder() {
        DescriptorProtos$FileOptions descriptorProtos$FileOptions = this.options_;
        return descriptorProtos$FileOptions == null ? DescriptorProtos$FileOptions.getDefaultInstance() : descriptorProtos$FileOptions;
    }

    public String getPackage() {
        Object obj = this.package_;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.package_ = stringUtf8;
        }
        return stringUtf8;
    }

    public ByteString getPackageBytes() {
        Object obj = this.package_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.package_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    public int getPublicDependency(int i2) {
        return ((vz4) this.publicDependency_).getInt(i2);
    }

    public int getPublicDependencyCount() {
        return this.publicDependency_.size();
    }

    public List<Integer> getPublicDependencyList() {
        return this.publicDependency_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.package_);
        }
        int iE = 0;
        for (int i3 = 0; i3 < this.dependency_.size(); i3++) {
            iE = y02.e(this.dependency_, i3, iE);
        }
        int size = getDependencyList().size() + iComputeStringSize + iE;
        for (int i4 = 0; i4 < this.messageType_.size(); i4++) {
            size += n.o(4, this.messageType_.get(i4));
        }
        for (int i5 = 0; i5 < this.enumType_.size(); i5++) {
            size += n.o(5, this.enumType_.get(i5));
        }
        for (int i6 = 0; i6 < this.service_.size(); i6++) {
            size += n.o(6, this.service_.get(i6));
        }
        for (int i7 = 0; i7 < this.extension_.size(); i7++) {
            size += n.o(7, this.extension_.get(i7));
        }
        if ((this.bitField0_ & 4) != 0) {
            size += n.o(8, getOptions());
        }
        if ((this.bitField0_ & 8) != 0) {
            size += n.o(9, getSourceCodeInfo());
        }
        int iM = 0;
        for (int i8 = 0; i8 < this.publicDependency_.size(); i8++) {
            iM += n.m(((vz4) this.publicDependency_).getInt(i8));
        }
        int size2 = getPublicDependencyList().size() + size + iM;
        int iM2 = 0;
        for (int i9 = 0; i9 < this.weakDependency_.size(); i9++) {
            iM2 += n.m(((vz4) this.weakDependency_).getInt(i9));
        }
        int size3 = getWeakDependencyList().size() + size2 + iM2;
        if ((this.bitField0_ & 16) != 0) {
            size3 += GeneratedMessageV3.computeStringSize(12, this.syntax_);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + size3;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public DescriptorProtos$ServiceDescriptorProto getService(int i2) {
        return this.service_.get(i2);
    }

    public int getServiceCount() {
        return this.service_.size();
    }

    public List<DescriptorProtos$ServiceDescriptorProto> getServiceList() {
        return this.service_;
    }

    public qg2 getServiceOrBuilder(int i2) {
        return this.service_.get(i2);
    }

    public List<? extends qg2> getServiceOrBuilderList() {
        return this.service_;
    }

    public DescriptorProtos$SourceCodeInfo getSourceCodeInfo() {
        DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo = this.sourceCodeInfo_;
        return descriptorProtos$SourceCodeInfo == null ? DescriptorProtos$SourceCodeInfo.getDefaultInstance() : descriptorProtos$SourceCodeInfo;
    }

    public h1 getSourceCodeInfoOrBuilder() {
        DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo = this.sourceCodeInfo_;
        return descriptorProtos$SourceCodeInfo == null ? DescriptorProtos$SourceCodeInfo.getDefaultInstance() : descriptorProtos$SourceCodeInfo;
    }

    public String getSyntax() {
        Object obj = this.syntax_;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.syntax_ = stringUtf8;
        }
        return stringUtf8;
    }

    public ByteString getSyntaxBytes() {
        Object obj = this.syntax_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.syntax_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public int getWeakDependency(int i2) {
        return ((vz4) this.weakDependency_).getInt(i2);
    }

    public int getWeakDependencyCount() {
        return this.weakDependency_.size();
    }

    public List<Integer> getWeakDependencyList() {
        return this.weakDependency_;
    }

    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasOptions() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean hasPackage() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean hasSourceCodeInfo() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean hasSyntax() {
        return (this.bitField0_ & 16) != 0;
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
        if (hasPackage()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getPackage().hashCode();
        }
        if (getDependencyCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getDependencyList().hashCode();
        }
        if (getPublicDependencyCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 10, 53) + getPublicDependencyList().hashCode();
        }
        if (getWeakDependencyCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 11, 53) + getWeakDependencyList().hashCode();
        }
        if (getMessageTypeCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 4, 53) + getMessageTypeList().hashCode();
        }
        if (getEnumTypeCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 5, 53) + getEnumTypeList().hashCode();
        }
        if (getServiceCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 6, 53) + getServiceList().hashCode();
        }
        if (getExtensionCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 7, 53) + getExtensionList().hashCode();
        }
        if (hasOptions()) {
            iHashCode = k5c.b(iHashCode, 37, 8, 53) + getOptions().hashCode();
        }
        if (hasSourceCodeInfo()) {
            iHashCode = k5c.b(iHashCode, 37, 9, 53) + getSourceCodeInfo().hashCode();
        }
        if (hasSyntax()) {
            iHashCode = k5c.b(iHashCode, 37, 12, 53) + getSyntax().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.d;
        t3Var.c(DescriptorProtos$FileDescriptorProto.class, m0.class);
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
        for (int i2 = 0; i2 < getMessageTypeCount(); i2++) {
            if (!getMessageType(i2).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < getEnumTypeCount(); i3++) {
            if (!getEnumType(i3).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < getServiceCount(); i4++) {
            if (!getService(i4).isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < getExtensionCount(); i5++) {
            if (!getExtension(i5).isInitialized()) {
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
    public m0 newBuilderForType(e3 e3Var) {
        m0 m0Var = new m0(e3Var);
        m0Var.b = "";
        m0Var.c = "";
        m0Var.d = hq5.c;
        m0Var.e = GeneratedMessageV3.emptyIntList();
        m0Var.f = GeneratedMessageV3.emptyIntList();
        List list = Collections.EMPTY_LIST;
        m0Var.g = list;
        m0Var.f866i = list;
        m0Var.k = list;
        m0Var.m = list;
        m0Var.s = "";
        m0Var.k();
        return m0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$FileDescriptorProto();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public m0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new m0();
        }
        m0 m0Var = new m0();
        m0Var.l(this);
        return m0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(nVar, 1, this.name_);
        }
        if ((this.bitField0_ & 2) != 0) {
            GeneratedMessageV3.writeString(nVar, 2, this.package_);
        }
        int iF = 0;
        while (iF < this.dependency_.size()) {
            iF = y02.f(this.dependency_, iF, nVar, 3, iF, 1);
        }
        for (int i2 = 0; i2 < this.messageType_.size(); i2++) {
            nVar.N(4, this.messageType_.get(i2));
        }
        for (int i3 = 0; i3 < this.enumType_.size(); i3++) {
            nVar.N(5, this.enumType_.get(i3));
        }
        for (int i4 = 0; i4 < this.service_.size(); i4++) {
            nVar.N(6, this.service_.get(i4));
        }
        for (int i5 = 0; i5 < this.extension_.size(); i5++) {
            nVar.N(7, this.extension_.get(i5));
        }
        if ((this.bitField0_ & 4) != 0) {
            nVar.N(8, getOptions());
        }
        if ((this.bitField0_ & 8) != 0) {
            nVar.N(9, getSourceCodeInfo());
        }
        for (int i6 = 0; i6 < this.publicDependency_.size(); i6++) {
            nVar.L(10, ((vz4) this.publicDependency_).getInt(i6));
        }
        for (int i7 = 0; i7 < this.weakDependency_.size(); i7++) {
            nVar.L(11, ((vz4) this.weakDependency_).getInt(i7));
        }
        if ((this.bitField0_ & 16) != 0) {
            GeneratedMessageV3.writeString(nVar, 12, this.syntax_);
        }
        this.unknownFields.writeTo(nVar);
    }

    public ob8 getDependencyList() {
        return this.dependency_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$FileDescriptorProto mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$FileDescriptorProto parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static m0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$FileDescriptorProto) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static DescriptorProtos$FileDescriptorProto parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$FileDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public m0 newBuilderForType() {
        return newBuilder();
    }

    private DescriptorProtos$FileDescriptorProto(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$FileDescriptorProto() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        this.package_ = "";
        this.dependency_ = hq5.c;
        this.publicDependency_ = GeneratedMessageV3.emptyIntList();
        this.weakDependency_ = GeneratedMessageV3.emptyIntList();
        List list = Collections.EMPTY_LIST;
        this.messageType_ = list;
        this.enumType_ = list;
        this.service_ = list;
        this.extension_ = list;
        this.syntax_ = "";
    }
}

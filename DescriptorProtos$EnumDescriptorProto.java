package com.explorestack.protobuf;

import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.ob8;
import defpackage.of2;
import defpackage.pf2;
import defpackage.rf2;
import defpackage.tf2;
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
public final class DescriptorProtos$EnumDescriptorProto extends GeneratedMessageV3 implements z {
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    public static final int RESERVED_NAME_FIELD_NUMBER = 5;
    public static final int RESERVED_RANGE_FIELD_NUMBER = 4;
    public static final int VALUE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private DescriptorProtos$EnumOptions options_;
    private iq5 reservedName_;
    private List<EnumReservedRange> reservedRange_;
    private List<DescriptorProtos$EnumValueDescriptorProto> value_;
    private static final DescriptorProtos$EnumDescriptorProto DEFAULT_INSTANCE = new DescriptorProtos$EnumDescriptorProto();

    @Deprecated
    public static final il7 PARSER = new of2();

    private DescriptorProtos$EnumDescriptorProto(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                            this.bitField0_ = 1 | this.bitField0_;
                            this.name_ = byteStringM;
                        } else if (iF == 18) {
                            if ((i2 & 2) == 0) {
                                this.value_ = new ArrayList();
                                i2 |= 2;
                            }
                            this.value_.add((DescriptorProtos$EnumValueDescriptorProto) jVar.v(DescriptorProtos$EnumValueDescriptorProto.PARSER, a2Var));
                        } else if (iF == 26) {
                            a0 builder = (this.bitField0_ & 2) != 0 ? this.options_.toBuilder() : null;
                            DescriptorProtos$EnumOptions descriptorProtos$EnumOptions = (DescriptorProtos$EnumOptions) jVar.v(DescriptorProtos$EnumOptions.PARSER, a2Var);
                            this.options_ = descriptorProtos$EnumOptions;
                            if (builder != null) {
                                builder.q(descriptorProtos$EnumOptions);
                                this.options_ = builder.buildPartial();
                            }
                            this.bitField0_ |= 2;
                        } else if (iF == 34) {
                            if ((i2 & 8) == 0) {
                                this.reservedRange_ = new ArrayList();
                                i2 |= 8;
                            }
                            this.reservedRange_.add((EnumReservedRange) jVar.v(EnumReservedRange.PARSER, a2Var));
                        } else if (iF == 42) {
                            ByteString byteStringM2 = jVar.m();
                            if ((i2 & 16) == 0) {
                                this.reservedName_ = new hq5();
                                i2 |= 16;
                            }
                            this.reservedName_.a(byteStringM2);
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
                if ((i2 & 2) != 0) {
                    this.value_ = Collections.unmodifiableList(this.value_);
                }
                if ((i2 & 8) != 0) {
                    this.reservedRange_ = Collections.unmodifiableList(this.reservedRange_);
                }
                if ((i2 & 16) != 0) {
                    this.reservedName_ = this.reservedName_.getUnmodifiableView();
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i2 & 2) != 0) {
            this.value_ = Collections.unmodifiableList(this.value_);
        }
        if ((i2 & 8) != 0) {
            this.reservedRange_ = Collections.unmodifiableList(this.reservedRange_);
        }
        if ((i2 & 16) != 0) {
            this.reservedName_ = this.reservedName_.getUnmodifiableView();
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static DescriptorProtos$EnumDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.q;
    }

    public static w newBuilder(DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto) {
        w builder = DEFAULT_INSTANCE.toBuilder();
        builder.j(descriptorProtos$EnumDescriptorProto);
        return builder;
    }

    public static DescriptorProtos$EnumDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$EnumDescriptorProto)) {
            return super.equals(obj);
        }
        DescriptorProtos$EnumDescriptorProto descriptorProtos$EnumDescriptorProto = (DescriptorProtos$EnumDescriptorProto) obj;
        if (hasName() != descriptorProtos$EnumDescriptorProto.hasName()) {
            return false;
        }
        if ((!hasName() || getName().equals(descriptorProtos$EnumDescriptorProto.getName())) && getValueList().equals(descriptorProtos$EnumDescriptorProto.getValueList()) && hasOptions() == descriptorProtos$EnumDescriptorProto.hasOptions()) {
            return (!hasOptions() || getOptions().equals(descriptorProtos$EnumDescriptorProto.getOptions())) && getReservedRangeList().equals(descriptorProtos$EnumDescriptorProto.getReservedRangeList()) && getReservedNameList().equals(descriptorProtos$EnumDescriptorProto.getReservedNameList()) && this.unknownFields.equals(descriptorProtos$EnumDescriptorProto.unknownFields);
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

    public DescriptorProtos$EnumOptions getOptions() {
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptions = this.options_;
        return descriptorProtos$EnumOptions == null ? DescriptorProtos$EnumOptions.getDefaultInstance() : descriptorProtos$EnumOptions;
    }

    public rf2 getOptionsOrBuilder() {
        DescriptorProtos$EnumOptions descriptorProtos$EnumOptions = this.options_;
        return descriptorProtos$EnumOptions == null ? DescriptorProtos$EnumOptions.getDefaultInstance() : descriptorProtos$EnumOptions;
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

    public EnumReservedRange getReservedRange(int i2) {
        return this.reservedRange_.get(i2);
    }

    public int getReservedRangeCount() {
        return this.reservedRange_.size();
    }

    public List<EnumReservedRange> getReservedRangeList() {
        return this.reservedRange_;
    }

    public pf2 getReservedRangeOrBuilder(int i2) {
        return this.reservedRange_.get(i2);
    }

    public List<? extends pf2> getReservedRangeOrBuilderList() {
        return this.reservedRange_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        for (int i3 = 0; i3 < this.value_.size(); i3++) {
            iComputeStringSize += n.o(2, this.value_.get(i3));
        }
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += n.o(3, getOptions());
        }
        for (int i4 = 0; i4 < this.reservedRange_.size(); i4++) {
            iComputeStringSize += n.o(4, this.reservedRange_.get(i4));
        }
        int iE = 0;
        for (int i5 = 0; i5 < this.reservedName_.size(); i5++) {
            iE = y02.e(this.reservedName_, i5, iE);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + getReservedNameList().size() + iComputeStringSize + iE;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public DescriptorProtos$EnumValueDescriptorProto getValue(int i2) {
        return this.value_.get(i2);
    }

    public int getValueCount() {
        return this.value_.size();
    }

    public List<DescriptorProtos$EnumValueDescriptorProto> getValueList() {
        return this.value_;
    }

    public tf2 getValueOrBuilder(int i2) {
        return this.value_.get(i2);
    }

    public List<? extends tf2> getValueOrBuilderList() {
        return this.value_;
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
        if (getValueCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getValueList().hashCode();
        }
        if (hasOptions()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getOptions().hashCode();
        }
        if (getReservedRangeCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 4, 53) + getReservedRangeList().hashCode();
        }
        if (getReservedNameCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 5, 53) + getReservedNameList().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.r;
        t3Var.c(DescriptorProtos$EnumDescriptorProto.class, w.class);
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
        for (int i2 = 0; i2 < getValueCount(); i2++) {
            if (!getValue(i2).isInitialized()) {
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
    public w newBuilderForType(e3 e3Var) {
        w wVar = new w(e3Var);
        wVar.b = "";
        List list = Collections.EMPTY_LIST;
        wVar.c = list;
        wVar.g = list;
        wVar.f882i = hq5.c;
        wVar.i();
        return wVar;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$EnumDescriptorProto();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public w toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new w();
        }
        w wVar = new w();
        wVar.j(this);
        return wVar;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(nVar, 1, this.name_);
        }
        for (int i2 = 0; i2 < this.value_.size(); i2++) {
            nVar.N(2, this.value_.get(i2));
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.N(3, getOptions());
        }
        for (int i3 = 0; i3 < this.reservedRange_.size(); i3++) {
            nVar.N(4, this.reservedRange_.get(i3));
        }
        int iF = 0;
        while (iF < this.reservedName_.size()) {
            iF = y02.f(this.reservedName_, iF, nVar, 5, iF, 1);
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class EnumReservedRange extends GeneratedMessageV3 implements pf2 {
        public static final int END_FIELD_NUMBER = 2;
        public static final int START_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private int end_;
        private byte memoizedIsInitialized;
        private int start_;
        private static final EnumReservedRange DEFAULT_INSTANCE = new EnumReservedRange();

        @Deprecated
        public static final il7 PARSER = new x();

        private EnumReservedRange(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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

        public static EnumReservedRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return m1.s;
        }

        public static y newBuilder(EnumReservedRange enumReservedRange) {
            y builder = DEFAULT_INSTANCE.toBuilder();
            builder.f(enumReservedRange);
            return builder;
        }

        public static EnumReservedRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EnumReservedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EnumReservedRange parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (EnumReservedRange) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EnumReservedRange)) {
                return super.equals(obj);
            }
            EnumReservedRange enumReservedRange = (EnumReservedRange) obj;
            if (hasStart() != enumReservedRange.hasStart()) {
                return false;
            }
            if ((!hasStart() || getStart() == enumReservedRange.getStart()) && hasEnd() == enumReservedRange.hasEnd()) {
                return (!hasEnd() || getEnd() == enumReservedRange.getEnd()) && this.unknownFields.equals(enumReservedRange.unknownFields);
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
            t3 t3Var = m1.t;
            t3Var.c(EnumReservedRange.class, y.class);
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
        public y newBuilderForType(e3 e3Var) {
            return new y(e3Var);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Object newInstance(v64 v64Var) {
            return new EnumReservedRange();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public y toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new y(null);
            }
            y yVar = new y(null);
            yVar.f(this);
            return yVar;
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
        public EnumReservedRange mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public y newBuilderForType() {
            return newBuilder();
        }

        public static EnumReservedRange parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (EnumReservedRange) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static EnumReservedRange parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (EnumReservedRange) PARSER.parseFrom(byteBuffer, a2Var);
        }

        public static y newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static EnumReservedRange parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (EnumReservedRange) PARSER.parseFrom(byteString);
        }

        public static EnumReservedRange parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (EnumReservedRange) PARSER.parseFrom(byteString, a2Var);
        }

        public static EnumReservedRange parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (EnumReservedRange) PARSER.parseFrom(bArr);
        }

        public static EnumReservedRange parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (EnumReservedRange) PARSER.parseFrom(bArr, a2Var);
        }

        public static EnumReservedRange parseFrom(InputStream inputStream) throws IOException {
            return (EnumReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static EnumReservedRange parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (EnumReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static EnumReservedRange parseFrom(j jVar) throws IOException {
            return (EnumReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static EnumReservedRange parseFrom(j jVar, a2 a2Var) throws IOException {
            return (EnumReservedRange) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private EnumReservedRange(d3 d3Var) {
            super(d3Var);
            this.memoizedIsInitialized = (byte) -1;
        }

        private EnumReservedRange() {
            this.memoizedIsInitialized = (byte) -1;
        }
    }

    public ob8 getReservedNameList() {
        return this.reservedName_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$EnumDescriptorProto mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$EnumDescriptorProto parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static w newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$EnumDescriptorProto) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static DescriptorProtos$EnumDescriptorProto parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$EnumDescriptorProto) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public w newBuilderForType() {
        return newBuilder();
    }

    private DescriptorProtos$EnumDescriptorProto(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$EnumDescriptorProto() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        List list = Collections.EMPTY_LIST;
        this.value_ = list;
        this.reservedRange_ = list;
        this.reservedName_ = hq5.c;
    }
}

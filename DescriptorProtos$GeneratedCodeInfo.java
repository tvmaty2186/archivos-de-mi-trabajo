package com.explorestack.protobuf;

import defpackage.b45;
import defpackage.eg2;
import defpackage.fg2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.v64;
import defpackage.vz4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class DescriptorProtos$GeneratedCodeInfo extends GeneratedMessageV3 implements u0 {
    public static final int ANNOTATION_FIELD_NUMBER = 1;
    private static final DescriptorProtos$GeneratedCodeInfo DEFAULT_INSTANCE = new DescriptorProtos$GeneratedCodeInfo();

    @Deprecated
    public static final il7 PARSER = new eg2();
    private static final long serialVersionUID = 0;
    private List<Annotation> annotation_;
    private byte memoizedIsInitialized;

    private DescriptorProtos$GeneratedCodeInfo(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                if (!z2) {
                                    this.annotation_ = new ArrayList();
                                    z2 = true;
                                }
                                this.annotation_.add((Annotation) jVar.v(Annotation.PARSER, a2Var));
                            } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    }
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if (z2) {
                    this.annotation_ = Collections.unmodifiableList(this.annotation_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (z2) {
            this.annotation_ = Collections.unmodifiableList(this.annotation_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static DescriptorProtos$GeneratedCodeInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.Y;
    }

    public static t0 newBuilder(DescriptorProtos$GeneratedCodeInfo descriptorProtos$GeneratedCodeInfo) {
        t0 builder = DEFAULT_INSTANCE.toBuilder();
        builder.g(descriptorProtos$GeneratedCodeInfo);
        return builder;
    }

    public static DescriptorProtos$GeneratedCodeInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$GeneratedCodeInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$GeneratedCodeInfo) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$GeneratedCodeInfo)) {
            return super.equals(obj);
        }
        DescriptorProtos$GeneratedCodeInfo descriptorProtos$GeneratedCodeInfo = (DescriptorProtos$GeneratedCodeInfo) obj;
        return getAnnotationList().equals(descriptorProtos$GeneratedCodeInfo.getAnnotationList()) && this.unknownFields.equals(descriptorProtos$GeneratedCodeInfo.unknownFields);
    }

    public Annotation getAnnotation(int i2) {
        return this.annotation_.get(i2);
    }

    public int getAnnotationCount() {
        return this.annotation_.size();
    }

    public List<Annotation> getAnnotationList() {
        return this.annotation_;
    }

    public fg2 getAnnotationOrBuilder(int i2) {
        return this.annotation_.get(i2);
    }

    public List<? extends fg2> getAnnotationOrBuilderList() {
        return this.annotation_;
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
        int iO = 0;
        for (int i3 = 0; i3 < this.annotation_.size(); i3++) {
            iO += n.o(1, this.annotation_.get(i3));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getAnnotationCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getAnnotationList().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.Z;
        t3Var.c(DescriptorProtos$GeneratedCodeInfo.class, t0.class);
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
    public t0 newBuilderForType(e3 e3Var) {
        t0 t0Var = new t0(e3Var);
        t0Var.b = Collections.EMPTY_LIST;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            t0Var.f();
        }
        return t0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$GeneratedCodeInfo();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public t0 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new t0();
        }
        t0 t0Var = new t0();
        t0Var.g(this);
        return t0Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        for (int i2 = 0; i2 < this.annotation_.size(); i2++) {
            nVar.N(1, this.annotation_.get(i2));
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Annotation extends GeneratedMessageV3 implements fg2 {
        public static final int BEGIN_FIELD_NUMBER = 3;
        public static final int END_FIELD_NUMBER = 4;
        public static final int PATH_FIELD_NUMBER = 1;
        public static final int SOURCE_FILE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int begin_;
        private int bitField0_;
        private int end_;
        private byte memoizedIsInitialized;
        private int pathMemoizedSerializedSize;
        private b45 path_;
        private volatile Object sourceFile_;
        private static final Annotation DEFAULT_INSTANCE = new Annotation();

        @Deprecated
        public static final il7 PARSER = new r0();

        private Annotation(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            this();
            a2Var.getClass();
            i5 i5VarB = k5.b();
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                if (!z2) {
                                    this.path_ = GeneratedMessageV3.newIntList();
                                    z2 = true;
                                }
                                ((vz4) this.path_).addInt(jVar.t());
                            } else if (iF == 10) {
                                int iK = jVar.k(jVar.x());
                                if (!z2 && jVar.d() > 0) {
                                    this.path_ = GeneratedMessageV3.newIntList();
                                    z2 = true;
                                }
                                while (jVar.d() > 0) {
                                    ((vz4) this.path_).addInt(jVar.t());
                                }
                                jVar.j(iK);
                            } else if (iF == 18) {
                                ByteString byteStringM = jVar.m();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.sourceFile_ = byteStringM;
                            } else if (iF == 24) {
                                this.bitField0_ |= 2;
                                this.begin_ = jVar.t();
                            } else if (iF == 32) {
                                this.bitField0_ |= 4;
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
                    if (z2) {
                        ((defpackage.n2) this.path_).a = false;
                    }
                    this.unknownFields = i5VarB.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z2) {
                ((defpackage.n2) this.path_).a = false;
            }
            this.unknownFields = i5VarB.build();
            makeExtensionsImmutable();
        }

        public static Annotation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return m1.a0;
        }

        public static s0 newBuilder(Annotation annotation) {
            s0 builder = DEFAULT_INSTANCE.toBuilder();
            builder.f(annotation);
            return builder;
        }

        public static Annotation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Annotation) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Annotation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Annotation) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Annotation)) {
                return super.equals(obj);
            }
            Annotation annotation = (Annotation) obj;
            if (!getPathList().equals(annotation.getPathList()) || hasSourceFile() != annotation.hasSourceFile()) {
                return false;
            }
            if ((hasSourceFile() && !getSourceFile().equals(annotation.getSourceFile())) || hasBegin() != annotation.hasBegin()) {
                return false;
            }
            if ((!hasBegin() || getBegin() == annotation.getBegin()) && hasEnd() == annotation.hasEnd()) {
                return (!hasEnd() || getEnd() == annotation.getEnd()) && this.unknownFields.equals(annotation.unknownFields);
            }
            return false;
        }

        public int getBegin() {
            return this.begin_;
        }

        public int getEnd() {
            return this.end_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public il7 getParserForType() {
            return PARSER;
        }

        public int getPath(int i2) {
            return ((vz4) this.path_).getInt(i2);
        }

        public int getPathCount() {
            return this.path_.size();
        }

        public List<Integer> getPathList() {
            return this.path_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iM = 0;
            for (int i3 = 0; i3 < this.path_.size(); i3++) {
                iM += n.m(((vz4) this.path_).getInt(i3));
            }
            int iM2 = getPathList().isEmpty() ? iM : n.m(iM) + iM + 1;
            this.pathMemoizedSerializedSize = iM;
            if ((this.bitField0_ & 1) != 0) {
                iM2 += GeneratedMessageV3.computeStringSize(2, this.sourceFile_);
            }
            if ((this.bitField0_ & 2) != 0) {
                iM2 += n.l(3, this.begin_);
            }
            if ((this.bitField0_ & 4) != 0) {
                iM2 += n.l(4, this.end_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iM2;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public String getSourceFile() {
            Object obj = this.sourceFile_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.sourceFile_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getSourceFileBytes() {
            Object obj = this.sourceFile_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.sourceFile_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasBegin() {
            return (this.bitField0_ & 2) != 0;
        }

        public boolean hasEnd() {
            return (this.bitField0_ & 4) != 0;
        }

        public boolean hasSourceFile() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getPathCount() > 0) {
                iHashCode = k5c.b(iHashCode, 37, 1, 53) + getPathList().hashCode();
            }
            if (hasSourceFile()) {
                iHashCode = k5c.b(iHashCode, 37, 2, 53) + getSourceFile().hashCode();
            }
            if (hasBegin()) {
                iHashCode = k5c.b(iHashCode, 37, 3, 53) + getBegin();
            }
            if (hasEnd()) {
                iHashCode = k5c.b(iHashCode, 37, 4, 53) + getEnd();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = m1.b0;
            t3Var.c(Annotation.class, s0.class);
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
        public s0 newBuilderForType(e3 e3Var) {
            s0 s0Var = new s0(e3Var);
            s0Var.b = GeneratedMessageV3.emptyIntList();
            s0Var.c = "";
            return s0Var;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Object newInstance(v64 v64Var) {
            return new Annotation();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public s0 toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new s0();
            }
            s0 s0Var = new s0();
            s0Var.f(this);
            return s0Var;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
        public void writeTo(n nVar) throws IOException {
            getSerializedSize();
            if (getPathList().size() > 0) {
                nVar.V(10);
                nVar.V(this.pathMemoizedSerializedSize);
            }
            for (int i2 = 0; i2 < this.path_.size(); i2++) {
                nVar.M(((vz4) this.path_).getInt(i2));
            }
            if ((this.bitField0_ & 1) != 0) {
                GeneratedMessageV3.writeString(nVar, 2, this.sourceFile_);
            }
            if ((this.bitField0_ & 2) != 0) {
                nVar.L(3, this.begin_);
            }
            if ((this.bitField0_ & 4) != 0) {
                nVar.L(4, this.end_);
            }
            this.unknownFields.writeTo(nVar);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Annotation mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static Annotation parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Annotation) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Annotation parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Annotation) PARSER.parseFrom(byteBuffer, a2Var);
        }

        public static s0 newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Annotation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Annotation) PARSER.parseFrom(byteString);
        }

        public static Annotation parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Annotation) PARSER.parseFrom(byteString, a2Var);
        }

        public static Annotation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Annotation) PARSER.parseFrom(bArr);
        }

        public static Annotation parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Annotation) PARSER.parseFrom(bArr, a2Var);
        }

        public static Annotation parseFrom(InputStream inputStream) throws IOException {
            return (Annotation) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Annotation parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Annotation) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Annotation parseFrom(j jVar) throws IOException {
            return (Annotation) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public s0 newBuilderForType() {
            return newBuilder();
        }

        public static Annotation parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Annotation) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        private Annotation(d3 d3Var) {
            super(d3Var);
            this.pathMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Annotation() {
            this.pathMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.path_ = GeneratedMessageV3.emptyIntList();
            this.sourceFile_ = "";
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$GeneratedCodeInfo mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$GeneratedCodeInfo parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$GeneratedCodeInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$GeneratedCodeInfo) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static t0 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$GeneratedCodeInfo) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$GeneratedCodeInfo) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$GeneratedCodeInfo) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$GeneratedCodeInfo) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$GeneratedCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$GeneratedCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$GeneratedCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public t0 newBuilderForType() {
        return newBuilder();
    }

    public static DescriptorProtos$GeneratedCodeInfo parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$GeneratedCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private DescriptorProtos$GeneratedCodeInfo(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$GeneratedCodeInfo() {
        this.memoizedIsInitialized = (byte) -1;
        this.annotation_ = Collections.EMPTY_LIST;
    }
}

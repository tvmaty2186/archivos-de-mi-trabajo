package com.explorestack.protobuf;

import defpackage.b45;
import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.ob8;
import defpackage.tg2;
import defpackage.ug2;
import defpackage.v64;
import defpackage.vz4;
import defpackage.y02;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class DescriptorProtos$SourceCodeInfo extends GeneratedMessageV3 implements h1 {
    public static final int LOCATION_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private List<Location> location_;
    private byte memoizedIsInitialized;
    private static final DescriptorProtos$SourceCodeInfo DEFAULT_INSTANCE = new DescriptorProtos$SourceCodeInfo();

    @Deprecated
    public static final il7 PARSER = new tg2();

    private DescriptorProtos$SourceCodeInfo(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                                    this.location_ = new ArrayList();
                                    z2 = true;
                                }
                                this.location_.add((Location) jVar.v(Location.PARSER, a2Var));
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
                    this.location_ = Collections.unmodifiableList(this.location_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (z2) {
            this.location_ = Collections.unmodifiableList(this.location_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static DescriptorProtos$SourceCodeInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return m1.U;
    }

    public static e1 newBuilder(DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo) {
        e1 builder = DEFAULT_INSTANCE.toBuilder();
        builder.g(descriptorProtos$SourceCodeInfo);
        return builder;
    }

    public static DescriptorProtos$SourceCodeInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DescriptorProtos$SourceCodeInfo)) {
            return super.equals(obj);
        }
        DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo = (DescriptorProtos$SourceCodeInfo) obj;
        return getLocationList().equals(descriptorProtos$SourceCodeInfo.getLocationList()) && this.unknownFields.equals(descriptorProtos$SourceCodeInfo.unknownFields);
    }

    public Location getLocation(int i2) {
        return this.location_.get(i2);
    }

    public int getLocationCount() {
        return this.location_.size();
    }

    public List<Location> getLocationList() {
        return this.location_;
    }

    public ug2 getLocationOrBuilder(int i2) {
        return this.location_.get(i2);
    }

    public List<? extends ug2> getLocationOrBuilderList() {
        return this.location_;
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
        for (int i3 = 0; i3 < this.location_.size(); i3++) {
            iO += n.o(1, this.location_.get(i3));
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
        if (getLocationCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getLocationList().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.V;
        t3Var.c(DescriptorProtos$SourceCodeInfo.class, e1.class);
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
    public e1 newBuilderForType(e3 e3Var) {
        e1 e1Var = new e1(e3Var);
        e1Var.b = Collections.EMPTY_LIST;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            e1Var.f();
        }
        return e1Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new DescriptorProtos$SourceCodeInfo();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public e1 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new e1();
        }
        e1 e1Var = new e1();
        e1Var.g(this);
        return e1Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        for (int i2 = 0; i2 < this.location_.size(); i2++) {
            nVar.N(1, this.location_.get(i2));
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Location extends GeneratedMessageV3 implements ug2 {
        public static final int LEADING_COMMENTS_FIELD_NUMBER = 3;
        public static final int LEADING_DETACHED_COMMENTS_FIELD_NUMBER = 6;
        public static final int PATH_FIELD_NUMBER = 1;
        public static final int SPAN_FIELD_NUMBER = 2;
        public static final int TRAILING_COMMENTS_FIELD_NUMBER = 4;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile Object leadingComments_;
        private iq5 leadingDetachedComments_;
        private byte memoizedIsInitialized;
        private int pathMemoizedSerializedSize;
        private b45 path_;
        private int spanMemoizedSerializedSize;
        private b45 span_;
        private volatile Object trailingComments_;
        private static final Location DEFAULT_INSTANCE = new Location();

        @Deprecated
        public static final il7 PARSER = new f1();

        private Location(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                            if (iF == 8) {
                                if ((i2 & 1) == 0) {
                                    this.path_ = GeneratedMessageV3.newIntList();
                                    i2 |= 1;
                                }
                                ((vz4) this.path_).addInt(jVar.t());
                            } else if (iF == 10) {
                                int iK = jVar.k(jVar.x());
                                if ((i2 & 1) == 0 && jVar.d() > 0) {
                                    this.path_ = GeneratedMessageV3.newIntList();
                                    i2 |= 1;
                                }
                                while (jVar.d() > 0) {
                                    ((vz4) this.path_).addInt(jVar.t());
                                }
                                jVar.j(iK);
                            } else if (iF == 16) {
                                if ((i2 & 2) == 0) {
                                    this.span_ = GeneratedMessageV3.newIntList();
                                    i2 |= 2;
                                }
                                ((vz4) this.span_).addInt(jVar.t());
                            } else if (iF == 18) {
                                int iK2 = jVar.k(jVar.x());
                                if ((i2 & 2) == 0 && jVar.d() > 0) {
                                    this.span_ = GeneratedMessageV3.newIntList();
                                    i2 |= 2;
                                }
                                while (jVar.d() > 0) {
                                    ((vz4) this.span_).addInt(jVar.t());
                                }
                                jVar.j(iK2);
                            } else if (iF == 26) {
                                ByteString byteStringM = jVar.m();
                                this.bitField0_ = 1 | this.bitField0_;
                                this.leadingComments_ = byteStringM;
                            } else if (iF == 34) {
                                ByteString byteStringM2 = jVar.m();
                                this.bitField0_ |= 2;
                                this.trailingComments_ = byteStringM2;
                            } else if (iF == 50) {
                                ByteString byteStringM3 = jVar.m();
                                if ((i2 & 16) == 0) {
                                    this.leadingDetachedComments_ = new hq5();
                                    i2 |= 16;
                                }
                                this.leadingDetachedComments_.a(byteStringM3);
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
                        ((defpackage.n2) this.path_).a = false;
                    }
                    if ((i2 & 2) != 0) {
                        ((defpackage.n2) this.span_).a = false;
                    }
                    if ((i2 & 16) != 0) {
                        this.leadingDetachedComments_ = this.leadingDetachedComments_.getUnmodifiableView();
                    }
                    this.unknownFields = i5VarB.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if ((i2 & 1) != 0) {
                ((defpackage.n2) this.path_).a = false;
            }
            if ((i2 & 2) != 0) {
                ((defpackage.n2) this.span_).a = false;
            }
            if ((i2 & 16) != 0) {
                this.leadingDetachedComments_ = this.leadingDetachedComments_.getUnmodifiableView();
            }
            this.unknownFields = i5VarB.build();
            makeExtensionsImmutable();
        }

        public static Location getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return m1.W;
        }

        public static g1 newBuilder(Location location) {
            g1 builder = DEFAULT_INSTANCE.toBuilder();
            builder.f(location);
            return builder;
        }

        public static Location parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Location) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Location parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Location) PARSER.parseFrom(byteBuffer);
        }

        public static il7 parser() {
            return PARSER;
        }

        @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Location)) {
                return super.equals(obj);
            }
            Location location = (Location) obj;
            if (!getPathList().equals(location.getPathList()) || !getSpanList().equals(location.getSpanList()) || hasLeadingComments() != location.hasLeadingComments()) {
                return false;
            }
            if ((!hasLeadingComments() || getLeadingComments().equals(location.getLeadingComments())) && hasTrailingComments() == location.hasTrailingComments()) {
                return (!hasTrailingComments() || getTrailingComments().equals(location.getTrailingComments())) && getLeadingDetachedCommentsList().equals(location.getLeadingDetachedCommentsList()) && this.unknownFields.equals(location.unknownFields);
            }
            return false;
        }

        public String getLeadingComments() {
            Object obj = this.leadingComments_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.leadingComments_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getLeadingCommentsBytes() {
            Object obj = this.leadingComments_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.leadingComments_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        public String getLeadingDetachedComments(int i2) {
            return (String) this.leadingDetachedComments_.get(i2);
        }

        public ByteString getLeadingDetachedCommentsBytes(int i2) {
            return this.leadingDetachedComments_.getByteString(i2);
        }

        public int getLeadingDetachedCommentsCount() {
            return this.leadingDetachedComments_.size();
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
            int iM3 = 0;
            for (int i4 = 0; i4 < this.span_.size(); i4++) {
                iM3 += n.m(((vz4) this.span_).getInt(i4));
            }
            int iComputeStringSize = iM2 + iM3;
            if (!getSpanList().isEmpty()) {
                iComputeStringSize = iComputeStringSize + 1 + n.m(iM3);
            }
            this.spanMemoizedSerializedSize = iM3;
            if ((this.bitField0_ & 1) != 0) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.leadingComments_);
            }
            if ((this.bitField0_ & 2) != 0) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.trailingComments_);
            }
            int iE = 0;
            for (int i5 = 0; i5 < this.leadingDetachedComments_.size(); i5++) {
                iE = y02.e(this.leadingDetachedComments_, i5, iE);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + getLeadingDetachedCommentsList().size() + iComputeStringSize + iE;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public int getSpan(int i2) {
            return ((vz4) this.span_).getInt(i2);
        }

        public int getSpanCount() {
            return this.span_.size();
        }

        public List<Integer> getSpanList() {
            return this.span_;
        }

        public String getTrailingComments() {
            Object obj = this.trailingComments_;
            if (obj instanceof String) {
                return (String) obj;
            }
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.trailingComments_ = stringUtf8;
            }
            return stringUtf8;
        }

        public ByteString getTrailingCommentsBytes() {
            Object obj = this.trailingComments_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.trailingComments_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public final k5 getUnknownFields() {
            return this.unknownFields;
        }

        public boolean hasLeadingComments() {
            return (this.bitField0_ & 1) != 0;
        }

        public boolean hasTrailingComments() {
            return (this.bitField0_ & 2) != 0;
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
            if (getSpanCount() > 0) {
                iHashCode = k5c.b(iHashCode, 37, 2, 53) + getSpanList().hashCode();
            }
            if (hasLeadingComments()) {
                iHashCode = k5c.b(iHashCode, 37, 3, 53) + getLeadingComments().hashCode();
            }
            if (hasTrailingComments()) {
                iHashCode = k5c.b(iHashCode, 37, 4, 53) + getTrailingComments().hashCode();
            }
            if (getLeadingDetachedCommentsCount() > 0) {
                iHashCode = k5c.b(iHashCode, 37, 6, 53) + getLeadingDetachedCommentsList().hashCode();
            }
            int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = m1.X;
            t3Var.c(Location.class, g1.class);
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
        public g1 newBuilderForType(e3 e3Var) {
            g1 g1Var = new g1(e3Var);
            g1Var.b = GeneratedMessageV3.emptyIntList();
            g1Var.c = GeneratedMessageV3.emptyIntList();
            g1Var.d = "";
            g1Var.e = "";
            g1Var.f = hq5.c;
            return g1Var;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Object newInstance(v64 v64Var) {
            return new Location();
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public g1 toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new g1();
            }
            g1 g1Var = new g1();
            g1Var.f(this);
            return g1Var;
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
            if (getSpanList().size() > 0) {
                nVar.V(18);
                nVar.V(this.spanMemoizedSerializedSize);
            }
            for (int i3 = 0; i3 < this.span_.size(); i3++) {
                nVar.M(((vz4) this.span_).getInt(i3));
            }
            if ((this.bitField0_ & 1) != 0) {
                GeneratedMessageV3.writeString(nVar, 3, this.leadingComments_);
            }
            if ((this.bitField0_ & 2) != 0) {
                GeneratedMessageV3.writeString(nVar, 4, this.trailingComments_);
            }
            int iF = 0;
            while (iF < this.leadingDetachedComments_.size()) {
                iF = y02.f(this.leadingDetachedComments_, iF, nVar, 6, iF, 1);
            }
            this.unknownFields.writeTo(nVar);
        }

        public ob8 getLeadingDetachedCommentsList() {
            return this.leadingDetachedComments_;
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Location mo387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        public static Location parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Location) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
        }

        public static Location parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
            return (Location) PARSER.parseFrom(byteBuffer, a2Var);
        }

        public static g1 newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Location parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Location) PARSER.parseFrom(byteString);
        }

        public static Location parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
            return (Location) PARSER.parseFrom(byteString, a2Var);
        }

        public static Location parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Location) PARSER.parseFrom(bArr);
        }

        public static Location parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
            return (Location) PARSER.parseFrom(bArr, a2Var);
        }

        public static Location parseFrom(InputStream inputStream) throws IOException {
            return (Location) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Location parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
            return (Location) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
        }

        public static Location parseFrom(j jVar) throws IOException {
            return (Location) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
        }

        public static Location parseFrom(j jVar, a2 a2Var) throws IOException {
            return (Location) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
        }

        @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
        public g1 newBuilderForType() {
            return newBuilder();
        }

        private Location(d3 d3Var) {
            super(d3Var);
            this.pathMemoizedSerializedSize = -1;
            this.spanMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Location() {
            this.pathMemoizedSerializedSize = -1;
            this.spanMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.path_ = GeneratedMessageV3.emptyIntList();
            this.span_ = GeneratedMessageV3.emptyIntList();
            this.leadingComments_ = "";
            this.trailingComments_ = "";
            this.leadingDetachedComments_ = hq5.c;
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public DescriptorProtos$SourceCodeInfo mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static DescriptorProtos$SourceCodeInfo parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static e1 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) PARSER.parseFrom(byteString);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) PARSER.parseFrom(byteString, a2Var);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) PARSER.parseFrom(bArr);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (DescriptorProtos$SourceCodeInfo) PARSER.parseFrom(bArr, a2Var);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(InputStream inputStream) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(j jVar) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public e1 newBuilderForType() {
        return newBuilder();
    }

    public static DescriptorProtos$SourceCodeInfo parseFrom(j jVar, a2 a2Var) throws IOException {
        return (DescriptorProtos$SourceCodeInfo) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private DescriptorProtos$SourceCodeInfo(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DescriptorProtos$SourceCodeInfo() {
        this.memoizedIsInitialized = (byte) -1;
        this.location_ = Collections.EMPTY_LIST;
    }
}

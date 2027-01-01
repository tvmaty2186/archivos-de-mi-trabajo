package com.explorestack.protobuf;

import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.ob8;
import defpackage.v64;
import defpackage.y02;
import defpackage.zk3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class FieldMask extends GeneratedMessageV3 implements MessageOrBuilder {
    private static final FieldMask DEFAULT_INSTANCE = new FieldMask();
    private static final il7 PARSER = new zk3();
    public static final int PATHS_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private iq5 paths_;

    private FieldMask(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                                String strE = jVar.E();
                                if (!z2) {
                                    this.paths_ = new hq5();
                                    z2 = true;
                                }
                                this.paths_.add(strE);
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
                    this.paths_ = this.paths_.getUnmodifiableView();
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (z2) {
            this.paths_ = this.paths_.getUnmodifiableView();
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static FieldMask getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return h2.a;
    }

    public static g2 newBuilder(FieldMask fieldMask) {
        g2 builder = DEFAULT_INSTANCE.toBuilder();
        builder.d(fieldMask);
        return builder;
    }

    public static FieldMask parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FieldMask) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static FieldMask parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FieldMask) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FieldMask)) {
            return super.equals(obj);
        }
        FieldMask fieldMask = (FieldMask) obj;
        return getPathsList().equals(fieldMask.getPathsList()) && this.unknownFields.equals(fieldMask.unknownFields);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    public String getPaths(int i2) {
        return (String) this.paths_.get(i2);
    }

    public ByteString getPathsBytes(int i2) {
        return this.paths_.getByteString(i2);
    }

    public int getPathsCount() {
        return this.paths_.size();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iE = 0;
        for (int i3 = 0; i3 < this.paths_.size(); i3++) {
            iE = y02.e(this.paths_, i3, iE);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + getPathsList().size() + iE;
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
        if (getPathsCount() > 0) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getPathsList().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = h2.b;
        t3Var.c(FieldMask.class, g2.class);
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
    public g2 newBuilderForType(e3 e3Var) {
        g2 g2Var = new g2(e3Var);
        g2Var.b = hq5.c;
        return g2Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new FieldMask();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public g2 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new g2();
        }
        g2 g2Var = new g2();
        g2Var.d(this);
        return g2Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        int iF = 0;
        while (iF < this.paths_.size()) {
            iF = y02.f(this.paths_, iF, nVar, 1, iF, 1);
        }
        this.unknownFields.writeTo(nVar);
    }

    public ob8 getPathsList() {
        return this.paths_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public FieldMask mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static FieldMask parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (FieldMask) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static FieldMask parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (FieldMask) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static g2 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static FieldMask parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FieldMask) PARSER.parseFrom(byteString);
    }

    public static FieldMask parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (FieldMask) PARSER.parseFrom(byteString, a2Var);
    }

    public static FieldMask parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FieldMask) PARSER.parseFrom(bArr);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public g2 newBuilderForType() {
        return newBuilder();
    }

    public static FieldMask parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (FieldMask) PARSER.parseFrom(bArr, a2Var);
    }

    public static FieldMask parseFrom(InputStream inputStream) throws IOException {
        return (FieldMask) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static FieldMask parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (FieldMask) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static FieldMask parseFrom(j jVar) throws IOException {
        return (FieldMask) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static FieldMask parseFrom(j jVar, a2 a2Var) throws IOException {
        return (FieldMask) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    public /* synthetic */ FieldMask(d3 d3Var, zk3 zk3Var) {
        this(d3Var);
    }

    private FieldMask(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private FieldMask() {
        this.memoizedIsInitialized = (byte) -1;
        this.paths_ = hq5.c;
    }

    public /* synthetic */ FieldMask(j jVar, a2 a2Var, zk3 zk3Var) throws InvalidProtocolBufferException {
        this(jVar, a2Var);
    }
}

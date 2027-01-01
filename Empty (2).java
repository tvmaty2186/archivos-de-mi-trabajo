package com.explorestack.protobuf;

import defpackage.e83;
import defpackage.il7;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class Empty extends GeneratedMessageV3 implements MessageOrBuilder {
    private static final Empty DEFAULT_INSTANCE = new Empty();
    private static final il7 PARSER = new e83();
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;

    private Empty(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF == 0 || !parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                        z = true;
                    }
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

    public static Empty getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return t1.a;
    }

    public static s1 newBuilder(Empty empty) {
        s1 builder = DEFAULT_INSTANCE.toBuilder();
        builder.c(empty);
        return builder;
    }

    public static Empty parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Empty) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Empty parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Empty) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Empty) {
            return this.unknownFields.equals(((Empty) obj).unknownFields);
        }
        return super.equals(obj);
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
        int serializedSize = this.unknownFields.getSerializedSize();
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
        int iHashCode = this.unknownFields.a.hashCode() + ((getDescriptor().hashCode() + 779) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = t1.b;
        t3Var.c(Empty.class, s1.class);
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
    public s1 newBuilderForType(e3 e3Var) {
        return new s1(e3Var);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new Empty();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public s1 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new s1(null);
        }
        s1 s1Var = new s1(null);
        s1Var.c(this);
        return s1Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Empty mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public s1 newBuilderForType() {
        return newBuilder();
    }

    public static Empty parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Empty) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Empty parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Empty) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static s1 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Empty parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Empty) PARSER.parseFrom(byteString);
    }

    public static Empty parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Empty) PARSER.parseFrom(byteString, a2Var);
    }

    public static Empty parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Empty) PARSER.parseFrom(bArr);
    }

    public static Empty parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Empty) PARSER.parseFrom(bArr, a2Var);
    }

    public static Empty parseFrom(InputStream inputStream) throws IOException {
        return (Empty) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Empty parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Empty) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Empty parseFrom(j jVar) throws IOException {
        return (Empty) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Empty parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Empty) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    public /* synthetic */ Empty(d3 d3Var, e83 e83Var) {
        this(d3Var);
    }

    private Empty(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Empty() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public /* synthetic */ Empty(j jVar, a2 a2Var, e83 e83Var) throws InvalidProtocolBufferException {
        this(jVar, a2Var);
    }
}

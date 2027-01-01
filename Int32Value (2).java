package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.sz4;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class Int32Value extends GeneratedMessageV3 implements MessageOrBuilder {
    private static final Int32Value DEFAULT_INSTANCE = new Int32Value();
    private static final il7 PARSER = new sz4();
    public static final int VALUE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private int value_;

    private Int32Value(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        while (!z) {
            try {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                this.value_ = jVar.t();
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
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static Int32Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return q5.f877i;
    }

    public static u3 newBuilder(Int32Value int32Value) {
        u3 builder = DEFAULT_INSTANCE.toBuilder();
        builder.c(int32Value);
        return builder;
    }

    public static Int32Value of(int i2) {
        u3 u3VarNewBuilder = newBuilder();
        u3VarNewBuilder.a = i2;
        u3VarNewBuilder.onChanged();
        Int32Value int32Value = new Int32Value(u3VarNewBuilder, (sz4) null);
        int32Value.value_ = u3VarNewBuilder.a;
        u3VarNewBuilder.onBuilt();
        if (int32Value.isInitialized()) {
            return int32Value;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) int32Value);
    }

    public static Int32Value parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Int32Value) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Int32Value parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Int32Value) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Int32Value)) {
            return super.equals(obj);
        }
        Int32Value int32Value = (Int32Value) obj;
        return getValue() == int32Value.getValue() && this.unknownFields.equals(int32Value.unknownFields);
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
        int i3 = this.value_;
        int serializedSize = this.unknownFields.getSerializedSize() + (i3 != 0 ? n.l(1, i3) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public int getValue() {
        return this.value_;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unknownFields.a.hashCode() + ((getValue() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = q5.j;
        t3Var.c(Int32Value.class, u3.class);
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
    public u3 newBuilderForType(e3 e3Var) {
        return new u3(e3Var);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new Int32Value();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public u3 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new u3(null);
        }
        u3 u3Var = new u3(null);
        u3Var.c(this);
        return u3Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        int i2 = this.value_;
        if (i2 != 0) {
            nVar.L(1, i2);
        }
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Int32Value mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public u3 newBuilderForType() {
        return newBuilder();
    }

    public static Int32Value parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Int32Value) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Int32Value parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Int32Value) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static u3 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Int32Value parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Int32Value) PARSER.parseFrom(byteString);
    }

    public static Int32Value parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Int32Value) PARSER.parseFrom(byteString, a2Var);
    }

    public static Int32Value parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Int32Value) PARSER.parseFrom(bArr);
    }

    public static Int32Value parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Int32Value) PARSER.parseFrom(bArr, a2Var);
    }

    public static Int32Value parseFrom(InputStream inputStream) throws IOException {
        return (Int32Value) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Int32Value parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Int32Value) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Int32Value parseFrom(j jVar) throws IOException {
        return (Int32Value) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Int32Value parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Int32Value) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    public /* synthetic */ Int32Value(d3 d3Var, sz4 sz4Var) {
        this(d3Var);
    }

    private Int32Value(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Int32Value() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public /* synthetic */ Int32Value(j jVar, a2 a2Var, sz4 sz4Var) throws InvalidProtocolBufferException {
        this(jVar, a2Var);
    }
}

package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.tz4;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class Int64Value extends GeneratedMessageV3 implements MessageOrBuilder {
    private static final Int64Value DEFAULT_INSTANCE = new Int64Value();
    private static final il7 PARSER = new tz4();
    public static final int VALUE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private long value_;

    private Int64Value(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                                this.value_ = jVar.u();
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

    public static Int64Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return q5.e;
    }

    public static v3 newBuilder(Int64Value int64Value) {
        v3 builder = DEFAULT_INSTANCE.toBuilder();
        builder.c(int64Value);
        return builder;
    }

    public static Int64Value of(long j) {
        v3 v3VarNewBuilder = newBuilder();
        v3VarNewBuilder.a = j;
        v3VarNewBuilder.onChanged();
        Int64Value int64Value = new Int64Value(v3VarNewBuilder, (tz4) null);
        int64Value.value_ = v3VarNewBuilder.a;
        v3VarNewBuilder.onBuilt();
        if (int64Value.isInitialized()) {
            return int64Value;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) int64Value);
    }

    public static Int64Value parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Int64Value) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Int64Value parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Int64Value) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Int64Value)) {
            return super.equals(obj);
        }
        Int64Value int64Value = (Int64Value) obj;
        return getValue() == int64Value.getValue() && this.unknownFields.equals(int64Value.unknownFields);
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
        long j = this.value_;
        int serializedSize = this.unknownFields.getSerializedSize() + (j != 0 ? n.n(1, j) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public long getValue() {
        return this.value_;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unknownFields.a.hashCode() + ((w3.d(getValue()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = q5.f;
        t3Var.c(Int64Value.class, v3.class);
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
    public v3 newBuilderForType(e3 e3Var) {
        return new v3(e3Var);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new Int64Value();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public v3 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new v3(null);
        }
        v3 v3Var = new v3(null);
        v3Var.c(this);
        return v3Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        long j = this.value_;
        if (j != 0) {
            nVar.W(1, j);
        }
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Int64Value mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public v3 newBuilderForType() {
        return newBuilder();
    }

    public static Int64Value parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Int64Value) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Int64Value parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Int64Value) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static v3 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Int64Value parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Int64Value) PARSER.parseFrom(byteString);
    }

    public static Int64Value parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Int64Value) PARSER.parseFrom(byteString, a2Var);
    }

    public static Int64Value parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Int64Value) PARSER.parseFrom(bArr);
    }

    public static Int64Value parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Int64Value) PARSER.parseFrom(bArr, a2Var);
    }

    public static Int64Value parseFrom(InputStream inputStream) throws IOException {
        return (Int64Value) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Int64Value parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Int64Value) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Int64Value parseFrom(j jVar) throws IOException {
        return (Int64Value) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Int64Value parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Int64Value) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    public /* synthetic */ Int64Value(d3 d3Var, tz4 tz4Var) {
        this(d3Var);
    }

    private Int64Value(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Int64Value() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public /* synthetic */ Int64Value(j jVar, a2 a2Var, tz4 tz4Var) throws InvalidProtocolBufferException {
        this(jVar, a2Var);
    }
}

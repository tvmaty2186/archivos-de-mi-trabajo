package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.tq3;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class FloatValue extends GeneratedMessageV3 implements MessageOrBuilder {
    private static final FloatValue DEFAULT_INSTANCE = new FloatValue();
    private static final il7 PARSER = new tq3();
    public static final int VALUE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private float value_;

    private FloatValue(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                            if (iF == 13) {
                                this.value_ = jVar.r();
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

    public static FloatValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return q5.c;
    }

    public static n2 newBuilder(FloatValue floatValue) {
        n2 builder = DEFAULT_INSTANCE.toBuilder();
        builder.c(floatValue);
        return builder;
    }

    public static FloatValue of(float f) {
        n2 n2VarNewBuilder = newBuilder();
        n2VarNewBuilder.a = f;
        n2VarNewBuilder.onChanged();
        FloatValue floatValue = new FloatValue(n2VarNewBuilder, (tq3) null);
        floatValue.value_ = n2VarNewBuilder.a;
        n2VarNewBuilder.onBuilt();
        if (floatValue.isInitialized()) {
            return floatValue;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) floatValue);
    }

    public static FloatValue parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FloatValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static FloatValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FloatValue) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FloatValue)) {
            return super.equals(obj);
        }
        FloatValue floatValue = (FloatValue) obj;
        return Float.floatToIntBits(getValue()) == Float.floatToIntBits(floatValue.getValue()) && this.unknownFields.equals(floatValue.unknownFields);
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
        int serializedSize = this.unknownFields.getSerializedSize() + (this.value_ != 0.0f ? n.j(1) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public float getValue() {
        return this.value_;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unknownFields.a.hashCode() + ((Float.floatToIntBits(getValue()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = q5.d;
        t3Var.c(FloatValue.class, n2.class);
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
    public n2 newBuilderForType(e3 e3Var) {
        return new n2(e3Var);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new FloatValue();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public n2 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new n2(null);
        }
        n2 n2Var = new n2(null);
        n2Var.c(this);
        return n2Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        float f = this.value_;
        if (f != 0.0f) {
            nVar.K(1, f);
        }
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public FloatValue mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public n2 newBuilderForType() {
        return newBuilder();
    }

    public static FloatValue parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (FloatValue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static FloatValue parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (FloatValue) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static n2 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static FloatValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FloatValue) PARSER.parseFrom(byteString);
    }

    public static FloatValue parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (FloatValue) PARSER.parseFrom(byteString, a2Var);
    }

    public static FloatValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FloatValue) PARSER.parseFrom(bArr);
    }

    public static FloatValue parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (FloatValue) PARSER.parseFrom(bArr, a2Var);
    }

    public static FloatValue parseFrom(InputStream inputStream) throws IOException {
        return (FloatValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static FloatValue parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (FloatValue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static FloatValue parseFrom(j jVar) throws IOException {
        return (FloatValue) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static FloatValue parseFrom(j jVar, a2 a2Var) throws IOException {
        return (FloatValue) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    public /* synthetic */ FloatValue(d3 d3Var, tq3 tq3Var) {
        this(d3Var);
    }

    private FloatValue(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private FloatValue() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public /* synthetic */ FloatValue(j jVar, a2 a2Var, tq3 tq3Var) throws InvalidProtocolBufferException {
        this(jVar, a2Var);
    }
}

package com.explorestack.protobuf;

import defpackage.b33;
import defpackage.il7;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class Duration extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final int NANOS_FIELD_NUMBER = 2;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private int nanos_;
    private long seconds_;
    private static final Duration DEFAULT_INSTANCE = new Duration();
    private static final il7 PARSER = new b33();

    private Duration(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                            this.seconds_ = jVar.u();
                        } else if (iF == 16) {
                            this.nanos_ = jVar.t();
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

    public static Duration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return o1.a;
    }

    public static n1 newBuilder(Duration duration) {
        n1 builder = DEFAULT_INSTANCE.toBuilder();
        builder.d(duration);
        return builder;
    }

    public static Duration parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Duration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Duration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Duration) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return super.equals(obj);
        }
        Duration duration = (Duration) obj;
        return getSeconds() == duration.getSeconds() && getNanos() == duration.getNanos() && this.unknownFields.equals(duration.unknownFields);
    }

    public int getNanos() {
        return this.nanos_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    public long getSeconds() {
        return this.seconds_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        long j = this.seconds_;
        int iN = j != 0 ? n.n(1, j) : 0;
        int i3 = this.nanos_;
        if (i3 != 0) {
            iN += n.l(2, i3);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iN;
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
        int iHashCode = this.unknownFields.a.hashCode() + ((getNanos() + ((((w3.d(getSeconds()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = o1.b;
        t3Var.c(Duration.class, n1.class);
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
    public n1 newBuilderForType(e3 e3Var) {
        return new n1(e3Var);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new Duration();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public n1 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new n1(null);
        }
        n1 n1Var = new n1(null);
        n1Var.d(this);
        return n1Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        long j = this.seconds_;
        if (j != 0) {
            nVar.W(1, j);
        }
        int i2 = this.nanos_;
        if (i2 != 0) {
            nVar.L(2, i2);
        }
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Duration mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public n1 newBuilderForType() {
        return newBuilder();
    }

    public static Duration parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Duration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Duration parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Duration) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static n1 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Duration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Duration) PARSER.parseFrom(byteString);
    }

    public static Duration parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Duration) PARSER.parseFrom(byteString, a2Var);
    }

    public static Duration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Duration) PARSER.parseFrom(bArr);
    }

    public static Duration parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Duration) PARSER.parseFrom(bArr, a2Var);
    }

    public static Duration parseFrom(InputStream inputStream) throws IOException {
        return (Duration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Duration parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Duration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Duration parseFrom(j jVar) throws IOException {
        return (Duration) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Duration parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Duration) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    public /* synthetic */ Duration(d3 d3Var, b33 b33Var) {
        this(d3Var);
    }

    private Duration(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Duration() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public /* synthetic */ Duration(j jVar, a2 a2Var, b33 b33Var) throws InvalidProtocolBufferException {
        this(jVar, a2Var);
    }
}

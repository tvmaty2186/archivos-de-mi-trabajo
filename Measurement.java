package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import defpackage.g2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Measurement extends GeneratedMessageV3 implements MeasurementOrBuilder {
    public static final int COUNT_FIELD_NUMBER = 1;
    public static final int FAILURE_TIMEOUT_MS_FIELD_NUMBER = 4;
    public static final int INTERVAL_MS_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int count_;
    private int failureTimeoutMs_;
    private int intervalMs_;
    private byte memoizedIsInitialized;
    private static final Measurement DEFAULT_INSTANCE = new Measurement();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.Measurement.1
        @Override // defpackage.il7
        public Measurement parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new Measurement(jVar, a2Var);
        }
    };

    private Measurement(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                            this.count_ = jVar.G();
                        } else if (iF == 16) {
                            this.intervalMs_ = jVar.G();
                        } else if (iF == 32) {
                            this.bitField0_ |= 1;
                            this.failureTimeoutMs_ = jVar.G();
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

    public static Measurement getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_Measurement_descriptor;
    }

    public static Builder newBuilder(Measurement measurement) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(measurement);
    }

    public static Measurement parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Measurement) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Measurement parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Measurement) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Measurement)) {
            return super.equals(obj);
        }
        Measurement measurement = (Measurement) obj;
        if (getCount() == measurement.getCount() && getIntervalMs() == measurement.getIntervalMs() && hasFailureTimeoutMs() == measurement.hasFailureTimeoutMs()) {
            return (!hasFailureTimeoutMs() || getFailureTimeoutMs() == measurement.getFailureTimeoutMs()) && this.unknownFields.equals(measurement.unknownFields);
        }
        return false;
    }

    @Override // io.bidmachine.protobuf.sdk.MeasurementOrBuilder
    public int getCount() {
        return this.count_;
    }

    @Override // io.bidmachine.protobuf.sdk.MeasurementOrBuilder
    public int getFailureTimeoutMs() {
        return this.failureTimeoutMs_;
    }

    @Override // io.bidmachine.protobuf.sdk.MeasurementOrBuilder
    public int getIntervalMs() {
        return this.intervalMs_;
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
        int i3 = this.count_;
        int iU = i3 != 0 ? n.u(1, i3) : 0;
        int i4 = this.intervalMs_;
        if (i4 != 0) {
            iU += n.u(2, i4);
        }
        if ((1 & this.bitField0_) != 0) {
            iU += n.u(4, this.failureTimeoutMs_);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iU;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.sdk.MeasurementOrBuilder
    public boolean hasFailureTimeoutMs() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int intervalMs = getIntervalMs() + ((((getCount() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53);
        if (hasFailureTimeoutMs()) {
            intervalMs = k5c.b(intervalMs, 37, 4, 53) + getFailureTimeoutMs();
        }
        int iHashCode = this.unknownFields.a.hashCode() + (intervalMs * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_Measurement_fieldAccessorTable;
        t3Var.c(Measurement.class, Builder.class);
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
    public Builder newBuilderForType(e3 e3Var) {
        return new Builder(e3Var);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new Measurement();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        int i2 = this.count_;
        if (i2 != 0) {
            nVar.U(1, i2);
        }
        int i3 = this.intervalMs_;
        if (i3 != 0) {
            nVar.U(2, i3);
        }
        if ((this.bitField0_ & 1) != 0) {
            nVar.U(4, this.failureTimeoutMs_);
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements MeasurementOrBuilder {
        private int bitField0_;
        private int count_;
        private int failureTimeoutMs_;
        private int intervalMs_;

        private Builder() {
            super(null);
            maybeForceBuilderInitialization();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_Measurement_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Measurement build() {
            Measurement measurementBuildPartial = buildPartial();
            if (measurementBuildPartial.isInitialized()) {
                return measurementBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) measurementBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Measurement buildPartial() {
            Measurement measurement = new Measurement(this);
            int i2 = this.bitField0_;
            measurement.count_ = this.count_;
            measurement.intervalMs_ = this.intervalMs_;
            int i3 = 1;
            if ((i2 & 1) != 0) {
                measurement.failureTimeoutMs_ = this.failureTimeoutMs_;
            } else {
                i3 = 0;
            }
            measurement.bitField0_ = i3;
            onBuilt();
            return measurement;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.count_ = 0;
            this.intervalMs_ = 0;
            this.failureTimeoutMs_ = 0;
            this.bitField0_ &= -2;
            return this;
        }

        public Builder clearCount() {
            this.count_ = 0;
            onChanged();
            return this;
        }

        public Builder clearFailureTimeoutMs() {
            this.bitField0_ &= -2;
            this.failureTimeoutMs_ = 0;
            onChanged();
            return this;
        }

        public Builder clearIntervalMs() {
            this.intervalMs_ = 0;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // io.bidmachine.protobuf.sdk.MeasurementOrBuilder
        public int getCount() {
            return this.count_;
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_Measurement_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.MeasurementOrBuilder
        public int getFailureTimeoutMs() {
            return this.failureTimeoutMs_;
        }

        @Override // io.bidmachine.protobuf.sdk.MeasurementOrBuilder
        public int getIntervalMs() {
            return this.intervalMs_;
        }

        @Override // io.bidmachine.protobuf.sdk.MeasurementOrBuilder
        public boolean hasFailureTimeoutMs() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_Measurement_fieldAccessorTable;
            t3Var.c(Measurement.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(Measurement measurement) {
            if (measurement == Measurement.getDefaultInstance()) {
                return this;
            }
            if (measurement.getCount() != 0) {
                setCount(measurement.getCount());
            }
            if (measurement.getIntervalMs() != 0) {
                setIntervalMs(measurement.getIntervalMs());
            }
            if (measurement.hasFailureTimeoutMs()) {
                setFailureTimeoutMs(measurement.getFailureTimeoutMs());
            }
            mergeUnknownFields(((GeneratedMessageV3) measurement).unknownFields);
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder setCount(int i2) {
            this.count_ = i2;
            onChanged();
            return this;
        }

        public Builder setFailureTimeoutMs(int i2) {
            this.bitField0_ |= 1;
            this.failureTimeoutMs_ = i2;
            onChanged();
            return this;
        }

        public Builder setIntervalMs(int i2) {
            this.intervalMs_ = i2;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            super.addRepeatedField(fieldDescriptor, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            super.clearField(fieldDescriptor);
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public Measurement mo387getDefaultInstanceForType() {
            return Measurement.getDefaultInstance();
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            super.setField(fieldDescriptor, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
            super.setRepeatedField(fieldDescriptor, i2, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public final Builder setUnknownFields(k5 k5Var) {
            super.setUnknownFields(k5Var);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            super.clearOneof(oneofDescriptor);
            return this;
        }

        private Builder(e3 e3Var) {
            super(e3Var);
            maybeForceBuilderInitialization();
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof Measurement) {
                return mergeFrom((Measurement) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            Measurement measurement = null;
            try {
                try {
                    Measurement measurement2 = (Measurement) Measurement.PARSER.parsePartialFrom(jVar, a2Var);
                    if (measurement2 != null) {
                        mergeFrom(measurement2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    Measurement measurement3 = (Measurement) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        measurement = measurement3;
                        if (measurement != null) {
                            mergeFrom(measurement);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (measurement != null) {
                    mergeFrom(measurement);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Measurement mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static Measurement parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Measurement) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Measurement parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Measurement) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Measurement parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Measurement) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Measurement parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Measurement) PARSER.parseFrom(byteString, a2Var);
    }

    public static Measurement parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Measurement) PARSER.parseFrom(bArr);
    }

    public static Measurement parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Measurement) PARSER.parseFrom(bArr, a2Var);
    }

    public static Measurement parseFrom(InputStream inputStream) throws IOException {
        return (Measurement) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Measurement parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Measurement) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Measurement parseFrom(j jVar) throws IOException {
        return (Measurement) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Measurement parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Measurement) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private Measurement(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Measurement() {
        this.memoizedIsInitialized = (byte) -1;
    }
}

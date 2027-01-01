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
import com.explorestack.protobuf.w3;
import defpackage.g2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class GeometryMetric extends GeneratedMessageV3 implements GeometryMetricOrBuilder {
    public static final int MIN_ALPHA_FIELD_NUMBER = 6;
    public static final int MIN_HEIGHT_FIELD_NUMBER = 2;
    public static final int MIN_WIDTH_FIELD_NUMBER = 1;
    public static final int VISIBLE_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private double minAlpha_;
    private int minHeight_;
    private int minWidth_;
    private boolean visible_;
    private static final GeometryMetric DEFAULT_INSTANCE = new GeometryMetric();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.GeometryMetric.1
        @Override // defpackage.il7
        public GeometryMetric parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new GeometryMetric(jVar, a2Var);
        }
    };

    private GeometryMetric(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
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
                            this.minWidth_ = jVar.G();
                        } else if (iF == 16) {
                            this.bitField0_ |= 2;
                            this.minHeight_ = jVar.G();
                        } else if (iF == 24) {
                            this.visible_ = jVar.l();
                        } else if (iF == 49) {
                            this.bitField0_ |= 4;
                            this.minAlpha_ = jVar.n();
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

    public static GeometryMetric getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_GeometryMetric_descriptor;
    }

    public static Builder newBuilder(GeometryMetric geometryMetric) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(geometryMetric);
    }

    public static GeometryMetric parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GeometryMetric) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GeometryMetric parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (GeometryMetric) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeometryMetric)) {
            return super.equals(obj);
        }
        GeometryMetric geometryMetric = (GeometryMetric) obj;
        if (hasMinWidth() != geometryMetric.hasMinWidth()) {
            return false;
        }
        if ((hasMinWidth() && getMinWidth() != geometryMetric.getMinWidth()) || hasMinHeight() != geometryMetric.hasMinHeight()) {
            return false;
        }
        if ((!hasMinHeight() || getMinHeight() == geometryMetric.getMinHeight()) && getVisible() == geometryMetric.getVisible() && hasMinAlpha() == geometryMetric.hasMinAlpha()) {
            return (!hasMinAlpha() || Double.doubleToLongBits(getMinAlpha()) == Double.doubleToLongBits(geometryMetric.getMinAlpha())) && this.unknownFields.equals(geometryMetric.unknownFields);
        }
        return false;
    }

    @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
    public double getMinAlpha() {
        return this.minAlpha_;
    }

    @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
    public int getMinHeight() {
        return this.minHeight_;
    }

    @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
    public int getMinWidth() {
        return this.minWidth_;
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
        int iU = (this.bitField0_ & 1) != 0 ? n.u(1, this.minWidth_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iU += n.u(2, this.minHeight_);
        }
        if (this.visible_) {
            iU += n.c(3);
        }
        if ((this.bitField0_ & 4) != 0) {
            iU += n.f(6);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iU;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
    public boolean getVisible() {
        return this.visible_;
    }

    @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
    public boolean hasMinAlpha() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
    public boolean hasMinHeight() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
    public boolean hasMinWidth() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasMinWidth()) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getMinWidth();
        }
        if (hasMinHeight()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getMinHeight();
        }
        int iC = w3.c(getVisible()) + k5c.b(iHashCode, 37, 3, 53);
        if (hasMinAlpha()) {
            iC = w3.d(Double.doubleToLongBits(getMinAlpha())) + k5c.b(iC, 37, 6, 53);
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iC * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_GeometryMetric_fieldAccessorTable;
        t3Var.c(GeometryMetric.class, Builder.class);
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
        return new GeometryMetric();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            nVar.U(1, this.minWidth_);
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.U(2, this.minHeight_);
        }
        boolean z = this.visible_;
        if (z) {
            nVar.B(3, z);
        }
        if ((this.bitField0_ & 4) != 0) {
            nVar.F(6, this.minAlpha_);
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements GeometryMetricOrBuilder {
        private int bitField0_;
        private double minAlpha_;
        private int minHeight_;
        private int minWidth_;
        private boolean visible_;

        private Builder() {
            super(null);
            maybeForceBuilderInitialization();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_GeometryMetric_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public GeometryMetric build() {
            GeometryMetric geometryMetricBuildPartial = buildPartial();
            if (geometryMetricBuildPartial.isInitialized()) {
                return geometryMetricBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) geometryMetricBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public GeometryMetric buildPartial() {
            int i2;
            GeometryMetric geometryMetric = new GeometryMetric(this);
            int i3 = this.bitField0_;
            if ((i3 & 1) != 0) {
                geometryMetric.minWidth_ = this.minWidth_;
                i2 = 1;
            } else {
                i2 = 0;
            }
            if ((i3 & 2) != 0) {
                geometryMetric.minHeight_ = this.minHeight_;
                i2 |= 2;
            }
            geometryMetric.visible_ = this.visible_;
            if ((i3 & 4) != 0) {
                geometryMetric.minAlpha_ = this.minAlpha_;
                i2 |= 4;
            }
            geometryMetric.bitField0_ = i2;
            onBuilt();
            return geometryMetric;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.minWidth_ = 0;
            int i2 = this.bitField0_;
            this.minHeight_ = 0;
            this.visible_ = false;
            this.minAlpha_ = 0.0d;
            this.bitField0_ = i2 & (-8);
            return this;
        }

        public Builder clearMinAlpha() {
            this.bitField0_ &= -5;
            this.minAlpha_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearMinHeight() {
            this.bitField0_ &= -3;
            this.minHeight_ = 0;
            onChanged();
            return this;
        }

        public Builder clearMinWidth() {
            this.bitField0_ &= -2;
            this.minWidth_ = 0;
            onChanged();
            return this;
        }

        public Builder clearVisible() {
            this.visible_ = false;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_GeometryMetric_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
        public double getMinAlpha() {
            return this.minAlpha_;
        }

        @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
        public int getMinHeight() {
            return this.minHeight_;
        }

        @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
        public int getMinWidth() {
            return this.minWidth_;
        }

        @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
        public boolean getVisible() {
            return this.visible_;
        }

        @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
        public boolean hasMinAlpha() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
        public boolean hasMinHeight() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // io.bidmachine.protobuf.sdk.GeometryMetricOrBuilder
        public boolean hasMinWidth() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_GeometryMetric_fieldAccessorTable;
            t3Var.c(GeometryMetric.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(GeometryMetric geometryMetric) {
            if (geometryMetric == GeometryMetric.getDefaultInstance()) {
                return this;
            }
            if (geometryMetric.hasMinWidth()) {
                setMinWidth(geometryMetric.getMinWidth());
            }
            if (geometryMetric.hasMinHeight()) {
                setMinHeight(geometryMetric.getMinHeight());
            }
            if (geometryMetric.getVisible()) {
                setVisible(geometryMetric.getVisible());
            }
            if (geometryMetric.hasMinAlpha()) {
                setMinAlpha(geometryMetric.getMinAlpha());
            }
            mergeUnknownFields(((GeneratedMessageV3) geometryMetric).unknownFields);
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder setMinAlpha(double d) {
            this.bitField0_ |= 4;
            this.minAlpha_ = d;
            onChanged();
            return this;
        }

        public Builder setMinHeight(int i2) {
            this.bitField0_ |= 2;
            this.minHeight_ = i2;
            onChanged();
            return this;
        }

        public Builder setMinWidth(int i2) {
            this.bitField0_ |= 1;
            this.minWidth_ = i2;
            onChanged();
            return this;
        }

        public Builder setVisible(boolean z) {
            this.visible_ = z;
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
        public GeometryMetric mo387getDefaultInstanceForType() {
            return GeometryMetric.getDefaultInstance();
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
            if (message instanceof GeometryMetric) {
                return mergeFrom((GeometryMetric) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            GeometryMetric geometryMetric = null;
            try {
                try {
                    GeometryMetric geometryMetric2 = (GeometryMetric) GeometryMetric.PARSER.parsePartialFrom(jVar, a2Var);
                    if (geometryMetric2 != null) {
                        mergeFrom(geometryMetric2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    GeometryMetric geometryMetric3 = (GeometryMetric) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        geometryMetric = geometryMetric3;
                        if (geometryMetric != null) {
                            mergeFrom(geometryMetric);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (geometryMetric != null) {
                    mergeFrom(geometryMetric);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public GeometryMetric mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static GeometryMetric parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (GeometryMetric) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static GeometryMetric parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (GeometryMetric) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static GeometryMetric parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (GeometryMetric) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static GeometryMetric parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (GeometryMetric) PARSER.parseFrom(byteString, a2Var);
    }

    public static GeometryMetric parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (GeometryMetric) PARSER.parseFrom(bArr);
    }

    public static GeometryMetric parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (GeometryMetric) PARSER.parseFrom(bArr, a2Var);
    }

    public static GeometryMetric parseFrom(InputStream inputStream) throws IOException {
        return (GeometryMetric) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static GeometryMetric parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (GeometryMetric) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static GeometryMetric parseFrom(j jVar) throws IOException {
        return (GeometryMetric) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static GeometryMetric parseFrom(j jVar, a2 a2Var) throws IOException {
        return (GeometryMetric) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private GeometryMetric(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private GeometryMetric() {
        this.memoizedIsInitialized = (byte) -1;
    }
}

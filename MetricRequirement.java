package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.y4;
import defpackage.g2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.u35;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class MetricRequirement extends GeneratedMessageV3 implements MetricRequirementOrBuilder {
    public static final int GEOMETRY_FIELD_NUMBER = 5;
    public static final int LIFECYCLE_FIELD_NUMBER = 7;
    public static final int MEASUREMENT_INDEX_FIELD_NUMBER = 1;
    public static final int OVERLAP_FIELD_NUMBER = 8;
    public static final int VISIBILITY_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int measurementIndex_;
    private byte memoizedIsInitialized;
    private int metricCase_;
    private Object metric_;
    private static final MetricRequirement DEFAULT_INSTANCE = new MetricRequirement();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.MetricRequirement.1
        @Override // defpackage.il7
        public MetricRequirement parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new MetricRequirement(jVar, a2Var);
        }
    };

    /* JADX INFO: renamed from: io.bidmachine.protobuf.sdk.MetricRequirement$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$io$bidmachine$protobuf$sdk$MetricRequirement$MetricCase;

        static {
            int[] iArr = new int[MetricCase.values().length];
            $SwitchMap$io$bidmachine$protobuf$sdk$MetricRequirement$MetricCase = iArr;
            try {
                iArr[MetricCase.GEOMETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$MetricRequirement$MetricCase[MetricCase.VISIBILITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$MetricRequirement$MetricCase[MetricCase.LIFECYCLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$MetricRequirement$MetricCase[MetricCase.OVERLAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$bidmachine$protobuf$sdk$MetricRequirement$MetricCase[MetricCase.METRIC_NOT_SET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private MetricRequirement(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF != 8) {
                            if (iF == 42) {
                                GeometryMetric.Builder builder = this.metricCase_ == 5 ? ((GeometryMetric) this.metric_).toBuilder() : null;
                                MessageLite messageLiteV = jVar.v(GeometryMetric.parser(), a2Var);
                                this.metric_ = messageLiteV;
                                if (builder != null) {
                                    builder.mergeFrom((GeometryMetric) messageLiteV);
                                    this.metric_ = builder.buildPartial();
                                }
                                this.metricCase_ = 5;
                            } else if (iF == 50) {
                                VisibilityMetric.Builder builder2 = this.metricCase_ == 6 ? ((VisibilityMetric) this.metric_).toBuilder() : null;
                                MessageLite messageLiteV2 = jVar.v(VisibilityMetric.parser(), a2Var);
                                this.metric_ = messageLiteV2;
                                if (builder2 != null) {
                                    builder2.mergeFrom((VisibilityMetric) messageLiteV2);
                                    this.metric_ = builder2.buildPartial();
                                }
                                this.metricCase_ = 6;
                            } else if (iF == 58) {
                                LifecycleMetric.Builder builder3 = this.metricCase_ == 7 ? ((LifecycleMetric) this.metric_).toBuilder() : null;
                                MessageLite messageLiteV3 = jVar.v(LifecycleMetric.parser(), a2Var);
                                this.metric_ = messageLiteV3;
                                if (builder3 != null) {
                                    builder3.mergeFrom((LifecycleMetric) messageLiteV3);
                                    this.metric_ = builder3.buildPartial();
                                }
                                this.metricCase_ = 7;
                            } else if (iF == 66) {
                                OverlapMetric.Builder builder4 = this.metricCase_ == 8 ? ((OverlapMetric) this.metric_).toBuilder() : null;
                                MessageLite messageLiteV4 = jVar.v(OverlapMetric.parser(), a2Var);
                                this.metric_ = messageLiteV4;
                                if (builder4 != null) {
                                    builder4.mergeFrom((OverlapMetric) messageLiteV4);
                                    this.metric_ = builder4.buildPartial();
                                }
                                this.metricCase_ = 8;
                            } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                            }
                        } else {
                            this.measurementIndex_ = jVar.G();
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

    public static MetricRequirement getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_MetricRequirement_descriptor;
    }

    public static Builder newBuilder(MetricRequirement metricRequirement) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(metricRequirement);
    }

    public static MetricRequirement parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MetricRequirement) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static MetricRequirement parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MetricRequirement) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MetricRequirement)) {
            return super.equals(obj);
        }
        MetricRequirement metricRequirement = (MetricRequirement) obj;
        if (getMeasurementIndex() != metricRequirement.getMeasurementIndex() || !getMetricCase().equals(metricRequirement.getMetricCase())) {
            return false;
        }
        int i2 = this.metricCase_;
        if (i2 != 5) {
            if (i2 != 6) {
                if (i2 != 7) {
                    if (i2 == 8 && !getOverlap().equals(metricRequirement.getOverlap())) {
                        return false;
                    }
                } else if (!getLifecycle().equals(metricRequirement.getLifecycle())) {
                    return false;
                }
            } else if (!getVisibility().equals(metricRequirement.getVisibility())) {
                return false;
            }
        } else if (!getGeometry().equals(metricRequirement.getGeometry())) {
            return false;
        }
        return this.unknownFields.equals(metricRequirement.unknownFields);
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public GeometryMetric getGeometry() {
        return this.metricCase_ == 5 ? (GeometryMetric) this.metric_ : GeometryMetric.getDefaultInstance();
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public GeometryMetricOrBuilder getGeometryOrBuilder() {
        return this.metricCase_ == 5 ? (GeometryMetric) this.metric_ : GeometryMetric.getDefaultInstance();
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public LifecycleMetric getLifecycle() {
        return this.metricCase_ == 7 ? (LifecycleMetric) this.metric_ : LifecycleMetric.getDefaultInstance();
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public LifecycleMetricOrBuilder getLifecycleOrBuilder() {
        return this.metricCase_ == 7 ? (LifecycleMetric) this.metric_ : LifecycleMetric.getDefaultInstance();
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public int getMeasurementIndex() {
        return this.measurementIndex_;
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public MetricCase getMetricCase() {
        return MetricCase.forNumber(this.metricCase_);
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public OverlapMetric getOverlap() {
        return this.metricCase_ == 8 ? (OverlapMetric) this.metric_ : OverlapMetric.getDefaultInstance();
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public OverlapMetricOrBuilder getOverlapOrBuilder() {
        return this.metricCase_ == 8 ? (OverlapMetric) this.metric_ : OverlapMetric.getDefaultInstance();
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
        int i3 = this.measurementIndex_;
        int iU = i3 != 0 ? n.u(1, i3) : 0;
        if (this.metricCase_ == 5) {
            iU += n.o(5, (GeometryMetric) this.metric_);
        }
        if (this.metricCase_ == 6) {
            iU += n.o(6, (VisibilityMetric) this.metric_);
        }
        if (this.metricCase_ == 7) {
            iU += n.o(7, (LifecycleMetric) this.metric_);
        }
        if (this.metricCase_ == 8) {
            iU += n.o(8, (OverlapMetric) this.metric_);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iU;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public VisibilityMetric getVisibility() {
        return this.metricCase_ == 6 ? (VisibilityMetric) this.metric_ : VisibilityMetric.getDefaultInstance();
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public VisibilityMetricOrBuilder getVisibilityOrBuilder() {
        return this.metricCase_ == 6 ? (VisibilityMetric) this.metric_ : VisibilityMetric.getDefaultInstance();
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public boolean hasGeometry() {
        return this.metricCase_ == 5;
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public boolean hasLifecycle() {
        return this.metricCase_ == 7;
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public boolean hasOverlap() {
        return this.metricCase_ == 8;
    }

    @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
    public boolean hasVisibility() {
        return this.metricCase_ == 6;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int iB;
        int iHashCode;
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int measurementIndex = getMeasurementIndex() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        int i3 = this.metricCase_;
        if (i3 == 5) {
            iB = k5c.b(measurementIndex, 37, 5, 53);
            iHashCode = getGeometry().hashCode();
        } else if (i3 == 6) {
            iB = k5c.b(measurementIndex, 37, 6, 53);
            iHashCode = getVisibility().hashCode();
        } else {
            if (i3 != 7) {
                if (i3 == 8) {
                    iB = k5c.b(measurementIndex, 37, 8, 53);
                    iHashCode = getOverlap().hashCode();
                }
                int iHashCode2 = this.unknownFields.a.hashCode() + (measurementIndex * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }
            iB = k5c.b(measurementIndex, 37, 7, 53);
            iHashCode = getLifecycle().hashCode();
        }
        measurementIndex = iHashCode + iB;
        int iHashCode3 = this.unknownFields.a.hashCode() + (measurementIndex * 29);
        this.memoizedHashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_MetricRequirement_fieldAccessorTable;
        t3Var.c(MetricRequirement.class, Builder.class);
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
        return new MetricRequirement();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        int i2 = this.measurementIndex_;
        if (i2 != 0) {
            nVar.U(1, i2);
        }
        if (this.metricCase_ == 5) {
            nVar.N(5, (GeometryMetric) this.metric_);
        }
        if (this.metricCase_ == 6) {
            nVar.N(6, (VisibilityMetric) this.metric_);
        }
        if (this.metricCase_ == 7) {
            nVar.N(7, (LifecycleMetric) this.metric_);
        }
        if (this.metricCase_ == 8) {
            nVar.N(8, (OverlapMetric) this.metric_);
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements MetricRequirementOrBuilder {
        private y4 geometryBuilder_;
        private y4 lifecycleBuilder_;
        private int measurementIndex_;
        private int metricCase_;
        private Object metric_;
        private y4 overlapBuilder_;
        private y4 visibilityBuilder_;

        private Builder() {
            super(null);
            this.metricCase_ = 0;
            maybeForceBuilderInitialization();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_MetricRequirement_descriptor;
        }

        private y4 getGeometryFieldBuilder() {
            if (this.geometryBuilder_ == null) {
                if (this.metricCase_ != 5) {
                    this.metric_ = GeometryMetric.getDefaultInstance();
                }
                this.geometryBuilder_ = new y4((GeometryMetric) this.metric_, getParentForChildren(), isClean());
                this.metric_ = null;
            }
            this.metricCase_ = 5;
            onChanged();
            return this.geometryBuilder_;
        }

        private y4 getLifecycleFieldBuilder() {
            if (this.lifecycleBuilder_ == null) {
                if (this.metricCase_ != 7) {
                    this.metric_ = LifecycleMetric.getDefaultInstance();
                }
                this.lifecycleBuilder_ = new y4((LifecycleMetric) this.metric_, getParentForChildren(), isClean());
                this.metric_ = null;
            }
            this.metricCase_ = 7;
            onChanged();
            return this.lifecycleBuilder_;
        }

        private y4 getOverlapFieldBuilder() {
            if (this.overlapBuilder_ == null) {
                if (this.metricCase_ != 8) {
                    this.metric_ = OverlapMetric.getDefaultInstance();
                }
                this.overlapBuilder_ = new y4((OverlapMetric) this.metric_, getParentForChildren(), isClean());
                this.metric_ = null;
            }
            this.metricCase_ = 8;
            onChanged();
            return this.overlapBuilder_;
        }

        private y4 getVisibilityFieldBuilder() {
            if (this.visibilityBuilder_ == null) {
                if (this.metricCase_ != 6) {
                    this.metric_ = VisibilityMetric.getDefaultInstance();
                }
                this.visibilityBuilder_ = new y4((VisibilityMetric) this.metric_, getParentForChildren(), isClean());
                this.metric_ = null;
            }
            this.metricCase_ = 6;
            onChanged();
            return this.visibilityBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public MetricRequirement build() {
            MetricRequirement metricRequirementBuildPartial = buildPartial();
            if (metricRequirementBuildPartial.isInitialized()) {
                return metricRequirementBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) metricRequirementBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public MetricRequirement buildPartial() {
            MetricRequirement metricRequirement = new MetricRequirement(this);
            metricRequirement.measurementIndex_ = this.measurementIndex_;
            if (this.metricCase_ == 5) {
                y4 y4Var = this.geometryBuilder_;
                if (y4Var == null) {
                    metricRequirement.metric_ = this.metric_;
                } else {
                    metricRequirement.metric_ = y4Var.a();
                }
            }
            if (this.metricCase_ == 6) {
                y4 y4Var2 = this.visibilityBuilder_;
                if (y4Var2 == null) {
                    metricRequirement.metric_ = this.metric_;
                } else {
                    metricRequirement.metric_ = y4Var2.a();
                }
            }
            if (this.metricCase_ == 7) {
                y4 y4Var3 = this.lifecycleBuilder_;
                if (y4Var3 == null) {
                    metricRequirement.metric_ = this.metric_;
                } else {
                    metricRequirement.metric_ = y4Var3.a();
                }
            }
            if (this.metricCase_ == 8) {
                y4 y4Var4 = this.overlapBuilder_;
                if (y4Var4 == null) {
                    metricRequirement.metric_ = this.metric_;
                } else {
                    metricRequirement.metric_ = y4Var4.a();
                }
            }
            metricRequirement.metricCase_ = this.metricCase_;
            onBuilt();
            return metricRequirement;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.measurementIndex_ = 0;
            this.metricCase_ = 0;
            this.metric_ = null;
            return this;
        }

        public Builder clearGeometry() {
            y4 y4Var = this.geometryBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                if (i2 == 5) {
                    this.metricCase_ = 0;
                    this.metric_ = null;
                    onChanged();
                }
                return this;
            }
            if (i2 == 5) {
                this.metricCase_ = 0;
                this.metric_ = null;
            }
            y4Var.b();
            return this;
        }

        public Builder clearLifecycle() {
            y4 y4Var = this.lifecycleBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                if (i2 == 7) {
                    this.metricCase_ = 0;
                    this.metric_ = null;
                    onChanged();
                }
                return this;
            }
            if (i2 == 7) {
                this.metricCase_ = 0;
                this.metric_ = null;
            }
            y4Var.b();
            return this;
        }

        public Builder clearMeasurementIndex() {
            this.measurementIndex_ = 0;
            onChanged();
            return this;
        }

        public Builder clearMetric() {
            this.metricCase_ = 0;
            this.metric_ = null;
            onChanged();
            return this;
        }

        public Builder clearOverlap() {
            y4 y4Var = this.overlapBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                if (i2 == 8) {
                    this.metricCase_ = 0;
                    this.metric_ = null;
                    onChanged();
                }
                return this;
            }
            if (i2 == 8) {
                this.metricCase_ = 0;
                this.metric_ = null;
            }
            y4Var.b();
            return this;
        }

        public Builder clearVisibility() {
            y4 y4Var = this.visibilityBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                if (i2 == 6) {
                    this.metricCase_ = 0;
                    this.metric_ = null;
                    onChanged();
                }
                return this;
            }
            if (i2 == 6) {
                this.metricCase_ = 0;
                this.metric_ = null;
            }
            y4Var.b();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_MetricRequirement_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public GeometryMetric getGeometry() {
            y4 y4Var = this.geometryBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                return i2 == 5 ? (GeometryMetric) this.metric_ : GeometryMetric.getDefaultInstance();
            }
            return i2 == 5 ? (GeometryMetric) y4Var.d() : GeometryMetric.getDefaultInstance();
        }

        public GeometryMetric.Builder getGeometryBuilder() {
            return (GeometryMetric.Builder) getGeometryFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public GeometryMetricOrBuilder getGeometryOrBuilder() {
            y4 y4Var;
            int i2 = this.metricCase_;
            if (i2 != 5 || (y4Var = this.geometryBuilder_) == null) {
                return i2 == 5 ? (GeometryMetric) this.metric_ : GeometryMetric.getDefaultInstance();
            }
            return (GeometryMetricOrBuilder) y4Var.e();
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public LifecycleMetric getLifecycle() {
            y4 y4Var = this.lifecycleBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                return i2 == 7 ? (LifecycleMetric) this.metric_ : LifecycleMetric.getDefaultInstance();
            }
            return i2 == 7 ? (LifecycleMetric) y4Var.d() : LifecycleMetric.getDefaultInstance();
        }

        public LifecycleMetric.Builder getLifecycleBuilder() {
            return (LifecycleMetric.Builder) getLifecycleFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public LifecycleMetricOrBuilder getLifecycleOrBuilder() {
            y4 y4Var;
            int i2 = this.metricCase_;
            if (i2 != 7 || (y4Var = this.lifecycleBuilder_) == null) {
                return i2 == 7 ? (LifecycleMetric) this.metric_ : LifecycleMetric.getDefaultInstance();
            }
            return (LifecycleMetricOrBuilder) y4Var.e();
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public int getMeasurementIndex() {
            return this.measurementIndex_;
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public MetricCase getMetricCase() {
            return MetricCase.forNumber(this.metricCase_);
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public OverlapMetric getOverlap() {
            y4 y4Var = this.overlapBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                return i2 == 8 ? (OverlapMetric) this.metric_ : OverlapMetric.getDefaultInstance();
            }
            return i2 == 8 ? (OverlapMetric) y4Var.d() : OverlapMetric.getDefaultInstance();
        }

        public OverlapMetric.Builder getOverlapBuilder() {
            return (OverlapMetric.Builder) getOverlapFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public OverlapMetricOrBuilder getOverlapOrBuilder() {
            y4 y4Var;
            int i2 = this.metricCase_;
            if (i2 != 8 || (y4Var = this.overlapBuilder_) == null) {
                return i2 == 8 ? (OverlapMetric) this.metric_ : OverlapMetric.getDefaultInstance();
            }
            return (OverlapMetricOrBuilder) y4Var.e();
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public VisibilityMetric getVisibility() {
            y4 y4Var = this.visibilityBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                return i2 == 6 ? (VisibilityMetric) this.metric_ : VisibilityMetric.getDefaultInstance();
            }
            return i2 == 6 ? (VisibilityMetric) y4Var.d() : VisibilityMetric.getDefaultInstance();
        }

        public VisibilityMetric.Builder getVisibilityBuilder() {
            return (VisibilityMetric.Builder) getVisibilityFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public VisibilityMetricOrBuilder getVisibilityOrBuilder() {
            y4 y4Var;
            int i2 = this.metricCase_;
            if (i2 != 6 || (y4Var = this.visibilityBuilder_) == null) {
                return i2 == 6 ? (VisibilityMetric) this.metric_ : VisibilityMetric.getDefaultInstance();
            }
            return (VisibilityMetricOrBuilder) y4Var.e();
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public boolean hasGeometry() {
            return this.metricCase_ == 5;
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public boolean hasLifecycle() {
            return this.metricCase_ == 7;
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public boolean hasOverlap() {
            return this.metricCase_ == 8;
        }

        @Override // io.bidmachine.protobuf.sdk.MetricRequirementOrBuilder
        public boolean hasVisibility() {
            return this.metricCase_ == 6;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_MetricRequirement_fieldAccessorTable;
            t3Var.c(MetricRequirement.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(MetricRequirement metricRequirement) {
            if (metricRequirement == MetricRequirement.getDefaultInstance()) {
                return this;
            }
            if (metricRequirement.getMeasurementIndex() != 0) {
                setMeasurementIndex(metricRequirement.getMeasurementIndex());
            }
            int i2 = AnonymousClass2.$SwitchMap$io$bidmachine$protobuf$sdk$MetricRequirement$MetricCase[metricRequirement.getMetricCase().ordinal()];
            if (i2 == 1) {
                mergeGeometry(metricRequirement.getGeometry());
            } else if (i2 == 2) {
                mergeVisibility(metricRequirement.getVisibility());
            } else if (i2 == 3) {
                mergeLifecycle(metricRequirement.getLifecycle());
            } else if (i2 == 4) {
                mergeOverlap(metricRequirement.getOverlap());
            }
            mergeUnknownFields(((GeneratedMessageV3) metricRequirement).unknownFields);
            onChanged();
            return this;
        }

        public Builder mergeGeometry(GeometryMetric geometryMetric) {
            y4 y4Var = this.geometryBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                if (i2 != 5 || this.metric_ == GeometryMetric.getDefaultInstance()) {
                    this.metric_ = geometryMetric;
                } else {
                    this.metric_ = GeometryMetric.newBuilder((GeometryMetric) this.metric_).mergeFrom(geometryMetric).buildPartial();
                }
                onChanged();
            } else {
                if (i2 == 5) {
                    y4Var.f(geometryMetric);
                }
                this.geometryBuilder_.h(geometryMetric);
            }
            this.metricCase_ = 5;
            return this;
        }

        public Builder mergeLifecycle(LifecycleMetric lifecycleMetric) {
            y4 y4Var = this.lifecycleBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                if (i2 != 7 || this.metric_ == LifecycleMetric.getDefaultInstance()) {
                    this.metric_ = lifecycleMetric;
                } else {
                    this.metric_ = LifecycleMetric.newBuilder((LifecycleMetric) this.metric_).mergeFrom(lifecycleMetric).buildPartial();
                }
                onChanged();
            } else {
                if (i2 == 7) {
                    y4Var.f(lifecycleMetric);
                }
                this.lifecycleBuilder_.h(lifecycleMetric);
            }
            this.metricCase_ = 7;
            return this;
        }

        public Builder mergeOverlap(OverlapMetric overlapMetric) {
            y4 y4Var = this.overlapBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                if (i2 != 8 || this.metric_ == OverlapMetric.getDefaultInstance()) {
                    this.metric_ = overlapMetric;
                } else {
                    this.metric_ = OverlapMetric.newBuilder((OverlapMetric) this.metric_).mergeFrom(overlapMetric).buildPartial();
                }
                onChanged();
            } else {
                if (i2 == 8) {
                    y4Var.f(overlapMetric);
                }
                this.overlapBuilder_.h(overlapMetric);
            }
            this.metricCase_ = 8;
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder mergeVisibility(VisibilityMetric visibilityMetric) {
            y4 y4Var = this.visibilityBuilder_;
            int i2 = this.metricCase_;
            if (y4Var == null) {
                if (i2 != 6 || this.metric_ == VisibilityMetric.getDefaultInstance()) {
                    this.metric_ = visibilityMetric;
                } else {
                    this.metric_ = VisibilityMetric.newBuilder((VisibilityMetric) this.metric_).mergeFrom(visibilityMetric).buildPartial();
                }
                onChanged();
            } else {
                if (i2 == 6) {
                    y4Var.f(visibilityMetric);
                }
                this.visibilityBuilder_.h(visibilityMetric);
            }
            this.metricCase_ = 6;
            return this;
        }

        public Builder setGeometry(GeometryMetric.Builder builder) {
            y4 y4Var = this.geometryBuilder_;
            if (y4Var == null) {
                this.metric_ = builder.build();
                onChanged();
            } else {
                y4Var.h(builder.build());
            }
            this.metricCase_ = 5;
            return this;
        }

        public Builder setLifecycle(LifecycleMetric.Builder builder) {
            y4 y4Var = this.lifecycleBuilder_;
            if (y4Var == null) {
                this.metric_ = builder.build();
                onChanged();
            } else {
                y4Var.h(builder.build());
            }
            this.metricCase_ = 7;
            return this;
        }

        public Builder setMeasurementIndex(int i2) {
            this.measurementIndex_ = i2;
            onChanged();
            return this;
        }

        public Builder setOverlap(OverlapMetric.Builder builder) {
            y4 y4Var = this.overlapBuilder_;
            if (y4Var == null) {
                this.metric_ = builder.build();
                onChanged();
            } else {
                y4Var.h(builder.build());
            }
            this.metricCase_ = 8;
            return this;
        }

        public Builder setVisibility(VisibilityMetric.Builder builder) {
            y4 y4Var = this.visibilityBuilder_;
            if (y4Var == null) {
                this.metric_ = builder.build();
                onChanged();
            } else {
                y4Var.h(builder.build());
            }
            this.metricCase_ = 6;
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
        public MetricRequirement mo387getDefaultInstanceForType() {
            return MetricRequirement.getDefaultInstance();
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
            this.metricCase_ = 0;
            maybeForceBuilderInitialization();
        }

        public Builder setGeometry(GeometryMetric geometryMetric) {
            y4 y4Var = this.geometryBuilder_;
            if (y4Var == null) {
                geometryMetric.getClass();
                this.metric_ = geometryMetric;
                onChanged();
            } else {
                y4Var.h(geometryMetric);
            }
            this.metricCase_ = 5;
            return this;
        }

        public Builder setLifecycle(LifecycleMetric lifecycleMetric) {
            y4 y4Var = this.lifecycleBuilder_;
            if (y4Var == null) {
                lifecycleMetric.getClass();
                this.metric_ = lifecycleMetric;
                onChanged();
            } else {
                y4Var.h(lifecycleMetric);
            }
            this.metricCase_ = 7;
            return this;
        }

        public Builder setVisibility(VisibilityMetric visibilityMetric) {
            y4 y4Var = this.visibilityBuilder_;
            if (y4Var == null) {
                visibilityMetric.getClass();
                this.metric_ = visibilityMetric;
                onChanged();
            } else {
                y4Var.h(visibilityMetric);
            }
            this.metricCase_ = 6;
            return this;
        }

        public Builder setOverlap(OverlapMetric overlapMetric) {
            y4 y4Var = this.overlapBuilder_;
            if (y4Var == null) {
                overlapMetric.getClass();
                this.metric_ = overlapMetric;
                onChanged();
            } else {
                y4Var.h(overlapMetric);
            }
            this.metricCase_ = 8;
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof MetricRequirement) {
                return mergeFrom((MetricRequirement) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            MetricRequirement metricRequirement = null;
            try {
                try {
                    MetricRequirement metricRequirement2 = (MetricRequirement) MetricRequirement.PARSER.parsePartialFrom(jVar, a2Var);
                    if (metricRequirement2 != null) {
                        mergeFrom(metricRequirement2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    MetricRequirement metricRequirement3 = (MetricRequirement) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        metricRequirement = metricRequirement3;
                        if (metricRequirement != null) {
                            mergeFrom(metricRequirement);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (metricRequirement != null) {
                    mergeFrom(metricRequirement);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public MetricRequirement mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum MetricCase implements u35 {
        GEOMETRY(5),
        VISIBILITY(6),
        LIFECYCLE(7),
        OVERLAP(8),
        METRIC_NOT_SET(0);

        private final int value;

        MetricCase(int i2) {
            this.value = i2;
        }

        public static MetricCase forNumber(int i2) {
            if (i2 == 0) {
                return METRIC_NOT_SET;
            }
            if (i2 == 5) {
                return GEOMETRY;
            }
            if (i2 == 6) {
                return VISIBILITY;
            }
            if (i2 == 7) {
                return LIFECYCLE;
            }
            if (i2 != 8) {
                return null;
            }
            return OVERLAP;
        }

        @Override // defpackage.u35
        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static MetricCase valueOf(int i2) {
            return forNumber(i2);
        }
    }

    public static MetricRequirement parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (MetricRequirement) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static MetricRequirement parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (MetricRequirement) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static MetricRequirement parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MetricRequirement) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static MetricRequirement parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (MetricRequirement) PARSER.parseFrom(byteString, a2Var);
    }

    public static MetricRequirement parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MetricRequirement) PARSER.parseFrom(bArr);
    }

    public static MetricRequirement parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (MetricRequirement) PARSER.parseFrom(bArr, a2Var);
    }

    public static MetricRequirement parseFrom(InputStream inputStream) throws IOException {
        return (MetricRequirement) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static MetricRequirement parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (MetricRequirement) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static MetricRequirement parseFrom(j jVar) throws IOException {
        return (MetricRequirement) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static MetricRequirement parseFrom(j jVar, a2 a2Var) throws IOException {
        return (MetricRequirement) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private MetricRequirement(d3 d3Var) {
        super(d3Var);
        this.metricCase_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    private MetricRequirement() {
        this.metricCase_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }
}

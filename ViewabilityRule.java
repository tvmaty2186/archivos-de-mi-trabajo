package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.a;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.t4;
import com.explorestack.protobuf.w3;
import com.explorestack.protobuf.y4;
import defpackage.g2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ViewabilityRule extends GeneratedMessageV3 implements ViewabilityRuleOrBuilder {
    public static final int BILLABLE_FIELD_NUMBER = 2;
    public static final int EVENT_FIELD_NUMBER = 1;
    public static final int MEASUREMENT_FIELD_NUMBER = 3;
    public static final int REQUIRED_METRICS_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private boolean billable_;
    private int event_;
    private Measurement measurement_;
    private byte memoizedIsInitialized;
    private List<MetricRequirement> requiredMetrics_;
    private static final ViewabilityRule DEFAULT_INSTANCE = new ViewabilityRule();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.ViewabilityRule.1
        @Override // defpackage.il7
        public ViewabilityRule parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new ViewabilityRule(jVar, a2Var);
        }
    };

    private ViewabilityRule(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            this.event_ = jVar.G();
                        } else if (iF == 16) {
                            this.billable_ = jVar.l();
                        } else if (iF == 26) {
                            Measurement measurement = this.measurement_;
                            Measurement.Builder builder = measurement != null ? measurement.toBuilder() : null;
                            Measurement measurement2 = (Measurement) jVar.v(Measurement.parser(), a2Var);
                            this.measurement_ = measurement2;
                            if (builder != null) {
                                builder.mergeFrom(measurement2);
                                this.measurement_ = builder.buildPartial();
                            }
                        } else if (iF == 42) {
                            if (!z2) {
                                this.requiredMetrics_ = new ArrayList();
                                z2 = true;
                            }
                            this.requiredMetrics_.add((MetricRequirement) jVar.v(MetricRequirement.parser(), a2Var));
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
                if (z2) {
                    this.requiredMetrics_ = Collections.unmodifiableList(this.requiredMetrics_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if (z2) {
            this.requiredMetrics_ = Collections.unmodifiableList(this.requiredMetrics_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static ViewabilityRule getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityRule_descriptor;
    }

    public static Builder newBuilder(ViewabilityRule viewabilityRule) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(viewabilityRule);
    }

    public static ViewabilityRule parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ViewabilityRule) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ViewabilityRule parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ViewabilityRule) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViewabilityRule)) {
            return super.equals(obj);
        }
        ViewabilityRule viewabilityRule = (ViewabilityRule) obj;
        if (getEvent() == viewabilityRule.getEvent() && getBillable() == viewabilityRule.getBillable() && hasMeasurement() == viewabilityRule.hasMeasurement()) {
            return (!hasMeasurement() || getMeasurement().equals(viewabilityRule.getMeasurement())) && getRequiredMetricsList().equals(viewabilityRule.getRequiredMetricsList()) && this.unknownFields.equals(viewabilityRule.unknownFields);
        }
        return false;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public boolean getBillable() {
        return this.billable_;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public int getEvent() {
        return this.event_;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public Measurement getMeasurement() {
        Measurement measurement = this.measurement_;
        return measurement == null ? Measurement.getDefaultInstance() : measurement;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public MeasurementOrBuilder getMeasurementOrBuilder() {
        return getMeasurement();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public MetricRequirement getRequiredMetrics(int i2) {
        return this.requiredMetrics_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public int getRequiredMetricsCount() {
        return this.requiredMetrics_.size();
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public List<MetricRequirement> getRequiredMetricsList() {
        return this.requiredMetrics_;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public MetricRequirementOrBuilder getRequiredMetricsOrBuilder(int i2) {
        return this.requiredMetrics_.get(i2);
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public List<? extends MetricRequirementOrBuilder> getRequiredMetricsOrBuilderList() {
        return this.requiredMetrics_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int i3 = this.event_;
        int iU = i3 != 0 ? n.u(1, i3) : 0;
        if (this.billable_) {
            iU += n.c(2);
        }
        if (this.measurement_ != null) {
            iU += n.o(3, getMeasurement());
        }
        for (int i4 = 0; i4 < this.requiredMetrics_.size(); i4++) {
            iU += n.o(5, this.requiredMetrics_.get(i4));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iU;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
    public boolean hasMeasurement() {
        return this.measurement_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = w3.c(getBillable()) + ((((getEvent() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53);
        if (hasMeasurement()) {
            iC = k5c.b(iC, 37, 3, 53) + getMeasurement().hashCode();
        }
        if (getRequiredMetricsCount() > 0) {
            iC = k5c.b(iC, 37, 5, 53) + getRequiredMetricsList().hashCode();
        }
        int iHashCode = this.unknownFields.a.hashCode() + (iC * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityRule_fieldAccessorTable;
        t3Var.c(ViewabilityRule.class, Builder.class);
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
        return new ViewabilityRule();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        int i2 = this.event_;
        if (i2 != 0) {
            nVar.U(1, i2);
        }
        boolean z = this.billable_;
        if (z) {
            nVar.B(2, z);
        }
        if (this.measurement_ != null) {
            nVar.N(3, getMeasurement());
        }
        for (int i3 = 0; i3 < this.requiredMetrics_.size(); i3++) {
            nVar.N(5, this.requiredMetrics_.get(i3));
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements ViewabilityRuleOrBuilder {
        private boolean billable_;
        private int bitField0_;
        private int event_;
        private y4 measurementBuilder_;
        private Measurement measurement_;
        private t4 requiredMetricsBuilder_;
        private List<MetricRequirement> requiredMetrics_;

        private Builder() {
            super(null);
            this.requiredMetrics_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        private void ensureRequiredMetricsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.requiredMetrics_ = new ArrayList(this.requiredMetrics_);
                this.bitField0_ |= 1;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityRule_descriptor;
        }

        private y4 getMeasurementFieldBuilder() {
            if (this.measurementBuilder_ == null) {
                this.measurementBuilder_ = new y4(getMeasurement(), getParentForChildren(), isClean());
                this.measurement_ = null;
            }
            return this.measurementBuilder_;
        }

        private t4 getRequiredMetricsFieldBuilder() {
            if (this.requiredMetricsBuilder_ == null) {
                this.requiredMetricsBuilder_ = new t4(this.requiredMetrics_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.requiredMetrics_ = null;
            }
            return this.requiredMetricsBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getRequiredMetricsFieldBuilder();
            }
        }

        public Builder addAllRequiredMetrics(Iterable<? extends MetricRequirement> iterable) {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var != null) {
                t4Var.a(iterable);
                return this;
            }
            ensureRequiredMetricsIsMutable();
            a.addAll((Iterable) iterable, (List) this.requiredMetrics_);
            onChanged();
            return this;
        }

        public Builder addRequiredMetrics(MetricRequirement.Builder builder) {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var != null) {
                t4Var.e(builder.build());
                return this;
            }
            ensureRequiredMetricsIsMutable();
            this.requiredMetrics_.add(builder.build());
            onChanged();
            return this;
        }

        public MetricRequirement.Builder addRequiredMetricsBuilder() {
            return (MetricRequirement.Builder) getRequiredMetricsFieldBuilder().c(MetricRequirement.getDefaultInstance());
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public ViewabilityRule build() {
            ViewabilityRule viewabilityRuleBuildPartial = buildPartial();
            if (viewabilityRuleBuildPartial.isInitialized()) {
                return viewabilityRuleBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) viewabilityRuleBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public ViewabilityRule buildPartial() {
            ViewabilityRule viewabilityRule = new ViewabilityRule(this);
            viewabilityRule.event_ = this.event_;
            viewabilityRule.billable_ = this.billable_;
            y4 y4Var = this.measurementBuilder_;
            if (y4Var == null) {
                viewabilityRule.measurement_ = this.measurement_;
            } else {
                viewabilityRule.measurement_ = (Measurement) y4Var.a();
            }
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.requiredMetrics_ = Collections.unmodifiableList(this.requiredMetrics_);
                    this.bitField0_ &= -2;
                }
                viewabilityRule.requiredMetrics_ = this.requiredMetrics_;
            } else {
                viewabilityRule.requiredMetrics_ = t4Var.f();
            }
            onBuilt();
            return viewabilityRule;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.event_ = 0;
            this.billable_ = false;
            if (this.measurementBuilder_ == null) {
                this.measurement_ = null;
            } else {
                this.measurement_ = null;
                this.measurementBuilder_ = null;
            }
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.requiredMetrics_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            return this;
        }

        public Builder clearBillable() {
            this.billable_ = false;
            onChanged();
            return this;
        }

        public Builder clearEvent() {
            this.event_ = 0;
            onChanged();
            return this;
        }

        public Builder clearMeasurement() {
            if (this.measurementBuilder_ == null) {
                this.measurement_ = null;
                onChanged();
                return this;
            }
            this.measurement_ = null;
            this.measurementBuilder_ = null;
            return this;
        }

        public Builder clearRequiredMetrics() {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var != null) {
                t4Var.g();
                return this;
            }
            this.requiredMetrics_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public boolean getBillable() {
            return this.billable_;
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityRule_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public int getEvent() {
            return this.event_;
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public Measurement getMeasurement() {
            y4 y4Var = this.measurementBuilder_;
            if (y4Var != null) {
                return (Measurement) y4Var.d();
            }
            Measurement measurement = this.measurement_;
            return measurement == null ? Measurement.getDefaultInstance() : measurement;
        }

        public Measurement.Builder getMeasurementBuilder() {
            onChanged();
            return (Measurement.Builder) getMeasurementFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public MeasurementOrBuilder getMeasurementOrBuilder() {
            y4 y4Var = this.measurementBuilder_;
            if (y4Var != null) {
                return (MeasurementOrBuilder) y4Var.e();
            }
            Measurement measurement = this.measurement_;
            return measurement == null ? Measurement.getDefaultInstance() : measurement;
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public MetricRequirement getRequiredMetrics(int i2) {
            t4 t4Var = this.requiredMetricsBuilder_;
            return t4Var == null ? this.requiredMetrics_.get(i2) : (MetricRequirement) t4Var.l(i2, false);
        }

        public MetricRequirement.Builder getRequiredMetricsBuilder(int i2) {
            return (MetricRequirement.Builder) getRequiredMetricsFieldBuilder().j(i2);
        }

        public List<MetricRequirement.Builder> getRequiredMetricsBuilderList() {
            return getRequiredMetricsFieldBuilder().k();
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public int getRequiredMetricsCount() {
            t4 t4Var = this.requiredMetricsBuilder_;
            return t4Var == null ? this.requiredMetrics_.size() : t4Var.b.size();
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public List<MetricRequirement> getRequiredMetricsList() {
            t4 t4Var = this.requiredMetricsBuilder_;
            return t4Var == null ? Collections.unmodifiableList(this.requiredMetrics_) : t4Var.m();
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public MetricRequirementOrBuilder getRequiredMetricsOrBuilder(int i2) {
            t4 t4Var = this.requiredMetricsBuilder_;
            return t4Var == null ? this.requiredMetrics_.get(i2) : (MetricRequirementOrBuilder) t4Var.n(i2);
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public List<? extends MetricRequirementOrBuilder> getRequiredMetricsOrBuilderList() {
            t4 t4Var = this.requiredMetricsBuilder_;
            return t4Var != null ? t4Var.o() : Collections.unmodifiableList(this.requiredMetrics_);
        }

        @Override // io.bidmachine.protobuf.sdk.ViewabilityRuleOrBuilder
        public boolean hasMeasurement() {
            return (this.measurementBuilder_ == null && this.measurement_ == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKViewabilityProto.internal_static_bidmachine_protobuf_sdk_viewability_ViewabilityRule_fieldAccessorTable;
            t3Var.c(ViewabilityRule.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(ViewabilityRule viewabilityRule) {
            if (viewabilityRule == ViewabilityRule.getDefaultInstance()) {
                return this;
            }
            if (viewabilityRule.getEvent() != 0) {
                setEvent(viewabilityRule.getEvent());
            }
            if (viewabilityRule.getBillable()) {
                setBillable(viewabilityRule.getBillable());
            }
            if (viewabilityRule.hasMeasurement()) {
                mergeMeasurement(viewabilityRule.getMeasurement());
            }
            if (this.requiredMetricsBuilder_ == null) {
                if (!viewabilityRule.requiredMetrics_.isEmpty()) {
                    if (this.requiredMetrics_.isEmpty()) {
                        this.requiredMetrics_ = viewabilityRule.requiredMetrics_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureRequiredMetricsIsMutable();
                        this.requiredMetrics_.addAll(viewabilityRule.requiredMetrics_);
                    }
                    onChanged();
                }
            } else if (!viewabilityRule.requiredMetrics_.isEmpty()) {
                boolean zIsEmpty = this.requiredMetricsBuilder_.b.isEmpty();
                t4 t4Var = this.requiredMetricsBuilder_;
                if (zIsEmpty) {
                    t4Var.a = null;
                    this.requiredMetricsBuilder_ = null;
                    this.requiredMetrics_ = viewabilityRule.requiredMetrics_;
                    this.bitField0_ &= -2;
                    this.requiredMetricsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getRequiredMetricsFieldBuilder() : null;
                } else {
                    t4Var.a(viewabilityRule.requiredMetrics_);
                }
            }
            mergeUnknownFields(((GeneratedMessageV3) viewabilityRule).unknownFields);
            onChanged();
            return this;
        }

        public Builder mergeMeasurement(Measurement measurement) {
            y4 y4Var = this.measurementBuilder_;
            if (y4Var != null) {
                y4Var.f(measurement);
                return this;
            }
            Measurement measurement2 = this.measurement_;
            if (measurement2 != null) {
                this.measurement_ = Measurement.newBuilder(measurement2).mergeFrom(measurement).buildPartial();
            } else {
                this.measurement_ = measurement;
            }
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder removeRequiredMetrics(int i2) {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var != null) {
                t4Var.r(i2);
                return this;
            }
            ensureRequiredMetricsIsMutable();
            this.requiredMetrics_.remove(i2);
            onChanged();
            return this;
        }

        public Builder setBillable(boolean z) {
            this.billable_ = z;
            onChanged();
            return this;
        }

        public Builder setEvent(int i2) {
            this.event_ = i2;
            onChanged();
            return this;
        }

        public Builder setMeasurement(Measurement.Builder builder) {
            y4 y4Var = this.measurementBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.measurement_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setRequiredMetrics(int i2, MetricRequirement.Builder builder) {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var != null) {
                t4Var.s(i2, builder.build());
                return this;
            }
            ensureRequiredMetricsIsMutable();
            this.requiredMetrics_.set(i2, builder.build());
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
        public ViewabilityRule mo387getDefaultInstanceForType() {
            return ViewabilityRule.getDefaultInstance();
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
            this.requiredMetrics_ = Collections.EMPTY_LIST;
            maybeForceBuilderInitialization();
        }

        public MetricRequirement.Builder addRequiredMetricsBuilder(int i2) {
            return (MetricRequirement.Builder) getRequiredMetricsFieldBuilder().b(i2, MetricRequirement.getDefaultInstance());
        }

        public Builder setMeasurement(Measurement measurement) {
            y4 y4Var = this.measurementBuilder_;
            if (y4Var == null) {
                measurement.getClass();
                this.measurement_ = measurement;
                onChanged();
                return this;
            }
            y4Var.h(measurement);
            return this;
        }

        public Builder addRequiredMetrics(int i2, MetricRequirement metricRequirement) {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var == null) {
                metricRequirement.getClass();
                ensureRequiredMetricsIsMutable();
                this.requiredMetrics_.add(i2, metricRequirement);
                onChanged();
                return this;
            }
            t4Var.d(i2, metricRequirement);
            return this;
        }

        public Builder setRequiredMetrics(int i2, MetricRequirement metricRequirement) {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var == null) {
                metricRequirement.getClass();
                ensureRequiredMetricsIsMutable();
                this.requiredMetrics_.set(i2, metricRequirement);
                onChanged();
                return this;
            }
            t4Var.s(i2, metricRequirement);
            return this;
        }

        public Builder addRequiredMetrics(MetricRequirement metricRequirement) {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var == null) {
                metricRequirement.getClass();
                ensureRequiredMetricsIsMutable();
                this.requiredMetrics_.add(metricRequirement);
                onChanged();
                return this;
            }
            t4Var.e(metricRequirement);
            return this;
        }

        public Builder addRequiredMetrics(int i2, MetricRequirement.Builder builder) {
            t4 t4Var = this.requiredMetricsBuilder_;
            if (t4Var == null) {
                ensureRequiredMetricsIsMutable();
                this.requiredMetrics_.add(i2, builder.build());
                onChanged();
                return this;
            }
            t4Var.d(i2, builder.build());
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ViewabilityRule) {
                return mergeFrom((ViewabilityRule) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            ViewabilityRule viewabilityRule = null;
            try {
                try {
                    ViewabilityRule viewabilityRule2 = (ViewabilityRule) ViewabilityRule.PARSER.parsePartialFrom(jVar, a2Var);
                    if (viewabilityRule2 != null) {
                        mergeFrom(viewabilityRule2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    ViewabilityRule viewabilityRule3 = (ViewabilityRule) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        viewabilityRule = viewabilityRule3;
                        if (viewabilityRule != null) {
                            mergeFrom(viewabilityRule);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (viewabilityRule != null) {
                    mergeFrom(viewabilityRule);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public ViewabilityRule mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static ViewabilityRule parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (ViewabilityRule) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static ViewabilityRule parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (ViewabilityRule) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ViewabilityRule parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ViewabilityRule) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ViewabilityRule parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (ViewabilityRule) PARSER.parseFrom(byteString, a2Var);
    }

    public static ViewabilityRule parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ViewabilityRule) PARSER.parseFrom(bArr);
    }

    public static ViewabilityRule parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (ViewabilityRule) PARSER.parseFrom(bArr, a2Var);
    }

    public static ViewabilityRule parseFrom(InputStream inputStream) throws IOException {
        return (ViewabilityRule) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ViewabilityRule parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (ViewabilityRule) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static ViewabilityRule parseFrom(j jVar) throws IOException {
        return (ViewabilityRule) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static ViewabilityRule parseFrom(j jVar, a2 a2Var) throws IOException {
        return (ViewabilityRule) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private ViewabilityRule(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private ViewabilityRule() {
        this.memoizedIsInitialized = (byte) -1;
        this.requiredMetrics_ = Collections.EMPTY_LIST;
    }
}

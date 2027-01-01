package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface ViewabilityRuleOrBuilder extends MessageOrBuilder {
    boolean getBillable();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    /* synthetic */ MessageLite mo387getDefaultInstanceForType();

    int getEvent();

    Measurement getMeasurement();

    MeasurementOrBuilder getMeasurementOrBuilder();

    MetricRequirement getRequiredMetrics(int i2);

    int getRequiredMetricsCount();

    List<MetricRequirement> getRequiredMetricsList();

    MetricRequirementOrBuilder getRequiredMetricsOrBuilder(int i2);

    List<? extends MetricRequirementOrBuilder> getRequiredMetricsOrBuilderList();

    boolean hasMeasurement();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}

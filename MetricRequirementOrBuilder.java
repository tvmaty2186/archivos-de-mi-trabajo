package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface MetricRequirementOrBuilder extends MessageOrBuilder {
    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    /* synthetic */ MessageLite mo387getDefaultInstanceForType();

    GeometryMetric getGeometry();

    GeometryMetricOrBuilder getGeometryOrBuilder();

    LifecycleMetric getLifecycle();

    LifecycleMetricOrBuilder getLifecycleOrBuilder();

    int getMeasurementIndex();

    MetricRequirement.MetricCase getMetricCase();

    OverlapMetric getOverlap();

    OverlapMetricOrBuilder getOverlapOrBuilder();

    VisibilityMetric getVisibility();

    VisibilityMetricOrBuilder getVisibilityOrBuilder();

    boolean hasGeometry();

    boolean hasLifecycle();

    boolean hasOverlap();

    boolean hasVisibility();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}

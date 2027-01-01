package com.facebook.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static FeatureManager$Feature a(int i2) {
        for (FeatureManager$Feature featureManager$Feature : FeatureManager$Feature.values()) {
            if (featureManager$Feature.code == i2) {
                return featureManager$Feature;
            }
        }
        return FeatureManager$Feature.Unknown;
    }
}

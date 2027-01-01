package com.facebook.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ com.facebook.appevents.l b;

    public /* synthetic */ b0(com.facebook.appevents.l lVar) {
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        com.facebook.appevents.l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.getClass();
                break;
            default:
                lVar.getClass();
                w.a(new com.facebook.g0(7), FeatureManager$Feature.AAM);
                w.a(new com.facebook.g0(20), FeatureManager$Feature.RestrictiveDataFiltering);
                w.a(new com.facebook.g0(21), FeatureManager$Feature.PrivacyProtection);
                w.a(new com.facebook.g0(22), FeatureManager$Feature.EventDeactivation);
                w.a(new com.facebook.g0(8), FeatureManager$Feature.BannedParamFiltering);
                w.a(new com.facebook.g0(9), FeatureManager$Feature.IapLogging);
                w.a(new com.facebook.g0(10), FeatureManager$Feature.StdParamEnforcement);
                w.a(new com.facebook.g0(11), FeatureManager$Feature.ProtectedMode);
                w.a(new com.facebook.g0(12), FeatureManager$Feature.MACARuleMatching);
                w.a(new com.facebook.g0(13), FeatureManager$Feature.BlocklistEvents);
                w.a(new com.facebook.g0(14), FeatureManager$Feature.FilterRedactedEvents);
                w.a(new com.facebook.g0(15), FeatureManager$Feature.FilterSensitiveParams);
                w.a(new com.facebook.g0(16), FeatureManager$Feature.CloudBridge);
                w.a(new com.facebook.g0(17), FeatureManager$Feature.GPSARATriggers);
                w.a(new com.facebook.g0(18), FeatureManager$Feature.GPSPACAProcessing);
                w.a(new com.facebook.g0(19), FeatureManager$Feature.GPSTopicsObservation);
                break;
        }
    }

    public /* synthetic */ b0(com.facebook.appevents.l lVar, a0 a0Var) {
        this.b = lVar;
    }
}

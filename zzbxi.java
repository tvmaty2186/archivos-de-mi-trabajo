package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.mediation.MediationInterscrollerAd;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbxi extends zzbwo {
    private final MediationInterscrollerAd zza;

    public zzbxi(MediationInterscrollerAd mediationInterscrollerAd) {
        this.zza = mediationInterscrollerAd;
    }

    @Override // com.google.android.gms.internal.ads.zzbwp
    public final lp4 zze() {
        return new vb7(this.zza.getView());
    }

    @Override // com.google.android.gms.internal.ads.zzbwp
    public final boolean zzf() {
        return this.zza.shouldDelegateInterscrollerEffect();
    }
}

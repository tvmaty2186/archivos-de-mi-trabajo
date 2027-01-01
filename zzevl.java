package com.google.android.gms.internal.ads;

import android.content.Context;
import defpackage.pq1;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzevl implements zzfdv {
    private final Context zza;

    public zzevl(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return zzheh.zza(new zzevm(pq1.checkSelfPermission(this.zza, "com.google.android.gms.permission.AD_ID") == 0));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 2;
    }
}

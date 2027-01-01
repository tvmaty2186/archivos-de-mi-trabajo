package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcxh implements zzipf {
    private final zzcwx zza;
    private final zzipo zzb;

    private zzcxh(zzcwx zzcwxVar, zzipo zzipoVar) {
        this.zza = zzcwxVar;
        this.zzb = zzipoVar;
    }

    public static zzcxh zza(zzcwx zzcwxVar, zzipo zzipoVar) {
        return new zzcxh(zzcwxVar, zzipoVar);
    }

    public static Set zzc(zzcwx zzcwxVar, zzcyn zzcynVar) {
        Set setSingleton = Collections.singleton(new zzdmb(zzcynVar, zzcgv.zzh));
        zzipn.zzb(setSingleton);
        return setSingleton;
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc(this.zza, (zzcyn) this.zzb.zzb());
    }
}

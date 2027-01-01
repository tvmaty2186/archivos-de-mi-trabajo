package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzekc implements zzipf {
    private final zzipo zza;

    private zzekc(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzekc zzc(zzipo zzipoVar) {
        return new zzekc(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzekb zzb() {
        return new zzekb(((zzcpv) this.zza).zzb());
    }
}

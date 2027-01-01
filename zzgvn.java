package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzgvn implements zzgwa {
    public static zzgvn zzc() {
        return zzgvm.zzb;
    }

    public static zzgvn zzd(char c) {
        return new zzgvj(c);
    }

    @Override // com.google.android.gms.internal.ads.zzgwa
    @Deprecated
    public final /* synthetic */ boolean zza(Object obj) {
        return zzb(((Character) obj).charValue());
    }

    public abstract boolean zzb(char c);
}

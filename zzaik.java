package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaik implements zzaig {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzaik(int i2, int i3, int i4, int i5) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = i4;
    }

    public static zzaik zzb(zzey zzeyVar) {
        int iZzC = zzeyVar.zzC();
        zzeyVar.zzk(8);
        int iZzC2 = zzeyVar.zzC();
        int iZzC3 = zzeyVar.zzC();
        zzeyVar.zzk(4);
        int iZzC4 = zzeyVar.zzC();
        zzeyVar.zzk(12);
        return new zzaik(iZzC, iZzC2, iZzC3, iZzC4);
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zza() {
        return 1751742049;
    }
}

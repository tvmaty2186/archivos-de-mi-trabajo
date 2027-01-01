package com.google.android.gms.internal.ads;

import defpackage.k5c;
import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzask implements zzasj {
    private final zzagr zza;
    private final zzaia zzb;
    private final zzasn zzc;
    private final zzv zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    public zzask(zzagr zzagrVar, zzaia zzaiaVar, zzasn zzasnVar, String str, int i2) throws zzat {
        this.zza = zzagrVar;
        this.zzb = zzaiaVar;
        this.zzc = zzasnVar;
        int i3 = zzasnVar.zzb * zzasnVar.zze;
        int i4 = zzasnVar.zzd;
        int i5 = i3 / 8;
        if (i4 != i5) {
            throw zzat.zzb(k5c.g(i5, i4, "Expected block size: ", "; got: ", new StringBuilder(String.valueOf(i5).length() + 28 + String.valueOf(i4).length())), null);
        }
        int i6 = zzasnVar.zzc * i5;
        int i7 = i6 * 8;
        int iMax = Math.max(i5, i6 / 10);
        this.zze = iMax;
        zzt zztVar = new zzt();
        zztVar.zzn("audio/wav");
        zztVar.zzo(str);
        zztVar.zzi(i7);
        zztVar.zzj(i7);
        zztVar.zzp(iMax);
        zztVar.zzH(zzasnVar.zzb);
        zztVar.zzI(zzfx.zzb(zzasnVar.zzg));
        zztVar.zzJ(zzasnVar.zzc);
        zztVar.zzK(i2);
        this.zzd = zztVar.zzQ();
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final void zza(long j) {
        this.zzf = j;
        this.zzg = 0;
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final void zzb(int i2, long j) {
        zzasq zzasqVar = new zzasq(this.zzc, 1, i2, j);
        this.zza.zzx(zzasqVar);
        zzaia zzaiaVar = this.zzb;
        zzaiaVar.zzD(this.zzd);
        zzaiaVar.zzU(zzasqVar.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final boolean zzc(zzagp zzagpVar, long j) throws IOException {
        int i2;
        int i3;
        long j2 = j;
        while (j2 > 0 && (i2 = this.zzg) < (i3 = this.zze)) {
            int iZza = this.zzb.zza(zzagpVar, (int) Math.min(i3 - i2, j2), true);
            if (iZza == -1) {
                j2 = 0;
            } else {
                this.zzg += iZza;
                j2 -= (long) iZza;
            }
        }
        zzasn zzasnVar = this.zzc;
        int i4 = this.zzg;
        int i5 = zzasnVar.zzd;
        int i6 = i4 / i5;
        if (i6 > 0) {
            long jZzw = this.zzf + zzfq.zzw(this.zzh, 1000000L, zzasnVar.zzc, RoundingMode.DOWN);
            int i7 = i6 * i5;
            int i8 = this.zzg - i7;
            this.zzb.zze(jZzw, 1, i7, i8, null);
            this.zzh += (long) i6;
            this.zzg = i8;
        }
        return j2 <= 0;
    }
}

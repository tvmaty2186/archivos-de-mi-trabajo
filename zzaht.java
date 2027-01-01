package com.google.android.gms.internal.ads;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaht implements zzago {
    private final int zza;
    private final int zzb;
    private final String zzc;
    private int zzd;
    private int zze;
    private zzagr zzf;
    private zzaia zzg;

    public zzaht(int i2, int i3, String str) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        int i2 = this.zza;
        zzgvz.zzh((i2 == -1 || this.zzb == -1) ? false : true);
        int i3 = this.zzb;
        zzey zzeyVar = new zzey(i3);
        zzagpVar.zzi(zzeyVar.zzi(), 0, i3);
        return zzeyVar.zzt() == i2;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzf = zzagrVar;
        zzaia zzaiaVarZzt = zzagrVar.zzt(1024, 4);
        this.zzg = zzaiaVarZzt;
        zzt zztVar = new zzt();
        String str = this.zzc;
        zztVar.zzn(str);
        zztVar.zzo(str);
        zzaiaVarZzt.zzD(zztVar.zzQ());
        this.zzf.zzw();
        this.zzf.zzx(new zzahu(C.TIME_UNSET, 0L));
        this.zze = 1;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        int i2 = this.zze;
        if (i2 != 1) {
            if (i2 == 2) {
                return -1;
            }
            g0.e();
            return 0;
        }
        zzaia zzaiaVar = this.zzg;
        zzaiaVar.getClass();
        int iZza = zzaiaVar.zza(zzagpVar, 1024, true);
        if (iZza == -1) {
            this.zze = 2;
            this.zzg.zze(0L, 1, this.zzd, 0, null);
            this.zzd = 0;
        } else {
            this.zzd += iZza;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        if (j == 0 || this.zze == 1) {
            this.zze = 1;
            this.zzd = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}

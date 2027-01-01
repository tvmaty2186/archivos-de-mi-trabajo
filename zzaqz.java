package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqz implements zzaqp {
    private zzaia zzc;
    private boolean zzd;
    private int zzf;
    private int zzg;
    private final String zza = "video/mp2t";
    private final zzey zzb = new zzey(10);
    private long zze = C.TIME_UNSET;

    public zzaqz(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzd = false;
        this.zze = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        zzaia zzaiaVarZzt = zzagrVar.zzt(zzasdVar.zzb(), 5);
        this.zzc = zzaiaVarZzt;
        zzt zztVar = new zzt();
        zztVar.zza(zzasdVar.zzc());
        zztVar.zzn(this.zza);
        zztVar.zzo(MimeTypes.APPLICATION_ID3);
        zzaiaVarZzt.zzD(zztVar.zzQ());
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        if ((i2 & 4) == 0) {
            return;
        }
        this.zzd = true;
        this.zze = j;
        this.zzf = 0;
        this.zzg = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        this.zzc.getClass();
        if (this.zzd) {
            int iZzd = zzeyVar.zzd();
            int i2 = this.zzg;
            if (i2 < 10) {
                int iMin = Math.min(iZzd, 10 - i2);
                byte[] bArrZzi = zzeyVar.zzi();
                int iZzg = zzeyVar.zzg();
                zzey zzeyVar2 = this.zzb;
                System.arraycopy(bArrZzi, iZzg, zzeyVar2.zzi(), this.zzg, iMin);
                if (this.zzg + iMin == 10) {
                    zzeyVar2.zzh(0);
                    if (zzeyVar2.zzs() != 73 || zzeyVar2.zzs() != 68 || zzeyVar2.zzs() != 51) {
                        zzeh.zzc("Id3Reader", "Discarding invalid ID3 tag");
                        this.zzd = false;
                        return;
                    } else {
                        zzeyVar2.zzk(3);
                        this.zzf = zzeyVar2.zzG() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iZzd, this.zzf - this.zzg);
            this.zzc.zzc(zzeyVar, iMin2);
            this.zzg += iMin2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzf() {
        int i2;
        this.zzc.getClass();
        if (this.zzd && (i2 = this.zzf) != 0 && this.zzg == i2) {
            zzgvz.zzh(this.zze != C.TIME_UNSET);
            this.zzc.zze(this.zze, 1, this.zzf, 0, null);
            this.zzd = false;
        }
    }
}

package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqo implements zzaqp {
    private final List zza;
    private final zzaia[] zzc;
    private boolean zzd;
    private int zze;
    private int zzf;
    private final String zzb = "video/mp2t";
    private long zzg = C.TIME_UNSET;

    public zzaqo(List list, String str) {
        this.zza = list;
        this.zzc = new zzaia[list.size()];
    }

    private final boolean zzg(zzey zzeyVar, int i2) {
        if (zzeyVar.zzd() == 0) {
            return false;
        }
        if (zzeyVar.zzs() != i2) {
            this.zzd = false;
        }
        this.zze--;
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzd = false;
        this.zzg = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        int i2 = 0;
        while (true) {
            zzaia[] zzaiaVarArr = this.zzc;
            if (i2 >= zzaiaVarArr.length) {
                return;
            }
            zzasa zzasaVar = (zzasa) this.zza.get(i2);
            zzasdVar.zza();
            zzaia zzaiaVarZzt = zzagrVar.zzt(zzasdVar.zzb(), 3);
            zzt zztVar = new zzt();
            zztVar.zza(zzasdVar.zzc());
            zztVar.zzn(this.zzb);
            zztVar.zzo(MimeTypes.APPLICATION_DVBSUBS);
            zztVar.zzr(Collections.singletonList(zzasaVar.zzb));
            zztVar.zze(zzasaVar.zza);
            zzaiaVarZzt.zzD(zztVar.zzQ());
            zzaiaVarArr[i2] = zzaiaVarZzt;
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        if ((i2 & 4) == 0) {
            return;
        }
        this.zzd = true;
        this.zzg = j;
        this.zzf = 0;
        this.zze = 2;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        if (this.zzd) {
            if (this.zze != 2 || zzg(zzeyVar, 32)) {
                if (this.zze != 1 || zzg(zzeyVar, 0)) {
                    int iZzg = zzeyVar.zzg();
                    int iZzd = zzeyVar.zzd();
                    for (zzaia zzaiaVar : this.zzc) {
                        zzeyVar.zzh(iZzg);
                        zzaiaVar.zzc(zzeyVar, iZzd);
                    }
                    this.zzf += iZzd;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzf() {
        if (this.zzd) {
            zzgvz.zzh(this.zzg != C.TIME_UNSET);
            for (zzaia zzaiaVar : this.zzc) {
                zzaiaVar.zze(this.zzg, 1, this.zzf, 0, null);
            }
            this.zzd = false;
        }
    }
}

package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzars {
    private final List zza;
    private final zzaia[] zzc;
    private final String zzb = "video/mp2t";
    private final zzhg zzd = new zzhg(new zzhf() { // from class: com.google.android.gms.internal.ads.zzarr
        @Override // com.google.android.gms.internal.ads.zzhf
        public final /* synthetic */ void zza(long j, zzey zzeyVar) {
            this.zza.zzf(j, zzeyVar);
        }
    });

    public zzars(List list, String str) {
        this.zza = list;
        this.zzc = new zzaia[list.size()];
    }

    public final void zza(zzagr zzagrVar, zzasd zzasdVar) {
        int i2 = 0;
        while (true) {
            zzaia[] zzaiaVarArr = this.zzc;
            if (i2 >= zzaiaVarArr.length) {
                return;
            }
            zzasdVar.zza();
            zzaia zzaiaVarZzt = zzagrVar.zzt(zzasdVar.zzb(), 3);
            zzv zzvVar = (zzv) this.zza.get(i2);
            String str = zzvVar.zzp;
            boolean z = true;
            if (!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) {
                z = false;
            }
            zzgvz.zzf(z, "Invalid closed caption MIME type provided: %s", str);
            String strZzc = zzvVar.zza;
            if (strZzc == null) {
                strZzc = zzasdVar.zzc();
            }
            zzt zztVar = new zzt();
            zztVar.zza(strZzc);
            zztVar.zzn(this.zzb);
            zztVar.zzo(str);
            zztVar.zzf(zzvVar.zze);
            zztVar.zze(zzvVar.zzd);
            zztVar.zzN(zzvVar.zzO);
            zztVar.zzr(zzvVar.zzs);
            zzaiaVarZzt.zzD(zztVar.zzQ());
            zzaiaVarArr[i2] = zzaiaVarZzt;
            i2++;
        }
    }

    public final void zzb(int i2) {
        this.zzd.zza(i2);
    }

    public final void zzc(long j, zzey zzeyVar) {
        this.zzd.zzc(j, zzeyVar);
    }

    public final void zzd() {
        this.zzd.zze();
    }

    public final void zze() {
        this.zzd.zze();
    }

    public final /* synthetic */ void zzf(long j, zzey zzeyVar) {
        zzagb.zza(j, zzeyVar, this.zzc);
    }
}

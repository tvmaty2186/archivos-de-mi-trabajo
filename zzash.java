package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzash {
    private final List zza;
    private final String zzb = "video/mp2t";
    private final zzaia[] zzc;
    private final zzhg zzd;

    public zzash(List list, String str) {
        this.zza = list;
        this.zzc = new zzaia[list.size()];
        zzhg zzhgVar = new zzhg(new zzhf() { // from class: com.google.android.gms.internal.ads.zzasg
            @Override // com.google.android.gms.internal.ads.zzhf
            public final /* synthetic */ void zza(long j, zzey zzeyVar) {
                this.zza.zzc(j, zzeyVar);
            }
        });
        this.zzd = zzhgVar;
        zzhgVar.zza(3);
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
            zzt zztVar = new zzt();
            zztVar.zza(zzasdVar.zzc());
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

    public final void zzb(long j, zzey zzeyVar) {
        if (zzeyVar.zzd() < 9) {
            return;
        }
        int iZzB = zzeyVar.zzB();
        int iZzB2 = zzeyVar.zzB();
        int iZzs = zzeyVar.zzs();
        if (iZzB == 434 && iZzB2 == 1195456820 && iZzs == 3) {
            this.zzd.zzc(j, zzeyVar);
        }
    }

    public final /* synthetic */ void zzc(long j, zzey zzeyVar) {
        zzagb.zzb(j, zzeyVar, this.zzc);
    }
}

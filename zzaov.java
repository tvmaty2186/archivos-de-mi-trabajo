package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaov implements zzaoh {
    private final zzey zza = new zzey();
    private final zzey zzb = new zzey();
    private final zzaou zzc = new zzaou();

    @Nullable
    private Inflater zzd;

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i2, int i3, zzaog zzaogVar, zzdu zzduVar) {
        zzey zzeyVar = this.zza;
        zzeyVar.zzb(bArr, i3 + i2);
        zzeyVar.zzh(i2);
        if (this.zzd == null) {
            this.zzd = new Inflater();
        }
        zzey zzeyVar2 = this.zzb;
        if (zzfq.zzQ(zzeyVar, zzeyVar2, this.zzd)) {
            zzeyVar.zzb(zzeyVar2.zzi(), zzeyVar2.zze());
        }
        zzaou zzaouVar = this.zzc;
        zzaouVar.zzb();
        ArrayList arrayList = new ArrayList();
        while (zzeyVar.zzd() >= 3) {
            int iZze = zzeyVar.zze();
            int iZzs = zzeyVar.zzs();
            int iZzt = zzeyVar.zzt();
            int iZzg = zzeyVar.zzg() + iZzt;
            zzcy zzcyVarZza = null;
            if (iZzg > iZze) {
                zzeyVar.zzh(iZze);
            } else {
                if (iZzs != 128) {
                    switch (iZzs) {
                        case 20:
                            zzaouVar.zzc(zzeyVar, iZzt);
                            break;
                        case 21:
                            zzaouVar.zzd(zzeyVar, iZzt);
                            break;
                        case 22:
                            zzaouVar.zze(zzeyVar, iZzt);
                            break;
                    }
                } else {
                    zzcyVarZza = zzaouVar.zza();
                    zzaouVar.zzb();
                }
                zzeyVar.zzh(iZzg);
            }
            if (zzcyVarZza != null) {
                arrayList.add(zzcyVarZza);
            }
        }
        zzduVar.zza(new zzanz(arrayList, C.TIME_UNSET, C.TIME_UNSET));
    }
}

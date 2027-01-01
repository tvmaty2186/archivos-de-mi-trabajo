package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzapp implements zzaoh {
    private final zzey zza = new zzey();

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i2, int i3, zzaog zzaogVar, zzdu zzduVar) {
        zzcy zzcyVarZzr;
        zzey zzeyVar = this.zza;
        zzeyVar.zzb(bArr, i3 + i2);
        zzeyVar.zzh(i2);
        ArrayList arrayList = new ArrayList();
        while (zzeyVar.zzd() > 0) {
            zzgvz.zzb(zzeyVar.zzd() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iZzB = zzeyVar.zzB() - 8;
            if (zzeyVar.zzB() == 1987343459) {
                CharSequence charSequenceZzc = null;
                zzcx zzcxVarZzb = null;
                while (iZzB > 0) {
                    zzgvz.zzb(iZzB >= 8, "Incomplete vtt cue box header found.");
                    int iZzB2 = zzeyVar.zzB();
                    int iZzB3 = zzeyVar.zzB();
                    int i4 = iZzB - 8;
                    int i5 = iZzB2 - 8;
                    String strZzk = zzfq.zzk(zzeyVar.zzi(), zzeyVar.zzg(), i5);
                    zzeyVar.zzk(i5);
                    if (iZzB3 == 1937011815) {
                        zzcxVarZzb = zzapy.zzb(strZzk);
                    } else if (iZzB3 == 1885436268) {
                        charSequenceZzc = zzapy.zzc(null, strZzk.trim(), Collections.EMPTY_LIST);
                    }
                    iZzB = i4 - i5;
                }
                if (charSequenceZzc == null) {
                    charSequenceZzc = "";
                }
                if (zzcxVarZzb != null) {
                    zzcxVarZzb.zza(charSequenceZzc);
                    zzcyVarZzr = zzcxVarZzb.zzr();
                } else {
                    Pattern pattern = zzapy.zza;
                    zzapx zzapxVar = new zzapx();
                    zzapxVar.zzc = charSequenceZzc;
                    zzcyVarZzr = zzapxVar.zza().zzr();
                }
                arrayList.add(zzcyVarZzr);
            } else {
                zzeyVar.zzk(iZzB);
            }
        }
        zzduVar.zza(new zzanz(arrayList, C.TIME_UNSET, C.TIME_UNSET));
    }
}

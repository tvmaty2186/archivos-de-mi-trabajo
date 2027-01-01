package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzapo implements zzaoh {
    public static final zzanz zza = new zzanz(zzgzb.zzi(), C.TIME_UNSET, C.TIME_UNSET);
    private final zzey zzb = new zzey();
    private final zzey zzc = new zzey();
    private final zzapn zzd;

    @Nullable
    private Inflater zze;

    public zzapo(List list) {
        zzapn zzapnVar = new zzapn();
        this.zzd = zzapnVar;
        zzapnVar.zza(new String((byte[]) list.get(0), StandardCharsets.UTF_8));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i2, int i3, zzaog zzaogVar, zzdu zzduVar) {
        zzanz zzanzVar;
        zzey zzeyVar = this.zzb;
        zzeyVar.zzb(bArr, i3 + i2);
        zzeyVar.zzh(i2);
        if (this.zze == null) {
            this.zze = new Inflater();
        }
        zzey zzeyVar2 = this.zzc;
        if (zzfq.zzQ(zzeyVar, zzeyVar2, this.zze)) {
            zzeyVar.zzb(zzeyVar2.zzi(), zzeyVar2.zze());
        }
        zzapn zzapnVar = this.zzd;
        zzapnVar.zzc();
        int iZzd = zzeyVar.zzd();
        if (iZzd < 2 || zzeyVar.zzt() != iZzd) {
            zzanzVar = zza;
        } else {
            zzapnVar.zzd(zzeyVar);
            long jZzf = zzapnVar.zzf();
            zzcy zzcyVarZzb = zzapnVar.zzb(zzeyVar);
            long jZzf2 = C.TIME_UNSET;
            if (jZzf != C.TIME_UNSET) {
                if (zzapnVar.zze() != C.TIME_UNSET) {
                    if (zzapnVar.zzf() > zzapnVar.zze()) {
                        jZzf2 = zzapnVar.zzf() - zzapnVar.zze();
                    } else {
                        jZzf2 = zzapnVar.zzf();
                    }
                } else {
                    jZzf2 = zzapnVar.zzf();
                }
            }
            zzanzVar = new zzanz(zzcyVarZzb != null ? zzgzb.zzj(zzcyVarZzb) : zzgzb.zzi(), zzapnVar.zze(), jZzf2);
        }
        zzduVar.zza(zzanzVar);
    }
}

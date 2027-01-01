package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqe implements zzago {
    private final zzaqf zza = new zzaqf(null, 0, MimeTypes.AUDIO_AC3);
    private final zzey zzb = new zzey(2786);
    private boolean zzc;

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = new zzey(10);
        int i2 = 0;
        while (true) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 10);
            zzeyVar.zzh(0);
            if (zzeyVar.zzx() != 4801587) {
                break;
            }
            zzeyVar.zzk(3);
            int iZzG = zzeyVar.zzG();
            i2 += iZzG + 10;
            zzagpVar.zzk(iZzG);
        }
        zzagpVar.zzl();
        zzagpVar.zzk(i2);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 6);
            zzeyVar.zzh(0);
            if (zzeyVar.zzt() != 2935) {
                zzagpVar.zzl();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                zzagpVar.zzk(i4);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int iZzd = zzafo.zzd(zzeyVar.zzi());
                if (iZzd == -1) {
                    return false;
                }
                zzagpVar.zzk(iZzd - 6);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zza.zzb(zzagrVar, new zzasd(Integer.MIN_VALUE, 0, 1));
        zzagrVar.zzw();
        zzagrVar.zzx(new zzahq(C.TIME_UNSET, 0L));
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        zzey zzeyVar = this.zzb;
        int iZza = zzagpVar.zza(zzeyVar.zzi(), 0, 2786);
        if (iZza == -1) {
            return -1;
        }
        zzeyVar.zzh(0);
        zzeyVar.zzf(iZza);
        if (!this.zzc) {
            this.zza.zzc(0L, 4);
            this.zzc = true;
        }
        this.zza.zzd(zzeyVar);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzc = false;
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}

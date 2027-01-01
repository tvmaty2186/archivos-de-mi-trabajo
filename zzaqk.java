package com.google.android.gms.internal.ads;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqk implements zzago {
    private final zzaql zza;
    private final zzey zzb;
    private final zzey zzc;
    private final zzet zzd;
    private zzagr zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private boolean zzi;

    public zzaqk(int i2) {
        this.zza = new zzaql(true, null, 0, MimeTypes.AUDIO_AAC);
        this.zzb = new zzey(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
        this.zzg = -1L;
        zzey zzeyVar = new zzey(10);
        this.zzc = zzeyVar;
        byte[] bArrZzi = zzeyVar.zzi();
        this.zzd = new zzet(bArrZzi, bArrZzi.length);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar;
        int i2 = 0;
        while (true) {
            zzeyVar = this.zzc;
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
        if (this.zzg == -1) {
            this.zzg = i2;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = i2;
        do {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
            zzeyVar.zzh(0);
            if (zzaql.zze(zzeyVar.zzt())) {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
                zzet zzetVar = this.zzd;
                zzetVar.zzf(14);
                int iZzj = zzetVar.zzj(13);
                if (iZzj <= 6) {
                    i5++;
                    zzagpVar.zzl();
                    zzagpVar.zzk(i5);
                } else {
                    zzagpVar.zzk(iZzj - 6);
                    i4 += iZzj;
                }
            } else {
                i5++;
                zzagpVar.zzl();
                zzagpVar.zzk(i5);
            }
            i3 = 0;
            i4 = 0;
        } while (i5 - i2 < 8192);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zze = zzagrVar;
        this.zza.zzb(zzagrVar, new zzasd(Integer.MIN_VALUE, 0, 1));
        zzagrVar.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        this.zze.getClass();
        zzey zzeyVar = this.zzb;
        int iZza = zzagpVar.zza(zzeyVar.zzi(), 0, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
        if (!this.zzi) {
            this.zze.zzx(new zzahq(C.TIME_UNSET, 0L));
            this.zzi = true;
        }
        if (iZza == -1) {
            return -1;
        }
        zzeyVar.zzh(0);
        zzeyVar.zzf(iZza);
        if (!this.zzh) {
            this.zza.zzc(this.zzf, 4);
            this.zzh = true;
        }
        this.zza.zzd(zzeyVar);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzh = false;
        this.zza.zza();
        this.zzf = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public zzaqk() {
        throw null;
    }
}

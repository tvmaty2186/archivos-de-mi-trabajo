package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzanp {
    private final zzanq zza = new zzanq();
    private final zzey zzb = new zzey(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    private int zzc = -1;
    private int zzd;
    private boolean zze;

    private final int zzf(int i2) {
        int i3;
        int i4 = 0;
        this.zzd = 0;
        do {
            int i5 = this.zzd;
            int i6 = i2 + i5;
            zzanq zzanqVar = this.zza;
            if (i6 >= zzanqVar.zzc) {
                break;
            }
            this.zzd = i5 + 1;
            i3 = zzanqVar.zzf[i6];
            i4 += i3;
        } while (i3 == 255);
        return i4;
    }

    public final void zza() {
        this.zza.zza();
        this.zzb.zza(0);
        this.zzc = -1;
        this.zze = false;
    }

    public final boolean zzb(zzagp zzagpVar) throws IOException {
        if (this.zze) {
            this.zze = false;
            this.zzb.zza(0);
        }
        while (true) {
            if (this.zze) {
                return true;
            }
            int i2 = this.zzc;
            if (i2 < 0) {
                zzanq zzanqVar = this.zza;
                if (!zzanqVar.zzb(zzagpVar, -1L) || !zzanqVar.zzc(zzagpVar, true)) {
                    return false;
                }
                int iZzf = zzanqVar.zzd;
                if ((zzanqVar.zza & 1) == 1 && this.zzb.zze() == 0) {
                    iZzf += zzf(0);
                    i2 = this.zzd;
                } else {
                    i2 = 0;
                }
                if (!zzags.zzd(zzagpVar, iZzf)) {
                    return false;
                }
                this.zzc = i2;
            }
            int iZzf2 = zzf(i2);
            int i3 = this.zzc + this.zzd;
            if (iZzf2 > 0) {
                zzey zzeyVar = this.zzb;
                zzeyVar.zzc(zzeyVar.zze() + iZzf2);
                if (!zzags.zzc(zzagpVar, zzeyVar.zzi(), zzeyVar.zze(), iZzf2)) {
                    return false;
                }
                zzeyVar.zzf(zzeyVar.zze() + iZzf2);
                this.zze = this.zza.zzf[i3 + (-1)] != 255;
            }
            if (i3 == this.zza.zzc) {
                i3 = -1;
            }
            this.zzc = i3;
        }
    }

    public final zzanq zzc() {
        return this.zza;
    }

    public final zzey zzd() {
        return this.zzb;
    }

    public final void zze() {
        zzey zzeyVar = this.zzb;
        if (zzeyVar.zzi().length == 65025) {
            return;
        }
        zzeyVar.zzb(Arrays.copyOf(zzeyVar.zzi(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, zzeyVar.zze())), zzeyVar.zze());
    }
}

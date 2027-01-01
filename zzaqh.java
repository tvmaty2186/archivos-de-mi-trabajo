package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqh implements zzago {
    private final zzaqi zza = new zzaqi(null, 0, "audio/ac4");
    private final zzey zzb = new zzey(16384);
    private boolean zzc;

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        int i2;
        zzey zzeyVar = new zzey(10);
        int i3 = 0;
        while (true) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 10);
            zzeyVar.zzh(0);
            if (zzeyVar.zzx() != 4801587) {
                break;
            }
            zzeyVar.zzk(3);
            int iZzG = zzeyVar.zzG();
            i3 += iZzG + 10;
            zzagpVar.zzk(iZzG);
        }
        zzagpVar.zzl();
        zzagpVar.zzk(i3);
        int i4 = 0;
        int i5 = i3;
        while (true) {
            int i6 = 7;
            zzagpVar.zzi(zzeyVar.zzi(), 0, 7);
            zzeyVar.zzh(0);
            int iZzt = zzeyVar.zzt();
            if (iZzt == 44096 || iZzt == 44097) {
                i4++;
                if (i4 >= 4) {
                    return true;
                }
                byte[] bArrZzi = zzeyVar.zzi();
                if (bArrZzi.length < 7) {
                    i2 = -1;
                } else {
                    int i7 = ((bArrZzi[2] & 255) << 8) | (bArrZzi[3] & 255);
                    if (i7 == 65535) {
                        i7 = ((bArrZzi[4] & 255) << 16) | ((bArrZzi[5] & 255) << 8) | (bArrZzi[6] & 255);
                    } else {
                        i6 = 4;
                    }
                    if (iZzt == 44097) {
                        i6 += 2;
                    }
                    i2 = i7 + i6;
                }
                if (i2 == -1) {
                    return false;
                }
                zzagpVar.zzk(i2 - 7);
            } else {
                zzagpVar.zzl();
                i5++;
                if (i5 - i3 >= 8192) {
                    return false;
                }
                zzagpVar.zzk(i5);
                i4 = 0;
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
        int iZza = zzagpVar.zza(zzeyVar.zzi(), 0, 16384);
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

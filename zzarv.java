package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzarv {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzfn zza = new zzfn(0);
    private long zzf = C.TIME_UNSET;
    private long zzg = C.TIME_UNSET;
    private long zzh = C.TIME_UNSET;
    private final zzey zzb = new zzey();

    public zzarv(int i2) {
    }

    private final int zze(zzagp zzagpVar) {
        byte[] bArr = zzfq.zzb;
        int length = bArr.length;
        this.zzb.zzb(bArr, 0);
        this.zzc = true;
        zzagpVar.zzl();
        return 0;
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final int zzb(zzagp zzagpVar, zzaho zzahoVar, int i2) throws IOException {
        if (i2 <= 0) {
            zze(zzagpVar);
            return 0;
        }
        boolean z = this.zze;
        long j = C.TIME_UNSET;
        if (z) {
            if (this.zzg == C.TIME_UNSET) {
                zze(zzagpVar);
                return 0;
            }
            if (this.zzd) {
                long j2 = this.zzf;
                if (j2 == C.TIME_UNSET) {
                    zze(zzagpVar);
                    return 0;
                }
                zzfn zzfnVar = this.zza;
                this.zzh = zzfnVar.zzf(this.zzg) - zzfnVar.zze(j2);
                zze(zzagpVar);
                return 0;
            }
            int iMin = (int) Math.min(112800L, zzagpVar.zzo());
            if (zzagpVar.zzn() != 0) {
                zzahoVar.zza = 0L;
                return 1;
            }
            zzey zzeyVar = this.zzb;
            zzeyVar.zza(iMin);
            zzagpVar.zzl();
            zzagpVar.zzi(zzeyVar.zzi(), 0, iMin);
            int iZze = zzeyVar.zze();
            for (int iZzg = zzeyVar.zzg(); iZzg < iZze; iZzg++) {
                if (zzeyVar.zzi()[iZzg] == 71) {
                    long jZzb = zzasf.zzb(zzeyVar, iZzg, i2);
                    if (jZzb != C.TIME_UNSET) {
                        j = jZzb;
                        break;
                    }
                }
            }
            this.zzf = j;
            this.zzd = true;
            return 0;
        }
        long jZzo = zzagpVar.zzo();
        int iMin2 = (int) Math.min(112800L, jZzo);
        long j3 = jZzo - ((long) iMin2);
        if (zzagpVar.zzn() != j3) {
            zzahoVar.zza = j3;
            return 1;
        }
        zzey zzeyVar2 = this.zzb;
        zzeyVar2.zza(iMin2);
        zzagpVar.zzl();
        zzagpVar.zzi(zzeyVar2.zzi(), 0, iMin2);
        int iZzg2 = zzeyVar2.zzg();
        int iZze2 = zzeyVar2.zze();
        for (int i3 = iZze2 - 188; i3 >= iZzg2; i3--) {
            byte[] bArrZzi = zzeyVar2.zzi();
            int i4 = 0;
            for (int i5 = -4; i5 <= 4; i5++) {
                int i6 = (i5 * 188) + i3;
                if (i6 >= iZzg2 && i6 < iZze2 && bArrZzi[i6] == 71) {
                    i4++;
                    if (i4 == 5) {
                        long jZzb2 = zzasf.zzb(zzeyVar2, i3, i2);
                        if (jZzb2 == C.TIME_UNSET) {
                            break;
                        }
                        j = jZzb2;
                        break;
                    }
                } else {
                    i4 = 0;
                }
            }
        }
        this.zzg = j;
        this.zze = true;
        return 0;
    }

    public final long zzc() {
        return this.zzh;
    }

    public final zzfn zzd() {
        return this.zza;
    }
}

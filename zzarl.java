package com.google.android.gms.internal.ads;

import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzarl {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzfn zza = new zzfn(0);
    private long zzf = C.TIME_UNSET;
    private long zzg = C.TIME_UNSET;
    private long zzh = C.TIME_UNSET;
    private final zzey zzb = new zzey();

    public static long zze(zzey zzeyVar) {
        int iZzg = zzeyVar.zzg();
        if (zzeyVar.zzd() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        zzeyVar.zzm(bArr, 0, 9);
        zzeyVar.zzh(iZzg);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return C.TIME_UNSET;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return C.TIME_UNSET;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return C.TIME_UNSET;
        }
        long j = b;
        long j2 = b2;
        long j3 = (248 & j2) >> 3;
        long j4 = (j2 & 3) << 13;
        return j4 | ((bArr[1] & 255) << 20) | ((j & 3) << 28) | (((j & 56) >> 3) << 30) | (j3 << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
    }

    private final int zzf(zzagp zzagpVar) {
        byte[] bArr = zzfq.zzb;
        int length = bArr.length;
        this.zzb.zzb(bArr, 0);
        this.zzc = true;
        zzagpVar.zzl();
        return 0;
    }

    private static final int zzg(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final zzfn zzb() {
        return this.zza;
    }

    public final int zzc(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        boolean z = this.zze;
        long j = C.TIME_UNSET;
        if (!z) {
            long jZzo = zzagpVar.zzo();
            int iMin = (int) Math.min(Const.REPORT_TIME_INTERVAL, jZzo);
            long j2 = jZzo - ((long) iMin);
            if (zzagpVar.zzn() != j2) {
                zzahoVar.zza = j2;
                return 1;
            }
            zzey zzeyVar = this.zzb;
            zzeyVar.zza(iMin);
            zzagpVar.zzl();
            zzagpVar.zzi(zzeyVar.zzi(), 0, iMin);
            int iZzg = zzeyVar.zzg();
            for (int iZze = zzeyVar.zze() - 4; iZze >= iZzg; iZze--) {
                if (zzg(zzeyVar.zzi(), iZze) == 442) {
                    zzeyVar.zzh(iZze + 4);
                    long jZze = zze(zzeyVar);
                    if (jZze != C.TIME_UNSET) {
                        j = jZze;
                        break;
                    }
                }
            }
            this.zzg = j;
            this.zze = true;
            return 0;
        }
        if (this.zzg == C.TIME_UNSET) {
            zzf(zzagpVar);
            return 0;
        }
        if (this.zzd) {
            long j3 = this.zzf;
            if (j3 == C.TIME_UNSET) {
                zzf(zzagpVar);
                return 0;
            }
            zzfn zzfnVar = this.zza;
            this.zzh = zzfnVar.zzf(this.zzg) - zzfnVar.zze(j3);
            zzf(zzagpVar);
            return 0;
        }
        int iMin2 = (int) Math.min(Const.REPORT_TIME_INTERVAL, zzagpVar.zzo());
        if (zzagpVar.zzn() != 0) {
            zzahoVar.zza = 0L;
            return 1;
        }
        zzey zzeyVar2 = this.zzb;
        zzeyVar2.zza(iMin2);
        zzagpVar.zzl();
        zzagpVar.zzi(zzeyVar2.zzi(), 0, iMin2);
        int iZze2 = zzeyVar2.zze();
        for (int iZzg2 = zzeyVar2.zzg(); iZzg2 < iZze2 - 3; iZzg2++) {
            if (zzg(zzeyVar2.zzi(), iZzg2) == 442) {
                zzeyVar2.zzh(iZzg2 + 4);
                long jZze2 = zze(zzeyVar2);
                if (jZze2 != C.TIME_UNSET) {
                    j = jZze2;
                    break;
                }
            }
        }
        this.zzf = j;
        this.zzd = true;
        return 0;
    }

    public final long zzd() {
        return this.zzh;
    }
}

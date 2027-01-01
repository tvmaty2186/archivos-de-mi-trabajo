package com.google.android.gms.internal.ads;

import android.util.Pair;
import defpackage.k5c;
import defpackage.v10;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzasp {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};
    private static final byte[] zzc = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = new zzey(8);
        int i2 = zzaso.zza(zzagpVar, zzeyVar).zza;
        if (i2 != 1380533830 && i2 != 1380333108) {
            return false;
        }
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        zzeyVar.zzh(0);
        int iZzB = zzeyVar.zzB();
        if (iZzB == 1463899717) {
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iZzB).length() + 23);
        sb.append("Unsupported form type: ");
        sb.append(iZzB);
        zzeh.zze("WavHeaderReader", sb.toString());
        return false;
    }

    public static zzasn zzb(zzagp zzagpVar) throws IOException {
        byte[] bArr;
        int i2;
        byte[] bArr2;
        int i3;
        zzey zzeyVar = new zzey(16);
        long j = zzd(1718449184, zzagpVar, zzeyVar).zzb;
        zzgvz.zzh(j >= 16);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 16);
        zzeyVar.zzh(0);
        int iZzu = zzeyVar.zzu();
        int iZzu2 = zzeyVar.zzu();
        int iZzI = zzeyVar.zzI();
        int iZzI2 = zzeyVar.zzI();
        int iZzu3 = zzeyVar.zzu();
        int iZzu4 = zzeyVar.zzu();
        int i4 = ((int) j) - 16;
        if (i4 > 0) {
            bArr = new byte[i4];
            zzagpVar.zzi(bArr, 0, i4);
            if (iZzu == 65534) {
                if (i4 == 24) {
                    zzey zzeyVar2 = new zzey(bArr);
                    zzeyVar2.zzu();
                    int iZzu5 = zzeyVar2.zzu();
                    if (iZzu5 != 0 && iZzu5 != iZzu4) {
                        StringBuilder sb = new StringBuilder(String.valueOf(iZzu4).length() + String.valueOf(iZzu5).length() + 33 + 19);
                        v10.p(iZzu5, iZzu4, "validBits ( ", ")  != bitsPerSample( ", sb);
                        sb.append(") are not supported");
                        throw zzat.zzc(sb.toString());
                    }
                    int iZzI3 = zzeyVar2.zzI();
                    if (!zzfx.zza(iZzI3, iZzu2)) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZzI3).length() + 57 + String.valueOf(iZzu2).length());
                        sb2.append("Channel mask ");
                        sb2.append(iZzI3);
                        sb2.append(" is invalid or does not match channel count ");
                        sb2.append(iZzu2);
                        throw zzat.zzc(sb2.toString());
                    }
                    int iZzu6 = zzeyVar2.zzu();
                    byte[] bArr3 = new byte[14];
                    zzeyVar2.zzm(bArr3, 0, 14);
                    if (!Arrays.equals(bArr3, zzb) && !Arrays.equals(bArr3, zzc)) {
                        throw zzat.zzc("invalid wav format extension guid");
                    }
                    i3 = iZzI3;
                    bArr2 = bArr;
                    i2 = iZzu6;
                } else {
                    bArr2 = bArr;
                    i2 = 65534;
                }
                zzagpVar.zzf((int) (zzagpVar.zzm() - zzagpVar.zzn()));
                return new zzasn(i2, iZzu2, iZzI, iZzI2, iZzu3, iZzu4, bArr2, i3);
            }
            i3 = 0;
            zzagpVar.zzf((int) (zzagpVar.zzm() - zzagpVar.zzn()));
            return new zzasn(i2, iZzu2, iZzI, iZzI2, iZzu3, iZzu4, bArr2, i3);
        }
        bArr = zzfq.zzb;
        i2 = iZzu;
        bArr2 = bArr;
        i3 = 0;
        zzagpVar.zzf((int) (zzagpVar.zzm() - zzagpVar.zzn()));
        return new zzasn(i2, iZzu2, iZzI, iZzI2, iZzu3, iZzu4, bArr2, i3);
    }

    public static Pair zzc(zzagp zzagpVar) throws IOException {
        zzagpVar.zzl();
        zzaso zzasoVarZzd = zzd(1684108385, zzagpVar, new zzey(8));
        zzagpVar.zzf(8);
        return Pair.create(Long.valueOf(zzagpVar.zzn()), Long.valueOf(zzasoVarZzd.zzb));
    }

    private static zzaso zzd(int i2, zzagp zzagpVar, zzey zzeyVar) throws IOException {
        zzaso zzasoVarZza = zzaso.zza(zzagpVar, zzeyVar);
        while (true) {
            int i3 = zzasoVarZza.zza;
            if (i3 == i2) {
                return zzasoVarZza;
            }
            k5c.v(new StringBuilder(String.valueOf(i3).length() + 28), "Ignoring unknown WAV chunk: ", i3, "WavHeaderReader");
            long j = zzasoVarZza.zzb;
            long j2 = 8 + j;
            if ((1 & j) != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 40);
                sb.append("Chunk is too large (~2GB+) to skip; id: ");
                sb.append(i3);
                throw zzat.zzc(sb.toString());
            }
            zzagpVar.zzf((int) j2);
            zzasoVarZza = zzaso.zza(zzagpVar, zzeyVar);
        }
    }
}

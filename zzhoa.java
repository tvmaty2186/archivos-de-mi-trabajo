package com.google.android.gms.internal.ads;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhoa {
    static final long[] zza;
    static final long[] zzb;
    static final long[] zzc;
    static final zzhnt[][] zzd;
    static final zzhnt[] zze;
    private static final BigInteger zzf;
    private static final BigInteger zzg;
    private static final BigInteger zzh;
    private static final BigInteger zzi;

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        zzf = bigIntegerSubtract;
        BigInteger bigIntegerMod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        zzg = bigIntegerMod;
        BigInteger bigIntegerMod2 = BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        zzh = bigIntegerMod2;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerModPow = bigIntegerValueOf.modPow(bigIntegerSubtract.subtract(bigInteger).divide(BigInteger.valueOf(4L)), bigIntegerSubtract);
        zzi = bigIntegerModPow;
        zzhnz zzhnzVar = new zzhnz(null);
        zzhnzVar.zzd(BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract));
        BigInteger bigIntegerZzc = zzhnzVar.zzc();
        BigInteger bigIntegerMultiply = bigIntegerZzc.pow(2).subtract(bigInteger).multiply(bigIntegerMod.multiply(bigIntegerZzc.pow(2)).add(bigInteger).modInverse(bigIntegerSubtract));
        BigInteger bigIntegerModPow2 = bigIntegerMultiply.modPow(bigIntegerSubtract.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), bigIntegerSubtract);
        if (!bigIntegerModPow2.pow(2).subtract(bigIntegerMultiply).mod(bigIntegerSubtract).equals(BigInteger.ZERO)) {
            bigIntegerModPow2 = bigIntegerModPow2.multiply(bigIntegerModPow).mod(bigIntegerSubtract);
        }
        if (bigIntegerModPow2.testBit(0)) {
            bigIntegerModPow2 = bigIntegerSubtract.subtract(bigIntegerModPow2);
        }
        zzhnzVar.zzb(bigIntegerModPow2);
        zza = zzhof.zzg(zzb(bigIntegerMod));
        zzb = zzhof.zzg(zzb(bigIntegerMod2));
        zzc = zzhof.zzg(zzb(bigIntegerModPow));
        zzd = (zzhnt[][]) Array.newInstance((Class<?>) zzhnt.class, 32, 8);
        zzhnz zzhnzVarZza = zzhnzVar;
        for (int i2 = 0; i2 < 32; i2++) {
            zzhnz zzhnzVarZza2 = zzhnzVarZza;
            for (int i3 = 0; i3 < 8; i3++) {
                zzd[i2][i3] = zzc(zzhnzVarZza2);
                zzhnzVarZza2 = zza(zzhnzVarZza2, zzhnzVarZza);
            }
            for (int i4 = 0; i4 < 8; i4++) {
                zzhnzVarZza = zza(zzhnzVarZza, zzhnzVarZza);
            }
        }
        zzhnz zzhnzVarZza3 = zza(zzhnzVar, zzhnzVar);
        zze = new zzhnt[8];
        for (int i5 = 0; i5 < 8; i5++) {
            zze[i5] = zzc(zzhnzVar);
            zzhnzVar = zza(zzhnzVar, zzhnzVarZza3);
        }
    }

    private static zzhnz zza(zzhnz zzhnzVar, zzhnz zzhnzVar2) {
        zzhnz zzhnzVar3 = new zzhnz(null);
        BigInteger bigIntegerMultiply = zzg.multiply(zzhnzVar.zza().multiply(zzhnzVar2.zza()).multiply(zzhnzVar.zzc()).multiply(zzhnzVar2.zzc()));
        BigInteger bigInteger = zzf;
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger);
        BigInteger bigIntegerAdd = zzhnzVar.zza().multiply(zzhnzVar2.zzc()).add(zzhnzVar2.zza().multiply(zzhnzVar.zzc()));
        BigInteger bigInteger2 = BigInteger.ONE;
        zzhnzVar3.zzb(bigIntegerAdd.multiply(bigInteger2.add(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger));
        zzhnzVar3.zzd(zzhnzVar.zzc().multiply(zzhnzVar2.zzc()).add(zzhnzVar.zza().multiply(zzhnzVar2.zza())).multiply(bigInteger2.subtract(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger));
        return zzhnzVar3;
    }

    private static byte[] zzb(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        System.arraycopy(byteArray, 0, bArr, 32 - length, length);
        for (int i2 = 0; i2 < 16; i2++) {
            byte b = bArr[i2];
            int i3 = 31 - i2;
            bArr[i2] = bArr[i3];
            bArr[i3] = b;
        }
        return bArr;
    }

    private static zzhnt zzc(zzhnz zzhnzVar) {
        BigInteger bigIntegerAdd = zzhnzVar.zzc().add(zzhnzVar.zza());
        BigInteger bigInteger = zzf;
        return new zzhnt(zzhof.zzg(zzb(bigIntegerAdd.mod(bigInteger))), zzhof.zzg(zzb(zzhnzVar.zzc().subtract(zzhnzVar.zza()).mod(bigInteger))), zzhof.zzg(zzb(zzh.multiply(zzhnzVar.zza()).multiply(zzhnzVar.zzc()).mod(bigInteger))));
    }
}

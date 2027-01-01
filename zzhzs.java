package com.google.android.gms.internal.ads;

import defpackage.do3;
import defpackage.dv9;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhzs extends zziac {
    public static final BigInteger zza = BigInteger.valueOf(65537);
    private final int zzb;
    private final BigInteger zzc;
    private final zzhzr zzd;
    private final zzhzq zze;
    private final zzhzq zzf;
    private final int zzg;

    public /* synthetic */ zzhzs(int i2, BigInteger bigInteger, zzhzr zzhzrVar, zzhzq zzhzqVar, zzhzq zzhzqVar2, int i3, byte[] bArr) {
        this.zzb = i2;
        this.zzc = bigInteger;
        this.zzd = zzhzrVar;
        this.zze = zzhzqVar;
        this.zzf = zzhzqVar2;
        this.zzg = i3;
    }

    public static zzhzp zzb() {
        return new zzhzp(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhzs)) {
            return false;
        }
        zzhzs zzhzsVar = (zzhzs) obj;
        return zzhzsVar.zzb == this.zzb && Objects.equals(zzhzsVar.zzc, this.zzc) && zzhzsVar.zzd == this.zzd && zzhzsVar.zze == this.zze && zzhzsVar.zzf == this.zzf && zzhzsVar.zzg == this.zzg;
    }

    public final int hashCode() {
        return Objects.hash(zzhzs.class, Integer.valueOf(this.zzb), this.zzc, this.zzd, this.zze, this.zzf, Integer.valueOf(this.zzg));
    }

    public final String toString() {
        BigInteger bigInteger = this.zzc;
        zzhzq zzhzqVar = this.zzf;
        zzhzq zzhzqVar2 = this.zze;
        String strValueOf = String.valueOf(this.zzd);
        String strValueOf2 = String.valueOf(zzhzqVar2);
        String strValueOf3 = String.valueOf(zzhzqVar);
        String strValueOf4 = String.valueOf(bigInteger);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        int i2 = this.zzg;
        int length4 = String.valueOf(i2).length();
        int length5 = strValueOf4.length();
        int i3 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 17 + length3 + 19 + length4 + 18 + length5 + 6 + String.valueOf(i3).length() + 13);
        dv9.x(sb, "RSA SSA PSS Parameters (variant: ", strValueOf, ", signature hashType: ", strValueOf2);
        do3.p(i2, ", mgf1 hashType: ", strValueOf3, ", saltLengthBytes: ", sb);
        do3.p(i3, ", publicExponent: ", strValueOf4, ", and ", sb);
        sb.append("-bit modulus)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzd != zzhzr.zzd;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final BigInteger zzd() {
        return this.zzc;
    }

    public final zzhzr zze() {
        return this.zzd;
    }

    public final zzhzq zzf() {
        return this.zze;
    }

    public final zzhzq zzg() {
        return this.zzf;
    }

    public final int zzh() {
        return this.zzg;
    }
}

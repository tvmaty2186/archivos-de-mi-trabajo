package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhzt {
    private zzhzw zza = null;
    private zzidy zzb = null;
    private zzidy zzc = null;
    private zzidy zzd = null;
    private zzidy zze = null;
    private zzidy zzf = null;
    private zzidy zzg = null;

    private zzhzt() {
    }

    public final zzhzt zza(zzhzw zzhzwVar) {
        this.zza = zzhzwVar;
        return this;
    }

    public final zzhzt zzb(zzidy zzidyVar, zzidy zzidyVar2) {
        this.zzc = zzidyVar;
        this.zzd = zzidyVar2;
        return this;
    }

    public final zzhzt zzc(zzidy zzidyVar) {
        this.zzb = zzidyVar;
        return this;
    }

    public final zzhzt zzd(zzidy zzidyVar, zzidy zzidyVar2) {
        this.zze = zzidyVar;
        this.zzf = zzidyVar2;
        return this;
    }

    public final zzhzt zze(zzidy zzidyVar) {
        this.zzg = zzidyVar;
        return this;
    }

    public final zzhzu zzf() throws GeneralSecurityException {
        zzhzw zzhzwVar = this.zza;
        if (zzhzwVar == null) {
            j2b.m("Cannot build without a RSA SSA PKCS1 public key");
            return null;
        }
        if (this.zzc == null || this.zzd == null) {
            j2b.m("Cannot build without prime factors");
            return null;
        }
        if (this.zzb == null) {
            j2b.m("Cannot build without private exponent");
            return null;
        }
        if (this.zze == null || this.zzf == null) {
            j2b.m("Cannot build without prime exponents");
            return null;
        }
        if (this.zzg == null) {
            j2b.m("Cannot build without CRT coefficient");
            return null;
        }
        BigInteger bigIntegerZzd = zzhzwVar.zzf().zzd();
        BigInteger bigIntegerZzd2 = this.zza.zzd();
        BigInteger bigIntegerZzb = this.zzc.zzb(zzhga.zza());
        BigInteger bigIntegerZzb2 = this.zzd.zzb(zzhga.zza());
        BigInteger bigIntegerZzb3 = this.zzb.zzb(zzhga.zza());
        BigInteger bigIntegerZzb4 = this.zze.zzb(zzhga.zza());
        BigInteger bigIntegerZzb5 = this.zzf.zzb(zzhga.zza());
        BigInteger bigIntegerZzb6 = this.zzg.zzb(zzhga.zza());
        if (!bigIntegerZzb.isProbablePrime(10)) {
            j2b.m("p is not a prime");
            return null;
        }
        if (!bigIntegerZzb2.isProbablePrime(10)) {
            j2b.m("q is not a prime");
            return null;
        }
        if (!bigIntegerZzb.multiply(bigIntegerZzb2).equals(bigIntegerZzd2)) {
            j2b.m("Prime p times prime q is not equal to the public key's modulus");
            return null;
        }
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigIntegerZzb.subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigIntegerZzb2.subtract(bigInteger);
        if (!bigIntegerZzd.multiply(bigIntegerZzb3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
            j2b.m("D is invalid.");
            return null;
        }
        if (!bigIntegerZzd.multiply(bigIntegerZzb4).mod(bigIntegerSubtract).equals(bigInteger)) {
            j2b.m("dP is invalid.");
            return null;
        }
        if (!bigIntegerZzd.multiply(bigIntegerZzb5).mod(bigIntegerSubtract2).equals(bigInteger)) {
            j2b.m("dQ is invalid.");
            return null;
        }
        if (bigIntegerZzb2.multiply(bigIntegerZzb6).mod(bigIntegerZzb).equals(bigInteger)) {
            return new zzhzu(this.zza, this.zzc, this.zzd, this.zzb, this.zze, this.zzf, this.zzg, null);
        }
        j2b.m("qInv is invalid.");
        return null;
    }

    public /* synthetic */ zzhzt(byte[] bArr) {
    }
}

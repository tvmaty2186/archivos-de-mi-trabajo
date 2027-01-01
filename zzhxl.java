package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhxl {
    private zzhxo zza = null;
    private zzidy zzb = null;

    private zzhxl() {
    }

    public final zzhxl zza(zzhxo zzhxoVar) {
        this.zza = zzhxoVar;
        return this;
    }

    public final zzhxl zzb(zzidy zzidyVar) {
        this.zzb = zzidyVar;
        return this;
    }

    public final zzhxm zzc() throws GeneralSecurityException {
        zzhxo zzhxoVar = this.zza;
        byte[] bArr = null;
        if (zzhxoVar == null) {
            j2b.m("Cannot build without a ecdsa public key");
            return null;
        }
        zzidy zzidyVar = this.zzb;
        if (zzidyVar == null) {
            j2b.m("Cannot build without a private value");
            return null;
        }
        BigInteger bigIntegerZzb = zzidyVar.zzb(zzhga.zza());
        ECPoint eCPointZzd = zzhxoVar.zzd();
        zzhxg zzhxgVarZzd = zzhxoVar.zzf().zzd();
        BigInteger order = zzhxgVarZzd.zza().getOrder();
        if (bigIntegerZzb.signum() <= 0 || bigIntegerZzb.compareTo(order) >= 0) {
            j2b.m("Invalid private value");
            return null;
        }
        if (zzhoc.zzd(bigIntegerZzb, zzhxgVarZzd.zza()).equals(eCPointZzd)) {
            return new zzhxm(this.zza, this.zzb, bArr);
        }
        j2b.m("Invalid private value");
        return null;
    }

    public /* synthetic */ zzhxl(byte[] bArr) {
    }
}

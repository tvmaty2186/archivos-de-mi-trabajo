package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhmq implements zzhfw {
    private final zzhfw zza;
    private final byte[] zzb;

    private zzhmq(zzhfw zzhfwVar, byte[] bArr) {
        this.zza = zzhfwVar;
        int length = bArr.length;
        if (length == 0 || length == 5) {
            this.zzb = bArr;
        } else {
            zg0.p("identifier has an invalid length");
            throw null;
        }
    }

    public static zzhfw zzb(zzhou zzhouVar) throws GeneralSecurityException {
        zzhgx zzhgxVarZzc = zzhouVar.zzc(zzhga.zza());
        return new zzhmq((zzhfw) zzhok.zza().zzc(zzhgxVarZzc.zzb(), zzhfw.class).zza(zzhgxVarZzc.zzc()), zzhqi.zza(zzhgxVarZzc.zze(), zzhouVar.zzb()).zzc());
    }

    public static zzhfw zzc(zzhfw zzhfwVar, zzidx zzidxVar) {
        return new zzhmq(zzhfwVar, zzidxVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        if (bArr3.length == 0) {
            return this.zza.zza(bArr, bArr2);
        }
        if (zzhqq.zzc(bArr3, bArr)) {
            return this.zza.zza(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        j2b.m("wrong prefix");
        return null;
    }
}

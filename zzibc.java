package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzibc implements zzhhb {
    private final zzhhb zza;
    private final byte[] zzb;
    private final byte[] zzc;

    private zzibc(zzhhb zzhhbVar, byte[] bArr, byte[] bArr2) {
        this.zza = zzhhbVar;
        this.zzb = bArr;
        this.zzc = bArr2;
    }

    public static zzhhb zzb(zzhou zzhouVar) throws GeneralSecurityException {
        zzhgx zzhgxVarZzc = zzhouVar.zzc(zzhga.zza());
        return new zzibc((zzhhb) zzhok.zza().zzc(zzhgxVarZzc.zzb(), zzhhb.class).zza(zzhgxVarZzc.zzc()), zzc(zzhgxVarZzc), zzd(zzhgxVarZzc));
    }

    public static byte[] zzc(zzhgx zzhgxVar) throws GeneralSecurityException {
        return zzhqi.zza(zzhgxVar.zze(), zzhgxVar.zzf()).zzc();
    }

    public static byte[] zzd(zzhgx zzhgxVar) {
        return zzhgxVar.zze().equals(zzhgw.zzc) ? new byte[]{0} : new byte[0];
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        if (length == 0 && this.zzc.length == 0) {
            this.zza.zza(bArr, bArr2);
            return;
        }
        if (!zzhqq.zzc(bArr3, bArr)) {
            j2b.m("Invalid signature (output prefix mismatch)");
            return;
        }
        byte[] bArr4 = this.zzc;
        if (bArr4.length != 0) {
            bArr2 = zzicj.zza(bArr2, bArr4);
        }
        this.zza.zza(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
    }
}

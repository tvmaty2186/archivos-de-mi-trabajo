package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzidn implements zzhgs {
    private static final byte[] zza = {0};
    private final zzhsw zzb;
    private final int zzc;
    private final byte[] zzd;
    private final byte[] zze;

    private zzidn(zzhrd zzhrdVar) throws GeneralSecurityException {
        String strValueOf = String.valueOf(zzhrdVar.zzf().zzg());
        this.zzb = new zzidm("HMAC".concat(strValueOf), new SecretKeySpec(zzhrdVar.zzd().zzc(zzhga.zza()), "HMAC"));
        this.zzc = zzhrdVar.zzf().zzd();
        this.zzd = zzhrdVar.zze().zzc();
        if (zzhrdVar.zzf().zzf().equals(zzhrl.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public static zzhgs zza(zzhqs zzhqsVar) throws GeneralSecurityException {
        return new zzidn(zzhqsVar);
    }

    public static zzhgs zzb(zzhrd zzhrdVar) throws GeneralSecurityException {
        return new zzidn(zzhrdVar);
    }

    public final byte[] zzc(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2 = this.zze;
        int length = bArr2.length;
        byte[] bArr3 = this.zzd;
        return length > 0 ? zzicj.zza(bArr3, this.zzb.zza(zzicj.zza(bArr, bArr2), this.zzc)) : zzicj.zza(bArr3, this.zzb.zza(bArr, this.zzc));
    }

    private zzidn(zzhqs zzhqsVar) throws GeneralSecurityException {
        this.zzb = zzidk.zzb(zzhsu.zzc(zzhsv.zzb(zzhqsVar.zzf().zzc()), zzhqsVar.zzd()));
        this.zzc = zzhqsVar.zzf().zzd();
        this.zzd = zzhqsVar.zze().zzc();
        if (zzhqsVar.zzf().zzf().equals(zzhqy.zzc)) {
            this.zze = Arrays.copyOf(zza, 1);
        } else {
            this.zze = new byte[0];
        }
    }

    public zzidn(zzhsw zzhswVar, int i2) throws GeneralSecurityException {
        this.zzb = zzhswVar;
        this.zzc = i2;
        this.zzd = new byte[0];
        this.zze = new byte[0];
        zzhswVar.zza(new byte[0], i2);
    }
}

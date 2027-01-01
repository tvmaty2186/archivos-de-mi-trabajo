package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfmz {
    public zzfmz() {
        try {
            zzhhl.zza();
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to Configure Aead. ".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.registerAead");
        }
    }

    public static final String zza() {
        byte[] bArrZzb;
        try {
            bArrZzb = zzhhi.zzb(zzhgn.zzh(zzhgf.zza(zzhpi.zza().zzc("AES128_GCM"))), zzhga.zza(), zzhhf.zza());
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to generate key".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.generateKey");
            bArrZzb = new byte[0];
        }
        return Base64.encodeToString(bArrZzb, 11);
    }

    public static final String zzb(byte[] bArr, byte[] bArr2, String str, zzear zzearVar) {
        zzhgn zzhgnVarZzc;
        if (str != null && (zzhgnVarZzc = zzc(str)) != null) {
            try {
                byte[] bArrZza = ((zzhfw) zzhgnVarZzc.zzi(zzhnp.zza(), zzhfw.class)).zza(bArr, bArr2);
                zzearVar.zzc().put("ds", "1");
                return new String(bArrZza, StandardCharsets.UTF_8);
            } catch (UnsupportedOperationException | GeneralSecurityException e) {
                com.google.android.gms.ads.internal.util.zze.zza("Failed to decrypt ".concat(e.toString()));
                com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.decrypt");
                zzearVar.zzc().put("dsf", e.toString());
            }
        }
        return null;
    }

    private static final zzhgn zzc(String str) {
        try {
            return zzhhi.zza(Base64.decode(str, 11), zzhga.zza(), zzhhf.zza());
        } catch (GeneralSecurityException e) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to get keysethandle".concat(e.toString()));
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.getHandle");
            return null;
        }
    }
}

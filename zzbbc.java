package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbbc {
    public static final String zza(@NonNull Context context, @NonNull String str, long j, boolean z) {
        String strEncodeToString = "E";
        try {
            zzazw zzazwVarZza = zzazx.zza();
            zzazwVarZza.zzb(str);
            zzazwVarZza.zza("0.933379543");
            zzazwVarZza.zzd(context.getPackageName());
            zzazwVarZza.zzf((System.currentTimeMillis() - j) / 1000);
            zzazwVarZza.zzc(System.currentTimeMillis() / 1000);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeC)).booleanValue()) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                    if (signatureArr != null && signatureArr.length > 0) {
                        byte[] bArrDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(signatureArr[0].toByteArray());
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            String hexString = Integer.toHexString(b & 255);
                            if (hexString.length() == 1) {
                                sb.append('0');
                            }
                            sb.append(hexString);
                        }
                        strEncodeToString = Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 11);
                    }
                } catch (Exception unused) {
                }
                zzazwVarZza.zzg(strEncodeToString);
            }
            try {
                zzazwVarZza.zze(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused2) {
                zzazwVarZza.zze(-1L);
            }
            zzbad zzbadVarZzc = zzban.zzc(((zzazx) zzazwVarZza.zzbu()).zzaN(), null);
            zzbadVarZzc.zzc(5);
            zzbadVarZzc.zzd(2);
            return Base64.encodeToString(((zzbae) zzbadVarZzc.zzbu()).zzaN(), 11);
        } catch (UnsupportedEncodingException | GeneralSecurityException unused3) {
            return Integer.toString(7);
        }
    }
}

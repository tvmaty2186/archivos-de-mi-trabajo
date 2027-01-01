package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgme implements zzgmd {
    private final Context zza;
    private final zzgsw zzb;
    private final zzgjv zzc;
    private final String zzd;
    private final boolean zze;

    public zzgme(Context context, zzgsw zzgswVar, zzgjv zzgjvVar, zzgfx zzgfxVar) {
        this.zza = context;
        this.zzb = zzgswVar;
        this.zzc = zzgjvVar;
        this.zzd = zzgfxVar.zzd();
        this.zze = zzgfxVar.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzgmd
    public final String zza(boolean z, long j) {
        String strEncodeToString = "E";
        zzgsu zzgsuVarZza = this.zzb.zza(55);
        try {
            zzgsuVarZza.zza();
            zzazw zzazwVarZza = zzazx.zza();
            zzazwVarZza.zzb(this.zzd);
            zzazwVarZza.zza("0.960507516");
            Context context = this.zza;
            zzazwVarZza.zzd(context.getPackageName());
            zzazwVarZza.zzc(System.currentTimeMillis() / 1000);
            zzazwVarZza.zzf((System.currentTimeMillis() - j) / 1000);
            if (this.zze) {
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
                Context context2 = this.zza;
                zzazwVarZza.zze(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused2) {
                zzazwVarZza.zze(-1L);
            }
            zzgjv zzgjvVar = this.zzc;
            if (!zzgjvVar.zzc()) {
                zzgjvVar.zza();
            }
            zzbad zzbadVarZzf = zzgjvVar.zzf(((zzazx) zzazwVarZza.zzbu()).zzaN(), null);
            zzbadVarZzf.zzc(5);
            zzbadVarZzf.zzd(2);
            String strZza = zzggv.zza(((zzbae) zzbadVarZzf.zzbu()).zzaN(), true);
            zzgsuVarZza.zzc();
            return strZza;
        } catch (Throwable th) {
            try {
                zzgsuVarZza.zzb(th);
                throw th;
            } catch (Throwable th2) {
                zzgsuVarZza.zzc();
                throw th2;
            }
        }
    }
}

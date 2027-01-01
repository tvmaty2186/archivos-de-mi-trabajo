package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import android.os.Build;
import defpackage.x7c;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzkm {
    public static String zza(Context context, String str, List list, Executor executor) throws ExecutionException, InterruptedException, PackageManager.NameNotFoundException, CertificateEncodingException {
        if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
            return null;
        }
        final zzuj zzujVarZze = zzuj.zze();
        context.getPackageManager().requestChecksums(str, false, 8, list, new PackageManager$OnChecksumsReadyListener() { // from class: com.google.ads.interactivemedia.v3.internal.zzkl
            public final /* synthetic */ void onChecksumsReady(List list2) {
                zzuj zzujVar = zzujVarZze;
                if (list2 == null) {
                    zzujVar.zza((Object) null);
                    return;
                }
                try {
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ApkChecksum apkChecksumB = x7c.b(list2.get(i2));
                        if (apkChecksumB.getType() == 8) {
                            zzujVar.zza(zziy.zza(apkChecksumB.getValue()));
                            return;
                        }
                    }
                    zzujVar.zza((Object) null);
                } catch (Throwable unused) {
                    zzujVar.zza((Object) null);
                }
            }
        });
        return (String) zzujVarZze.get();
    }
}

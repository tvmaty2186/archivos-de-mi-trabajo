package com.google.android.gms.internal.ads;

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
/* JADX INFO: loaded from: classes6.dex */
public final class zzbeh {
    public static String zza(Context context, String str, List list, Executor executor) throws ExecutionException, InterruptedException, PackageManager.NameNotFoundException, CertificateEncodingException {
        if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
            return null;
        }
        final zzhfd zzhfdVarZze = zzhfd.zze();
        context.getPackageManager().requestChecksums(str, false, 8, list, new PackageManager$OnChecksumsReadyListener() { // from class: com.google.android.gms.internal.ads.zzbeg
            public final /* synthetic */ void onChecksumsReady(List list2) {
                zzhfd zzhfdVar = zzhfdVarZze;
                if (list2 == null) {
                    zzhfdVar.zza((Object) null);
                    return;
                }
                try {
                    int size = list2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ApkChecksum apkChecksumB = x7c.b(list2.get(i2));
                        if (apkChecksumB.getType() == 8) {
                            zzhfdVar.zza(zzbcu.zza(apkChecksumB.getValue()));
                            return;
                        }
                    }
                    zzhfdVar.zza((Object) null);
                } catch (Throwable unused) {
                    zzhfdVar.zza((Object) null);
                }
            }
        });
        return (String) zzhfdVarZze.get();
    }
}

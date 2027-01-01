package com.google.ads.interactivemedia.v3.internal;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import defpackage.x7c;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzgj implements PackageManager$OnChecksumsReadyListener {
    final zzuj zza = zzuj.zze();

    public final void onChecksumsReady(List list) {
        if (list == null) {
            this.zza.zza("");
            return;
        }
        try {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ApkChecksum apkChecksumB = x7c.b(list.get(i2));
                if (apkChecksumB.getType() == 8) {
                    zzuj zzujVar = this.zza;
                    zzsh zzshVarZzh = zzsh.zzk().zzh();
                    byte[] value = apkChecksumB.getValue();
                    zzujVar.zza(zzshVarZzh.zzi(value, 0, value.length));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.zza.zza("");
    }
}

package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import defpackage.x7c;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbaj implements PackageManager$OnChecksumsReadyListener {
    final zzhfd zza = zzhfd.zze();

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
                    zzhfd zzhfdVar = this.zza;
                    zzhbw zzhbwVarZzi = zzhbw.zzn().zzi();
                    byte[] value = apkChecksumB.getValue();
                    zzhfdVar.zza(zzhbwVarZzi.zzj(value, 0, value.length));
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        this.zza.zza("");
    }
}

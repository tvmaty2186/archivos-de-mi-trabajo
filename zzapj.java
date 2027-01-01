package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzapj {
    @Nullable
    public static zzapk zza(@Nullable zzapk zzapkVar, @Nullable String[] strArr, Map map) {
        int length;
        int i2 = 0;
        if (zzapkVar == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (zzapk) map.get(strArr[0]);
            }
            if (length2 > 1) {
                zzapk zzapkVar2 = new zzapk();
                while (i2 < length2) {
                    zzapkVar2.zzr((zzapk) map.get(strArr[i2]));
                    i2++;
                }
                return zzapkVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                zzapkVar.zzr((zzapk) map.get(strArr[0]));
                return zzapkVar;
            }
            if (strArr != null && (length = strArr.length) > 1) {
                while (i2 < length) {
                    zzapkVar.zzr((zzapk) map.get(strArr[i2]));
                    i2++;
                }
            }
        }
        return zzapkVar;
    }
}

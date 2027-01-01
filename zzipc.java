package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzipc {
    public static List zza(int i2) {
        return i2 == 0 ? Collections.EMPTY_LIST : new ArrayList(i2);
    }

    public static HashSet zzb(int i2) {
        return new HashSet(zzd(i2));
    }

    public static LinkedHashMap zzc(int i2) {
        return new LinkedHashMap(zzd(i2));
    }

    private static int zzd(int i2) {
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }
}

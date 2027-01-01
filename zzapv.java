package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzapv {
    public final String zza;
    public final int zzb;
    public final String zzc;
    public final Set zzd;

    private zzapv(String str, int i2, String str2, Set set) {
        this.zzb = i2;
        this.zza = str;
        this.zzc = str2;
        this.zzd = set;
    }

    public static zzapv zza(String str, int i2) {
        String str2;
        String strTrim = str.trim();
        zzgvz.zza(!strTrim.isEmpty());
        int iIndexOf = strTrim.indexOf(" ");
        if (iIndexOf == -1) {
            str2 = "";
        } else {
            String strTrim2 = strTrim.substring(iIndexOf).trim();
            strTrim = strTrim.substring(0, iIndexOf);
            str2 = strTrim2;
        }
        String str3 = zzfq.zza;
        String[] strArrSplit = strTrim.split("\\.", -1);
        String str4 = strArrSplit[0];
        HashSet hashSet = new HashSet();
        for (int i3 = 1; i3 < strArrSplit.length; i3++) {
            hashSet.add(strArrSplit[i3]);
        }
        return new zzapv(str4, i2, str2, hashSet);
    }

    public static zzapv zzb() {
        return new zzapv("", 0, "", Collections.EMPTY_SET);
    }
}

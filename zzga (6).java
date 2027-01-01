package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzga {
    public final String zza;

    private zzga(int i2, int i3, String str) {
        this.zza = str;
    }

    @Nullable
    public static zzga zza(zzey zzeyVar) {
        String str;
        zzeyVar.zzk(2);
        int iZzs = zzeyVar.zzs();
        int i2 = iZzs >> 1;
        int i3 = iZzs & 1;
        int iZzs2 = zzeyVar.zzs() >> 3;
        if (i2 == 4 || i2 == 5 || i2 == 7 || i2 == 8) {
            str = "dvhe";
        } else if (i2 == 9) {
            str = "dvav";
        } else {
            if (i2 != 10) {
                return null;
            }
            str = "dav1";
        }
        int i4 = iZzs2 | (i3 << 5);
        String str2 = i2 < 10 ? ".0" : ".";
        int length = str2.length() + 4;
        int length2 = String.valueOf(i2).length();
        int length3 = String.valueOf(i4).length();
        String str3 = i4 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(js1.d(length + length2, length3, str3));
        sb.append(str);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        sb.append(i4);
        return new zzga(i2, i4, sb.toString());
    }
}

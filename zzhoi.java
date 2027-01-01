package com.google.android.gms.internal.ads;

import defpackage.zg0;
import java.io.IOException;
import java.io.StringReader;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhoi {
    public static boolean zza(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 != length) {
            char cCharAt = str.charAt(i2);
            int i3 = i2 + 1;
            if (!Character.isSurrogate(cCharAt)) {
                i2 = i3;
            } else {
                if (Character.isLowSurrogate(cCharAt) || i3 == length || !Character.isLowSurrogate(str.charAt(i3))) {
                    return false;
                }
                i2 += 2;
            }
        }
        return true;
    }

    public static zziee zzb(String str) throws IOException {
        try {
            zzifa zzifaVar = new zzifa(new StringReader(str));
            zzifaVar.zza(zziej.LEGACY_STRICT);
            return zzhog.zza(zzifaVar);
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    public static long zzc(Number number) {
        if (number instanceof zzhoh) {
            return Long.parseLong(number.toString());
        }
        zg0.p("does not contain a parsed number.");
        return 0L;
    }
}

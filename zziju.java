package com.google.android.gms.internal.ads;

import defpackage.a23;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class zziju {
    public static final int zza(String str, byte[] bArr, int i2, int i3) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        if (length - i2 <= i3) {
            System.arraycopy(bytes, 0, bArr, i2, length);
            return i2 + length;
        }
        a23.h("Not enough space in output buffer to encode UTF-8 string");
        return 0;
    }
}

package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.zg0;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzici {
    private static final Charset zza = Charset.forName(C.UTF8_NAME);

    public static byte[] zza(String str, int i2) {
        byte[] bytes = str.getBytes(zza);
        int length = bytes.length;
        zzich zzichVar = new zzich(2, new byte[(length * 3) / 4]);
        if (!zzichVar.zza(bytes, 0, length, true)) {
            zg0.p("bad base-64");
            return null;
        }
        int i3 = zzichVar.zzb;
        byte[] bArr = zzichVar.zza;
        if (i3 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        return bArr2;
    }
}

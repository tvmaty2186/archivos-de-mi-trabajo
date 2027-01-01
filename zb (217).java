package com.bykv.vk.openvk.ycx.ycx.ycx.ul;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static final MessageDigest ycx = ycx();
    private static final char[] zb = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private zb() {
    }

    public static String ycx(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = zb;
            cArr[i2] = cArr2[(b & 240) >> 4];
            i2 += 2;
            cArr[i3] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static String ycx(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = ycx;
        if (messageDigest != null && !TextUtils.isEmpty(str)) {
            byte[] bytes = str.getBytes(Charset.forName(C.UTF8_NAME));
            synchronized (zb.class) {
                bArrDigest = messageDigest.digest(bytes);
            }
            return ycx(bArrDigest);
        }
        return "";
    }

    private static MessageDigest ycx() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7Un0pRD204=", "dsp4", "XOs5uAfp", 17);
            return null;
        }
    }
}

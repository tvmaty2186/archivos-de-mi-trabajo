package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.ads.internal.api.AudienceNetworkRemoteServiceApi;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2458q1 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 73);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{46, 118, 110, 115, 109, 101, 34, 37, 56, 35, 48, 37, 36, 100, 39, 47, 62, 43, 100, 41, 37, 39};
    }

    public static boolean A02(Uri uri) {
        if (uri == null) {
            return false;
        }
        String host = uri.getHost();
        String path = uri.getPath();
        return A00(6, 16, 3).equals(host) && path != null && path.startsWith(A00(0, 6, 72));
    }

    public static boolean A03(C1027Hi c1027Hi, Uri uri) {
        return C2406p8.A04() != null && ProcessUtils.isRemoteRenderingProcess() && A02(uri) && A04(c1027Hi, uri);
    }

    public static boolean A04(C1027Hi c1027Hi, Uri uri) {
        AudienceNetworkRemoteServiceApi.HorizonWorldUrlLauncher launcher = C2406p8.A04();
        if (launcher != null) {
            return launcher.launchUrl(c1027Hi, uri);
        }
        return false;
    }
}

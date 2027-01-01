package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1310Sx extends Exception {
    public static byte[] A05;
    public final C1303Sq A00;
    public final C1310Sx A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    static {
        A05();
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A05 = new byte[]{-49, -61, 4, 37, 35, 47, 36, 37, 50, -32, 41, 46, 41, 52, -32, 38, 33, 41, 44, 37, 36, -6, -32, -15, 18, 16, 28, 17, 18, 31, -51, 22, 27, 22, 33, -51, 19, 14, 22, 25, 18, 17, -25, -51, 8, -24, -73, -85, -14, -2, -4, -67, -11, -16, -14, -12, -15, -2, -2, -6, -67, -16, -13, 2, -67, -16, -3, -13, 1, -2, -8, -13, 7, -67, -4, -12, -13, -8, -16, -62, -67, -12, 7, -2, -1, -5, -16, 8, -12, 1, -67, -4, -12, -13, -8, -16, -14, -2, -13, -12, -14, -67, -36, -12, -13, -8, -16, -46, -2, -13, -12, -14, -31, -12, -3, -13, -12, 1, -12, 1, -18, -5, -14, -12, -20};
    }

    public C1310Sx(VC vc, Throwable th, boolean z, int i2) {
        this(A03(23, 22, 55) + i2 + A03(45, 3, 21) + vc, th, vc.A0W, z, null, A02(i2), null);
    }

    public C1310Sx(VC vc, Throwable th, boolean z, C1303Sq c1303Sq) {
        this(A03(2, 21, 74) + c1303Sq.A03 + A03(0, 2, 45) + vc, th, vc.A0W, z, c1303Sq, N1.A02 >= 21 ? A04(th) : null, null);
    }

    public C1310Sx(String str, Throwable th, String str2, boolean z, C1303Sq c1303Sq, String str3, C1310Sx c1310Sx) {
        super(str, th);
        this.A03 = str2;
        this.A04 = z;
        this.A00 = c1303Sq;
        this.A02 = str3;
        this.A01 = c1310Sx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1310Sx A00(C1310Sx c1310Sx) {
        return new C1310Sx(getMessage(), getCause(), this.A03, this.A04, this.A00, this.A02, c1310Sx);
    }

    public static String A02(int i2) {
        String strA03 = i2 < 0 ? A03(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 4, 23) : A03(0, 0, 52);
        StringBuilder sb = new StringBuilder();
        String sign = A03(48, 73, 25);
        return sb.append(sign).append(strA03).append(Math.abs(i2)).toString();
    }

    public static String A04(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}

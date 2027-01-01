package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class HL implements InterfaceC1710dg {
    public static byte[] A01;
    public static String[] A02 = {"EcOoOPxvgIM5VM8gU5MNIX90mja3CaI7", "nhJ", "HCYDUCxXnFbS3htlRPDiG7BoiyzyMxIV", "Fv3YAwH75PiBj9X6AN971g", "yIx", "", "9xkhFmOksAfwag3lVFNPfz", "xjMRz"};
    public final C2164lA A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        String[] strArr = A02;
        if (strArr[1].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[0] = "mKsg4hxQhHaV0fiKABuoeRg1A6SJU8YP";
        strArr2[2] = "TgUrCFxQKf96ICwhyLjRHk1rYV6JKdAm";
        A01 = new byte[]{-91, -111, -94, -120, -18, 29, 22, 22, 13, 20, -12, 35, 28, 28, 19, 26, -24, -50, -3, 12, 34, -16, 33, 16, 25, 31, 10, -37, -22, -29, -29, -38, -31, 57, 72, 65, 65, 56, Utf8.REPLACEMENT_BYTE, 50, Utf8.REPLACEMENT_BYTE, 66, 58, 58, 56, 55, 23, 38, 31, 31, 22, 29, 16, 29, 32, 24, 24, 26, 31, 24, 16, 30, 32, 21, 22};
    }

    static {
        A01();
    }

    public HL(C2164lA c2164lA) {
        this.A00 = c2164lA;
    }

    private void A02(int i2, String str, JSONObject jSONObject, boolean z, int i3) {
        C2196lg c2196lg = new C2196lg(A00(4, 6, 78));
        c2196lg.A07(jSONObject);
        c2196lg.A05(1);
        c2196lg.A09(z);
        c2196lg.A04(i3);
        try {
            jSONObject.put(A00(33, 13, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), C2189lZ.A0H(this.A00));
        } catch (JSONException unused) {
        }
        try {
            jSONObject.put(A00(46, 19, 87), i3);
        } catch (JSONException unused2) {
        }
        this.A00.A08().AC0(A00(27, 6, 27), i2 + 4000, c2196lg);
        C2164lA c2164lA = this.A00;
        String[] strArr = A02;
        if (strArr[1].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[5] = "";
        strArr2[7] = "Bzrm1";
        if (c2164lA.A05().AB6()) {
            String str2 = A00(10, 8, 84) + str + A00(0, 1, 35) + i2 + A00(1, 3, 14) + jSONObject.toString();
        }
    }

    public static boolean A03(EnumC1712di enumC1712di) {
        for (EnumC1712di enumC1712di2 : HD.A06) {
            if (enumC1712di2.equals(enumC1712di)) {
                String[] strArr = A02;
                if (strArr[5].length() == strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A02;
                strArr2[0] = "Wnbl1SxbPUMoFXuq6aB18pNeXqZWWzDi";
                strArr2[2] = "Lc0ARXxjXBXBpMD71LOao0gY4EKFysHu";
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710dg
    public final void AC1(EnumC1712di enumC1712di, JSONObject jSONObject, int i2) {
        A02(enumC1712di.A03(), enumC1712di.toString(), jSONObject, A03(enumC1712di), i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1710dg
    public final void ACh(int i2, JSONObject jSONObject, int i3) {
        A02(i2, A00(18, 9, 81) + i2, jSONObject, false, i3);
    }
}

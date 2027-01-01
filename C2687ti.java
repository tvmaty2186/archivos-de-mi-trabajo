package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ti, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2687ti {
    public static byte[] A01;
    public static String[] A02 = {"CvydOG1rdpeZVjh1I2HxFGGpkCBtP1uR", "LPAb8wO4e9Bm4297vBHQiNlf50jewka4", "p6i6iSivtdsam", "kr1L5mV", "OjxdnAkOIagRjcigNYlctVvlDEXS237l", "CTcf", "XEPmNqkHOtxVdZCukAC2cQoZWEBCmlPv", "qw43eBE0dfm3vpW8jqKcT1ME9HQ7Rm2E"};
    public final Map<String, String> A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {70, 71, 81, 86, 75, 76, 67, 86, 75, 77, 76, 125, 87, 80, 78, 20, 9, 5, 3, 16, 46, 25, 24, 31, 5, 2, 64, 91, 65, 87, 92};
        String[] strArr = A02;
        if (strArr[6].charAt(15) == strArr[1].charAt(15)) {
            throw new RuntimeException();
        }
        A02[3] = "rnLFNN7HWa";
        A01 = bArr;
    }

    static {
        A01();
    }

    public C2687ti() {
        this.A00 = new HashMap();
    }

    public C2687ti(Map<String, String> extraData) {
        this.A00 = extraData;
    }

    public final C2687ti A02(Context context, AbstractC1770ef abstractC1770ef) {
        Uri linkUrl;
        if ((abstractC1770ef instanceof C07987v) && (linkUrl = ((C07987v) abstractC1770ef).A0O()) != null) {
            A03(context, linkUrl.toString());
        }
        return this;
    }

    public final C2687ti A03(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str) && C2272mv.A2V(context)) {
            this.A00.put(A00(0, 15, 83), str);
        }
        return this;
    }

    public final C2687ti A04(C2486qT c2486qT) {
        if (c2486qT != null) {
            this.A00.put(A00(26, 5, 69), AbstractC2461q4.A01(c2486qT.A04()));
        }
        return this;
    }

    public final C2687ti A05(C1608c2 c1608c2) {
        if (c1608c2 != null) {
            this.A00.putAll(c1608c2.A0S());
        }
        return this;
    }

    public final C2687ti A06(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.A00.put(A00(15, 11, 0), str);
        }
        return this;
    }

    public final Map<String, String> A07() {
        return this.A00;
    }
}

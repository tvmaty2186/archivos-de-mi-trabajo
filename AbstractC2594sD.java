package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.NativeAdLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2594sD {
    public static String[] A00 = {"Mh7OQPY25mJ4xZdJdnJU4lIWxnSb2W80", "uMvQGqYS2R9kLiwAhxbB5gyg9uPLoFmG", "JD8RnvPxGeaTxsc34jN0O6vhnDfoaLvm", "v", "yiVoJ6", "bh6EDcFJy1WMlrC6ew5uNV", "HsXTYL", CampaignEx.JSON_KEY_AD_K};
    public static final int A01 = (int) (AbstractC2454px.A02 * 200.0f);
    public static final int A03 = (int) (AbstractC2454px.A02 * 200.0f);
    public static final int A02 = (int) (AbstractC2454px.A02 * 50.0f);

    public static EnumC1791f1 A00(NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return EnumC1791f1.A05;
        }
        if (A03(nativeAdLayout)) {
            return EnumC1791f1.A06;
        }
        return EnumC1791f1.A04;
    }

    public static AbstractC2593sC A01(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, String str, View view) {
        if (view == null) {
            return null;
        }
        int h2 = view.getWidth();
        int w = view.getHeight();
        if (h2 >= A01 && w >= A01) {
            return new FC(c1027Hi, interfaceC2293nG, str);
        }
        if (h2 < A03 || w < A02) {
            return null;
        }
        return new FD(c1027Hi, interfaceC2293nG, str);
    }

    public static FE A02(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, String str, C1825fZ c1825fZ, InterfaceC2529rA interfaceC2529rA, InterfaceC2528r9 interfaceC2528r9) {
        return new FE(c1027Hi, interfaceC2293nG, str, c1825fZ, interfaceC2529rA, interfaceC2528r9);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static boolean A03(NativeAdLayout nativeAdLayout) {
        int w;
        int i2;
        int h2 = nativeAdLayout.getWidth();
        int height = nativeAdLayout.getHeight();
        int w2 = A01;
        if (h2 < w2) {
            w = A03;
            if (h2 >= w) {
                i2 = A02;
                if (A00[5].length() != 22) {
                    throw new RuntimeException();
                }
                A00[5] = "hhrIY4o6fKEkU42z4UVpb3";
                if (height < i2) {
                }
            }
            return true;
        }
        int w3 = A01;
        if (height < w3) {
            w = A03;
            if (h2 >= w) {
                i2 = A02;
                if (A00[5].length() != 22) {
                    throw new RuntimeException();
                }
                A00[5] = "hhrIY4o6fKEkU42z4UVpb3";
                if (height < i2) {
                }
            }
            return true;
        }
        return false;
    }
}

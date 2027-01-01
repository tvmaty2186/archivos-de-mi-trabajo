package com.facebook.ads.redexgen.X;

import android.view.View;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2048jF {
    public static String[] A00 = {"UqypfisWbLbbWLDfIVvpiaUsz0iS", "wEiCJDeLGzLJebV", "cX", "dRMEhdR7kDOm9Ob", "SmhGT229bW5LAFpAZzaxeRYqKvMDeGhX", "QcSoUKFtoryhyFMFYIfDI81ChPsDlMu7", "SBvSWfqovIH0ljTVzoffsyrdWCNw", "n"};

    public static int A00(@Nullable C2044jB c2044jB, @Nullable AbstractC2013ig abstractC2013ig, View view, View view2, AbstractC2029iw abstractC2029iw, boolean z) {
        if (abstractC2029iw.A1T() == 0 || c2044jB.A03() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(abstractC2029iw.A1o(view) - abstractC2029iw.A1o(view2)) + 1;
        }
        int iA0D = abstractC2013ig.A0D(view2);
        int iA0G = abstractC2013ig.A0G(view);
        String[] strArr = A00;
        if (strArr[4].charAt(28) == strArr[5].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A00;
        strArr2[3] = "xd2oZUwi45Npmqe";
        strArr2[1] = "1k2xoHfklbXXQiR";
        int extend = abstractC2013ig.A0C();
        return Math.min(extend, iA0D - iA0G);
    }

    public static int A01(@Nullable C2044jB c2044jB, @Nullable AbstractC2013ig abstractC2013ig, View view, View view2, AbstractC2029iw abstractC2029iw, boolean z) {
        if (abstractC2029iw.A1T() == 0 || c2044jB.A03() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c2044jB.A03();
        }
        int iA0D = abstractC2013ig.A0D(view2) - abstractC2013ig.A0G(view);
        int iA1o = abstractC2029iw.A1o(view);
        int laidOutArea = abstractC2029iw.A1o(view2);
        float fAbs = iA0D / (Math.abs(iA1o - laidOutArea) + 1);
        int laidOutArea2 = c2044jB.A03();
        return (int) (fAbs * laidOutArea2);
    }

    public static int A02(@Nullable C2044jB c2044jB, @Nullable AbstractC2013ig abstractC2013ig, View view, View view2, AbstractC2029iw abstractC2029iw, boolean z, boolean z2) {
        int laidOutArea;
        if (abstractC2029iw.A1T() != 0) {
            int iA03 = c2044jB.A03();
            String[] strArr = A00;
            if (strArr[3].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[6] = "xSzU3PMpL9LC7k2G9V08vNIV3nIP";
            strArr2[0] = "UsrmTbcEPDcBULmsiiLKltF5MwgK";
            if (iA03 != 0 && view != null && view2 != null) {
                int maxPosition = Math.min(abstractC2029iw.A1o(view), abstractC2029iw.A1o(view2));
                int iA1o = abstractC2029iw.A1o(view);
                int minPosition = abstractC2029iw.A1o(view2);
                int iMax = Math.max(iA1o, minPosition);
                if (z2) {
                    int minPosition2 = c2044jB.A03();
                    laidOutArea = Math.max(0, (minPosition2 - iMax) - 1);
                } else {
                    laidOutArea = Math.max(0, maxPosition);
                }
                if (!z) {
                    return laidOutArea;
                }
                int itemsBefore = abstractC2013ig.A0D(view2);
                int minPosition3 = abstractC2013ig.A0G(view);
                int maxPosition2 = Math.abs(itemsBefore - minPosition3);
                int itemsBefore2 = abstractC2029iw.A1o(view);
                int minPosition4 = abstractC2029iw.A1o(view2);
                float fAbs = laidOutArea * (maxPosition2 / (Math.abs(itemsBefore2 - minPosition4) + 1));
                int itemsBefore3 = abstractC2013ig.A0B();
                int minPosition5 = abstractC2013ig.A0G(view);
                return Math.round(fAbs + (itemsBefore3 - minPosition5));
            }
        }
        return 0;
    }
}

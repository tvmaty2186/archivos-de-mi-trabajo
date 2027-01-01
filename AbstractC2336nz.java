package com.facebook.ads.redexgen.X;

import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2336nz {
    public static EnumC2334nx A00(DisplayMetrics displayMetrics) {
        int i2 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int screenWidth = displayMetrics.heightPixels;
        int screenHeight = (int) (screenWidth / displayMetrics.density);
        if (C2455py.A04(i2, screenHeight)) {
            return EnumC2334nx.A0H;
        }
        if (screenHeight > i2) {
            return EnumC2334nx.A0J;
        }
        return EnumC2334nx.A0G;
    }

    public static void A01(DisplayMetrics displayMetrics, View view, EnumC2333nw enumC2333nw) {
        int iCeil;
        int i2 = (int) (displayMetrics.widthPixels / displayMetrics.density);
        int screenWidth = enumC2333nw.A04();
        if (i2 >= screenWidth) {
            iCeil = displayMetrics.widthPixels;
        } else {
            int screenWidth2 = enumC2333nw.A04();
            iCeil = (int) Math.ceil(screenWidth2 * displayMetrics.density);
        }
        int screenWidth3 = enumC2333nw.A03();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iCeil, (int) Math.ceil(screenWidth3 * displayMetrics.density));
        layoutParams.addRule(14, -1);
        view.setLayoutParams(layoutParams);
    }
}

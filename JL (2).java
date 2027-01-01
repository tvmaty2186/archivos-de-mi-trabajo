package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JL implements InterfaceC1933hL {
    public final Rect A00 = new Rect();
    public final /* synthetic */ C1962hp A01;

    public JL(C1962hp c1962hp) {
        this.A01 = c1962hp;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1933hL
    public final C1965hs ADs(View view, C1965hs c1965hs) {
        C1965hs c1965hsA06 = AbstractC1949hb.A06(view, c1965hs);
        if (c1965hsA06.A07()) {
            return c1965hsA06;
        }
        Rect rect = this.A00;
        rect.left = c1965hsA06.A03();
        rect.top = c1965hsA06.A05();
        rect.right = c1965hsA06.A04();
        rect.bottom = c1965hsA06.A02();
        int i2 = this.A01.getChildCount();
        for (int count = 0; count < i2; count++) {
            C1965hs c1965hsA05 = AbstractC1949hb.A05(this.A01.getChildAt(count), c1965hsA06);
            rect.left = Math.min(c1965hsA05.A03(), rect.left);
            rect.top = Math.min(c1965hsA05.A05(), rect.top);
            rect.right = Math.min(c1965hsA05.A04(), rect.right);
            rect.bottom = Math.min(c1965hsA05.A02(), rect.bottom);
        }
        int count2 = rect.left;
        C1965hs applied = c1965hsA06.A06(count2, rect.top, rect.right, rect.bottom);
        return applied;
    }
}

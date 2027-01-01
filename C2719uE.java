package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2719uE extends RelativeLayout {
    public static String[] A06 = {"GfXFZtEZk1NZfob7Kzf1xTq0EESlD7si", "ewzI1iE8tF5Z2B86REyPWWZDw7DKLBH9", "kOyZSgqEibXIKTIW7tLvn8rBuxcmsyDd", "XpDxTY", "v6DhXkGtrQWw75h", "XA27k4WXBENWs2k6KViFhCSGxV0pMN8g", "cLUj8uWE8C4NOcjwK2waVMiWyPuWQVsm", ""};
    public final int A00;
    public final LinearLayout A01;
    public final C1117Kz A02;
    public final C1027Hi A03;
    public final InterfaceC2293nG A04;
    public final InterfaceC2528r9 A05;

    public C2719uE(C1027Hi c1027Hi, C1117Kz c1117Kz, InterfaceC2293nG interfaceC2293nG, InterfaceC2528r9 interfaceC2528r9, int i2, int i3) {
        super(c1027Hi);
        this.A03 = c1027Hi;
        this.A02 = c1117Kz;
        this.A04 = interfaceC2293nG;
        this.A05 = interfaceC2528r9;
        this.A00 = i2;
        this.A01 = new LinearLayout(c1027Hi);
        A00();
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(i3);
    }

    private void A00() {
        int i2 = 0;
        while (true) {
            C1117Kz c1117Kz = this.A02;
            if (A06[4].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[6] = "6kBjYVyQvbEVjVKJKeawSG2VEKMXDcJL";
            strArr[5] = "aQimcOJmMOk7TFcbK4Cqi1kaRliNN4Qj";
            int i3 = c1117Kz.A2v();
            if (i2 < i3) {
                C0959Er c0959Er = new C0959Er(this.A03, this.A02.A2z(i2), this.A04, this.A05);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.weight = 1.0f;
                int i4 = C0959Er.A0B;
                int i5 = C0959Er.A0B;
                int i6 = C0959Er.A0B;
                int i7 = C0959Er.A0B;
                layoutParams.setMargins(i4, i5, i6, i7);
                c0959Er.setLayoutParams(layoutParams);
                this.A01.addView(c0959Er);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutOrientation(configuration.orientation);
    }

    private void setLayoutOrientation(int i2) {
        if (i2 != 1) {
            this.A01.setOrientation(0);
            this.A01.setPadding(0, this.A00, 0, (int) (((double) this.A00) * 0.25d));
        } else {
            this.A01.setOrientation(1);
            this.A01.setPadding(0, (int) (((double) this.A00) * 1.5d), 0, this.A00);
        }
    }
}

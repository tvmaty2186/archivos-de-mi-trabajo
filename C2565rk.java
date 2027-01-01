package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2565rk extends LinearLayout {
    public static final int A03 = (int) (AbstractC2454px.A02 * 10.0f);
    public static final int A04 = (int) (AbstractC2454px.A02 * 24.0f);
    public final ImageView A00;
    public final C1888ga A01;
    public final C1027Hi A02;

    public C2565rk(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A02 = c1027Hi;
        this.A01 = AbstractC1889gb.A00(c1027Hi.A02());
        this.A00 = new ImageView(c1027Hi);
        A02();
    }

    private void A02() {
        A03(this.A00, EnumC2506qn.REDESIGN_INFO_ICON);
        setPadding(A03, A03 / 3, A03, A03 / 3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A04, A04);
        layoutParams.gravity = 16;
        addView(this.A00, layoutParams);
    }

    public static void A03(ImageView imageView, EnumC2506qn enumC2506qn) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(AbstractC2507qo.A01(enumC2506qn));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(C1825fZ c1825fZ, String str, C2301nO c2301nO, InterfaceC2528r9 interfaceC2528r9) {
        setOnClickListener(new ViewOnClickListenerC2564rj(this, c2301nO, interfaceC2528r9, str, c1825fZ));
    }

    public void setIconColors(int i2) {
        this.A00.setColorFilter(i2);
    }
}

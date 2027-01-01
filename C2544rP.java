package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2544rP extends RelativeLayout {
    public static byte[] A03;
    public static final int A04;
    public static final int A05;
    public final ImageView A00;
    public final ImageView A01;
    public final C1027Hi A02;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 125);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{1, 20, 31, 30, 33, 35, -49, -16, 19};
    }

    static {
        A02();
        A05 = (int) (AbstractC2454px.A02 * 4.0f);
        A04 = (int) (AbstractC2454px.A02 * 6.0f);
    }

    public C2544rP(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A02 = c1027Hi;
        AbstractC2495qc.A0W(this, AbstractC2495qc.A06(855638016, A04));
        this.A01 = A00(EnumC2506qn.DEFAULT_INFO_ICON);
        this.A00 = A00(EnumC2506qn.AD_CHOICES_ICON);
        this.A00.setContentDescription(A01(0, 9, 50));
        LinearLayout linearLayout = new LinearLayout(c1027Hi);
        linearLayout.setOrientation(0);
        linearLayout.addView(this.A01);
        linearLayout.addView(this.A00);
        addView(linearLayout, new RelativeLayout.LayoutParams(-1, -1));
        setClickable(true);
        setFocusable(true);
    }

    private ImageView A00(EnumC2506qn enumC2506qn) {
        ImageView imageView = new ImageView(this.A02);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(0, A05, 0, A05);
        imageView.setImageBitmap(AbstractC2507qo.A01(enumC2506qn));
        imageView.setColorFilter(-1);
        LinearLayout.LayoutParams iconLayoutParams = new LinearLayout.LayoutParams(0, -1);
        iconLayoutParams.weight = 1.0f;
        imageView.setLayoutParams(iconLayoutParams);
        return imageView;
    }
}

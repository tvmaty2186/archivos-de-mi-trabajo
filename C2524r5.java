package com.facebook.ads.redexgen.X;

import android.content.pm.PackageManager;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2524r5 extends LinearLayout {
    public static byte[] A09;
    public int A00;
    public ImageView A01;
    public final TextView A02;
    public final LA A03;
    public final C2155kz A04;
    public final C1027Hi A05;
    public final EnumC2526r7 A06;
    public final C2720uF A07;
    public final String A08;

    static {
        A06();
    }

    public static String A04(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 120);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A09 = new byte[]{23, 23, 23, 82, 88, 103, 103, 84, 40, 64, 50, 48, 64, 42, 16, 31, 31, 14, 30, 31, 20, 29, 14, 16, 19, 34};
    }

    public C2524r5(C1027Hi c1027Hi, LA la, EnumC2526r7 enumC2526r7, int i2) {
        super(c1027Hi);
        this.A05 = c1027Hi;
        this.A04 = new C2155kz(this.A05);
        this.A03 = la;
        this.A06 = enumC2526r7;
        this.A00 = i2;
        this.A08 = A05(A03());
        Drawable drawableA00 = A00();
        setOrientation(0);
        AbstractC2495qc.A0U(this, enumC2526r7.A00, new float[]{C0991Fy.A0B, C0991Fy.A0B, 0.0f, 0.0f, 0.0f, 0.0f, C0991Fy.A0B, C0991Fy.A0B});
        setPadding(AbstractC2452pv.A06, AbstractC2452pv.A0U, AbstractC2452pv.A06, AbstractC2452pv.A0U);
        LinearLayout.LayoutParams iconLayout = new LinearLayout.LayoutParams(C0991Fy.A0A, C0991Fy.A0A);
        iconLayout.gravity = 17;
        iconLayout.rightMargin = AbstractC2452pv.A0w;
        if (drawableA00 != null) {
            this.A01 = new C2730uP(c1027Hi);
            this.A01.setImageDrawable(drawableA00);
            this.A01.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            addView(this.A01, iconLayout);
        }
        LinearLayout.LayoutParams iconLayout2 = new LinearLayout.LayoutParams(-2, -2);
        iconLayout2.gravity = 17;
        this.A02 = new TextView(c1027Hi);
        this.A02.setSingleLine(true);
        this.A02.setTextColor(enumC2526r7.A01);
        this.A02.setEllipsize(TextUtils.TruncateAt.END);
        AbstractC2495qc.A0b(this.A02, true, 14);
        addView(this.A02, iconLayout2);
        this.A07 = new C2720uF(c1027Hi, 0, enumC2526r7.A01, EnumC2506qn.RIGHT_ARROW_ICON);
        LinearLayout.LayoutParams arrowLayout = new LinearLayout.LayoutParams(AbstractC2452pv.A06, AbstractC2452pv.A06);
        arrowLayout.gravity = 17;
        addView(this.A07, arrowLayout);
    }

    private Drawable A00() {
        Drawable drawableA02 = A02();
        Drawable clientIcon = A01();
        if ((!this.A03.A2s() || drawableA02 == null) && clientIcon != null) {
            return clientIcon;
        }
        return drawableA02;
    }

    private Drawable A01() {
        try {
            PackageManager packageManager = this.A05.getPackageManager();
            if (packageManager != null) {
                return this.A05.getApplicationInfo().loadIcon(packageManager);
            }
            return null;
        } catch (Exception e) {
            this.A05.A08().ABz(A04(14, 12, 55), 3802, new C2196lg(e));
            return null;
        }
    }

    private Drawable A02() {
        String strA1d = this.A03.A1d();
        if (!TextUtils.isEmpty(strA1d)) {
            try {
                return new BitmapDrawable(this.A05.getResources(), this.A04.A0O(strA1d, C0991Fy.A0A, C0991Fy.A0A));
            } catch (Exception ex) {
                this.A05.A08().ABz(A04(14, 12, 55), 3801, new C2196lg(ex));
                return null;
            }
        }
        return null;
    }

    private String A03() {
        String strA1e = this.A03.A1e();
        if (this.A03.A2t() && !TextUtils.isEmpty(strA1e)) {
            return strA1e;
        }
        try {
            PackageManager packageManager = this.A05.getPackageManager();
            if (packageManager != null) {
                String string = this.A05.getApplicationInfo().loadLabel(packageManager).toString();
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
            }
        } catch (Exception ex) {
            this.A05.A08().ABz(A04(14, 12, 55), 3803, new C2196lg(ex));
        }
        return strA1e;
    }

    public static String A05(String str) {
        if (str.length() > 10) {
            return str.substring(0, 10) + A04(0, 3, 113);
        }
        return str;
    }

    private void A07(float f) {
        if (f > 0.0f) {
            this.A07.setVisibility(8);
        } else {
            this.A07.setVisibility(0);
        }
    }

    private void A08(float f) {
        String text;
        String strA04 = A04(3, 5, 127);
        if (f > 0.0f) {
            int iCeil = (int) Math.ceil(f / 1000.0f);
            boolean zIsEmpty = TextUtils.isEmpty(this.A08);
            String strA05 = A04(8, 6, 85);
            if (zIsEmpty) {
                text = this.A03.A36().A08().replace(strA05, String.valueOf(iCeil));
            } else {
                text = this.A03.A36().A03().replace(strA04, this.A08).replace(strA05, String.valueOf(iCeil));
            }
        } else if (TextUtils.isEmpty(this.A08)) {
            text = this.A03.A36().A09();
        } else {
            text = this.A03.A36().A04().replace(strA04, this.A08);
        }
        this.A02.setText(text);
    }

    public final int A09() {
        return this.A00;
    }

    public final void A0A(float f) {
        A07(f);
        A08(f);
    }

    public final void A0B(float f) {
        A08(f);
        A07(f);
    }

    public final void A0C(int i2) {
        this.A05.A0F().AHK(i2);
        this.A00 = i2;
    }
}

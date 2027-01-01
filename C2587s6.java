package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.s6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2587s6 extends FrameLayout {
    public static byte[] A03;
    public static String[] A04 = {"8g7rUDJr7O6IssAOltSex8KkgF4sYvfR", "OXGx65XQ4ZrIEK5TI7fivB7JI6XLFZVF", "163Q583oT81", "waeTQCpFOxHSYLVsoIAnuWvTxf8feInx", "qE6lOCp7JAI3EizzryOpuy2l8uSAI7El", "ZZuHIFUBfFeIEz32hbSx5WMxPJIm13l", "tJxhsqv5dHN5GfDg5MJDOa7xX22O9yYc", "OnQc0jkEhDJNrmKL7G"};
    public RelativeLayout A00;
    public ScrollView A01;
    public final C1027Hi A02;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 100);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        String[] strArr = A04;
        if (strArr[2].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        A04[7] = "Fsa7sVeYscHWL4B1dw";
        A03 = new byte[]{7, 59, 54, 115, 18, 55, 115, 58, 32, 115, 59, 58, 55, 55, 54, 61, 80, 107, 97, 106};
    }

    static {
        A04();
    }

    public C2587s6(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A02 = c1027Hi;
        this.A02.A0F().ABm();
        A03();
        A02();
    }

    private void A01() {
        AbstractC2495qc.A0J(this);
        AbstractC2495qc.A0K(this);
    }

    private void A02() {
        this.A00.removeAllViews();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.A00.addView(getAdHideView(), layoutParams);
        AbstractC2495qc.A0X(this.A00);
        this.A01.fullScroll(33);
    }

    private void A03() {
        this.A01 = new ScrollView(this.A02);
        this.A01.setFillViewport(true);
        AbstractC2495qc.A0O(this.A01, -218103809);
        this.A00 = new RelativeLayout(this.A02);
        this.A00.setPadding(AbstractC2452pv.A0X, AbstractC2452pv.A0X, AbstractC2452pv.A0X, AbstractC2452pv.A0X);
        this.A01.addView(this.A00, new FrameLayout.LayoutParams(-1, -2));
        ScrollView scrollView = this.A01;
        FrameLayout.LayoutParams mainLayoutParams = new FrameLayout.LayoutParams(-1, -1);
        addView(scrollView, mainLayoutParams);
    }

    public final /* synthetic */ void A05(C2597sG c2597sG, View view) {
        this.A02.A0F().ABn();
        c2597sG.A01();
        A01();
    }

    private LinearLayout getAdHideView() {
        LinearLayout linearLayout = new LinearLayout(this.A02);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(this.A02);
        AbstractC2495qc.A0b(textView, true, 20);
        textView.setTextColor(-14934495);
        textView.setText(A00(0, 16, 55));
        textView.setGravity(17);
        LinearLayout.LayoutParams undoAdHideParams = new LinearLayout.LayoutParams(-2, -2);
        undoAdHideParams.setMargins(AbstractC2452pv.A00, AbstractC2452pv.A00, AbstractC2452pv.A00, AbstractC2452pv.A0A);
        final C2597sG c2597sG = new C2597sG(this.A02);
        c2597sG.setData(A00(16, 4, 97), null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        c2597sG.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.s4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.A00.A05(c2597sG, view);
            }
        });
        linearLayout.addView(textView, undoAdHideParams);
        linearLayout.addView(c2597sG, layoutParams);
        return linearLayout;
    }
}

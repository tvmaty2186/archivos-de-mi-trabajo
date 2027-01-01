package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2770v3 {
    public static byte[] A0O;
    public static String[] A0P = {"Qyv3hMywYzE", "6oWUxlAGbJMvjt7T925N6hAsD7mKtG3m", "a9aeVgNHaEAoSaJHixC1", "FwJftv30R9N88UDR0eGgkHDHkb5rNS7i", "lRkn6D3F716lGk9KqsTCAJwtqt7RhOud", "8HHmy0e1oLgUUo4zGZAk", "eMIrUwk6iWFnLW", "qrJ4IKon5nfZZhm4V6uG8DHKw06I8Wzz"};
    public C2635ss A08;
    public C2635ss A09;
    public ViewOnClickListenerC0953El A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0E;
    public final int A0F;
    public final LA A0G;
    public final C1800fA A0H;
    public final C1811fL A0I;
    public final C1816fQ A0J;
    public final C1027Hi A0K;
    public final C2301nO A0L;
    public final InterfaceC2528r9 A0M;
    public final EnumC2344o7 A0N;
    public int A03 = 16;
    public int A02 = 12;
    public int A01 = 10;
    public int A04 = 20;
    public int A05 = 40;
    public int A06 = 52;
    public int A00 = 10;
    public int A07 = 8;
    public boolean A0D = true;

    public static String A03(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0O, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0O = new byte[]{111, 116, 124, 124, 124, 124, 124, 124, 124, 30, 123, 123, 13, 13, 13, 13, 13, 13, 100, 104, 106, 41, 97, 102, 100, 98, 101, 104, 104, 108, 41, 102, 99, 116, 41, 110, 105, 115, 98, 117, 116, 115, 110, 115, 110, 102, 107, 41, 97, 110, 105, 110, 116, 111, 88, 102, 100, 115, 110, 113, 110, 115, 126, 11, 19, 17, 8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final View A0F(ViewOnClickListenerC0953El viewOnClickListenerC0953El, ImageView imageView) {
        ImageView imageViewA02 = imageView;
        this.A0A = viewOnClickListenerC0953El;
        if (this.A0A != null) {
            this.A0A.A0G(this.A0G.A32().A0K());
        }
        this.A0B = imageViewA02 != null;
        FrameLayout frameLayout = new FrameLayout(this.A0K);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        C2736uV c2736uV = new C2736uV(this.A0K, this.A0H.A01(), true, false, false);
        String strA1n = this.A0G.A1n();
        String strA0H = this.A0I.A0H();
        if (strA1n == null || strA1n.isEmpty()) {
            strA1n = this.A0I.A0F().toLowerCase(Locale.getDefault());
        }
        c2736uV.A04(strA0H, strA1n, null, false, false);
        c2736uV.setAlignment(17);
        c2736uV.setTitleTextSize(A0D() ? 30 : 28);
        if (A0P[0].length() == 30) {
            throw new RuntimeException();
        }
        A0P[4] = "pDhzlxnIx13kRFgPhmccchsWDk3Xlymd";
        c2736uV.setDescriptionTextSize(A0D() ? 15 : 13);
        c2736uV.A02();
        c2736uV.setPadding(this.A05, 0, this.A05, 0);
        AbstractC2495qc.A0H(1111, c2736uV);
        LinearLayout linearLayout = new LinearLayout(this.A0K);
        linearLayout.setClickable(true);
        if (C2272mv.A1C(this.A0K)) {
            linearLayout.setOnClickListener(new ViewOnClickListenerC2768v1(this, viewOnClickListenerC0953El));
        }
        linearLayout.setPadding(0, -this.A04, 0, 0);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        if (A0D()) {
            imageViewA02 = A02();
        }
        if (imageViewA02 != null) {
            if (imageViewA02.getParent() != null) {
                ((ViewGroup) imageViewA02.getParent()).removeView(imageViewA02);
            }
            linearLayout.addView(imageViewA02);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, this.A03, 0, this.A07);
        linearLayout.addView(c2736uV, layoutParams);
        TextView textViewA01 = A01();
        if (textViewA01 != null) {
            new LinearLayout.LayoutParams(-2, -2).setMargins(0, this.A07, 0, this.A03);
            linearLayout.addView(textViewA01);
        }
        if (viewOnClickListenerC0953El != null) {
            A0B(viewOnClickListenerC0953El);
            linearLayout.addView(viewOnClickListenerC0953El, layoutParams);
            if (TextUtils.isEmpty(viewOnClickListenerC0953El.getText())) {
                AbstractC2495qc.A0I(viewOnClickListenerC0953El);
            }
        }
        linearLayout.setAlpha(1.0f);
        A06(frameLayout);
        frameLayout.addView(linearLayout);
        A0A(frameLayout, viewOnClickListenerC0953El);
        LA la = this.A0G;
        if (A0P[1].charAt(10) == 'W') {
            throw new RuntimeException();
        }
        A0P[3] = "fD2T1Ve1WjePiWnkkw6aRP2HYHtz3klq";
        if (la.A3F()) {
            A07(frameLayout);
        }
        LA la2 = this.A0G;
        if (A0P[4].charAt(31) != 'd') {
            throw new RuntimeException();
        }
        A0P[7] = "bWL7PPSN5wk6yhEerI4fo10dnRMJ9G0K";
        if (la2.A3U()) {
            A09(frameLayout);
        } else if (this.A0G.A3T()) {
            A08(frameLayout);
        }
        return frameLayout;
    }

    static {
        A05();
    }

    public C2770v3(C1027Hi c1027Hi, LA la, C2301nO c2301nO, Handler handler, InterfaceC2528r9 interfaceC2528r9) {
        this.A0K = c1027Hi;
        this.A0M = interfaceC2528r9;
        this.A0I = la.A32().A0J();
        this.A0J = la.A32().A0L();
        this.A0H = la.A31();
        this.A0E = la.A3R();
        this.A0C = la.A3N();
        this.A0F = AbstractC1925hD.A00(c1027Hi.getResources().getDisplayMetrics());
        this.A0L = c2301nO;
        this.A0G = la;
        A04();
        this.A0N = EnumC2344o7.A00(this.A0G.A1a());
    }

    private ImageView A00(final ViewOnClickListenerC0953El viewOnClickListenerC0953El) {
        Bitmap scaledBitmap = Bitmap.createScaledBitmap(AbstractC2507qo.A01(EnumC2506qn.OTHER_SKIP), AbstractC2452pv.A0e, AbstractC2452pv.A0e, true);
        ImageView imageView = new ImageView(this.A0K);
        imageView.setImageBitmap(scaledBitmap);
        imageView.setColorFilter(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(A03(0, 9, 15)));
        imageView.setBackground(gradientDrawable);
        imageView.setPadding(AbstractC2452pv.A0y, AbstractC2452pv.A0y, AbstractC2452pv.A0y, AbstractC2452pv.A0y);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2770v3.A0C(viewOnClickListenerC0953El, view);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(AbstractC2452pv.A0H, AbstractC2452pv.A0H, 8388661);
        layoutParams.setMargins(0, 0, 0, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setVisibility(0);
        return imageView;
    }

    private TextView A01() {
        if (TextUtils.isEmpty(this.A0G.A32().A0J().A09())) {
            return null;
        }
        TextView textView = new TextView(this.A0K);
        textView.setText(this.A0G.A32().A0J().A09());
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        return textView;
    }

    private C2730uP A02() {
        C2730uP c2730uP = new C2730uP(this.A0K);
        AbstractC2495qc.A0O(c2730uP, 0);
        c2730uP.setFullCircleCorners(true);
        c2730uP.setLayoutParams(new RelativeLayout.LayoutParams(AbstractC2452pv.A04, AbstractC2452pv.A04));
        AbstractC2495qc.A0L(c2730uP);
        new AsyncTaskC0961Et(c2730uP, this.A0K).A04().A07(this.A0G.A35().A01());
        return c2730uP;
    }

    private void A04() {
        this.A03 *= this.A0F;
        this.A02 *= this.A0F;
        this.A01 *= this.A0F;
        this.A04 *= this.A0F;
        this.A05 *= this.A0F;
        this.A06 *= this.A0F;
        this.A00 *= this.A0F;
        this.A07 *= this.A0F;
    }

    private void A06(FrameLayout frameLayout) {
        if (A0D()) {
            return;
        }
        View view = new View(this.A0K);
        view.setBackgroundColor(Color.parseColor(A03(9, 9, 126)));
        view.setAlpha(0.8f);
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    private void A07(FrameLayout frameLayout) {
        FrameLayout frameLayout2 = new FrameLayout(this.A0K);
        this.A08 = AbstractC2640sx.A01(this.A0K, false, this.A0G, this.A0L, this.A0M, EnumC2638sv.A02, AbstractC2637su.A00(this.A0G));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
        layoutParams.setMargins(0, 0, A0D() ? AbstractC2452pv.A0n : this.A04, this.A03);
        C2635ss c2635ss = this.A08;
        if (A0P[6].length() == 4) {
            throw new RuntimeException();
        }
        A0P[4] = "X4E1HHP8EOGrpb4P0nkOSG6f0olRcDrd";
        frameLayout2.addView(c2635ss, layoutParams);
        frameLayout.addView(frameLayout2);
    }

    private void A08(FrameLayout frameLayout) {
        FrameLayout frameLayout2 = new FrameLayout(this.A0K);
        this.A09 = AbstractC2640sx.A01(this.A0K, false, this.A0G, this.A0L, this.A0M, EnumC2638sv.A02, EnumC2641sy.A04);
        AbstractC2495qc.A0L(this.A09);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388691);
        layoutParams.setMargins(this.A04, 0, 0, this.A03);
        frameLayout2.addView(this.A09, layoutParams);
        frameLayout.addView(frameLayout2);
    }

    private void A09(FrameLayout frameLayout) {
        FrameLayout frameLayout2 = new FrameLayout(this.A0K);
        C2639sw c2639swA02 = AbstractC2640sx.A02(this.A0K, EnumC2638sv.A02, this.A0G);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388691);
        layoutParams.setMargins(A0D() ? AbstractC2452pv.A0n : this.A04, 0, 0, this.A03);
        frameLayout2.addView(c2639swA02, layoutParams);
        frameLayout.addView(frameLayout2);
    }

    private void A0A(FrameLayout frameLayout, ViewOnClickListenerC0953El viewOnClickListenerC0953El) {
        FrameLayout frameLayout2 = new FrameLayout(this.A0K);
        frameLayout2.setPadding(0, this.A06, this.A02, this.A02);
        if (this.A0E) {
            frameLayout2.setOnClickListener(new ViewOnClickListenerC2769v2(this, viewOnClickListenerC0953El));
        }
        Bitmap bitmap = Bitmap.createScaledBitmap(AbstractC2507qo.A01(EnumC2506qn.NAV_CROSS), AbstractC2452pv.A0e, AbstractC2452pv.A0e, true);
        ImageView imageView = new ImageView(this.A0K);
        AbstractC2495qc.A0H(1002, imageView);
        imageView.setImageBitmap(bitmap);
        imageView.setColorFilter(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(A03(0, 9, 15)));
        imageView.setBackground(gradientDrawable);
        imageView.setPadding(AbstractC2452pv.A0y, AbstractC2452pv.A0y, AbstractC2452pv.A0y, AbstractC2452pv.A0y);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(AbstractC2452pv.A0H, AbstractC2452pv.A0H, 8388661);
        layoutParams.setMargins(0, 0, 0, 0);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.uz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.A00.A0I(view);
            }
        });
        long jA00 = this.A0J.A00();
        if (this.A0B) {
            jA00 = this.A0J.A01();
        }
        if (this.A0D && jA00 > 0) {
            View viewA00 = null;
            if (A0P[6].length() == 4) {
                throw new RuntimeException();
            }
            A0P[4] = "noxhdgHBYesZByvARmcIWYELyQSiTkUd";
            if (this.A0C && viewOnClickListenerC0953El != null) {
                viewA00 = A00(viewOnClickListenerC0953El);
                frameLayout2.addView(viewA00);
            }
            AbstractC1925hD.A01(this.A0K, imageView, jA00, viewA00);
        }
        frameLayout2.addView(imageView, layoutParams);
        if (!this.A0D) {
            imageView.setVisibility(8);
        }
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -2, 48));
    }

    private void A0B(ViewOnClickListenerC0953El viewOnClickListenerC0953El) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        if (A0D()) {
            viewOnClickListenerC0953El.setPadding(AbstractC2452pv.A0P, AbstractC2452pv.A06, AbstractC2452pv.A0P, AbstractC2452pv.A06);
            viewOnClickListenerC0953El.setTypeface(viewOnClickListenerC0953El.getTypeface(), 1);
            this.A00 = 32;
        } else {
            viewOnClickListenerC0953El.setPadding(this.A04, this.A03, this.A04, this.A03);
        }
        viewOnClickListenerC0953El.setTextSize(A0D() ? 16.0f : 14.0f);
        viewOnClickListenerC0953El.A0D();
        viewOnClickListenerC0953El.setIncludeFontPadding(true);
        viewOnClickListenerC0953El.setLayoutParams(layoutParams);
        viewOnClickListenerC0953El.setTextColor(-16777216);
        AbstractC2495qc.A0W(viewOnClickListenerC0953El, AbstractC2495qc.A06(-1, this.A00));
        viewOnClickListenerC0953El.setId(View.generateViewId());
        if (viewOnClickListenerC0953El.getParent() != null) {
            ((ViewGroup) viewOnClickListenerC0953El.getParent()).removeView(viewOnClickListenerC0953El);
        }
    }

    public static /* synthetic */ void A0C(ViewOnClickListenerC0953El viewOnClickListenerC0953El, View view) {
        viewOnClickListenerC0953El.A0E(A03(63, 4, 59));
        viewOnClickListenerC0953El.setVisibility(4);
    }

    private boolean A0D() {
        return this.A0N == EnumC2344o7.A07;
    }

    public final View A0E(ViewOnClickListenerC0953El viewOnClickListenerC0953El) {
        if (viewOnClickListenerC0953El != null) {
            viewOnClickListenerC0953El.setV2Design(true);
        }
        if (A0P[7].charAt(24) == 'd') {
            throw new RuntimeException();
        }
        A0P[0] = "o9BXxAxcaY6k";
        return A0F(viewOnClickListenerC0953El, null);
    }

    public final ViewOnClickListenerC0953El A0G() {
        return this.A0A;
    }

    public final void A0H() {
        if (this.A08 != null) {
            this.A08.A0O();
        }
        if (this.A09 != null) {
            this.A09.A0O();
        }
    }

    public final /* synthetic */ void A0I(View view) {
        this.A0K.A0F().ABl();
        this.A0M.A5C(A03(18, 45, 68));
    }

    public final void A0J(boolean z) {
        if (!z && this.A08 != null) {
            this.A08.A0P();
        }
        if (this.A09 != null) {
            this.A09.A0P();
        }
    }

    public final void A0K(boolean z) {
        this.A0D = z;
    }
}

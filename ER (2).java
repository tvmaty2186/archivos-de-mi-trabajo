package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ER extends AbstractC2754un {
    public static byte[] A0W;
    public static String[] A0X = {"9t0dOcvtz4nFxw1Er1moUrr2EtyOKEAz", "iQHy9eZIfeN6fg05uFb8LMVjGt7lrZpM", "IUGMhsGswDxXQXL1yeMoNzOPQ5l7A7nn", "WGzot7EjJPYMBnhp5aIGdHXIsLhXEToI", "8WYWour2idZt8Xmb54VGZEb3", "nmCawQ5ku5AKV9MjGCx", "xFT", "pW92TzPWILiwY07XSjupInMfb3iClCQl"};
    public static final int A0Y;
    public int A00;
    public int A01;
    public ImageView A02;
    public ImageView A03;
    public LinearLayout A04;
    public C1888ga A05;
    public C2635ss A06;
    public C2639sw A07;
    public InterfaceC2478qL A08;
    public C0873Bj A09;
    public C5Z A0A;
    public final Handler A0B;
    public final ImageView A0C;
    public final RelativeLayout A0D;
    public final RelativeLayout A0E;
    public final RelativeLayout A0F;
    public final RelativeLayout A0G;
    public final RelativeLayout A0H;
    public final TextView A0I;
    public final TextView A0J;
    public final TextView A0K;
    public final TextView A0L;
    public final TextView A0M;
    public final C1027Hi A0N;
    public final C2301nO A0O;
    public final C2730uP A0P;
    public final C2732uR A0Q;
    public final C2758ur A0R;
    public final C0868Be A0S;
    public final BM A0T;
    public final BE A0U;
    public final Runnable A0V;

    public static String A0J(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0W, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0R() {
        A0W = new byte[]{72, 58, 9, 28, 1, 6, 15, 73, 66, 93, 10};
    }

    static {
        A0R();
        A0Y = (int) (AbstractC2454px.A02 * 16.0f);
    }

    public ER(C2758ur c2758ur) {
        super(c2758ur, false);
        this.A0B = new Handler(Looper.getMainLooper());
        this.A0U = new BE() { // from class: com.facebook.ads.redexgen.X.6c
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC2241mQ
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(BF bf) {
                if (this.A00.A08 == null) {
                    return;
                }
                this.A00.A08.ALX();
            }
        };
        this.A0T = new BM() { // from class: com.facebook.ads.redexgen.X.6b
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC2241mQ
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C5Y c5y) {
                this.A00.A0S.A0f(EnumC1733e4.A03, 20);
            }
        };
        this.A0V = new RunnableC2784vH(this);
        this.A0N = c2758ur.A06();
        this.A0R = c2758ur;
        this.A0O = new C2301nO(this.A0R.A05().A37(), getAdEventManager());
        this.A0O.A04(EnumC2300nN.A0p, null);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.A00 = displayMetrics.heightPixels;
        this.A01 = displayMetrics.widthPixels;
        this.A0S = A0G();
        AbstractC2495qc.A0L(this.A0S);
        this.A0S.setVideoURI(this.A0R.A05().A32().A0I().A09());
        this.A0S.A0f(EnumC1733e4.A03, 20);
        this.A0S.getEventBus().A03(this.A0U, this.A0T);
        this.A0G = A06();
        AbstractC2495qc.A0L(this.A0G);
        A0L();
        A0M();
        this.A0P = A0D();
        AbstractC2495qc.A0L(this.A0P);
        this.A0L = A0B();
        AbstractC2495qc.A0L(this.A0L);
        this.A0Q = A0E();
        AbstractC2495qc.A0L(this.A0Q);
        this.A0J = A09();
        AbstractC2495qc.A0L(this.A0J);
        this.A0C = A01();
        AbstractC2495qc.A0L(this.A0C);
        this.A0I = A08();
        AbstractC2495qc.A0L(this.A0I);
        this.A0E = A05();
        AbstractC2495qc.A0L(this.A0E);
        this.A0D = A04();
        AbstractC2495qc.A0L(this.A0D);
        this.A0K = A0A();
        AbstractC2495qc.A0L(this.A0K);
        this.A0M = A0C();
        AbstractC2495qc.A0L(this.A0M);
        this.A0H = A07(getWatchAdCtaText(), 654311423);
        AbstractC2495qc.A0L(this.A0H);
        this.A0F = A07(this.A0R.A05().A1o(), -16226561);
        AbstractC2495qc.A0L(this.A0F);
        String strA08 = this.A0R.A05().A32().A0I().A08();
        if (strA08 != null) {
            AbstractC2737uW.A00(this.A0R.A06(), this, strA08);
        }
        int i2 = getResources().getConfiguration().orientation;
        A0h(i2);
        addView(this.A0S);
        A0S(i2);
        A0K();
    }

    private ImageView A01() {
        ImageView imageView = new ImageView(this.A0N);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        imageView.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.DOWNLOAD_ICON));
        return imageView;
    }

    private LinearLayout A03() {
        this.A02 = new ImageView(this.A0N);
        this.A03 = new ImageView(this.A0N);
        LinearLayout linearLayout = new LinearLayout(this.A0N);
        this.A02.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.A02.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.AD_CHOICE_V2_COLLAPSE));
        linearLayout.addView(this.A02);
        this.A03.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.A03.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.AD_CHOICE_V2_EXPAND));
        linearLayout.addView(this.A03);
        RelativeLayout.LayoutParams adReportingLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        adReportingLayoutParams.addRule(12);
        adReportingLayoutParams.addRule(11);
        linearLayout.setLayoutParams(adReportingLayoutParams);
        return linearLayout;
    }

    private RelativeLayout A04() {
        RelativeLayout relativeLayout = new RelativeLayout(this.A0N);
        relativeLayout.addView(this.A0L);
        if (this.A0R.A05().A2b()) {
            relativeLayout.addView(this.A0Q);
            relativeLayout.addView(this.A0J);
        } else {
            RelativeLayout adInfoContainer = this.A0E;
            relativeLayout.addView(adInfoContainer);
        }
        return relativeLayout;
    }

    private RelativeLayout A05() {
        RelativeLayout relativeLayout = new RelativeLayout(this.A0N.A02());
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        relativeLayout.addView(this.A0C);
        relativeLayout.addView(this.A0I);
        return relativeLayout;
    }

    private RelativeLayout A06() {
        RelativeLayout relativeLayout = new RelativeLayout(this.A0N.A02());
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        return relativeLayout;
    }

    private RelativeLayout A07(String str, int i2) {
        RelativeLayout relativeLayout = new RelativeLayout(this.A0N);
        relativeLayout.setPadding(AbstractC2452pv.A0e, AbstractC2452pv.A0e, AbstractC2452pv.A0e, AbstractC2452pv.A0e);
        AbstractC2495qc.A0W(relativeLayout, AbstractC2495qc.A06(i2, 30));
        relativeLayout.setGravity(16);
        TextView textView = new TextView(this.A0N);
        RelativeLayout.LayoutParams contentTextViewParams = new RelativeLayout.LayoutParams(-2, -2);
        contentTextViewParams.addRule(14);
        textView.setText(str);
        textView.setTextColor(-1);
        AbstractC2495qc.A0b(textView, true, 14);
        textView.setLayoutParams(contentTextViewParams);
        relativeLayout.addView(textView);
        return relativeLayout;
    }

    private TextView A08() {
        TextView textView = new TextView(this.A0N);
        textView.setText(this.A0R.A05().A32().A0J().A01());
        textView.setTextColor(-2130706433);
        textView.setMaxLines(1);
        textView.setTypeface(Typeface.DEFAULT);
        textView.setTextSize(12.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    private TextView A09() {
        TextView textView = new TextView(this.A0N);
        textView.setText(getRatingText());
        textView.setTextColor(-2130706433);
        textView.setMaxLines(1);
        textView.setTypeface(Typeface.DEFAULT);
        textView.setTextSize(12.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextAlignment(4);
        return textView;
    }

    private TextView A0A() {
        TextView textView = new TextView(this.A0N);
        textView.setText(String.format(Locale.US, this.A0R.A05().A1p(), this.A0R.A05().A32().A0J().A0H()));
        textView.setTextColor(-1);
        textView.setMaxLines(3);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(24.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextAlignment(4);
        return textView;
    }

    private TextView A0B() {
        TextView textView = new TextView(this.A0N);
        textView.setText(this.A0R.A05().A32().A0J().A0H());
        textView.setTextColor(-1);
        textView.setMaxLines(2);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(18.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    private TextView A0C() {
        TextView textView = new TextView(this.A0N);
        textView.setText(getWatchAdCtaText());
        textView.setTextColor(-1);
        textView.setMaxLines(1);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextSize(14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextAlignment(4);
        return textView;
    }

    private C2730uP A0D() {
        C2730uP c2730uP = new C2730uP(this.A0N);
        AbstractC2495qc.A0O(c2730uP, 0);
        int i2 = (int) (this.A00 * 0.13f);
        new AsyncTaskC0961Et(c2730uP, this.A0N).A05(i2, i2).A07(this.A0R.A05().A35().A01());
        return c2730uP;
    }

    private C2732uR A0E() {
        C2732uR c2732uR = new C2732uR(this.A0N, A0Y, 5, 0, -1);
        c2732uR.setRating(getRating());
        return c2732uR;
    }

    private C0868Be A0G() {
        C0868Be c0868Be = new C0868Be(this.A0R.A06());
        this.A0A = new C5Z(this.A0N, getAdEventManager(), c0868Be, this.A0R.A05().A37(), 0, 0, true, null, null);
        if (C2272mv.A20(this.A0N)) {
            this.A09 = new C0873Bj(this.A0N, getAdEventManager(), c0868Be, this.A0R.A05().A37(), false, this.A0A, null);
        } else {
            this.A09 = null;
        }
        c0868Be.setRoundedCornerVideoView(44.0f);
        return c0868Be;
    }

    private void A0K() {
        this.A0F.setOnClickListener(new ViewOnClickListenerC2786vJ(this));
        if (this.A0R.A05().A2b()) {
            this.A0M.setOnClickListener(new ViewOnClickListenerC2787vK(this));
        } else {
            this.A0H.setOnClickListener(new ViewOnClickListenerC2788vL(this));
        }
    }

    private void A0L() {
        if (this.A0R.A05().A3F()) {
            this.A06 = A00(this.A0N, this.A0R.A05(), this.A0O, EnumC2638sv.A06, this.A0R.A0C());
            AbstractC2495qc.A0L(this.A06);
        } else {
            if (!this.A0R.A05().A2b()) {
                return;
            }
            this.A05 = AbstractC1889gb.A00(this.A0N.A02());
            this.A04 = A03();
            AbstractC2495qc.A0L(this.A04);
            A0O();
        }
    }

    private void A0M() {
        if (this.A0R.A05().A3U()) {
            this.A07 = A01(this.A0N, EnumC2638sv.A06);
            AbstractC2495qc.A0L(this.A07);
        }
    }

    private void A0N() {
        if (this.A0R.A05().A2b() && getRating() == 0.0f) {
            this.A0D.setVisibility(8);
            this.A0J.setVisibility(8);
            this.A0Q.setVisibility(8);
        }
        if (this.A0R.A05().A2c() && TextUtils.isEmpty(this.A0R.A05().A32().A0J().A01())) {
            this.A0D.setVisibility(8);
            this.A0E.setVisibility(8);
        }
        this.A0D.setVisibility(0);
    }

    private void A0O() {
        if (this.A04 != null) {
            this.A04.setOnClickListener(new ViewOnClickListenerC2785vI(this));
        }
        A0T(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0P() {
        this.A0O.A04(EnumC2300nN.A0A, null);
        C1825fZ c1825fZA35 = this.A0R.A05().A35();
        if (this.A05 != null) {
            C1888ga c1888ga = this.A05;
            C1026Hh c1026HhA02 = this.A0N.A02();
            if (A0X[4].length() == 8) {
                throw new RuntimeException();
            }
            A0X[2] = "H0da2AJoDU04fBWZp18sqTWdh7AlHgBI";
            if (c1888ga.A0O(c1026HhA02, true)) {
                this.A0R.A0C().ABW(this.A0R.A05().A37(), c1825fZA35);
                return;
            }
        }
        if (TextUtils.isEmpty(c1825fZA35.A00())) {
            return;
        }
        C2416pK.A0P(new C2416pK(), this.A0N, AbstractC2420pP.A00(c1825fZA35.A00()), this.A0R.A05().A37());
    }

    private void A0Q() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(1, this.A0C.getId());
        layoutParams.setMargins(AbstractC2452pv.A0g, 0, 0, 0);
        layoutParams.addRule(15);
        this.A0I.setLayoutParams(layoutParams);
    }

    private void A0S(int i2) {
        if (i2 == 1) {
            addView(this.A0P);
            addView(this.A0D);
            addView(this.A0K);
            addView(this.A0F);
            if (this.A0R.A05().A2b()) {
                addView(this.A0M);
                LinearLayout linearLayout = this.A04;
                if (A0X[3].charAt(4) == 'K') {
                    throw new RuntimeException();
                }
                A0X[2] = "z3czfpskOUR5GkPxj2XYuASmiSQbXh2o";
                if (linearLayout != null) {
                    addView(this.A04);
                }
            } else {
                addView(this.A0H);
            }
        } else {
            this.A0G.addView(this.A0P);
            this.A0G.addView(this.A0D);
            this.A0G.addView(this.A0K);
            this.A0G.addView(this.A0F);
            if (this.A0R.A05().A2b()) {
                this.A0G.addView(this.A0M);
                if (this.A04 != null) {
                    addView(this.A04);
                }
            } else {
                this.A0G.addView(this.A0H);
            }
            addView(this.A0G);
        }
        if (this.A06 != null && this.A0R.A05().A3F()) {
            addView(this.A06);
            if (this.A04 != null) {
                this.A04.setVisibility(8);
            }
        }
        if (this.A07 != null && this.A0R.A05().A3U()) {
            addView(this.A07);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0T(int i2) {
        if (this.A03 == null || this.A02 == null) {
            return;
        }
        if (i2 == 0) {
            this.A03.setVisibility(i2);
            String[] strArr = A0X;
            if (strArr[1].charAt(31) == strArr[7].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0X;
            strArr2[1] = "yuhM75mJCrETKj6W01GXrzL1WP3RsBks";
            strArr2[7] = "Bx7K3oxm3Viy4XFbFch3qHWGz8cfQUAd";
            this.A02.setVisibility(8);
            return;
        }
        this.A03.setVisibility(i2);
        this.A02.setVisibility(0);
    }

    private void A0U(int i2) {
        int rightMargin;
        if (this.A04 == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A04.getLayoutParams();
        if (i2 == 1) {
            rightMargin = AbstractC2452pv.A0q;
        } else {
            rightMargin = (int) (this.A01 * 0.1f);
        }
        layoutParams.setMargins(0, 0, rightMargin, 0);
        this.A04.setLayoutParams(layoutParams);
    }

    private void A0V(int i2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (i2 == 1) {
            if (this.A0R.A05().A2b()) {
                layoutParams.addRule(3, this.A0P.getId());
            } else {
                layoutParams.addRule(3, this.A0S.getId());
            }
            layoutParams.setMargins(0, AbstractC2452pv.A0e, 0, 0);
            layoutParams.addRule(14);
        } else {
            layoutParams.addRule(1, this.A0P.getId());
            layoutParams.setMargins(AbstractC2452pv.A0e, 0, 0, 0);
        }
        this.A0D.setLayoutParams(layoutParams);
        A0N();
    }

    private void A0W(int i2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(3, this.A0L.getId());
        layoutParams.setMargins(0, AbstractC2452pv.A0r, 0, 0);
        if (i2 == 1) {
            if (A0X[3].charAt(4) == 'K') {
                throw new RuntimeException();
            }
            A0X[0] = "J9v3PB5TmSh1zCxqLI8WWx7dkTLoZjSL";
            layoutParams.addRule(14);
        }
        this.A0E.setLayoutParams(layoutParams);
    }

    private void A0X(int i2) {
        if (this.A07 == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int i3 = AbstractC2452pv.A0e;
        if (i2 == 1) {
            i3 = AbstractC2452pv.A0q;
        }
        int leftMargin = AbstractC2452pv.A0e;
        layoutParams.setMargins(i3, 0, 0, leftMargin);
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        this.A07.setLayoutParams(layoutParams);
    }

    private void A0Y(int i2) {
        if (this.A06 == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int i3 = AbstractC2452pv.A0e;
        if (i2 == 1) {
            i3 = AbstractC2452pv.A0q;
        }
        if (this.A0R.A05().A3S()) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
            layoutParams.setMargins(i3, AbstractC2452pv.A0u, 0, 0);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
            layoutParams.setMargins(i3, 0, 0, AbstractC2452pv.A0e);
        }
        this.A06.setLayoutParams(layoutParams);
    }

    private void A0Z(int i2) {
        int i3;
        if (i2 == 1) {
            i3 = (int) (this.A00 * 0.13f);
            if (this.A0R.A05().A2c()) {
                this.A0P.setVisibility(8);
            } else {
                this.A0P.setRadius(30);
            }
        } else {
            i3 = (int) (this.A01 * 0.08f);
            this.A0P.setRadius(18);
            this.A0P.setVisibility(0);
        }
        int i4 = 0;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i3);
        if (i2 == 1) {
            i4 = (-i3) / 2;
            layoutParams.addRule(14);
            layoutParams.addRule(3, this.A0S.getId());
        }
        layoutParams.setMargins(0, i4, 0, 0);
        this.A0P.setLayoutParams(layoutParams);
    }

    private void A0a(int i2) {
        int topMargin;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(3, this.A0L.getId());
        if (i2 == 1) {
            topMargin = AbstractC2452pv.A0y;
            layoutParams.addRule(14);
        } else {
            topMargin = AbstractC2452pv.A0r;
        }
        layoutParams.setMargins(0, topMargin, 0, 0);
        this.A0Q.setLayoutParams(layoutParams);
        this.A0Q.setItemSpacing(AbstractC2452pv.A0y);
    }

    private void A0b(int i2) {
        int i3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(3, this.A0Q.getId());
        if (i2 == 1) {
            i3 = AbstractC2452pv.A0y;
        } else {
            i3 = AbstractC2452pv.A0r;
        }
        layoutParams.setMargins(0, i3, 0, 0);
        if (i2 == 1) {
            layoutParams.addRule(14);
        }
        this.A0J.setLayoutParams(layoutParams);
    }

    private void A0c(int i2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        if (i2 == 1) {
            layoutParams.addRule(3, this.A0D.getId());
            layoutParams.setMargins(AbstractC2452pv.A0t, AbstractC2452pv.A0e, AbstractC2452pv.A0t, 0);
        } else {
            layoutParams.addRule(3, this.A0P.getId());
            layoutParams.setMargins(0, AbstractC2452pv.A0h, 0, 0);
        }
        this.A0K.setLayoutParams(layoutParams);
    }

    private void A0d(int i2) {
        if (i2 == 2) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.addRule(15);
            if (!AbstractC2430pZ.A05((float) this.A0R.A05().A1F())) {
                layoutParams.addRule(6, this.A0S.getId());
            } else {
                this.A0G.setGravity(17);
            }
            layoutParams.setMargins(0, 0, (int) (this.A01 * 0.1f), 0);
            layoutParams.addRule(13);
            layoutParams.addRule(1, this.A0S.getId());
            this.A0G.setLayoutParams(layoutParams);
        }
    }

    private void A0e(int i2) {
        View view;
        int i3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (i2 == 1) {
            if (this.A0R.A05().A2b()) {
                view = this.A0M;
                i3 = AbstractC2452pv.A0h;
            } else {
                view = this.A0H;
                i3 = AbstractC2452pv.A0y;
            }
            layoutParams.setMargins(AbstractC2452pv.A0q, 0, AbstractC2452pv.A0q, i3);
            layoutParams.addRule(2, view.getId());
        } else {
            int topMargin = AbstractC2452pv.A0n;
            if (this.A0R.A05().A3F()) {
                topMargin = AbstractC2452pv.A0i;
            }
            layoutParams.setMargins(0, topMargin, 0, 0);
            int topMargin2 = this.A0K.getId();
            layoutParams.addRule(3, topMargin2);
        }
        this.A0F.setLayoutParams(layoutParams);
    }

    private void A0f(int i2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (i2 == 1) {
            this.A0L.setTextAlignment(4);
            layoutParams.setMargins(AbstractC2452pv.A0s, 0, AbstractC2452pv.A0s, 0);
        } else {
            this.A0L.setTextAlignment(5);
        }
        this.A0L.setLayoutParams(layoutParams);
    }

    private void A0g(int i2) {
        int i3;
        RelativeLayout.LayoutParams layoutParams;
        int i4;
        double aspectRatio = this.A0R.A05().A1F();
        int videoWidth = 0;
        int rightMargin = 0;
        int leftMargin = 0;
        if (i2 == 1) {
            if (AbstractC2430pZ.A05((float) aspectRatio)) {
                int i5 = this.A00;
                String[] strArr = A0X;
                if (strArr[5].length() == strArr[6].length()) {
                    throw new RuntimeException();
                }
                A0X[3] = "Mmbokwrq1b9TDvTZ3G4UF7tDdfBexUOo";
                i4 = (int) (i5 * 0.2f);
                leftMargin = i4;
            } else if (AbstractC2430pZ.A04((float) aspectRatio)) {
                leftMargin = (int) (this.A00 * 0.1f);
                i4 = (int) (this.A00 * 0.3f);
            } else {
                leftMargin = (int) (this.A00 * 0.1f);
                i4 = (int) (this.A00 * 0.4f);
            }
            layoutParams = new RelativeLayout.LayoutParams(-2, i4);
        } else {
            if (AbstractC2430pZ.A03((float) aspectRatio)) {
                videoWidth = (int) (this.A01 * 0.2f);
                rightMargin = (int) (this.A01 * 0.1f);
                i3 = (int) (this.A01 * 0.15f);
            } else if (AbstractC2430pZ.A05((float) aspectRatio)) {
                rightMargin = (int) (this.A01 * 0.1f);
                videoWidth = rightMargin;
                i3 = (int) (this.A01 * 0.32f);
            } else if (AbstractC2430pZ.A04((float) aspectRatio)) {
                videoWidth = (int) (this.A01 * 0.15f);
                rightMargin = (int) (this.A01 * 0.1f);
                i3 = (int) (this.A01 * 0.27f);
            } else {
                videoWidth = (int) (this.A01 * 0.15f);
                rightMargin = (int) (this.A01 * 0.1f);
                i3 = (int) (this.A01 * 0.215f);
            }
            layoutParams = new RelativeLayout.LayoutParams(i3, -2);
        }
        layoutParams.setMargins(videoWidth, leftMargin, rightMargin, 0);
        if (i2 == 2) {
            layoutParams.addRule(15);
        } else {
            layoutParams.addRule(14);
        }
        this.A0S.setLayoutParams(layoutParams);
    }

    private void A0h(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.A00 = displayMetrics.heightPixels;
        this.A01 = displayMetrics.widthPixels;
        A0d(i2);
        A0g(i2);
        A0Z(i2);
        A0f(i2);
        A0b(i2);
        A0Q();
        A0W(i2);
        A0a(i2);
        A0V(i2);
        A0c(i2);
        if (this.A0R.A05().A2b()) {
            A0j(i2);
            A0U(i2);
        } else {
            A0i(i2);
        }
        A0Y(i2);
        A0X(i2);
        A0e(i2);
    }

    private void A0i(int i2) {
        int i3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (i2 == 1) {
            if (this.A0R.A05().A3F() && this.A06 != null) {
                if (this.A0R.A05().A3U() && this.A07 != null) {
                    layoutParams.addRule(2, this.A07.getId());
                    i3 = AbstractC2452pv.A0e;
                } else if (this.A0R.A05().A3S()) {
                    layoutParams.addRule(12);
                    i3 = AbstractC2452pv.A0n;
                } else {
                    layoutParams.addRule(2, this.A06.getId());
                    i3 = AbstractC2452pv.A0e;
                }
            } else {
                layoutParams.addRule(12);
                i3 = AbstractC2452pv.A0t;
            }
            int bottomMargin = AbstractC2452pv.A0q;
            layoutParams.setMargins(bottomMargin, 0, AbstractC2452pv.A0q, i3);
        } else {
            layoutParams.addRule(3, this.A0F.getId());
            layoutParams.setMargins(0, AbstractC2452pv.A0y, 0, 0);
        }
        this.A0H.setLayoutParams(layoutParams);
    }

    private void A0j(int i2) {
        int i3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (i2 == 1) {
            if (this.A0R.A05().A3F() && this.A06 != null) {
                if (this.A0R.A05().A3U() && this.A07 != null) {
                    C2639sw c2639sw = this.A07;
                    if (A0X[3].charAt(4) == 'K') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0X;
                    strArr[5] = "GfMeNdgRkhTPpCLz0QK";
                    strArr[6] = "wTA";
                    layoutParams.addRule(2, c2639sw.getId());
                    i3 = AbstractC2452pv.A0e;
                } else if (this.A0R.A05().A3S()) {
                    layoutParams.addRule(12);
                    i3 = AbstractC2452pv.A0p;
                } else {
                    layoutParams.addRule(2, this.A06.getId());
                    i3 = AbstractC2452pv.A0e;
                }
            } else {
                layoutParams.addRule(12);
                i3 = AbstractC2452pv.A0t;
            }
            layoutParams.setMargins(0, 0, 0, i3);
            layoutParams.addRule(14);
        } else {
            layoutParams.setMargins(0, AbstractC2452pv.A0e, 0, 0);
            layoutParams.addRule(3, this.A0F.getId());
            layoutParams.addRule(14);
        }
        this.A0M.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final EnumC1767ec A1P(String str) {
        return EnumC1767ec.A08;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final void A1Q() {
        super.A1Q();
        if (this.A09 != null) {
            this.A09.A07();
        }
        if (this.A0A != null) {
            C5Z c5z = this.A0A;
            if (A0X[2].charAt(13) == 'Y') {
                throw new RuntimeException();
            }
            A0X[0] = "76X0eNcLmtr1QXaTANrFByq0kBvCaQsQ";
            c5z.A0p();
        }
        this.A0B.removeCallbacksAndMessages(null);
        this.A0S.getEventBus().A04(this.A0U, this.A0T);
        this.A08 = null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un
    public final boolean A1g() {
        return true;
    }

    public final void A1j(C5Z c5z) {
        if (this.A0A != null) {
            this.A0A.A0o(c5z);
        }
    }

    private float getRating() {
        try {
            float rating = Float.parseFloat(this.A0R.A05().A32().A0J().A0D());
            return rating;
        } catch (NumberFormatException unused) {
            return 0.0f;
        }
    }

    private String getRatingText() {
        StringBuilder sbAppend = new StringBuilder().append(String.format(Locale.US, A0J(7, 4, 49), Float.valueOf(getRating())));
        String ratingText = A0J(0, 7, 53);
        return sbAppend.append(ratingText).toString();
    }

    private String getWatchAdCtaText() {
        return String.format(Locale.US, this.A0R.A05().A1q(), Integer.valueOf(this.A0R.A05().A32().A0I().A03()));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2754un, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AbstractC2495qc.A0e(this.A0P, this.A0D, this.A0K, this.A0F, this.A0H, this.A0M, this.A04, this.A06, this.A07, this.A0G);
        A0h(configuration.orientation);
        A0S(configuration.orientation);
    }

    public void setVideoAdViewListener(InterfaceC2478qL interfaceC2478qL) {
        this.A08 = interfaceC2478qL;
    }
}

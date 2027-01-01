package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2611sU extends LinearLayout {
    public static final int A03 = (int) (AbstractC2454px.A02 * 40.0f);
    public static final int A04 = (int) (AbstractC2454px.A02 * 20.0f);
    public static final int A05 = (int) (AbstractC2454px.A02 * 10.0f);
    public final C1892ge A00;
    public final C1027Hi A01;
    public final InterfaceC2595sE A02;

    public C2611sU(C1027Hi c1027Hi, C1892ge c1892ge, InterfaceC2595sE interfaceC2595sE, EnumC2506qn enumC2506qn) {
        this(c1027Hi, c1892ge, interfaceC2595sE, null, enumC2506qn);
    }

    public C2611sU(C1027Hi c1027Hi, C1892ge c1892ge, InterfaceC2595sE interfaceC2595sE, String str, EnumC2506qn enumC2506qn) {
        super(c1027Hi);
        this.A01 = c1027Hi;
        this.A00 = c1892ge;
        this.A02 = interfaceC2595sE;
        setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(str)) {
            View headerView = A01(str);
            headerView.setPadding(0, 0, 0, 0);
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
            AbstractC2495qc.A0O(view, -10459280);
            addView(headerView, layoutParams);
            addView(view);
        }
        if (!TextUtils.isEmpty(this.A00.A03())) {
            View viewA00 = A00(enumC2506qn, this.A00.A03());
            viewA00.setPadding(0, A05, 0, A05);
            addView(viewA00, layoutParams);
        }
        C2617sa c2617saA03 = A03();
        c2617saA03.setPadding(0, A05, 0, 0);
        addView(c2617saA03, layoutParams);
    }

    private View A00(EnumC2506qn enumC2506qn, String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A04, A04);
        layoutParams.gravity = 16;
        imageView.setImageBitmap(AbstractC2507qo.A01(enumC2506qn));
        TextView textView = new TextView(getContext());
        AbstractC2495qc.A0b(textView, true, 14);
        textView.setTextColor(-10459280);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        textView.setText(str);
        textView.setPadding(A05, 0, 0, 0);
        textView.setFocusable(true);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, layoutParams2);
        return linearLayout;
    }

    private View A01(String str) {
        ImageView imageView = new ImageView(getContext());
        imageView.setColorFilter(-10459280);
        imageView.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.BACK_ARROW));
        imageView.setPadding(0, A05, A05 * 2, A05);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(A03, A03);
        imageView.setOnClickListener(new ViewOnClickListenerC2609sS(this));
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(str);
        AbstractC2495qc.A0b(textView, true, 16);
        textView.setTextColor(-14934495);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, A03, 0);
        layoutParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.addView(imageView, titleParams);
        linearLayout.addView(textView, layoutParams);
        return linearLayout;
    }

    private C2617sa A03() {
        C2617sa c2617sa = new C2617sa(this.A01);
        for (C1892ge c1892ge : this.A00.A05()) {
            C2597sG c2597sG = new C2597sG(this.A01);
            c2597sG.setData(c1892ge.A04(), null);
            c2597sG.setOnClickListener(new ViewOnClickListenerC2610sT(this, c2597sG, c1892ge));
            c2617sa.addView(c2597sG);
        }
        return c2617sa;
    }
}

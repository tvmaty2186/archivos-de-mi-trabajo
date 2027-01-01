package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0973Ff extends AbstractC2693to {
    public final TextView A00;
    public final TextView A01;
    public static final int A02 = (int) (AbstractC2454px.A02 * 36.0f);
    public static final int A05 = (int) (AbstractC2454px.A02 * 4.0f);
    public static final int A03 = (int) (AbstractC2454px.A02 * 8.0f);
    public static final int A04 = (int) (AbstractC2454px.A02 * 4.0f);

    public C0973Ff(C1027Hi c1027Hi, int i2, C1813fN c1813fN, boolean z, String str, InterfaceC2293nG interfaceC2293nG, InterfaceC2528r9 interfaceC2528r9, C1608c2 c1608c2, C2486qT c2486qT, C1819fT c1819fT) {
        super(c1027Hi, null, i2, c1813fN, z, str, interfaceC2293nG, interfaceC2528r9, c1608c2, c2486qT, c1819fT, false, "");
        setOrientation(0);
        setPadding(A05, A05, A05, A05);
        this.A01 = A01(-16448251, 13, true);
        this.A00 = A01(-10131605, 12, false);
        this.A06.addView(A00(i2), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        addView(this.A06, layoutParams);
        this.A08.setPadding(A03, 0, A03, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, A02);
        layoutParams2.gravity = 17;
        addView(this.A08, layoutParams2);
    }

    private LinearLayout A00(int i2) {
        LinearLayout linearLayout = new LinearLayout(this.A07);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04, 0, A04, 0);
        linearLayout.addView(this.A01, AbstractC2693to.A0C);
        linearLayout.addView(this.A00, AbstractC2693to.A0C);
        LinearLayout linearLayout2 = new LinearLayout(this.A07);
        linearLayout2.setOrientation(0);
        linearLayout2.addView(this.A09, new LinearLayout.LayoutParams(i2, i2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        linearLayout2.addView(linearLayout, layoutParams);
        return linearLayout2;
    }

    private TextView A01(int i2, int i3, boolean z) {
        TextView textView = new TextView(this.A07);
        textView.setTextColor(i2);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        AbstractC2495qc.A0b(textView, z, i3);
        return textView;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2693to
    public final void A0k() {
        super.A0k();
        setOnClickListener(this.A05);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2693to
    public final void A0l(int i2) {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2693to
    public void setInfo(C1811fL c1811fL, C1815fP c1815fP, String str, String str2, InterfaceC2465q8 interfaceC2465q8, InterfaceC2712u7 interfaceC2712u7) {
        super.setInfo(c1811fL, c1815fP, str, str2, interfaceC2465q8, interfaceC2712u7);
        this.A01.setText(c1811fL.A0H());
        this.A00.setText(c1811fL.A0G());
        if (TextUtils.isEmpty(c1815fP.A05())) {
            AbstractC2495qc.A0I(this.A08);
        }
    }
}

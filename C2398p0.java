package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2398p0 extends LinearLayout {
    public static final int A04 = (int) (AbstractC2454px.A02 * 32.0f);
    public static final int A05 = (int) (AbstractC2454px.A02 * 8.0f);
    public TextView A00;
    public TextView A01;
    public C2730uP A02;
    public final C1027Hi A03;

    public C2398p0(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A03 = c1027Hi;
        A00(c1027Hi);
    }

    private final void A00(C1027Hi c1027Hi) {
        setGravity(16);
        this.A02 = new C2730uP(c1027Hi);
        this.A02.setFullCircleCorners(true);
        LinearLayout.LayoutParams pageImageViewParams = new LinearLayout.LayoutParams(A04, A04);
        pageImageViewParams.setMargins(0, 0, A05, 0);
        addView(this.A02, pageImageViewParams);
        LinearLayout pageInfoView = new LinearLayout(c1027Hi);
        pageInfoView.setOrientation(1);
        this.A00 = new TextView(c1027Hi);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        AbstractC2495qc.A0b(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        this.A01 = new TextView(c1027Hi);
        AbstractC2495qc.A0b(this.A01, false, 14);
        pageInfoView.addView(this.A00);
        pageInfoView.addView(this.A01);
        addView(pageInfoView, layoutParams);
    }

    public final void A01() {
        this.A02.setImageBitmap(null);
        this.A00.setText("");
        this.A01.setText("");
    }

    public final void A02(int i2, int i3) {
        this.A00.setTextColor(i2);
        this.A01.setTextColor(i3);
    }

    public void setPageDetails(C1825fZ c1825fZ) {
        AsyncTaskC0961Et asyncTaskC0961Et = new AsyncTaskC0961Et(this.A02, this.A03);
        asyncTaskC0961Et.A05(A04, A04);
        asyncTaskC0961Et.A07(c1825fZ.A01());
        this.A00.setText(c1825fZ.A02());
        this.A01.setText(c1825fZ.A03());
    }
}

package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.ImageView;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0854Aq extends ImageView implements InterfaceC1732e3 {
    public static byte[] A05;
    public static final int A06;
    public C0868Be A00;
    public final Paint A01;
    public final C1027Hi A02;
    public final C2301nO A03;
    public final B3 A04;

    public static String A03(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A05 = new byte[]{122, -94, -95, -110, 77, 110, -111};
    }

    static {
        A06();
        A06 = AbstractC2452pv.A0H;
    }

    public C0854Aq(C1027Hi c1027Hi, C2301nO c2301nO) {
        super(c1027Hi);
        this.A04 = new B3() { // from class: com.facebook.ads.redexgen.X.5C
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC2241mQ
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(B4 b4) {
                this.A00.A09();
            }
        };
        this.A03 = c2301nO;
        this.A02 = c1027Hi;
        this.A01 = new Paint();
        this.A01.setColor(Integer.MIN_VALUE);
        setColorFilter(-1);
        setPadding(AbstractC2452pv.A0y, AbstractC2452pv.A0y, AbstractC2452pv.A0y, AbstractC2452pv.A0y);
        setContentDescription(A03(0, 7, 17));
        A05();
        setOnClickListener(new ViewOnClickListenerC1718dp(this));
        AbstractC2495qc.A0H(1112, this);
    }

    private void A04() {
        setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.ICON_MUTE));
    }

    private void A05() {
        setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.ICON_UN_MUTE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A07() {
        return this.A00 != null && this.A00.getVolume() == 0.0f;
    }

    public final void A09() {
        if (this.A00 == null) {
            return;
        }
        if (A07()) {
            A04();
        } else {
            A05();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1732e3
    public final void ABd(C0868Be c0868Be) {
        this.A00 = c0868Be;
        if (this.A00 != null) {
            this.A00.getEventBus().A05(this.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1732e3
    public final void ALp(C0868Be c0868Be) {
        if (this.A00 != null) {
            this.A00.getEventBus().A06(this.A04);
        }
        this.A00 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int y = getWidth() / 2;
        int x = getHeight() / 2;
        canvas.drawCircle(y, x, Math.min(y, x), this.A01);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int height = A06;
        int width = A06;
        setMeasuredDimension(height, width);
    }
}

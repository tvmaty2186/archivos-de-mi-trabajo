package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class IM extends AbstractC1778eo {
    public static byte[] A03;
    public View A00;
    public final C2066jX A01;
    public final C7D A02;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-23, 7, 20, 20, 21, 26, -58, 22, 24, 11, 25, 11, 20, 26, -58, 20, 27, 18, 18, -58, 7, 10, -4, 15, 11, 29};
    }

    public IM(C2066jX c2066jX) {
        this.A02 = c2066jX.A09();
        this.A01 = c2066jX;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0C() {
        this.A02.A0F().A4v();
        AbstractC2379oh.A00(new IP(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0D() {
        this.A02.A0F().A4y();
        AbstractC2379oh.A00(new IN(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0E(View view) {
        if (view != null) {
            this.A02.A0F().A4x();
            this.A00 = view;
            this.A01.A07().removeAllViews();
            this.A01.A07().addView(this.A00);
            if ((this.A00 instanceof C0963Ev) || (this.A00 instanceof C2550rV)) {
                AbstractC2336nz.A01(this.A01.A05(), this.A00, this.A01.A0A());
            }
            C07827f controller = this.A01.A08();
            if (controller != null) {
                controller.A0K();
            }
            AbstractC2379oh.A00(new IQ(this));
            this.A01.A0B(this.A01.A07(), this.A00);
            if (C2272mv.A1B(this.A01.A07().getContext())) {
                C2684tf c2684tf = new C2684tf();
                this.A01.A0D(c2684tf);
                c2684tf.A0C(this.A01.getPlacementId());
                c2684tf.A0B(this.A01.A07().getContext().getPackageName());
                if (this.A01.A08() != null && this.A01.A08().A0I() != null) {
                    c2684tf.A09(this.A01.A08().A0I().A0C());
                }
                if (this.A00 instanceof C0963Ev) {
                    c2684tf.A0A(((C0963Ev) this.A00).getViewabilityChecker());
                }
                this.A00.setOnLongClickListener(new ViewOnLongClickListenerC2074jf(this, c2684tf));
                this.A00.getOverlay().add(c2684tf);
                return;
            }
            return;
        }
        throw new IllegalStateException(A02(0, 26, 113));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0F(InterfaceC1777en interfaceC1777en) {
        this.A02.A0F().A4w(this.A01.A08() != null);
        if (this.A01.A08() != null) {
            this.A01.A08().A0L();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1778eo
    public final void A0G(C2331nt c2331nt) {
        this.A02.A0F().A3j(C2485qS.A01(this.A01.A04()), c2331nt.A03().getErrorCode(), c2331nt.A04());
        AbstractC2379oh.A00(new IR(this, c2331nt));
    }
}

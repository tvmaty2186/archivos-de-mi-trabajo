package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class CY extends AbstractC2047jE implements InterfaceC2535rG {
    public C1819fT A00;
    public AbstractC1609c3 A01;
    public C1608c2 A02;
    public C1608c2 A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C1027Hi A06;
    public final C07596i A07;

    public CY(C07596i c07596i, SparseBooleanArray sparseBooleanArray, C1608c2 c1608c2, int i2, C1027Hi c1027Hi, C1819fT c1819fT) {
        super(c07596i);
        this.A06 = c1027Hi;
        this.A07 = c07596i;
        this.A05 = sparseBooleanArray;
        this.A02 = c1608c2;
        this.A04 = i2;
        this.A00 = c1819fT;
    }

    private void A05(InterfaceC2293nG interfaceC2293nG, C2486qT c2486qT, String str, C2383ol c2383ol) {
        if (this.A05.get(c2383ol.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            this.A03 = null;
        }
        this.A01 = new C0890Ca(this, str, c2383ol, interfaceC2293nG, c2383ol.A04(), c2486qT);
        this.A03 = new C1608c2(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new CZ(this, c2383ol));
    }

    public final void A0w(C2383ol c2383ol, InterfaceC2293nG interfaceC2293nG, C2155kz c2155kz, C2486qT c2486qT, String str, int i2, int i3, int i4) {
        int leftMargin = c2383ol.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(leftMargin));
        this.A07.setupNativeCtaExtension(c2383ol);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i2, -2);
        int i5 = leftMargin == 0 ? i4 : i3;
        if (leftMargin < this.A04 - 1) {
            i4 = i3;
        }
        marginLayoutParams.setMargins(i5, 0, i4, 0);
        String strA08 = c2383ol.A03().A0I().A08();
        String strA09 = c2383ol.A03().A0I().A09();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A07.A1o()) {
            this.A07.setVideoPlaceholderUrl(strA08);
            this.A07.setVideoUrl(c2155kz.A0T(strA09));
        } else {
            this.A07.setImageUrl(strA08);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(c2383ol.A03().A0K(), c2383ol.A04());
        this.A07.A1p(c2383ol.A04());
        A05(interfaceC2293nG, c2486qT, str, c2383ol);
    }

    public final void A0x(C1608c2 c1608c2) {
        this.A02 = c1608c2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2535rG
    public final void AKX() {
        this.A07.A1j();
    }
}

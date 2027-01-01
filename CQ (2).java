package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class CQ extends AbstractC2047jE implements InterfaceC2535rG {
    public static String[] A0B = {"av2tITPhYKbVn20ukUfJR25ELbcgjHbj", "MLeLe181lhP7dC21QqjxU1VDKV9lNkzJ", "XUmY4VBJ2tlJWKlPJ7YkBdCsKtcC", "bK6oHsXedskfaWsjnVeS6YyvP0sRA20b", "BhCeFQN4dHt9z3MLE3p7bnIzhrf86Cw8", "mLW9T0fP2Q5Hob07hRXsv0QUH1fN4", "pNzPXZ5fcby2PvmlRsfUzns43oHDF5Mi", "3YktW7BrcDIc4Xw2f2zdWv5xFETbHIAE"};
    public C1819fT A00;
    public AbstractC1609c3 A01;
    public C1608c2 A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final SparseBooleanArray A07;
    public final C1027Hi A08;
    public final C6V A09;
    public final C1608c2 A0A;

    public CQ(C6V c6v, SparseBooleanArray sparseBooleanArray, C1608c2 c1608c2, int i2, int i3, int i4, int i5, C1027Hi c1027Hi, C1819fT c1819fT) {
        super(c6v);
        this.A08 = c1027Hi;
        this.A09 = c6v;
        this.A07 = sparseBooleanArray;
        this.A0A = c1608c2;
        this.A03 = i2;
        this.A04 = i3;
        this.A05 = i4;
        this.A06 = i5;
        this.A00 = c1819fT;
    }

    private void A05(InterfaceC2293nG interfaceC2293nG, C2486qT c2486qT, String str, C2383ol c2383ol) {
        if (this.A07.get(c2383ol.A02())) {
            return;
        }
        if (this.A02 != null) {
            this.A02.A0V();
            if (A0B[4].charAt(16) != 'E') {
                throw new RuntimeException();
            }
            A0B[4] = "iteeE4SnfkkyQnEAEqI0za4snrHpWaXy";
            this.A02 = null;
        }
        this.A01 = new CS(this, str, c2383ol, interfaceC2293nG, c2383ol.A04(), c2486qT);
        this.A02 = new C1608c2(this.A09, 10, new WeakReference(this.A01), this.A08);
        this.A02.A0Y(false);
        this.A02.A0W(100);
        this.A02.A0X(100);
        this.A09.setOnAssetsLoadedListener(new CR(this, c2383ol));
    }

    public final ViewOnClickListenerC0953El A0w() {
        return this.A09.getCtaButton();
    }

    public final void A0x(C2383ol c2383ol, InterfaceC2293nG interfaceC2293nG, C2155kz c2155kz, C2486qT c2486qT, String str) {
        int iA02 = c2383ol.A02();
        this.A09.setTag(-1593835536, Integer.valueOf(iA02));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.A03, -2);
        int rightMargin = iA02 == 0 ? this.A04 : this.A05;
        int position = this.A06;
        marginLayoutParams.setMargins(rightMargin, 0, iA02 >= position + (-1) ? this.A04 : this.A05, 0);
        String imageUrl = c2383ol.A03().A0I().A08();
        String strA09 = c2383ol.A03().A0I().A09();
        this.A09.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A09.A1o()) {
            if (imageUrl != null) {
                this.A09.setVideoPlaceholderUrl(imageUrl);
            }
            if (strA09 != null) {
                this.A09.setVideoUrl(c2155kz.A0T(strA09));
            }
        } else if (imageUrl != null) {
            this.A09.setImageUrl(imageUrl);
        }
        this.A09.setLayoutParams(marginLayoutParams);
        this.A09.setAdTitleAndDescription(c2383ol.A03().A0J().A0H(), c2383ol.A03().A0J().A04());
        this.A09.setCTAInfo(c2383ol.A03().A0K(), c2383ol.A04());
        this.A09.A1r(c2383ol.A04());
        A05(interfaceC2293nG, c2486qT, str, c2383ol);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2535rG
    public final void AKX() {
        this.A09.A1j();
    }
}

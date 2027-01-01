package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1 extends AbstractC2047jE {
    public static String[] A08 = {"FXqlzRGtImhOdfWqCRyac46PuEORcVHh", "tin0mHuxCmVFWzwOygyTfmqlJ9Mzxl7D", "VABdh0TJ2eWi98wNTSIP5bEHQKFvO8pS", "n", "wryP", "p7AsImouYb7XdSCXwl9kOcdMHl7Wlu5Y", "TIzINHzpeOxuFps4upXK4j08MllXArTc", "oGk0V5WwsqztiP1ME5WI8pfP"};
    public C1819fT A00;
    public AbstractC1609c3 A01;
    public C1608c2 A02;
    public final SparseBooleanArray A03;
    public final C1027Hi A04;
    public final AbstractC07325h A05;
    public final C1608c2 A06;
    public final boolean A07;

    public C1(AbstractC07325h abstractC07325h, SparseBooleanArray sparseBooleanArray, C1608c2 c1608c2, C1027Hi c1027Hi, C1819fT c1819fT, boolean z) {
        super(abstractC07325h);
        this.A04 = c1027Hi;
        this.A05 = abstractC07325h;
        this.A03 = sparseBooleanArray;
        this.A06 = c1608c2;
        this.A00 = c1819fT;
        this.A07 = z;
    }

    private void A05(InterfaceC2293nG interfaceC2293nG, C2486qT c2486qT, String str, List<C2031iy> list) {
        boolean z = false;
        final boolean z2 = false;
        Iterator<C2031iy> it = list.iterator();
        while (hasUnloggedCard) {
            C2031iy next = it.next();
            boolean hasUnloggedCard = this.A03.get(next.A02());
            if (!hasUnloggedCard) {
                z = true;
            }
            if (next.A02() == 0) {
                z2 = true;
            }
            if (z && z2) {
                break;
            }
        }
        if (!z) {
            return;
        }
        if (this.A02 != null) {
            this.A02.A0V();
            this.A02 = null;
        }
        this.A01 = new C2(this, str, list, c2486qT, interfaceC2293nG);
        this.A02 = new C1608c2(this.A05, 10, new WeakReference(this.A01), this.A04);
        this.A02.A0Y(false);
        this.A02.A0W(100);
        this.A02.A0X(100);
        this.A05.setOnAssetsLoadedListener(new InterfaceC2818vp() { // from class: com.facebook.ads.redexgen.X.C3
            @Override // com.facebook.ads.redexgen.X.InterfaceC2818vp
            public final void ADv() {
                this.A00.A0x(z2);
            }
        });
    }

    public final void A0w(InterfaceC2028iv interfaceC2028iv, int i2, InterfaceC2293nG interfaceC2293nG, C2155kz c2155kz, C2486qT c2486qT, String str) {
        this.A05.A1u(this.A04, interfaceC2028iv);
        this.A05.setTag(-1593835536, Integer.valueOf(i2));
        this.A05.A1p();
        List<C2031iy> listA7q = interfaceC2028iv.A7q();
        if (listA7q != null && !listA7q.isEmpty()) {
            Iterator<C2031iy> it = listA7q.iterator();
            while (it.hasNext()) {
                this.A05.A1v(it.next().A08());
            }
            A05(interfaceC2293nG, c2486qT, str, listA7q);
        }
    }

    public final /* synthetic */ void A0x(boolean z) {
        if (z) {
            C1608c2 c1608c2 = this.A06;
            if (A08[3].length() != 1) {
                throw new RuntimeException();
            }
            A08[3] = "M";
            c1608c2.A0U();
        }
        if (this.A02 != null) {
            this.A02.A0U();
        }
    }
}

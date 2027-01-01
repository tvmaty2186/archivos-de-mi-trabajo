package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3U, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C3U extends AbstractViewOnTouchListenerC06893q implements InterfaceC2403p5 {
    public static byte[] A07;
    public static String[] A08 = {"T7MK6mm4Fzbg8PTMnM4kcHpb21LLpIaw", "PTQtUxKdjysMmbj8hCZsGKEwd1IRWqqZ", "Zw8mt4VncD", "79VYCrnrWW", "2MnAMBnkkiKtyd2cP7mHhabJycDYuMiE", "jaMauIT7sdi", "OgIH7ZaBRtH9hoDgrnw", "xZmsCngT77DU5lblEiekqTVKPqNdsast"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public InterfaceC2540rL A04;
    public boolean A05;
    public final AnonymousClass76 A06;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A07 = new byte[]{-6, -7, -37, -20, -14, -16, -50, -13, -20, -7, -14, -16, -17};
    }

    static {
        A03();
    }

    public C3U(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new AnonymousClass76(c1027Hi, new C2418pN(), new C2437pg());
        A02();
    }

    public C3U(C1027Hi c1027Hi, AttributeSet attributeSet) {
        super(c1027Hi, attributeSet);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new AnonymousClass76(c1027Hi, new C2418pN(), new C2437pg());
        A02();
    }

    public C3U(C1027Hi c1027Hi, AttributeSet attributeSet, int i2) {
        super(c1027Hi, attributeSet, i2);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new AnonymousClass76(c1027Hi, new C2418pN(), new C2437pg());
        A02();
    }

    private int A00(int i2) {
        int i3 = this.A00 * 2;
        int measuredWidth = getMeasuredWidth();
        int spacing = getPaddingLeft();
        int i4 = (measuredWidth - spacing) - i3;
        int itemSize = getAdapter().A0B();
        int numFullItems = 0;
        int spacing2 = Integer.MAX_VALUE;
        while (spacing2 > i2) {
            numFullItems++;
            if (numFullItems >= itemSize) {
                return i2;
            }
            int spacing3 = numFullItems * i3;
            spacing2 = (int) ((i4 - spacing3) / (numFullItems + 0.333f));
        }
        return spacing2;
    }

    private void A02() {
        this.A06.A3F(0);
        setLayoutManager(this.A06);
        setSaveEnabled(false);
        setSnapDelegate(this);
        AbstractC2495qc.A0L(this);
    }

    private void A04(int i2, int i3) {
        if (i2 == this.A03 && i3 == this.A02) {
            return;
        }
        this.A03 = i2;
        if (A08[1].charAt(11) == 'q') {
            throw new RuntimeException();
        }
        A08[6] = "hNBaptvkpj";
        this.A02 = i3;
        if (0 != 0) {
            throw new NullPointerException(A01(0, 13, 111));
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractViewOnTouchListenerC06893q
    public final void A27(int i2, boolean z) {
        super.A27(i2, z);
        A04(i2, 0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2403p5
    public final int A9R(int i2) {
        int iAbs = Math.abs(i2);
        int scrollXAbs = ((AbstractViewOnTouchListenerC06893q) this).A06;
        if (iAbs <= scrollXAbs) {
            return 0;
        }
        int scrollXAbs2 = this.A01;
        if (scrollXAbs2 == 0) {
            return 1;
        }
        int scrollXAbs3 = this.A01;
        return 1 + (iAbs / scrollXAbs3);
    }

    public int getChildSpacing() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C7O, android.view.View
    public final void onMeasure(int i2, int i3) {
        int height;
        int itemSize;
        super.onMeasure(i2, i3);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.A05) {
            int i4 = (int) AbstractC2454px.A02;
            int verticalPadding = C2272mv.A0D(getContext());
            height = (i4 * verticalPadding) + paddingTop;
        } else {
            int verticalPadding2 = getMeasuredWidth();
            height = Math.round(verticalPadding2 / 1.91f);
        }
        int verticalPadding3 = View.MeasureSpec.getMode(i3);
        switch (verticalPadding3) {
            case Integer.MIN_VALUE:
                int verticalPadding4 = View.MeasureSpec.getSize(i3);
                height = Math.min(verticalPadding4, height);
                break;
            case 1073741824:
                height = View.MeasureSpec.getSize(i3);
                break;
        }
        int height2 = height - paddingTop;
        if (this.A05) {
            int verticalPadding5 = C2534rF.A09;
            itemSize = Math.min(verticalPadding5, height2);
        } else {
            itemSize = A00(height2);
        }
        int height3 = getMeasuredWidth();
        int verticalPadding6 = itemSize + paddingTop;
        setMeasuredDimension(height3, verticalPadding6);
        if (!this.A05) {
            int verticalPadding7 = this.A00;
            setChildWidth((verticalPadding7 * 2) + itemSize);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C7O
    public void setAdapter(AbstractC2017ik abstractC2017ik) {
        this.A06.A3M(abstractC2017ik == null ? -1 : abstractC2017ik.hashCode());
        super.setAdapter(abstractC2017ik);
    }

    public void setChildSpacing(int i2) {
        this.A00 = i2;
    }

    public void setChildWidth(int i2) {
        this.A01 = i2;
        int measuredWidth = getMeasuredWidth();
        int pageWidth = getPaddingLeft();
        int i3 = measuredWidth - pageWidth;
        int pageWidth2 = getPaddingRight();
        int i4 = i3 - pageWidth2;
        AnonymousClass76 anonymousClass76 = this.A06;
        int pageWidth3 = this.A01;
        anonymousClass76.A3N((i4 - pageWidth3) / 2);
        AnonymousClass76 anonymousClass77 = this.A06;
        int pageWidth4 = this.A01;
        anonymousClass77.A3L(((double) pageWidth4) / ((double) measuredWidth));
    }

    public void setCurrentPosition(int i2) {
        A27(i2, false);
    }

    public void setOnPageChangedListener(InterfaceC2540rL interfaceC2540rL) {
        this.A04 = interfaceC2540rL;
    }

    public void setShowTextInCarousel(boolean z) {
        this.A05 = z;
    }
}

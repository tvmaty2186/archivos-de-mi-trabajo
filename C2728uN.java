package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.RewardData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2728uN extends FrameLayout {
    public static String[] A08 = {"Lu0oG19N", "JNY", "Ev6F9eDhg42RHlCeRuJfEtiFO07AluFn", "qSbaO4FE34QcNqD1YWxCxyT8wr5s9kWw", "hZddA1hSD7Y", "v9TnLSaOxYneacolptRVdRHaZQ0ab06L", "iyW9tyIIQvF7WQz3LOxNHXxa074IcWbN", "vzh"};
    public AbstractC2521r2 A00;
    public C2551rW A01;
    public final LA A02;
    public final C1027Hi A03;
    public final InterfaceC2528r9 A04;
    public final InterfaceC2727uM A05;
    public final C0868Be A06;
    public final List<View> A07;

    public C2728uN(C1027Hi c1027Hi, AbstractC2521r2 abstractC2521r2, LA la, C0868Be c0868Be, InterfaceC2528r9 interfaceC2528r9, InterfaceC2727uM interfaceC2727uM, View... viewArr) {
        super(c1027Hi);
        this.A07 = new ArrayList();
        this.A03 = c1027Hi;
        this.A00 = abstractC2521r2;
        this.A02 = la;
        for (View view : viewArr) {
            if (view != null) {
                this.A07.add(view);
            }
        }
        this.A04 = interfaceC2528r9;
        this.A06 = c0868Be;
        this.A05 = interfaceC2727uM;
        A04();
    }

    public C2728uN(C2758ur c2758ur, LA la, C0868Be c0868Be, C0850Am c0850Am, AbstractC2693to abstractC2693to, InterfaceC2528r9 interfaceC2528r9, InterfaceC2727uM interfaceC2727uM) {
        this(c2758ur, la, c0868Be, interfaceC2528r9, interfaceC2727uM, c0850Am, abstractC2693to);
    }

    public C2728uN(C2758ur c2758ur, LA la, C0868Be c0868Be, InterfaceC2528r9 interfaceC2528r9, InterfaceC2727uM interfaceC2727uM, View... viewArr) {
        this(c2758ur.A06(), c2758ur.A0B(), la, c0868Be, interfaceC2528r9, interfaceC2727uM, viewArr);
    }

    private void A04() {
        String strA06;
        RewardData rewardDataA1R = this.A02.A1R();
        if (rewardDataA1R == null) {
            strA06 = this.A02.A34().A05();
        } else {
            strA06 = this.A02.A34().A06(rewardDataA1R.getCurrency(), rewardDataA1R.getQuantity());
        }
        this.A01 = new C2551rW(this.A03, -1, -16777216, strA06, null, this.A02.A34().A04(), this.A02.A34().A03(), AbstractC2507qo.A01(EnumC2506qn.REWARD_ICON));
        this.A01.A02.setOnClickListener(new ViewOnClickListenerC2725uK(this));
        this.A01.A01.setOnClickListener(new ViewOnClickListenerC2726uL(this));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A01, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A06 != null) {
            this.A06.A0e(EnumC1787ex.A08);
        }
        this.A05.ADp();
        if (!this.A02.A32().A0W()) {
            this.A02.A3A(this.A04);
        }
    }

    public final void A07(ViewGroup viewGroup) {
        if (this.A06 != null && !this.A06.A0p()) {
            this.A06.A0k(false, false, 11);
            AbstractC2495qc.A0P(this.A06, 4);
        }
        AbstractC2521r2 abstractC2521r2 = this.A00;
        String[] strArr = A08;
        if (strArr[7].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A08[0] = "vGH3jzSu";
        if (abstractC2521r2 != null) {
            AbstractC2495qc.A0I(this.A00);
        }
        for (View view : this.A07) {
            view.clearAnimation();
            AbstractC2495qc.A0P(view, 4);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        viewGroup.addView(this, layoutParams);
        this.A05.AFr();
    }
}

package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnClickListenerC2518qz implements View.OnClickListener {
    public final /* synthetic */ C1825fZ A00;
    public final /* synthetic */ C2301nO A01;
    public final /* synthetic */ C2519r0 A02;
    public final /* synthetic */ InterfaceC2528r9 A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC2518qz(C2519r0 c2519r0, C2301nO c2301nO, InterfaceC2528r9 interfaceC2528r9, String str, C1825fZ c1825fZ) {
        this.A02 = c2519r0;
        this.A01 = c2301nO;
        this.A03 = interfaceC2528r9;
        this.A04 = str;
        this.A00 = c1825fZ;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A01.A04(EnumC2300nN.A0A, null);
            if (this.A02.A02.A0O(this.A02.A03.A02(), true)) {
                this.A03.ABW(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                C2416pK.A0P(new C2416pK(), this.A02.A03, AbstractC2420pP.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}

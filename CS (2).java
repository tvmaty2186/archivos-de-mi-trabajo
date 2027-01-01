package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CS extends AbstractC1609c3 {
    public final /* synthetic */ InterfaceC2293nG A00;
    public final /* synthetic */ C2486qT A01;
    public final /* synthetic */ C2383ol A02;
    public final /* synthetic */ CQ A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public CS(CQ cq, String str, C2383ol c2383ol, InterfaceC2293nG interfaceC2293nG, Map map, C2486qT c2486qT) {
        this.A03 = cq;
        this.A04 = str;
        this.A02 = c2383ol;
        this.A00 = interfaceC2293nG;
        this.A05 = map;
        this.A01 = c2486qT;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1609c3
    public final void A03() {
        if (!this.A03.A0A.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A07.get(this.A02.A02())) {
            this.A00.AC7(this.A04, new C2687ti(this.A05).A05(this.A03.A02).A04(this.A01).A07());
            C1819fT.A07(this.A03.A00, this.A03.A08);
            this.A03.A07.put(this.A02.A02(), true);
        }
    }
}

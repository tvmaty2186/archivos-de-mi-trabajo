package com.facebook.ads.redexgen.X;

import java.util.Collection;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class MJ implements InterfaceC1773ei {
    public final /* synthetic */ C1027Hi A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public MJ(JSONObject jSONObject, C1027Hi c1027Hi, String str) {
        this.A02 = jSONObject;
        this.A00 = c1027Hi;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1773ei
    public final String A7z() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1773ei
    public final Collection<String> A8Q() {
        return AbstractC1774ej.A03(this.A00, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1773ei
    public final EnumC1772eh A8w() {
        return AbstractC1774ej.A00(this.A02);
    }
}

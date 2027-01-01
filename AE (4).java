package com.facebook.ads.redexgen.X;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AE implements Yk {
    public final EnumC1459Zc A00;
    public final AbstractC07184t A01;

    public AE(AbstractC07184t abstractC07184t, EnumC1459Zc enumC1459Zc) {
        this.A01 = abstractC07184t;
        this.A00 = enumC1459Zc;
    }

    @Override // com.facebook.ads.redexgen.X.Yk
    public void A4e(Map<InterfaceC1490a7, YU> map, Map<SyncModifiableBundle, EnumC1459Zc> map2) {
        map2.put(null, this.A00);
    }
}

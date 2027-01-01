package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1127Lj extends AbstractRunnableC2388oq {
    public final /* synthetic */ C1125Lh A00;
    public final /* synthetic */ Map A01;
    public final /* synthetic */ Map A02;

    public C1127Lj(C1125Lh c1125Lh, Map map, Map map2) {
        this.A00 = c1125Lh;
        this.A02 = map;
        this.A01 = map2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        if (!TextUtils.isEmpty(this.A00.A01.A7z())) {
            HashMap map = new HashMap();
            Map<String, String> extraData = this.A02;
            map.putAll(extraData);
            Map<String, String> extraData2 = this.A01;
            map.putAll(extraData2);
            this.A00.A0A.A0A().ACt(this.A00.A01.A7z(), map);
        }
    }
}

package com.vungle.ads.internal.bidding;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.w2;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.vungle.ads.internal.util.b {
    public final /* synthetic */ e a;

    public a(e eVar) {
        this.a = eVar;
    }

    @Override // com.vungle.ads.internal.util.b
    public final void a() {
        e eVar = this.a;
        eVar.getClass();
        boolean z = u.a;
        t.a("BidTokenEncoder", "BidTokenEncoder#onBackground()");
        eVar.e = System.currentTimeMillis();
    }

    @Override // com.vungle.ads.internal.util.b
    public final void b() {
        Integer num;
        e eVar = this.a;
        eVar.getClass();
        boolean z = u.a;
        t.a("BidTokenEncoder", "BidTokenEncoder#onForeground()");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConfigManager.INSTANCE.getClass();
        w2 w2Var = ConfigManager.a;
        if (jCurrentTimeMillis > eVar.e + (((long) ((w2Var == null || (num = w2Var.j) == null) ? DescriptorProtos$Edition.EDITION_LEGACY_VALUE : num.intValue())) * 1000)) {
            eVar.c = 0;
            eVar.e = 0L;
        }
    }
}

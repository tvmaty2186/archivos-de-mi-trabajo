package com.tapjoy.internal;

import com.tapjoy.TJUser;
import com.tapjoy.TapjoyUtil;
import defpackage.cd1;
import defpackage.ij6;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m1 {
    public String a;
    public final Integer b;
    public final Integer c;
    public final List d;
    public final m0 e;

    public m1() {
        EmptyList emptyList = EmptyList.INSTANCE;
        m0 m0Var = new m0();
        emptyList.getClass();
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = emptyList;
        this.e = m0Var;
        TJUser tJUser = TJUser.INSTANCE;
        this.a = tJUser.getUserIdIfNotEmpty();
        this.b = tJUser.getUserLevelIfNeeded();
        this.c = tJUser.getUserSegmentInt();
        this.d = CollectionsKt.q0(tJUser.getUserTags());
    }

    public final void a(HashMap map) {
        map.getClass();
        TapjoyUtil.safePut(map, "publisher_user_id", this.a, true);
        TapjoyUtil.safePut(map, "user_segment", TJUser.INSTANCE.getUserSegmentString(), true);
        TapjoyUtil.safePut(map, "user_level", this.b);
        int i2 = 0;
        for (Object obj : this.d) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            TapjoyUtil.safePut(map, ij6.k(i2, "user_tags[", "]"), (String) obj, true);
            i2 = i3;
        }
        m0 m0Var = this.e;
        m0Var.getClass();
        map.getClass();
        TapjoyUtil.safePut(map, "uptime", m0Var.a);
        f1 f1Var = m0Var.b;
        f1Var.getClass();
        map.getClass();
        TapjoyUtil.safePut(map, "purchase_currency", f1Var.a, true);
        TapjoyUtil.safePut(map, "purchase_total_price", f1Var.b);
        TapjoyUtil.safePut(map, "purchase_last_price", f1Var.d);
        TapjoyUtil.safePut(map, "purchase_last_at", f1Var.c);
        TapjoyUtil.safePut(map, "purchase_total_count", f1Var.e);
    }
}

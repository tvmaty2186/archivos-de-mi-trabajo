package com.mbridge.msdk.config.component.log;

import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.foundation.same.report.d;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.n;
import com.mbridge.msdk.tracker.e;
import com.mbridge.msdk.tracker.network.toolbox.h;
import com.mbridge.msdk.tracker.p;
import com.mbridge.msdk.tracker.x;
import defpackage.my5;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class LogCpt extends a {
    private com.mbridge.msdk.config.component.log.model.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    x f1231h;

    private p a(int i2) {
        return i2 == 1 ? new p(new m((byte) 2), this.g.i(), this.g.j()) : new p(new h(), this.g.c(), 0);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        super.b(map);
        this.f = "913001";
        this.g = new com.mbridge.msdk.config.component.log.model.a(map);
        this.f1231h = new x.b().a(this.g.k()).b(this.g.d()).d(this.g.g()).c(this.g.b()).e(this.g.a()).a(new d()).a(new my5(0)).a(new n()).a(this.g.f(), a(this.g.f())).a();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        com.mbridge.msdk.config.component.common.metrics.a.a().a(this.f1231h);
        if (this.g.h() != null) {
            com.mbridge.msdk.config.component.common.metrics.a.a().b(this.g.h());
        }
        if (this.g.e() == 1) {
            com.mbridge.msdk.config.component.common.metrics.a.a().d();
        }
        arrayList.addAll(a(b("913002", null)));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(e eVar) throws Exception {
        return true;
    }
}

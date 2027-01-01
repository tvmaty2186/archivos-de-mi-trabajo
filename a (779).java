package com.mbridge.msdk.config.component.common.network.connect.socket;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private com.mbridge.msdk.config.component.nori.model.a a;
    private com.mbridge.msdk.config.component.common.network.result.a b;
    private com.mbridge.msdk.config.component.common.network.a c;
    private com.mbridge.msdk.config.component.common.network.retry.a d;
    private b e;
    private com.mbridge.msdk.config.component.nori.monitor.a f;

    public a(com.mbridge.msdk.config.component.nori.model.a aVar, com.mbridge.msdk.config.component.common.network.result.a aVar2, com.mbridge.msdk.config.component.common.network.a aVar3) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.f = aVar2.b();
    }

    public com.mbridge.msdk.config.component.common.network.result.a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return a(1008, 1008, "URL cannot be empty");
        }
        b bVar = new b(this.a, this.b, this.c);
        this.e = bVar;
        bVar.c(str);
        this.e.a(this.d);
        c.a().a(this.e, this.f);
        return this.b;
    }

    public void a() {
        b bVar = this.e;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void a(com.mbridge.msdk.config.component.common.network.retry.a aVar) {
        this.d = aVar;
    }

    private com.mbridge.msdk.config.component.common.network.result.a a(int i2, int i3, String str) {
        this.b.a(str);
        this.b.c(i2);
        this.b.a(i3);
        this.b.b(0);
        return this.b;
    }
}

package com.mbridge.msdk.thrid.okio;

import defpackage.zg0;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class i extends t {
    private t e;

    public i(t tVar) {
        if (tVar != null) {
            this.e = tVar;
        } else {
            zg0.p("delegate == null");
            throw null;
        }
    }

    public final i a(t tVar) {
        if (tVar != null) {
            this.e = tVar;
            return this;
        }
        zg0.p("delegate == null");
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public t b() {
        return this.e.b();
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public long c() {
        return this.e.c();
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public boolean d() {
        return this.e.d();
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public void e() throws IOException {
        this.e.e();
    }

    public final t g() {
        return this.e;
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public t a(long j, TimeUnit timeUnit) {
        return this.e.a(j, timeUnit);
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public t a(long j) {
        return this.e.a(j);
    }

    @Override // com.mbridge.msdk.thrid.okio.t
    public t a() {
        return this.e.a();
    }
}

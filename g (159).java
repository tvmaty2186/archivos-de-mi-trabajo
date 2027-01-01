package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.facebook.g0;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.y;
import defpackage.l2c;
import defpackage.o52;
import defpackage.x7c;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements t.a {
    private final List<t> a;
    private final com.mbridge.msdk.thrid.okhttp.internal.connection.g b;
    private final c c;
    private final com.mbridge.msdk.thrid.okhttp.internal.connection.c d;
    private final int e;
    private final y f;
    private final com.mbridge.msdk.thrid.okhttp.d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o f1506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f1507i;
    private final int j;
    private final int k;
    private int l;

    public g(List<t> list, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c cVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar2, int i2, y yVar, com.mbridge.msdk.thrid.okhttp.d dVar, o oVar, int i3, int i4, int i5) {
        this.a = list;
        this.d = cVar2;
        this.b = gVar;
        this.c = cVar;
        this.e = i2;
        this.f = yVar;
        this.g = dVar;
        this.f1506h = oVar;
        this.f1507i = i3;
        this.j = i4;
        this.k = i5;
    }

    public a0 a(y yVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c cVar, com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar2) throws IOException {
        if (this.e >= this.a.size()) {
            l2c.o();
            return null;
        }
        this.l++;
        if (this.c != null && !this.d.a(yVar.g())) {
            g0.g("network interceptor ", this.a.get(this.e - 1), " must retain the same host and port");
            return null;
        }
        if (this.c != null && this.l > 1) {
            g0.g("network interceptor ", this.a.get(this.e - 1), " must call proceed() exactly once");
            return null;
        }
        g gVar2 = new g(this.a, gVar, cVar, cVar2, this.e + 1, yVar, this.g, this.f1506h, this.f1507i, this.j, this.k);
        t tVar = this.a.get(this.e);
        a0 a0VarA = tVar.a(gVar2);
        if (cVar != null && this.e + 1 < this.a.size() && gVar2.l != 1) {
            o52.k("network interceptor ", tVar, " must call proceed() exactly once");
            return null;
        }
        if (a0VarA == null) {
            x7c.m("interceptor ", tVar, " returned null");
            return null;
        }
        if (a0VarA.d() != null) {
            return a0VarA;
        }
        o52.k("interceptor ", tVar, " returned a response with no body");
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public int b() {
        return this.j;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public int c() {
        return this.k;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public y d() {
        return this.f;
    }

    public com.mbridge.msdk.thrid.okhttp.d e() {
        return this.g;
    }

    public com.mbridge.msdk.thrid.okhttp.h f() {
        return this.d;
    }

    public o g() {
        return this.f1506h;
    }

    public c h() {
        return this.c;
    }

    public com.mbridge.msdk.thrid.okhttp.internal.connection.g i() {
        return this.b;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public a0 a(y yVar) throws IOException {
        return a(yVar, this.b, this.c, this.d);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.t.a
    public int a() {
        return this.f1507i;
    }
}

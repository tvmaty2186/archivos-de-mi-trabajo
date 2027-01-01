package com.vungle.ads.internal.network;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p {
    public final String a;
    public g b;
    public Map c;
    public String d;
    public Boolean e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2531i;
    public com.vungle.ads.internal.util.s j;

    public p(String str) {
        str.getClass();
        this.a = str;
        this.b = g.GET;
        this.f = 3;
        this.g = true;
        this.f2530h = 5;
    }

    public final q a() {
        return new q(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f2530h, this.f2531i, this.j);
    }

    public final void b() {
        this.b = g.GET;
    }

    public final void c() {
        this.b = g.POST;
    }

    public final p d() {
        this.e = Boolean.TRUE;
        return this;
    }

    public final p b(String str) {
        this.f2531i = str;
        return this;
    }

    public final p a(Map map) {
        this.c = map;
        return this;
    }

    public final p a(String str) {
        this.d = str;
        return this;
    }

    public final p a(boolean z) {
        this.g = z;
        return this;
    }

    public final p a(com.vungle.ads.internal.util.s sVar) {
        this.j = sVar;
        return this;
    }

    public final p a(g gVar) {
        gVar.getClass();
        this.b = gVar;
        return this;
    }
}

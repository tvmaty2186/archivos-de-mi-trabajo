package com.vungle.ads.internal.downloader;

import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final void c(long j) {
        this.c = j;
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Progress(status=");
        sbA.append(this.a);
        sbA.append(", percent=");
        sbA.append(this.b);
        sbA.append(", startAt=");
        sbA.append(this.c);
        sbA.append(", readed=");
        sbA.append(this.d);
        sbA.append(", total=");
        return js1.j(sbA, this.e, ')');
    }

    public final void a(int i2) {
        this.b = i2;
    }

    public final void b(int i2) {
        this.a = i2;
    }

    public final void a(long j) {
        this.d = j;
    }

    public final void b(long j) {
        this.e = j;
    }
}

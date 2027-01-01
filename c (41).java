package io.bidmachine.analytics.internal.p008g;

import defpackage.js1;
import defpackage.y02;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    private final String a;
    private final String b;
    private final long c;
    private final a d;
    private final float e;
    private final g f;

    public c(String str, String str2, long j, a aVar, float f, g gVar) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = aVar;
        this.e = f;
        this.f = gVar;
    }

    public final a a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public final float d() {
        return this.e;
    }

    public final g e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.b(this.a, cVar.a) && Intrinsics.b(this.b, cVar.b) && this.c == cVar.c && this.d == cVar.d && Float.compare(this.e, cVar.e) == 0 && this.f == cVar.f;
    }

    public final String f() {
        return this.b;
    }

    public int hashCode() {
        return this.f.hashCode() + js1.a(this.e, (this.d.hashCode() + y02.c(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31);
    }

    public String toString() {
        return super.toString();
    }
}

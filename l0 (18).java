package com.vungle.ads.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l0 {
    public m0 a;
    public m0 b;

    public l0(m0 m0Var, m0 m0Var2) {
        m0Var.getClass();
        m0Var2.getClass();
        this.a = m0Var;
        this.b = m0Var2;
    }

    public final void a(m0 m0Var) {
        m0Var.getClass();
        this.a = m0Var;
    }

    public final void b(m0 m0Var) {
        m0Var.getClass();
        this.b = m0Var;
    }

    public final boolean c() {
        m0 m0Var = this.a;
        if (m0Var.a == Integer.MIN_VALUE || m0Var.b == Integer.MIN_VALUE) {
            return false;
        }
        m0 m0Var2 = this.b;
        return (m0Var2.a == Integer.MIN_VALUE || m0Var2.b == Integer.MIN_VALUE) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return Intrinsics.b(this.a, l0Var.a) && Intrinsics.b(this.b, l0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ClickCoordinate(downCoordinate=");
        sbA.append(this.a);
        sbA.append(", upCoordinate=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public final m0 a() {
        return this.a;
    }

    public final m0 b() {
        return this.b;
    }
}

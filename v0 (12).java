package com.vungle.ads.internal;

import com.vungle.ads.internal.model.j3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v0 {
    public final com.vungle.ads.internal.model.i0 a;
    public final j3 b;
    public final com.vungle.ads.internal.presenter.z c;

    public v0(com.vungle.ads.internal.model.i0 i0Var, j3 j3Var, com.vungle.ads.internal.presenter.z zVar) {
        i0Var.getClass();
        j3Var.getClass();
        this.a = i0Var;
        this.b = j3Var;
        this.c = zVar;
    }

    public final com.vungle.ads.internal.model.i0 a() {
        return this.a;
    }

    public final j3 b() {
        return this.b;
    }

    public final com.vungle.ads.internal.presenter.z c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return Intrinsics.b(this.a, v0Var.a) && Intrinsics.b(this.b, v0Var.b) && Intrinsics.b(this.c, v0Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        com.vungle.ads.internal.presenter.z zVar = this.c;
        return iHashCode + (zVar == null ? 0 : zVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("PendingData(adPayload=");
        sbA.append(this.a);
        sbA.append(", placement=");
        sbA.append(this.b);
        sbA.append(", presenterDelegate=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }
}

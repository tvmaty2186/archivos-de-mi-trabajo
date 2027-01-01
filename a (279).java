package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0;
import defpackage.dv9;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public final i a;
    public final b b;
    public final List c;
    public final List d;
    public final h0 e;

    public a(i iVar, b bVar, List list, List list2, h0 h0Var) {
        list2.getClass();
        this.a = iVar;
        this.b = bVar;
        this.c = list;
        this.d = list2;
        this.e = h0Var;
    }

    public static a a(a aVar, h0 h0Var) {
        i iVar = aVar.a;
        b bVar = aVar.b;
        List list = aVar.c;
        List list2 = aVar.d;
        aVar.getClass();
        list2.getClass();
        return new a(iVar, bVar, list, list2, h0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && Intrinsics.b(this.b, aVar.b) && this.c.equals(aVar.c) && Intrinsics.b(this.d, aVar.d) && Intrinsics.b(this.e, aVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        b bVar = this.b;
        int iA = dv9.a(dv9.a((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31, 31, this.c), 31, this.d);
        h0 h0Var = this.e;
        return iA + (h0Var != null ? h0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Ad(linear=" + this.a + ", companion=" + this.b + ", impressionTracking=" + this.c + ", errorTracking=" + this.d + ", dec=" + this.e + ')';
    }
}

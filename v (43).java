package com.vungle.ads.internal.model;

import defpackage.ih4;
import defpackage.j18;
import defpackage.jl5;
import defpackage.kl1;
import defpackage.uy9;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v {

    @NotNull
    public static final u Companion = new u();
    public final Map a;
    public final Map b;

    public /* synthetic */ v(int i2, Map map, Map map2) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = map;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = map2;
        }
    }

    public static final void a(v vVar, kl1 kl1Var, j18 j18Var) {
        vVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || vVar.a != null) {
            uy9 uy9Var = uy9.a;
            kl1Var.h(j18Var, 0, new ih4(uy9Var, uy9Var, 1), vVar.a);
        }
        if (!kl1Var.z(j18Var) && vVar.b == null) {
            return;
        }
        kl1Var.h(j18Var, 1, new ih4(uy9.a, m.a, 1), vVar.b);
    }

    public final Map b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.b(this.a, vVar.a) && Intrinsics.b(this.b, vVar.b);
    }

    public final int hashCode() {
        Map map = this.a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map map2 = this.b;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("TemplateSettings(normalReplacements=");
        sbA.append(this.a);
        sbA.append(", cacheableReplacements=");
        return jl5.l(sbA, this.b, ')');
    }

    public final Map a() {
        return this.b;
    }
}

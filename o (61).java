package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.j18;
import defpackage.kl1;
import defpackage.qub;
import defpackage.uy9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o {

    @NotNull
    public static final n Companion = new n();
    public final String a;
    public final String b;
    public final Integer c;

    public /* synthetic */ o(int i2, String str, String str2, Integer num) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
    }

    public static final void a(o oVar, kl1 kl1Var, j18 j18Var) {
        oVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || oVar.a != null) {
            kl1Var.h(j18Var, 0, uy9.a, oVar.a);
        }
        if (kl1Var.z(j18Var) || oVar.b != null) {
            kl1Var.h(j18Var, 1, uy9.a, oVar.b);
        }
        if (!kl1Var.z(j18Var) && oVar.c == null) {
            return;
        }
        kl1Var.h(j18Var, 2, h05.a, oVar.c);
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.b(this.a, oVar.a) && Intrinsics.b(this.b, oVar.b) && Intrinsics.b(this.c, oVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("CacheableReplacement(url=");
        sbA.append(this.a);
        sbA.append(", extension=");
        sbA.append(this.b);
        sbA.append(", downloadPercent=");
        return qub.i(sbA, this.c, ')');
    }

    public final Integer a() {
        return this.c;
    }
}

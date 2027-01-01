package com.vungle.ads.internal.signals;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.vungle.ads.internal.model.q3;
import defpackage.d94;
import defpackage.do3;
import defpackage.j18;
import defpackage.kl1;
import defpackage.ly;
import defpackage.v10;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final b Companion = new b();
    public final int a;
    public final String b;
    public long c;
    public List d;
    public long e;
    public int f;
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2548i;
    public int j;
    public int k;
    public int l;

    public /* synthetic */ c(int i2, int i3, String str, long j, List list, long j2, int i4, List list2, int i5, int i6, int i7, int i8, int i9) {
        if (1 != (i2 & 1)) {
            d94.R(i2, 1, a.a.getDescriptor());
            throw null;
        }
        this.a = i3;
        if ((i2 & 2) == 0) {
            this.b = do3.d();
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.c = System.currentTimeMillis() / 1000;
        } else {
            this.c = j;
        }
        if ((i2 & 8) == 0) {
            this.d = new ArrayList();
        } else {
            this.d = list;
        }
        if ((i2 & 16) == 0) {
            this.e = 0L;
        } else {
            this.e = j2;
        }
        if ((i2 & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i4;
        }
        if ((i2 & 64) == 0) {
            this.g = new ArrayList();
        } else {
            this.g = list2;
        }
        if ((i2 & 128) == 0) {
            this.f2547h = 0;
        } else {
            this.f2547h = i5;
        }
        if ((i2 & 256) == 0) {
            this.f2548i = 0;
        } else {
            this.f2548i = i6;
        }
        if ((i2 & 512) == 0) {
            this.j = 0;
        } else {
            this.j = i7;
        }
        if ((i2 & 1024) == 0) {
            this.k = 0;
        } else {
            this.k = i8;
        }
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0) {
            this.l = 0;
        } else {
            this.l = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    public static final void a(c cVar, kl1 kl1Var, j18 j18Var) {
        cVar.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.C(0, cVar.a, j18Var);
        if (kl1Var.z(j18Var)) {
            kl1Var.o(j18Var, 1, cVar.b);
        } else {
            String str = cVar.b;
            String string = UUID.randomUUID().toString();
            string.getClass();
            if (!Intrinsics.b(str, string)) {
                kl1Var.o(j18Var, 1, cVar.b);
            }
        }
        if (kl1Var.z(j18Var) || cVar.c != System.currentTimeMillis() / 1000) {
            kl1Var.s(j18Var, 2, cVar.c);
        }
        if (kl1Var.z(j18Var) || !Intrinsics.b(cVar.d, new ArrayList())) {
            kl1Var.e(j18Var, 3, new ly(k.a, 0), cVar.d);
        }
        if (kl1Var.z(j18Var) || cVar.e != 0) {
            kl1Var.s(j18Var, 4, cVar.e);
        }
        if (kl1Var.z(j18Var) || cVar.f != 0) {
            kl1Var.C(5, cVar.f, j18Var);
        }
        if (kl1Var.z(j18Var) || !Intrinsics.b(cVar.g, new ArrayList())) {
            kl1Var.e(j18Var, 6, new ly(q3.a, 0), cVar.g);
        }
        if (kl1Var.z(j18Var) || cVar.f2547h != 0) {
            kl1Var.C(7, cVar.f2547h, j18Var);
        }
        if (kl1Var.z(j18Var) || cVar.f2548i != 0) {
            kl1Var.C(8, cVar.f2548i, j18Var);
        }
        if (kl1Var.z(j18Var) || cVar.j != 0) {
            kl1Var.C(9, cVar.j, j18Var);
        }
        if (kl1Var.z(j18Var) || cVar.k != 0) {
            kl1Var.C(10, cVar.k, j18Var);
        }
        if (!kl1Var.z(j18Var) && cVar.l == 0) {
            return;
        }
        kl1Var.C(11, cVar.l, j18Var);
    }

    public final List b() {
        return this.d;
    }

    public final List c() {
        return this.g;
    }

    public final void d(int i2) {
        this.k = i2;
    }

    public final void e(int i2) {
        this.f2548i = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return v10.g(com.iab.omid.library.vungle.internal.l.a("SessionData(sessionCount="), this.a, ')');
    }

    public final void b(int i2) {
        this.l = i2;
    }

    public final void c(int i2) {
        this.j = i2;
    }

    public c(int i2) {
        this.a = i2;
        this.b = do3.d();
        this.c = System.currentTimeMillis() / 1000;
        this.d = new ArrayList();
        this.g = new ArrayList();
    }

    public final String a() {
        return this.b;
    }

    public final void a(ArrayList arrayList) {
        arrayList.getClass();
        this.g = arrayList;
    }

    public final void a(int i2) {
        this.f2547h = i2;
    }
}

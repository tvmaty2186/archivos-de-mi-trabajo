package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import defpackage.abc;
import defpackage.b46;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.dk9;
import defpackage.e94;
import defpackage.gn8;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.yt9;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.a0;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m implements a {
    public final ArrayList a;
    public final com.moloco.sdk.internal.publisher.nativead.e b;
    public final uq1 c;
    public final f0 d;
    public final gn8 e;
    public final gn8 f;
    public final com.facebook.d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0 f1826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f1827i;

    public m(ArrayList arrayList, com.moloco.sdk.internal.publisher.nativead.e eVar) {
        bs3 bs3Var;
        bs3 bs3Var2;
        this.a = arrayList;
        this.b = eVar;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.c = uq1VarB;
        f0 f0VarD = abc.d(null);
        this.d = f0VarD;
        this.e = kotlinx.coroutines.flow.e.u(new j(f0VarD, this), uq1VarB, dk9.a(), null);
        int i2 = 0;
        l lVar = new l(f0VarD, i2);
        e0 e0VarA = dk9.a();
        Boolean bool = Boolean.FALSE;
        this.f = kotlinx.coroutines.flow.e.u(lVar, uq1VarB, e0VarA, bool);
        f0 f0VarD2 = abc.d(null);
        ki1.C(uq1VarB, null, null, new g.a(f0VarD, f0VarD2, null), 3);
        kotlinx.coroutines.flow.e.u(new a0(f0VarD, f0VarD2, new f.C0354f(this, null)), uq1VarB, dk9.a(), bool);
        this.g = new com.facebook.d(f0VarD, uq1VarB);
        ki1.C(uq1VarB, null, null, new f.a(this, null), 3);
        b0 b0VarD = e94.d(0, 0, null, 7);
        this.f1826h = b0VarD;
        this.f1827i = b0VarD;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            y yVar = (y) obj;
            int i3 = 1;
            if (yVar instanceof u) {
                bs3Var2 = new bs3(((u) yVar).a.l, new f.b(this, yVar, null), i3);
            } else {
                if (yVar instanceof w) {
                    bs3Var = new bs3(((w) yVar).a.k, new f.c(this, null), i3);
                } else if (yVar instanceof v) {
                    bs3Var = new bs3(((v) yVar).a.g, new f.d(this, null), i3);
                } else {
                    if (!(yVar instanceof x)) {
                        l2c.g();
                        throw null;
                    }
                    bs3Var = new bs3(((x) yVar).a.g, new f.e(this, null), i3);
                }
                bs3Var2 = bs3Var;
            }
            kotlinx.coroutines.flow.e.o(bs3Var2, this.c);
        }
    }

    public final void a() {
        if (this.g.l().getValue() instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c) {
            Object value = this.d.getValue();
            w wVar = value instanceof w ? (w) value : null;
            if (wVar == null) {
                h();
                return;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar = wVar.a;
            fVar.F = true;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.i iVar = fVar.D;
            Integer numValueOf = Integer.valueOf(fVar.G);
            String str = fVar.l;
            List list = iVar.f1874h;
            if (list != null) {
                iVar.k.a(list, null, numValueOf, str);
            }
            String str2 = fVar.a.e;
            if (str2 != null) {
                fVar.d.c(str2);
            }
            fVar.f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.b.d);
            if (fVar.b) {
                fVar.i(false, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.g.a);
            }
        }
    }

    public final void d() {
        y yVar = (y) this.d.getValue();
        if (yVar instanceof u) {
            ((u) yVar).a.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.g.a);
            return;
        }
        if (yVar instanceof w) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar = ((w) yVar).a;
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.g.a;
            fVar2.getClass();
            fVar.i(true, fVar2);
            return;
        }
        if (yVar instanceof v) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdController", "Empty CTA DEC playlist item reached", null, false, 12, null);
            return;
        }
        if (yVar instanceof x) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdController", "Empty CTA Mraid playlist item reached", null, false, 12, null);
        } else if (yVar == null) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdController", "Empty CTA playlist item reached", null, false, 12, null);
        } else {
            l2c.g();
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.c, null);
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            y yVar = (y) obj;
            if (yVar instanceof u) {
                ((u) yVar).a.destroy();
            } else if (yVar instanceof w) {
                ((w) yVar).a.destroy();
            } else if (yVar instanceof v) {
                ((v) yVar).a.destroy();
            } else {
                if (!(yVar instanceof x)) {
                    l2c.g();
                    return;
                }
                ((x) yVar).a.destroy();
            }
        }
        j(null);
    }

    public final void g() {
        y yVar = (y) CollectionsKt.firstOrNull(this.a);
        if (yVar == null) {
            return;
        }
        j(yVar);
    }

    public final void h() {
        List list;
        f0 f0Var = this.d;
        y yVar = (y) f0Var.getValue();
        ArrayList arrayList = this.a;
        y yVar2 = (y) CollectionsKt.R(arrayList.indexOf(yVar) + 1, arrayList);
        v vVar = yVar2 instanceof v ? (v) yVar2 : null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a aVar = vVar != null ? vVar.a : null;
        if (aVar != null) {
            com.moloco.sdk.internal.publisher.nativead.f fVar = aVar.e;
            List list2 = (List) fVar.d;
            if (list2 != null) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.g((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s) fVar.f, list2, null, 14);
                fVar.d = null;
            }
        }
        y yVar3 = (y) CollectionsKt.R(arrayList.indexOf(f0Var.getValue()) + 1, arrayList);
        if (yVar3 != null) {
            j(yVar3);
            return;
        }
        com.moloco.sdk.internal.publisher.nativead.e eVar = this.b;
        if (eVar != null && (list = (List) eVar.b) != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.g((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s) eVar.d, list, null, 14);
            eVar.b = null;
        }
        i(c.d);
    }

    public final yt9 i(e eVar) {
        return ki1.C(this.c, null, null, new f.g(eVar, this, null), 3);
    }

    public final void j(y yVar) {
        this.d.j(yVar);
        if (yVar instanceof w) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar = ((w) yVar).a;
            f0 f0Var = fVar.o;
            if (!((Boolean) fVar.C.getValue()).booleanValue() && ((Number) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u) f0Var.getValue()).a).longValue() == 0 && fVar.G == 0) {
                return;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u uVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u(0L);
            f0Var.getClass();
            f0Var.k(null, uVar);
            f0 f0Var2 = fVar.q;
            Boolean bool = Boolean.FALSE;
            f0Var2.getClass();
            f0Var2.k(null, bool);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.i iVar = fVar.D;
            Integer numValueOf = Integer.valueOf(fVar.G);
            String str = fVar.l;
            List list = iVar.g;
            if (list != null) {
                iVar.k.a(list, null, numValueOf, str);
            }
            fVar.F = false;
            fVar.G = 0;
            f0 f0Var3 = fVar.E.f;
            f0Var3.getClass();
            f0Var3.k(null, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e.a);
            f0 f0Var4 = fVar.z;
            f0Var4.getClass();
            f0Var4.k(null, bool);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    public final void k(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
        a$a$c$a a_a_c_a;
        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar2 = cVar;
        cVar2.getClass();
        f0 f0Var = this.d;
        y yVar = (y) f0Var.getValue();
        a$a$c$a a_a_c_a2 = cVar2.a;
        if (a_a_c_a2 == a$a$c$a.SKIP) {
            ArrayList arrayList = this.a;
            y yVar2 = (y) CollectionsKt.R(arrayList.indexOf(yVar) + 1, arrayList);
            v vVar = yVar2 instanceof v ? (v) yVar2 : null;
            if ((vVar != null ? vVar.a : null) != null) {
                a_a_c_a = a$a$c$a.SKIP_DEC;
            } else {
                a_a_c_a = a_a_c_a2;
            }
        } else {
            a_a_c_a = a_a_c_a2;
        }
        if (a_a_c_a != a_a_c_a2) {
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar = cVar2.b;
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g gVar = cVar2.c;
            a_a_c_a.getClass();
            fVar.getClass();
            gVar.getClass();
            cVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c(a_a_c_a, fVar, gVar);
        }
        y yVar3 = (y) f0Var.getValue();
        if (yVar3 instanceof w) {
            ((w) yVar3).a.h(cVar2);
            return;
        }
        if (yVar3 instanceof u) {
            com.facebook.react.d dVar = ((u) yVar3).a.j;
            dVar.getClass();
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p) dVar.d)).a(cVar2);
            return;
        }
        if (yVar3 instanceof v) {
            com.moloco.sdk.internal.publisher.nativead.f fVar2 = ((v) yVar3).a.e;
            fVar2.getClass();
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.p) fVar2.e)).a(cVar2);
            return;
        }
        if (yVar3 instanceof x) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdController", "Empty onButtonRendered MRAID playlist item reached", null, false, 12, null);
            return;
        }
        if (yVar3 != null) {
            l2c.g();
            return;
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdController", "Displaying " + cVar2.a + " at position: " + cVar2.b + " of size: " + cVar2.c + " in unknown playlist item type", null, false, 12, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g
    public final cv9 l() {
        return this.g.l();
    }
}

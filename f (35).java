package io.bidmachine.internal;

import defpackage.dd1;
import defpackage.ds4;
import defpackage.gb6;
import defpackage.hya;
import defpackage.ib0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.ld;
import defpackage.m55;
import defpackage.mc;
import defpackage.nd;
import defpackage.ns1;
import defpackage.od;
import defpackage.tf;
import defpackage.ub0;
import defpackage.vw8;
import defpackage.ws1;
import defpackage.x20;
import defpackage.xwa;
import defpackage.y4c;
import io.bidmachine.protobuf.rendering.Rendering;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f implements y4c {
    public final ns1 a;
    public final Function0 b;
    public final Lazy c;

    public f(Function0 function0) {
        ns1 ns1VarA = io.bidmachine.util.b.g.a();
        ns1VarA.getClass();
        this.a = ns1VarA;
        this.b = function0;
        this.c = kotlin.a.b(new b.a(this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(mc mcVar, io.bidmachine.util.cache.a aVar, ContinuationImpl continuationImpl) {
        b.g gVar;
        ub0 ub0Var;
        if (continuationImpl instanceof b.g) {
            gVar = (b.g) continuationImpl;
            int i2 = gVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.c = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new b.g(this, continuationImpl);
            }
        } else {
            gVar = new b.g(this, continuationImpl);
        }
        Object objL = gVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = gVar.c;
        if (i3 == 0) {
            kotlin.b.b(objL);
            SetBuilder setBuilder = new SetBuilder();
            gb6 gb6Var = mcVar.b;
            if (gb6Var != null) {
                vw8 vw8Var = (vw8) gb6Var.a;
                xwa xwaVar = (vw8Var instanceof xwa ? vw8Var : null) != null ? (xwa) vw8Var : null;
                if (xwaVar != null) {
                    setBuilder.addAll(xwaVar.a);
                }
            }
            String str = mcVar.c;
            if (str != null) {
                if (!x20.C(str)) {
                    str = null;
                }
                if (str != null) {
                    setBuilder.add(str);
                }
            }
            ib0 ib0Var = mcVar.f.a;
            if (ib0Var != null && (ub0Var = ib0Var.b) != null) {
                ds4 ds4Var = (ub0Var instanceof ds4 ? ub0Var : null) != null ? (ds4) ub0Var : null;
                if (ds4Var != null) {
                    vw8 vw8Var2 = (vw8) ((gb6) ds4Var.a.c).a;
                    xwa xwaVar2 = (vw8Var2 instanceof xwa ? vw8Var2 : null) != null ? (xwa) vw8Var2 : null;
                    if (xwaVar2 != null) {
                        setBuilder.addAll(xwaVar2.a);
                    }
                }
            }
            Set setBuild = setBuilder.build();
            ArrayList arrayList = new ArrayList(dd1.o(setBuild, 10));
            Iterator it = setBuild.iterator();
            while (it.hasNext()) {
                arrayList.add(ki1.g((ws1) this.c.getValue(), null, null, new b.h(aVar, (String) it.next(), null), 3));
            }
            gVar.c = 1;
            objL = hya.l(arrayList, gVar);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objL);
        }
        return CollectionsKt.M((Iterable) objL);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y4c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object getCacheParams(ld ldVar, ContinuationImpl continuationImpl) {
        b.c cVar;
        nd ndVar;
        if (continuationImpl instanceof b.c) {
            cVar = (b.c) continuationImpl;
            int i2 = cVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new b.c(this, continuationImpl);
            }
        } else {
            cVar = new b.c(this, continuationImpl);
        }
        Object objD = cVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cVar.c;
        try {
            if (i3 == 0) {
                kotlin.b.b(objD);
                ldVar.getClass();
                Object objK = ldVar.k("rendering_configuration", null);
                if (objK != null) {
                    if (((objK instanceof Rendering ? objK : null) != null ? (Rendering) objK : null) != null && (ndVar = new tf(ldVar, null).q) != null) {
                        cVar.c = 1;
                        objD = d(ndVar, cVar);
                        if (objD == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return kotlin.collections.b.d();
            }
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objD);
            Map map = (Map) objD;
            if (map != null) {
                return map;
            }
            return kotlin.collections.b.d();
        } catch (Exception unused) {
            return kotlin.collections.b.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d1, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00d1 -> B:30:0x00d4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.nd r7, io.bidmachine.util.cache.a r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.internal.f.c(nd, io.bidmachine.util.cache.a, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(nd ndVar, ContinuationImpl continuationImpl) {
        b.d dVar;
        io.bidmachine.util.cache.a aVar;
        MapBuilder mapBuilder;
        if (continuationImpl instanceof b.d) {
            dVar = (b.d) continuationImpl;
            int i2 = dVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new b.d(this, continuationImpl);
            }
        } else {
            dVar = new b.d(this, continuationImpl);
        }
        Object objC = dVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dVar.c;
        List list = null;
        if (i3 == 0) {
            kotlin.b.b(objC);
            Function0 function0 = this.b;
            if (function0 != null && (aVar = (io.bidmachine.util.cache.a) function0.invoke()) != null) {
                dVar.c = 1;
                objC = c(ndVar, aVar, dVar);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            mapBuilder = new MapBuilder();
            if (list != null && !list.isEmpty()) {
                mapBuilder.put("adaptive_resources_cache", list);
            }
            return mapBuilder.build();
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(objC);
        list = (List) objC;
        mapBuilder = new MapBuilder();
        if (list != null) {
            mapBuilder.put("adaptive_resources_cache", list);
        }
        return mapBuilder.build();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(od odVar, io.bidmachine.util.cache.a aVar, ContinuationImpl continuationImpl) {
        b.f fVar;
        List listA;
        od odVar2;
        List list;
        Object obj;
        io.bidmachine.util.cache.a aVar2;
        List list2;
        List list3;
        List list4;
        if (continuationImpl instanceof b.f) {
            fVar = (b.f) continuationImpl;
            int i2 = fVar.f3199i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.f3199i = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new b.f(this, continuationImpl);
            }
        } else {
            fVar = new b.f(this, continuationImpl);
        }
        Object objF = fVar.g;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = fVar.f3199i;
        if (i3 == 0) {
            kotlin.b.b(objF);
            listA = kotlin.collections.a.a();
            List list5 = odVar.c;
            int i4 = odVar.a;
            fVar.a = this;
            fVar.b = odVar;
            fVar.c = aVar;
            fVar.d = listA;
            fVar.e = listA;
            fVar.f = listA;
            fVar.f3199i = 1;
            Object objF2 = f(list5, i4, aVar, fVar);
            if (objF2 != coroutine_suspended) {
                odVar2 = odVar;
                list = listA;
                obj = objF2;
                aVar2 = aVar;
                list2 = list;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            List list6 = (List) fVar.f;
            list = (List) fVar.e;
            list2 = (List) fVar.d;
            aVar2 = (io.bidmachine.util.cache.a) fVar.c;
            odVar2 = (od) fVar.b;
            f fVar2 = (f) fVar.a;
            kotlin.b.b(objF);
            listA = list6;
            this = fVar2;
            obj = objF;
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list3 = (List) fVar.b;
            list4 = (List) fVar.a;
            kotlin.b.b(objF);
        }
        list3.addAll((Collection) objF);
        list4.getClass();
        return ((ListBuilder) list4).build();
        listA.addAll((Collection) obj);
        List list7 = odVar2.d;
        int i5 = odVar2.a;
        fVar.a = list2;
        fVar.b = list;
        fVar.c = null;
        fVar.d = null;
        fVar.e = null;
        fVar.f = null;
        fVar.f3199i = 2;
        objF = this.f(list7, i5, aVar2, fVar);
        if (objF != coroutine_suspended) {
            list3 = list;
            list4 = list2;
            list3.addAll((Collection) objF);
            list4.getClass();
            return ((ListBuilder) list4).build();
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a9 A[LOOP:0: B:23:0x00a3->B:25:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0087 -> B:12:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(java.util.List r24, int r25, io.bidmachine.util.cache.a r26, kotlin.coroutines.jvm.internal.ContinuationImpl r27) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.internal.f.f(java.util.List, int, io.bidmachine.util.cache.a, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}

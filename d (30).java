package io.bidmachine.rendering.internal.controller;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.b1c;
import defpackage.b4c;
import defpackage.bf;
import defpackage.c79;
import defpackage.ci2;
import defpackage.d3c;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.e7c;
import defpackage.eb3;
import defpackage.g07;
import defpackage.gra;
import defpackage.hu8;
import defpackage.hw6;
import defpackage.i54;
import defpackage.j0c;
import defpackage.jl5;
import defpackage.jw0;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.l4c;
import defpackage.m3c;
import defpackage.mc;
import defpackage.mq5;
import defpackage.nl1;
import defpackage.od;
import defpackage.os0;
import defpackage.q3c;
import defpackage.qza;
import defpackage.ryb;
import defpackage.syb;
import defpackage.tyb;
import defpackage.u4c;
import defpackage.uyb;
import defpackage.v0c;
import defpackage.w0c;
import defpackage.yc;
import defpackage.zyb;
import io.bidmachine.ads.networks.adaptiverendering.measurer.OMVideoMeasurer;
import io.bidmachine.rendering.measurer.CompositeVideoMeasurer;
import io.bidmachine.rendering.model.AdElementType;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.util.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d implements d3c {
    public final Object a;
    public final io.bidmachine.util.c b;
    public final io.bidmachine.rendering.internal.state.a c;
    public final l4c d;
    public final Context e;
    public final Lazy f;
    public final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qza f3237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f3238i;
    public final Lazy j;
    public final io.bidmachine.util.taskmanager.coroutine.a k;
    public final ConcurrentHashMap l;
    public final CopyOnWriteArraySet m;
    public final CopyOnWriteArrayList n;
    public final CopyOnWriteArrayList o;
    public final CopyOnWriteArrayList p;
    public final Lazy q;
    public final AtomicBoolean r;
    public final AtomicBoolean s;
    public final AtomicBoolean t;
    public final AtomicBoolean u;
    public final Lazy v;
    public u4c w;

    public d(Context context, final od odVar, io.bidmachine.util.c cVar, io.bidmachine.util.c cVar2, io.bidmachine.rendering.internal.state.a aVar, l4c l4cVar) {
        context.getClass();
        odVar.getClass();
        cVar.getClass();
        this.a = cVar;
        this.b = cVar2;
        this.c = aVar;
        this.d = l4cVar;
        this.e = context.getApplicationContext();
        this.f = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.controller.f$F

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            public static final class a extends Lambda implements Function0 {
                public static final a a = new a();

                public a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final io.bidmachine.util.cache.a invoke() {
                    Function0 function0 = io.bidmachine.rendering.a.d;
                    if (function0 != null) {
                        return (io.bidmachine.util.cache.a) function0.invoke();
                    }
                    return null;
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final io.bidmachine.rendering.internal.repository.b invoke() {
                return new io.bidmachine.rendering.internal.repository.b(a.a, this.a.c.i(), this.a.c.r);
            }
        });
        this.g = new b(this, context);
        this.f3237h = new qza(this);
        this.f3238i = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.controller.f$G
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final zyb invoke() {
                return new zyb(odVar.g);
            }
        });
        this.j = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.controller.f$l
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b4c invoke() {
                return new b4c(this.a.c("system"));
            }
        });
        this.k = new io.bidmachine.util.taskmanager.coroutine.a(aVar.i().b.plus(aVar.r.b()));
        this.l = new ConcurrentHashMap();
        this.m = new CopyOnWriteArraySet();
        this.n = new CopyOnWriteArrayList();
        this.o = new CopyOnWriteArrayList();
        this.p = new CopyOnWriteArrayList();
        this.q = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.controller.f$h
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final w0c invoke() {
                Context context2 = this.a.e;
                context2.getClass();
                return new w0c(context2, (hu8) this.a.f.getValue());
            }
        });
        this.r = new AtomicBoolean(false);
        this.s = new AtomicBoolean(false);
        this.t = new AtomicBoolean(false);
        this.u = new AtomicBoolean(false);
        this.v = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.controller.f$i
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final io.bidmachine.rendering.internal.b invoke() {
                d dVar = this.a;
                Object obj = dVar.a;
                Context context2 = dVar.e;
                context2.getClass();
                return new io.bidmachine.rendering.internal.b(obj, context2, (hu8) this.a.f.getValue(), odVar);
            }
        });
    }

    public static v0c b(String str, CopyOnWriteArrayList copyOnWriteArrayList) {
        Object next;
        copyOnWriteArrayList.getClass();
        str.getClass();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.text.d.q(((io.bidmachine.rendering.internal.adform.a) ((v0c) next)).f.m, str, true)) {
                return (v0c) next;
            }
        }
        next = null;
        return (v0c) next;
    }

    public static final void i(d dVar, String str, String str2) {
        mq5.b(dVar.b, jl5.i("EventTask - ", str, ", target object (", str2, ") not found"), true, new Object[0]);
    }

    public static final void j(d dVar, String str, String str2, String str3) {
        io.bidmachine.util.c cVar = dVar.b;
        StringBuilder sbO = dv9.o("EventTask - ", str, ", target object (", str2, ") not ");
        sbO.append(str3);
        mq5.b(cVar, sbO.toString(), true, new Object[0]);
    }

    public static void q(CopyOnWriteArrayList copyOnWriteArrayList) {
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            io.bidmachine.rendering.internal.adform.a aVar = (io.bidmachine.rendering.internal.adform.a) ((v0c) it.next());
            if (!aVar.f.l && aVar.l.compareAndSet(false, true)) {
                try {
                    aVar.v();
                } catch (Throwable th) {
                    mq5.h(th);
                    aVar.g.b(aVar, new eb3(th));
                }
            }
        }
    }

    public final void a() {
        if (this.u.get() && this.r.get() && this.t.compareAndSet(true, false)) {
            x().a.b(EventType.OnBillableImpression, null, null);
        }
    }

    public final io.bidmachine.rendering.internal.event.b c(String str) {
        str.getClass();
        zyb zybVar = (zyb) this.f3238i.getValue();
        io.bidmachine.rendering.internal.event.c cVar = new io.bidmachine.rendering.internal.event.c(this.g, str);
        io.bidmachine.rendering.internal.state.a aVar = this.c;
        b1c b1cVarI = aVar.i();
        io.bidmachine.rendering.internal.d dVar = aVar.r;
        od odVar = v().b;
        odVar.getClass();
        return new io.bidmachine.rendering.internal.event.b(str, zybVar, cVar, b1cVarI, dVar, (Map) odVar.f.get(str));
    }

    public final ArrayList d(List list, Function0 function0) {
        Object sybVar;
        OMVideoMeasurer oMVideoMeasurerB;
        list.getClass();
        List listI0 = CollectionsKt.i0(list, new c79(8));
        ArrayList arrayList = new ArrayList(dd1.o(listI0, 10));
        Iterator it = listI0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            io.bidmachine.util.c cVar = this.b;
            if (!zHasNext) {
                ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    int i3 = i2 + 1;
                    Pair pair = (Pair) arrayList.get(i2);
                    io.bidmachine.rendering.internal.adform.a aVar = (io.bidmachine.rendering.internal.adform.a) pair.component1();
                    q3c q3cVar = (q3c) pair.component2();
                    aVar.getClass();
                    q3cVar.getClass();
                    mq5.b(cVar, "Load AdElement - " + aVar.f.m, false, new Object[0]);
                    g07 g07Var = new g07(aVar);
                    this.l.put(aVar, g07Var);
                    try {
                        this.k.execute(g07Var);
                    } catch (Throwable th) {
                        q3cVar.b(aVar, new eb3(th));
                    }
                    arrayList2.add(aVar);
                    i2 = i3;
                }
                return arrayList2;
            }
            mc mcVar = (mc) it.next();
            q3c q3cVar2 = (q3c) function0.invoke();
            mcVar.getClass();
            String str = mcVar.m;
            q3cVar2.getClass();
            mq5.b(cVar, "Create AdElement - " + str, false, new Object[0]);
            w0c w0cVar = (w0c) this.q.getValue();
            io.bidmachine.rendering.internal.event.b bVarC = c(str);
            os0 os0Var = mcVar.f3632i;
            io.bidmachine.rendering.internal.detector.brokencreative.b bVar = os0Var != null ? new io.bidmachine.rendering.internal.detector.brokencreative.b(v().b.a, str, os0Var, this.f3237h) : null;
            w0cVar.getClass();
            Context context = w0cVar.b;
            Object obj = this.a;
            obj.getClass();
            AdElementType adElementType = mcVar.a;
            List list2 = mcVar.f3631h;
            switch (j0c.a[adElementType.ordinal()]) {
                case 1:
                    context.getClass();
                    sybVar = new syb(context, obj, w0cVar.a, mcVar, q3cVar2, bVarC, bVar, new nl1(list2), mcVar.k);
                    break;
                case 2:
                    CompositeVideoMeasurer compositeVideoMeasurer = null;
                    context.getClass();
                    hu8 hu8Var = w0cVar.a;
                    if (list2 != null && !list2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            try {
                                oMVideoMeasurerB = ((yc) it2.next()).b(context);
                            } catch (Throwable unused) {
                                oMVideoMeasurerB = null;
                            }
                            if (oMVideoMeasurerB != null) {
                                arrayList3.add(oMVideoMeasurerB);
                            }
                            break;
                        }
                        if (!arrayList3.isEmpty()) {
                            compositeVideoMeasurer = new CompositeVideoMeasurer(arrayList3);
                        }
                    }
                    sybVar = new uyb(context, obj, hu8Var, mcVar, q3cVar2, bVarC, bVar, compositeVideoMeasurer);
                    break;
                case 3:
                    context.getClass();
                    sybVar = new tyb(context, obj, w0cVar.a, mcVar, q3cVar2, bVarC, bVar);
                    break;
                case 4:
                    context.getClass();
                    sybVar = new ryb(context, obj, w0cVar.a, mcVar, q3cVar2, bVarC, bVar, 1);
                    break;
                case 5:
                    context.getClass();
                    sybVar = new ryb(context, obj, w0cVar.a, mcVar, q3cVar2, bVarC, bVar, 2);
                    break;
                case 6:
                    context.getClass();
                    sybVar = new ryb(context, obj, w0cVar.a, mcVar, q3cVar2, bVarC, bVar, 0);
                    break;
                default:
                    l2c.g();
                    return null;
            }
            this.m.add(sybVar);
            arrayList.add(new Pair(sybVar, q3cVar2));
        }
    }

    public final void e(eb3 eb3Var) {
        eb3Var.getClass();
        if (this.c.c(false)) {
            this.d.b(this, eb3Var);
        }
    }

    public final void f(i54 i54Var, CopyOnWriteArrayList copyOnWriteArrayList) {
        i54Var.getClass();
        mq5.b(this.b, "Destroy TargetObject - " + i54Var.o(), false, new Object[0]);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(i54Var);
        }
        gra.a(new bf(i54Var, 2));
    }

    public final void g(ViewGroup viewGroup, ViewGroup viewGroup2) {
        viewGroup2.getClass();
        mq5.b(this.b, "AdPhase - setupView", false, new Object[0]);
        io.bidmachine.rendering.internal.b bVarV = v();
        FrameLayout frameLayout = bVarV.c;
        HashSet hashSet = bVarV.d;
        CopyOnWriteArrayList<v0c> copyOnWriteArrayList = this.n;
        copyOnWriteArrayList.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.o;
        copyOnWriteArrayList2.getClass();
        Context context = viewGroup2.getContext();
        context.getClass();
        FrameLayout frameLayout2 = bVarV.c;
        io.bidmachine.rendering.internal.a aVar = bVarV.f;
        if (aVar != null) {
            aVar.i();
        }
        hashSet.clear();
        frameLayout2.removeAllViews();
        e.h(frameLayout2);
        if (aVar != null) {
            io.bidmachine.rendering.internal.a.g(aVar, bVarV.a, frameLayout, null, null, null, 60);
        }
        io.bidmachine.rendering.internal.view.e eVar = new io.bidmachine.rendering.internal.view.e(context);
        eVar.setTag(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS);
        for (v0c v0cVar : copyOnWriteArrayList) {
            hw6.J(eVar, viewGroup, copyOnWriteArrayList, v0cVar);
            hashSet.add(v0cVar);
        }
        e.c(2, eVar, ci2.a(), frameLayout);
        io.bidmachine.rendering.internal.view.e eVar2 = new io.bidmachine.rendering.internal.view.e(context);
        eVar2.setTag("controls");
        Iterator it = copyOnWriteArrayList2.iterator();
        while (it.hasNext()) {
            hw6.J(eVar2, viewGroup, copyOnWriteArrayList2, (v0c) it.next());
        }
        e.c(2, eVar2, ci2.a(), frameLayout);
        e.b(0, frameLayout, ci2.a(), viewGroup2);
    }

    public final void h(v0c v0cVar, List list) {
        v0cVar.getClass();
        mq5.b(this.b, "Destroy AdElement - " + ((io.bidmachine.rendering.internal.adform.a) v0cVar).f.m, false, new Object[0]);
        if (list != null) {
            list.remove(v0cVar);
        }
        gra.a(new bf(v0cVar, 3));
    }

    public final void k(CopyOnWriteArrayList copyOnWriteArrayList) {
        copyOnWriteArrayList.getClass();
        mq5.b(this.b, "Destroy AdElements", false, new Object[0]);
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            h((v0c) it.next(), copyOnWriteArrayList);
        }
        copyOnWriteArrayList.clear();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public final void l(boolean z) {
        boolean z2;
        io.bidmachine.rendering.internal.state.a aVar = this.c;
        if (z) {
            boolean zCompareAndSet = aVar.f2732h.compareAndSet(false, true);
            if (zCompareAndSet) {
                aVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.ViewabilityShow);
            }
            if (zCompareAndSet) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean z3 = !z && aVar.h();
        if (z2) {
            mq5.b(this.b, "AdPhase - onShown (isViewability - %s)", false, Boolean.TRUE);
            if (this.r.compareAndSet(false, true)) {
                u(this.n);
                u(this.o);
                a();
            }
        }
        if (z2) {
            this.t.set(true);
            a();
        }
        if (z3) {
            x().a.b(EventType.OnImpression, null, null);
        }
    }

    public final void m() {
        mq5.b(this.b, "AdPhase - load", false, new Object[0]);
        io.bidmachine.rendering.internal.state.a aVar = this.c;
        ki1.C(aVar.i(), aVar.r.b(), null, new f$m(this, null), 2);
    }

    public final void n() {
        Object objCast;
        Object objCast2;
        Object objCast3;
        mq5.b(this.b, "AdPhase - performShow", false, new Object[0]);
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            int i2 = 1;
            objCast = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                objCast = jw0.class.cast((v0c) it.next());
            } catch (Throwable unused) {
            }
            if (objCast != null) {
                gra.a(new m3c(objCast, i2));
            }
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.o;
        Iterator it2 = copyOnWriteArrayList2.iterator();
        while (it2.hasNext()) {
            try {
                objCast3 = jw0.class.cast((v0c) it2.next());
            } catch (Throwable unused2) {
                objCast3 = null;
            }
            if (objCast3 != null) {
                gra.a(new m3c(objCast3, 2));
            }
        }
        Iterator it3 = this.p.iterator();
        while (it3.hasNext()) {
            try {
                objCast2 = jw0.class.cast((e7c) it3.next());
            } catch (Throwable unused3) {
                objCast2 = null;
            }
            if (objCast2 != null) {
                gra.a(new m3c(objCast2, 3));
            }
        }
        try {
            objCast = jw0.class.cast(x());
        } catch (Throwable unused4) {
        }
        if (objCast != null) {
            gra.a(new m3c(objCast, 4));
        }
        io.bidmachine.rendering.internal.state.a aVar = this.c;
        if (aVar.f2732h.get() && this.r.compareAndSet(false, true)) {
            u(copyOnWriteArrayList);
            u(copyOnWriteArrayList2);
            a();
        }
        aVar.d.set(true);
        aVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.ShowInitiated);
    }

    public final void o(boolean z) {
        Object objCast;
        Object objCast2;
        Object objCast3;
        int i2 = 0;
        mq5.b(this.b, "AdPhase - performHide, isFinishing: " + z, false, new Object[0]);
        CopyOnWriteArrayList copyOnWriteArrayList = this.n;
        Iterator it = copyOnWriteArrayList.iterator();
        while (true) {
            objCast = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                objCast = jw0.class.cast((v0c) it.next());
            } catch (Throwable unused) {
            }
            if (objCast != null) {
                gra.a(new m3c(objCast, 21));
            }
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.o;
        Iterator it2 = copyOnWriteArrayList2.iterator();
        while (it2.hasNext()) {
            try {
                objCast3 = jw0.class.cast((v0c) it2.next());
            } catch (Throwable unused2) {
                objCast3 = null;
            }
            if (objCast3 != null) {
                gra.a(new m3c(objCast3, 22));
            }
        }
        Iterator it3 = this.p.iterator();
        while (it3.hasNext()) {
            try {
                objCast2 = jw0.class.cast((e7c) it3.next());
            } catch (Throwable unused3) {
                objCast2 = null;
            }
            if (objCast2 != null) {
                gra.a(new m3c(objCast2, 23));
            }
        }
        try {
            objCast = jw0.class.cast(x());
        } catch (Throwable unused4) {
        }
        if (objCast != null) {
            gra.a(new m3c(objCast, i2));
        }
        if (this.r.compareAndSet(true, false)) {
            r(copyOnWriteArrayList);
            r(copyOnWriteArrayList2);
        }
    }

    public final Object p(String str) {
        str.getClass();
        if (!StringsKt.V(str)) {
            Object objB = b(str, this.n);
            if (objB == null) {
                objB = b(str, this.o);
            }
            if (objB == null) {
                Iterator it = this.p.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        objB = null;
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.text.d.q(((e7c) next).d, str, true)) {
                        objB = next;
                        break;
                    }
                }
            }
            if (objB != null) {
                return objB;
            }
            if (Intrinsics.b(x().o(), str)) {
                return x();
            }
        }
        return null;
    }

    public final void r(CopyOnWriteArrayList copyOnWriteArrayList) {
        copyOnWriteArrayList.getClass();
        io.bidmachine.util.c cVar = this.b;
        mq5.b(cVar, "Hide AdElements", false, new Object[0]);
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            v0c v0cVar = (v0c) it.next();
            v0cVar.getClass();
            StringBuilder sb = new StringBuilder("Hide AdElement - ");
            io.bidmachine.rendering.internal.adform.a aVar = (io.bidmachine.rendering.internal.adform.a) v0cVar;
            sb.append(aVar.f.m);
            mq5.b(cVar, sb.toString(), false, new Object[0]);
            aVar.n.set(false);
            aVar.p.set(null);
            aVar.t();
        }
    }

    public final void s() {
        io.bidmachine.util.c cVar = this.b;
        mq5.b(cVar, "AdPhase - destroy", false, new Object[0]);
        mq5.b(cVar, "Cancel loading AdElements", false, new Object[0]);
        ConcurrentHashMap concurrentHashMap = this.l;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Runnable runnable = (Runnable) ((Map.Entry) it.next()).getValue();
            io.bidmachine.util.taskmanager.coroutine.a aVar = this.k;
            aVar.getClass();
            runnable.getClass();
            aVar.c(runnable, true);
        }
        concurrentHashMap.clear();
        this.m.clear();
        k(this.n);
        k(this.o);
        mq5.b(cVar, "Destroy AdPhase", false, new Object[0]);
        gra.a(new bf(v(), 4));
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        copyOnWriteArrayList.getClass();
        mq5.b(cVar, "Destroy TargetObjects", false, new Object[0]);
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            f((i54) it2.next(), copyOnWriteArrayList);
        }
        copyOnWriteArrayList.clear();
        f(x(), null);
        this.w = null;
        this.c.f();
    }

    public final void t() {
        mq5.b(this.b, "AdPhase - processAdCommitVisible", false, new Object[0]);
        this.u.set(true);
        a();
    }

    public final String toString() {
        return this.b.toString();
    }

    public final void u(CopyOnWriteArrayList copyOnWriteArrayList) {
        copyOnWriteArrayList.getClass();
        io.bidmachine.util.c cVar = this.b;
        mq5.b(cVar, "Show AdElements", false, new Object[0]);
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            v0c v0cVar = (v0c) it.next();
            v0cVar.getClass();
            StringBuilder sb = new StringBuilder("Show AdElement - ");
            io.bidmachine.rendering.internal.adform.a aVar = (io.bidmachine.rendering.internal.adform.a) v0cVar;
            AtomicBoolean atomicBoolean = aVar.n;
            mc mcVar = aVar.f;
            sb.append(mcVar.m);
            mq5.b(cVar, sb.toString(), false, new Object[0]);
            atomicBoolean.set(true);
            if (mcVar.l || aVar.m.get()) {
                if (atomicBoolean.compareAndSet(true, false)) {
                    aVar.u();
                }
            }
        }
    }

    public final io.bidmachine.rendering.internal.b v() {
        return (io.bidmachine.rendering.internal.b) this.v.getValue();
    }

    public final void w() {
        if (this.s.compareAndSet(false, true)) {
            mq5.b(this.b, "AdPhase - processAdShown", false, new Object[0]);
            q(this.n);
            q(this.o);
        }
    }

    public final i54 x() {
        return (i54) this.j.getValue();
    }
}

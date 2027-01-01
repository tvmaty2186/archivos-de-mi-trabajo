package io.bidmachine.analytics.internal.p009h;

import android.content.Context;
import defpackage.dd1;
import defpackage.it8;
import defpackage.px8;
import defpackage.qn3;
import defpackage.vy9;
import defpackage.w5a;
import defpackage.y02;
import io.bidmachine.analytics.AnalyticsConfig;
import io.bidmachine.analytics.Filter;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.p008g.f;
import io.bidmachine.analytics.internal.p008g.h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e {
    public static final e a = new e();
    private static final AtomicBoolean b = new AtomicBoolean(false);
    private static final AtomicBoolean c = new AtomicBoolean(false);
    private static final io.bidmachine.analytics.internal.p002a.e d = new io.bidmachine.analytics.internal.p002a.e();
    private static Map e = kotlin.collections.b.d();
    private static List f = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b implements io.bidmachine.analytics.internal.p009h.c {
        private final io.bidmachine.analytics.internal.p002a.a a;
        private final String b;

        public b(io.bidmachine.analytics.internal.p002a.a aVar, String str) {
            this.a = aVar;
            this.b = str;
        }

        @Override // io.bidmachine.analytics.internal.p009h.c
        public void a(List list) {
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                io.bidmachine.analytics.internal.h.c.a aVar = (io.bidmachine.analytics.internal.h.c.a) it.next();
                String str = this.b;
                ((w5a) this.a.e()).getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = aVar.a();
                if (strA == null) {
                    strA = "";
                }
                arrayList.add(new io.bidmachine.analytics.internal.p008g.e(null, str, jCurrentTimeMillis, strA, f.a(aVar.c()), aVar.b(), false, 65, null));
            }
            io.bidmachine.analytics.internal.z.a.a.a(this.b, arrayList);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends Lambda implements Function0 {
        final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return this.a.getFilesDir().getParentFile();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function1 {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(io.bidmachine.analytics.internal.p009h.a aVar) {
            return aVar.a(this.a);
        }
    }

    private e() {
    }

    public final Map a(io.bidmachine.analytics.internal.p008g.a aVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : e.entrySet()) {
            String str = (String) entry.getKey();
            io.bidmachine.analytics.internal.p009h.d dVar = (io.bidmachine.analytics.internal.p009h.d) entry.getValue();
            if (dVar instanceof io.bidmachine.analytics.internal.m.a) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                io.bidmachine.analytics.internal.m.a aVar2 = (io.bidmachine.analytics.internal.m.a) dVar;
                io.bidmachine.analytics.internal.m.a.b bVarB = aVar2.b();
                if (bVarB != null) {
                    linkedHashMap2.put("imd", Integer.valueOf(bVarB.b()));
                    Float fC = bVarB.c();
                    if (fC != null) {
                        linkedHashMap2.put("wp", Float.valueOf(fC.floatValue()));
                    }
                    String strE = bVarB.e();
                    if (strE != null) {
                        if (!StringsKt.V(strE)) {
                            linkedHashMap2.put("agency", strE);
                        }
                        EmptyList emptyList = EmptyList.INSTANCE;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : emptyList) {
                            if (obj instanceof vy9) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    String strA = bVarB.a();
                    if (strA != null) {
                        if (!StringsKt.V(strA)) {
                            linkedHashMap2.put("imcurl", strA);
                            if (bVarB.i()) {
                                linkedHashMap2.put("clcurl", strA);
                            }
                        }
                        EmptyList emptyList2 = EmptyList.INSTANCE;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : emptyList2) {
                            if (obj2 instanceof vy9) {
                                arrayList2.add(obj2);
                            }
                        }
                    }
                }
                io.bidmachine.analytics.internal.m.a.b bVarA = aVar2.a(aVar);
                if (bVarA != null) {
                    linkedHashMap2.put("imimd", Integer.valueOf(bVarA.b()));
                    Float fC2 = bVarA.c();
                    if (fC2 != null) {
                        linkedHashMap2.put("imwp", Float.valueOf(fC2.floatValue()));
                    }
                    String strE2 = bVarA.e();
                    if (strE2 != null) {
                        if (!StringsKt.V(strE2)) {
                            linkedHashMap2.put("imagency", strE2);
                        }
                        EmptyList emptyList3 = EmptyList.INSTANCE;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : emptyList3) {
                            if (obj3 instanceof vy9) {
                                arrayList3.add(obj3);
                            }
                        }
                    }
                }
                linkedHashMap.put(str, linkedHashMap2);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map b(io.bidmachine.analytics.internal.p002a.a aVar) {
        Object objH;
        Object objH2;
        io.bidmachine.analytics.internal.p002a.a aVar2;
        Object objH3;
        Object objH4;
        Object objH5;
        Object objH6;
        Object objH7;
        Object objH8;
        Object objH9;
        Object objH10;
        Context contextA = aVar.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            px8 px8Var = Result.Companion;
            io.bidmachine.analytics.internal.p.a aVar3 = new io.bidmachine.analytics.internal.p.a(aVar);
            aVar3.a(aVar.a());
            linkedHashMap.put(aVar3.a(), aVar3);
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            f.add(new f(aVar, "mimp", thM809exceptionOrNullimpl));
        }
        int i2 = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        try {
            io.bidmachine.analytics.internal.o.a aVar4 = new io.bidmachine.analytics.internal.o.a(aVar, null, i2, 0 == true ? 1 : 0);
            aVar4.a(aVar.a());
            linkedHashMap.put(aVar4.a(), aVar4);
            objH2 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH2 = y02.h(th2);
        }
        Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objH2);
        if (thM809exceptionOrNullimpl2 != null) {
            f.add(new f(aVar, "isimp", thM809exceptionOrNullimpl2));
        }
        try {
            aVar2 = aVar;
            try {
                io.bidmachine.analytics.internal.n.a aVar5 = new io.bidmachine.analytics.internal.n.a(aVar2, null, null, 6, null);
                aVar5.a(aVar2.a());
                linkedHashMap.put(aVar5.a(), aVar5);
                objH3 = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                px8 px8Var4 = Result.Companion;
                objH3 = y02.h(th4);
            }
        } catch (Throwable th5) {
            th = th5;
            aVar2 = aVar;
        }
        Throwable thM809exceptionOrNullimpl3 = Result.m809exceptionOrNullimpl(objH3);
        if (thM809exceptionOrNullimpl3 != null) {
            f.add(new f(aVar2, "bic", thM809exceptionOrNullimpl3));
        }
        try {
            io.bidmachine.analytics.internal.k.a aVar6 = new io.bidmachine.analytics.internal.k.a(aVar2);
            aVar6.a(aVar2.a());
            linkedHashMap.put(aVar6.a(), aVar6);
            objH4 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th6) {
            px8 px8Var5 = Result.Companion;
            objH4 = y02.h(th6);
        }
        Throwable thM809exceptionOrNullimpl4 = Result.m809exceptionOrNullimpl(objH4);
        if (thM809exceptionOrNullimpl4 != null) {
            f.add(new f(aVar2, "mia", thM809exceptionOrNullimpl4));
        }
        try {
            io.bidmachine.analytics.internal.l.a aVar7 = new io.bidmachine.analytics.internal.l.a(aVar2);
            aVar7.a(aVar2.a());
            linkedHashMap.put(aVar7.a(), aVar7);
            objH5 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th7) {
            px8 px8Var6 = Result.Companion;
            objH5 = y02.h(th7);
        }
        Throwable thM809exceptionOrNullimpl5 = Result.m809exceptionOrNullimpl(objH5);
        if (thM809exceptionOrNullimpl5 != null) {
            f.add(new f(aVar2, "mip", thM809exceptionOrNullimpl5));
        }
        try {
            io.bidmachine.analytics.internal.y.a aVar8 = new io.bidmachine.analytics.internal.y.a(new c(contextA));
            aVar8.a(aVar2.a());
            linkedHashMap.put(aVar8.a(), aVar8);
            objH6 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th8) {
            px8 px8Var7 = Result.Companion;
            objH6 = y02.h(th8);
        }
        Throwable thM809exceptionOrNullimpl6 = Result.m809exceptionOrNullimpl(objH6);
        if (thM809exceptionOrNullimpl6 != null) {
            f.add(new g(aVar2, "aints", thM809exceptionOrNullimpl6));
        }
        try {
            io.bidmachine.analytics.internal.x.a aVar9 = new io.bidmachine.analytics.internal.x.a();
            aVar9.a(aVar2.a());
            linkedHashMap.put(aVar9.a(), aVar9);
            objH7 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th9) {
            px8 px8Var8 = Result.Companion;
            objH7 = y02.h(th9);
        }
        Throwable thM809exceptionOrNullimpl7 = Result.m809exceptionOrNullimpl(objH7);
        if (thM809exceptionOrNullimpl7 != null) {
            f.add(new g(aVar2, "aexs", thM809exceptionOrNullimpl7));
        }
        try {
            io.bidmachine.analytics.internal.t.c cVar = new io.bidmachine.analytics.internal.t.c(aVar2, objArr4 == true ? 1 : 0, i2, objArr3 == true ? 1 : 0);
            cVar.a(aVar2.a());
            linkedHashMap.put(cVar.a(), cVar);
            objH8 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th10) {
            px8 px8Var9 = Result.Companion;
            objH8 = y02.h(th10);
        }
        Throwable thM809exceptionOrNullimpl8 = Result.m809exceptionOrNullimpl(objH8);
        if (thM809exceptionOrNullimpl8 != null) {
            f.add(new g(aVar2, "alog", thM809exceptionOrNullimpl8));
        }
        try {
            io.bidmachine.analytics.internal.u.f fVar = new io.bidmachine.analytics.internal.u.f(aVar2, objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
            fVar.a(aVar2.a());
            linkedHashMap.put(fVar.a(), fVar);
            objH9 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th11) {
            px8 px8Var10 = Result.Companion;
            objH9 = y02.h(th11);
        }
        Throwable thM809exceptionOrNullimpl9 = Result.m809exceptionOrNullimpl(objH9);
        if (thM809exceptionOrNullimpl9 != null) {
            f.add(new g(aVar2, "apur", thM809exceptionOrNullimpl9));
        }
        try {
            io.bidmachine.analytics.internal.s.a aVar10 = new io.bidmachine.analytics.internal.s.a(aVar2);
            aVar10.a(aVar2.a());
            linkedHashMap.put(aVar10.a(), aVar10);
            objH10 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th12) {
            px8 px8Var11 = Result.Companion;
            objH10 = y02.h(th12);
        }
        Throwable thM809exceptionOrNullimpl10 = Result.m809exceptionOrNullimpl(objH10);
        if (thM809exceptionOrNullimpl10 != null) {
            f.add(new g(aVar2, "aapp", thM809exceptionOrNullimpl10));
        }
        return linkedHashMap;
    }

    public final void c(io.bidmachine.analytics.internal.p002a.a aVar) {
        if (b.compareAndSet(false, true) && !g.a(aVar.a())) {
            e = a(aVar);
        }
    }

    public final void d(io.bidmachine.analytics.internal.p002a.a aVar) {
        if (c.compareAndSet(false, true) && !g.a(aVar.a())) {
            e = kotlin.collections.b.k(e, b(aVar));
            Iterator it = f.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            f = new ArrayList();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a implements io.bidmachine.analytics.internal.p009h.b {
        private final io.bidmachine.analytics.internal.p002a.a a;
        private final String b;
        private final String c;
        private final Filter d;

        public a(io.bidmachine.analytics.internal.p002a.a aVar, String str, String str2, Filter filter) {
            this.a = aVar;
            this.b = str;
            this.c = str2;
            this.d = filter;
        }

        @Override // io.bidmachine.analytics.internal.p009h.b
        public void a(Map map) {
            Filter filter = this.d;
            if (filter == null || e.d.a(filter, map)) {
                io.bidmachine.analytics.internal.z.a aVar = io.bidmachine.analytics.internal.z.a.a;
                String str = this.b;
                String str2 = this.c;
                ((w5a) this.a.e()).getClass();
                aVar.a(new io.bidmachine.analytics.internal.p008g.d(null, str, str2, System.currentTimeMillis(), map, null, 33, null));
            }
        }

        @Override // io.bidmachine.analytics.internal.p009h.b
        public void a(h hVar) {
            io.bidmachine.analytics.internal.z.a aVar = io.bidmachine.analytics.internal.z.a.a;
            String str = this.b;
            String str2 = this.c;
            ((w5a) this.a.e()).getClass();
            aVar.a(new io.bidmachine.analytics.internal.p008g.d(null, str, str2, System.currentTimeMillis(), null, hVar, 17, null));
        }
    }

    public final Map a(io.bidmachine.analytics.internal.p002a.a aVar) {
        return kotlin.collections.b.d();
    }

    public final void a(io.bidmachine.analytics.internal.p002a.a aVar, AnalyticsConfig analyticsConfig) {
        a(aVar, analyticsConfig.getSessionId(), e.keySet());
        HashSet hashSet = new HashSet();
        a(aVar, analyticsConfig.getSessionId(), analyticsConfig.getMonitorConfigList(), hashSet);
        a(aVar, analyticsConfig.getReaderConfigList(), hashSet);
        b(aVar, analyticsConfig.getSessionId(), hashSet);
    }

    public final Object a(String str) {
        return kotlin.sequences.a.g(kotlin.sequences.a.k(new qn3(CollectionsKt.F(e.values()), true, new it8(13)), new d(str)));
    }

    private final void a(io.bidmachine.analytics.internal.p002a.a aVar, String str, List list, Set set) {
        Object objH;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MonitorConfig monitorConfig = (MonitorConfig) it.next();
            String name = monitorConfig.getName();
            try {
                px8 px8Var = Result.Companion;
                io.bidmachine.analytics.internal.p009h.d dVar = (io.bidmachine.analytics.internal.p009h.d) e.get(name);
                Unit unit = null;
                filter = null;
                Filter filter = null;
                if (dVar != null) {
                    if (dVar instanceof io.bidmachine.analytics.internal.p010i.a) {
                        Filter filter2 = monitorConfig.getFilter();
                        if (filter2 != null && d.a(filter2)) {
                            filter = filter2;
                        }
                        if (filter == null) {
                            monitorConfig.getFilter();
                        }
                        ((io.bidmachine.analytics.internal.p010i.a) dVar).a(new io.bidmachine.analytics.internal.i.a.b(str, new a(aVar, name, str, filter), a(monitorConfig.getConfigExtension())));
                    }
                    unit = Unit.a;
                }
                objH = Result.m806constructorimpl(unit);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m813isSuccessimpl(objH)) {
                set.add(name);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                a.a(aVar, name, str, thM809exceptionOrNullimpl);
            }
        }
    }

    private final io.bidmachine.analytics.internal.p010i.a.InterfaceC0429a a(MonitorConfig.ConfigExtension configExtension) {
        String config;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (configExtension == null) {
            return null;
        }
        if (configExtension instanceof MonitorConfig.ImpConfigExtension) {
            MonitorConfig.ImpConfigExtension impConfigExtension = (MonitorConfig.ImpConfigExtension) configExtension;
            return new io.bidmachine.analytics.internal.m.a.C0433a(impConfigExtension.getIaaQuery(), impConfigExtension.getRecordsTtl(), defaultConstructorMarker);
        }
        if (!(configExtension instanceof MonitorConfig.GenericConfigExtension) || (config = ((MonitorConfig.GenericConfigExtension) configExtension).getConfig()) == null) {
            return null;
        }
        return io.bidmachine.analytics.internal.p010i.b.f.a(g.b(config));
    }

    private final void a(io.bidmachine.analytics.internal.p002a.a aVar, List list, Set set) {
        Object objH;
        Unit unit;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReaderConfig readerConfig = (ReaderConfig) it.next();
            String name = readerConfig.getName();
            try {
                px8 px8Var = Result.Companion;
                io.bidmachine.analytics.internal.p009h.d dVar = (io.bidmachine.analytics.internal.p009h.d) e.get(name);
                if (dVar != null) {
                    if (dVar instanceof io.bidmachine.analytics.internal.r.a) {
                        ((io.bidmachine.analytics.internal.r.a) dVar).a((Object) new io.bidmachine.analytics.internal.r.a.C0450a(readerConfig.getInterval(), readerConfig.getRules(), new b(aVar, name)));
                    }
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                objH = Result.m806constructorimpl(unit);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m813isSuccessimpl(objH)) {
                set.add(name);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                a.a(aVar, name, thM809exceptionOrNullimpl);
            }
        }
    }

    private final void a(io.bidmachine.analytics.internal.p002a.a aVar, io.bidmachine.analytics.internal.p009h.d dVar, String str, Throwable th) {
        if (dVar instanceof io.bidmachine.analytics.internal.p010i.a) {
            a(aVar, dVar.a(), str, th);
        } else if (dVar instanceof io.bidmachine.analytics.internal.r.a) {
            a(aVar, dVar.a(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(io.bidmachine.analytics.internal.p002a.a aVar, String str, String str2, Throwable th) {
        io.bidmachine.analytics.internal.z.a aVar2 = io.bidmachine.analytics.internal.z.a.a;
        ((w5a) aVar.e()).getClass();
        aVar2.a(new io.bidmachine.analytics.internal.p008g.d(null, str, str2, System.currentTimeMillis(), null, new h(str, h.a.MONITOR_INVALID, g.a(th)), 17, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(io.bidmachine.analytics.internal.p002a.a aVar, String str, Throwable th) {
        io.bidmachine.analytics.internal.z.a aVar2 = io.bidmachine.analytics.internal.z.a.a;
        ((w5a) aVar.e()).getClass();
        aVar2.a(new io.bidmachine.analytics.internal.p008g.e(null, str, System.currentTimeMillis(), "", new io.bidmachine.analytics.internal.g.e.a.C0428a("", ""), new h(str, h.a.READER_INVALID, g.a(th)), false, 65, null));
    }

    private final void a(io.bidmachine.analytics.internal.p002a.a aVar, String str, Set set) {
        Object objH;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            io.bidmachine.analytics.internal.p009h.d dVar = (io.bidmachine.analytics.internal.p009h.d) e.get((String) it.next());
            if (dVar != null) {
                try {
                    px8 px8Var = Result.Companion;
                    dVar.b(aVar.a());
                    objH = Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    a.a(aVar, dVar, str, thM809exceptionOrNullimpl);
                }
            }
        }
    }

    private final void b(io.bidmachine.analytics.internal.p002a.a aVar, String str, Set set) {
        Object objH;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            io.bidmachine.analytics.internal.p009h.d dVar = (io.bidmachine.analytics.internal.p009h.d) e.get((String) it.next());
            if (dVar != null) {
                try {
                    px8 px8Var = Result.Companion;
                    dVar.c(aVar.a());
                    objH = Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    a.a(aVar, dVar, str, thM809exceptionOrNullimpl);
                }
            }
        }
    }
}

package io.bidmachine.analytics.internal.z;

import defpackage.abc;
import defpackage.dd1;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import defpackage.t76;
import defpackage.ws1;
import io.bidmachine.analytics.AnalyticsConfig;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.D.d;
import io.bidmachine.analytics.internal.H.e;
import io.bidmachine.analytics.internal.I.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static final a a = new a();
    private static final f b;
    private static final ws1 c;
    private static Map d;
    private static Map e;
    private static final List f;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.z.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0464a extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.analytics.internal.H.c b;
        final /* synthetic */ String c;
        final /* synthetic */ List d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0464a(io.bidmachine.analytics.internal.H.c cVar, String str, List list, Continuation continuation) {
            super(2, continuation);
            this.b = cVar;
            this.c = str;
            this.d = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((C0464a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C0464a(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.b.a(this.c, this.d);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ e b;
        final /* synthetic */ List c;
        final /* synthetic */ List d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, List list, List list2, Continuation continuation) {
            super(2, continuation);
            this.b = eVar;
            this.c = list;
            this.d = list2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.b.a(this.c, this.d);
            return Unit.a;
        }
    }

    static {
        f fVarA = f.g.a();
        b = fVarA;
        c = abc.b(kotlin.coroutines.f.plus(rv.b(), fVarA.b()));
        d = kotlin.collections.b.d();
        e = kotlin.collections.b.d();
        f = Collections.synchronizedList(new ArrayList());
    }

    private a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    private final Map a(io.bidmachine.analytics.internal.p002a.a aVar, AnalyticsConfig analyticsConfig, e eVar) {
        c cVar;
        io.bidmachine.analytics.internal.C.a.InterfaceC0416a bVar;
        List<ReaderConfig> readerConfigList = analyticsConfig.getReaderConfigList();
        ArrayList arrayList = new ArrayList();
        for (ReaderConfig readerConfig : readerConfigList) {
            switch (readerConfig.getName()) {
                case "aapp":
                    bVar = new io.bidmachine.analytics.internal.D.b(aVar.d().a());
                    cVar = new c(f.g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_EXTRAS java.lang.String(), bVar), eVar);
                    break;
                case "aexs":
                    bVar = new io.bidmachine.analytics.internal.D.a();
                    cVar = new c(f.g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_EXTRAS java.lang.String(), bVar), eVar);
                    break;
                case "alog":
                    bVar = new d(aVar.d().b());
                    cVar = new c(f.g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_EXTRAS java.lang.String(), bVar), eVar);
                    break;
                case "apur":
                    bVar = new io.bidmachine.analytics.internal.D.e(aVar.d().c());
                    cVar = new c(f.g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_EXTRAS java.lang.String(), bVar), eVar);
                    break;
                case "aints":
                    bVar = new io.bidmachine.analytics.internal.D.c(aVar.a().getFilesDir().getParentFile());
                    cVar = new c(f.g.a(), new c.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_EXTRAS java.lang.String(), bVar), eVar);
                    break;
                default:
                    cVar = null;
                    break;
            }
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        int iB = t76.b(dd1.o(arrayList, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            linkedHashMap.put(((c) obj).a(), obj);
        }
        return linkedHashMap;
    }

    private final void a(Map map) {
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((io.bidmachine.analytics.internal.z.b) it.next()).a();
        }
    }

    private final Map a(AnalyticsConfig analyticsConfig, io.bidmachine.analytics.internal.H.c cVar) {
        List<MonitorConfig> monitorConfigList = analyticsConfig.getMonitorConfigList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : monitorConfigList) {
            if (((MonitorConfig) obj).getIsReportEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList2.add(new io.bidmachine.analytics.internal.z.b(f.g.a(), new io.bidmachine.analytics.internal.z.b.C0465b((MonitorConfig) obj2, analyticsConfig.getSessionId(), analyticsConfig.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_EXTRAS java.lang.String()), cVar));
        }
        int iB = t76.b(dd1.o(arrayList2, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            linkedHashMap.put(((io.bidmachine.analytics.internal.z.b) obj3).b(), obj3);
        }
        return linkedHashMap;
    }

    public final void a(io.bidmachine.analytics.internal.p002a.a aVar, AnalyticsConfig analyticsConfig) {
        synchronized (this) {
            try {
                io.bidmachine.analytics.internal.H.c cVarE = aVar.c().e();
                e eVarG = aVar.c().g();
                a aVar2 = a;
                aVar2.a(d);
                d = aVar2.a(analyticsConfig, cVarE);
                e = aVar2.a(aVar, analyticsConfig, eVarG);
                aVar2.a(analyticsConfig.getSessionId());
                String sessionId = analyticsConfig.getSessionId();
                List<MonitorConfig> monitorConfigList = analyticsConfig.getMonitorConfigList();
                ArrayList arrayList = new ArrayList(dd1.o(monitorConfigList, 10));
                Iterator<T> it = monitorConfigList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MonitorConfig) it.next()).getName());
                }
                aVar2.a(cVarE, sessionId, arrayList);
                a aVar3 = a;
                List<ReaderConfig> readerConfigList = analyticsConfig.getReaderConfigList();
                ArrayList arrayList2 = new ArrayList(dd1.o(readerConfigList, 10));
                Iterator<T> it2 = readerConfigList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ReaderConfig) it2.next()).getName());
                }
                List<ReaderConfig> readerConfigList2 = analyticsConfig.getReaderConfigList();
                ArrayList arrayList3 = new ArrayList(dd1.o(readerConfigList2, 10));
                Iterator<T> it3 = readerConfigList2.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((ReaderConfig) it3.next()).getRules());
                }
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    List list = (List) obj;
                    ArrayList arrayList5 = new ArrayList(dd1.o(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(io.bidmachine.analytics.internal.p008g.f.a((ReaderConfig.Rule) it4.next()));
                    }
                    hd1.s(arrayList5, arrayList4);
                }
                aVar3.a(eVarG, arrayList2, arrayList4);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void a(String str) {
        List list = f;
        List listQ0 = CollectionsKt.q0(list);
        list.clear();
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            String str2 = str;
            a.a(io.bidmachine.analytics.internal.p008g.d.a((io.bidmachine.analytics.internal.p008g.d) it.next(), null, null, str2, 0L, null, null, 59, null));
            str = str2;
        }
    }

    private final void a(io.bidmachine.analytics.internal.H.c cVar, String str, List list) {
        ki1.C(c, b.c(), null, new C0464a(cVar, str, list, null), 2);
    }

    private final void a(e eVar, List list, List list2) {
        ki1.C(c, b.c(), null, new b(eVar, list, list2, null), 2);
    }

    public final void a(io.bidmachine.analytics.internal.p008g.d dVar) {
        if (Intrinsics.b(dVar.e(), "")) {
            f.add(dVar);
            return;
        }
        io.bidmachine.analytics.internal.z.b bVar = (io.bidmachine.analytics.internal.z.b) d.get(dVar.d());
        if (bVar != null) {
            bVar.b(dVar);
        }
    }

    public final void a(io.bidmachine.analytics.internal.p008g.e eVar) {
        a(eVar.d(), kotlin.collections.a.b(eVar));
    }

    public final void a(String str, List list) {
        c cVar = (c) e.get(str);
        if (cVar != null) {
            cVar.b(str, list);
        }
    }
}

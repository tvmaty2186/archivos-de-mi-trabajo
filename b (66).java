package io.bidmachine.analytics.internal.z;

import com.explorestack.protobuf.Struct;
import defpackage.abc;
import defpackage.dd1;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.px8;
import defpackage.rv;
import defpackage.ss1;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.y02;
import io.bidmachine.analytics.MonitorConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final a g = new a(null);
    private final C0465b a;
    private final io.bidmachine.analytics.internal.H.c b;
    private final String c;
    private final ws1 d;
    private xh5 e;
    private final AtomicBoolean f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.z.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0465b {
        private final MonitorConfig a;
        private final String b;
        private final Struct c;

        public C0465b(MonitorConfig monitorConfig, String str, Struct struct) {
            this.a = monitorConfig;
            this.b = str;
            this.c = struct;
        }

        public final Struct a() {
            return this.c;
        }

        public final MonitorConfig b() {
            return this.a;
        }

        public final String c() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list, Continuation continuation) {
            super(2, continuation);
            this.c = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new c(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                b bVar = b.this;
                List list = this.c;
                this.a = 1;
                if (bVar.a(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends SuspendLambda implements Function2 {
        int a;

        public d(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new d(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        
            if (r7.a(0, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r6.a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L17
                kotlin.b.b(r7)
                kotlin.Result r7 = (kotlin.Result) r7
                r7.getValue()
                goto L48
            L17:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r6)
                r6 = 0
                return r6
            L1e:
                kotlin.b.b(r7)
                goto L3c
            L22:
                kotlin.b.b(r7)
                io.bidmachine.analytics.internal.z.b r7 = io.bidmachine.analytics.internal.z.b.this
                io.bidmachine.analytics.internal.z.b$b r7 = io.bidmachine.analytics.internal.z.b.a(r7)
                io.bidmachine.analytics.MonitorConfig r7 = r7.b()
                long r4 = r7.getInterval()
                r6.a = r3
                java.lang.Object r7 = defpackage.l8c.e(r4, r6)
                if (r7 != r0) goto L3c
                goto L47
            L3c:
                io.bidmachine.analytics.internal.z.b r7 = io.bidmachine.analytics.internal.z.b.this
                r6.a = r2
                r1 = 0
                java.lang.Object r6 = io.bidmachine.analytics.internal.z.b.a(r7, r1, r6)
                if (r6 != r0) goto L48
            L47:
                return r0
            L48:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.z.b.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e extends ContinuationImpl {
        Object a;
        Object b;
        /* synthetic */ Object c;
        int e;

        public e(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return b.this.a((List) null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List list, Continuation continuation) {
            super(2, continuation);
            this.c = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((f) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new f(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objA;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                io.bidmachine.analytics.internal.B.a aVar = new io.bidmachine.analytics.internal.B.a(b.this.a.b().getUrl(), b.this.a.b().getName(), b.this.a.a(), this.c, null, 16, null);
                this.a = 1;
                objA = aVar.a(this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                objA = ((Result) obj).getValue();
            }
            b bVar = b.this;
            List list = this.c;
            if (Result.m813isSuccessimpl(objA)) {
                bVar.b.b(list);
            }
            b bVar2 = b.this;
            List list2 = this.c;
            if (Result.m809exceptionOrNullimpl(objA) != null) {
                bVar2.b.c(list2);
            }
            return Result.m805boximpl(objA);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends ContinuationImpl {
        Object a;
        Object b;
        /* synthetic */ Object c;
        int e;

        public g(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            Object objA = b.this.a(0, this);
            return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Result.m805boximpl(objA);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class h extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.analytics.internal.p008g.d c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(io.bidmachine.analytics.internal.p008g.d dVar, Continuation continuation) {
            super(2, continuation);
            this.c = dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((h) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new h(this.c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
        
            if (r1.a(r5, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
        
            if (r1.a(r5, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r4.a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.b.b(r5)
                goto L59
            L12:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r4)
                r4 = 0
                return r4
            L19:
                kotlin.b.b(r5)
                kotlin.Result r5 = (kotlin.Result) r5
                r5.getValue()
                goto L59
            L22:
                kotlin.b.b(r5)
                io.bidmachine.analytics.internal.z.b r5 = io.bidmachine.analytics.internal.z.b.this
                io.bidmachine.analytics.internal.g.d r1 = r4.c
                java.lang.Object r5 = io.bidmachine.analytics.internal.z.b.a(r5, r1)
                boolean r5 = kotlin.Result.m813isSuccessimpl(r5)
                io.bidmachine.analytics.internal.z.b r1 = io.bidmachine.analytics.internal.z.b.this
                if (r5 == 0) goto L4a
                io.bidmachine.analytics.internal.z.b$b r5 = io.bidmachine.analytics.internal.z.b.a(r1)
                io.bidmachine.analytics.MonitorConfig r5 = r5.b()
                int r5 = r5.getBatchSize()
                r4.a = r3
                java.lang.Object r4 = io.bidmachine.analytics.internal.z.b.a(r1, r5, r4)
                if (r4 != r0) goto L59
                goto L58
            L4a:
                io.bidmachine.analytics.internal.g.d r5 = r4.c
                java.util.List r5 = kotlin.collections.a.b(r5)
                r4.a = r2
                java.lang.Object r4 = io.bidmachine.analytics.internal.z.b.a(r1, r5, r4)
                if (r4 != r0) goto L59
            L58:
                return r0
            L59:
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.z.b.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public b(io.bidmachine.analytics.internal.I.f fVar, C0465b c0465b, io.bidmachine.analytics.internal.H.c cVar) {
        this.a = c0465b;
        this.b = cVar;
        this.c = c0465b.b().getName();
        this.d = abc.b(new ss1("AnalyticsMonitor: " + c0465b.b().getName()).plus(rv.b()).plus(fVar.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, Continuation continuation) {
        e eVar;
        Object objA;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i2 = eVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.e = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = eVar.e;
        if (i3 == 0) {
            kotlin.b.b(obj);
            objA = this.b.a(list);
            if (Result.m813isSuccessimpl(objA)) {
                ArrayList arrayListG = CollectionsKt.G(list, this.a.b().getBatchSize());
                ArrayList arrayList = new ArrayList(dd1.o(arrayListG, 10));
                int size = arrayListG.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayListG.get(i4);
                    i4++;
                    arrayList.add(ki1.g(this.d, null, null, new f((List) obj2, null), 3));
                }
                eVar.a = this;
                eVar.b = objA;
                eVar.e = 1;
                if (hya.l(arrayList, eVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (Result.m809exceptionOrNullimpl(objA) != null) {
                this.a(true);
            }
            return Unit.a;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Object obj3 = eVar.b;
        b bVar = (b) eVar.a;
        kotlin.b.b(obj);
        objA = obj3;
        this = bVar;
        this.a(true);
        if (Result.m809exceptionOrNullimpl(objA) != null) {
            this.a(true);
        }
        return Unit.a;
    }

    public final void b(io.bidmachine.analytics.internal.p008g.d dVar) {
        if (this.f.get()) {
            return;
        }
        ki1.C(this.d, null, null, new h(dVar, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final String b() {
        return this.c;
    }

    public final void a() {
        if (this.f.compareAndSet(false, true)) {
            Object objA = this.b.a(this.a.b().getName(), this.a.c());
            if (Result.m813isSuccessimpl(objA)) {
                ki1.C(this.d, null, null, new c((List) objA, null), 3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(io.bidmachine.analytics.internal.p008g.d dVar) {
        try {
            px8 px8Var = Result.Companion;
            return this.b.a(dVar);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i2, Continuation continuation) {
        g gVar;
        b bVar;
        Object obj;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i3 = gVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gVar.e = i3 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object obj2 = gVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = gVar.e;
        try {
            if (i4 == 0) {
                kotlin.b.b(obj2);
                px8 px8Var = Result.Companion;
                Object objA = this.b.a(this.a.b().getName(), this.a.c(), this.a.b().getBatchSize());
                if (Result.m813isSuccessimpl(objA)) {
                    List list = (List) objA;
                    if (!list.isEmpty() && list.size() >= i2) {
                        gVar.a = this;
                        gVar.b = objA;
                        gVar.e = 1;
                        if (a(list, gVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        a(this, false, 1, null);
                    }
                }
                bVar = this;
                obj = objA;
            } else {
                if (i4 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = gVar.b;
                bVar = (b) gVar.a;
                kotlin.b.b(obj2);
            }
            if (Result.m809exceptionOrNullimpl(obj) != null) {
                a(bVar, false, 1, null);
            }
            return Result.m806constructorimpl(Result.m805boximpl(obj));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public static /* synthetic */ void a(b bVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        bVar.a(z);
    }

    private final void a(boolean z) {
        xh5 xh5Var;
        if (this.f.get()) {
            return;
        }
        if (z || (xh5Var = this.e) == null || !xh5Var.isActive()) {
            xh5 xh5Var2 = this.e;
            if (xh5Var2 != null) {
                xh5Var2.h(null);
            }
            this.e = ki1.C(this.d, null, null, new d(null), 3);
        }
    }
}

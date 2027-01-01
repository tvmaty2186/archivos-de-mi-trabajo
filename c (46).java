package io.bidmachine.analytics.internal.z;

import com.explorestack.protobuf.Struct;
import defpackage.abc;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.nc2;
import defpackage.px8;
import defpackage.rv;
import defpackage.ss1;
import defpackage.ws1;
import defpackage.y02;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.I.f;
import io.bidmachine.analytics.internal.p008g.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    private final a a;
    private final io.bidmachine.analytics.internal.H.e b;
    private final String c;
    private final ws1 d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        private final ReaderConfig a;
        private final String b;
        private final Struct c;
        private final io.bidmachine.analytics.internal.C.a.InterfaceC0416a d;

        public a(ReaderConfig readerConfig, String str, Struct struct, io.bidmachine.analytics.internal.C.a.InterfaceC0416a interfaceC0416a) {
            this.a = readerConfig;
            this.b = str;
            this.c = struct;
            this.d = interfaceC0416a;
        }

        public final io.bidmachine.analytics.internal.C.a.InterfaceC0416a a() {
            return this.d;
        }

        public final Struct b() {
            return this.c;
        }

        public final ReaderConfig c() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends ContinuationImpl {
        Object a;
        /* synthetic */ Object b;
        int d;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            Object objA = c.this.a((String) null, this);
            return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Result.m805boximpl(objA);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.z.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0466c extends ContinuationImpl {
        Object a;
        /* synthetic */ Object b;
        int d;

        public C0466c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return c.this.a((List) null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list, Continuation continuation) {
            super(2, continuation);
            this.c = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return c.this.new d(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objA;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                io.bidmachine.analytics.internal.C.a aVar = new io.bidmachine.analytics.internal.C.a(c.this.a.c().getUrl(), c.this.a.c().getName(), c.this.a.b(), this.c, c.this.a.a(), null, 32, null);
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
            c cVar = c.this;
            List list = this.c;
            if (Result.m813isSuccessimpl(objA)) {
                io.bidmachine.analytics.internal.H.e eVar = cVar.b;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((io.bidmachine.analytics.internal.p008g.e) obj2).b() != null) {
                        arrayList.add(obj2);
                    }
                }
                eVar.b(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (((io.bidmachine.analytics.internal.p008g.e) obj3).b() == null) {
                        arrayList2.add(obj3);
                    }
                }
                cVar.b.c(arrayList2);
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    cVar.a((io.bidmachine.analytics.internal.p008g.e) obj4);
                }
            }
            c cVar2 = c.this;
            List list2 = this.c;
            if (Result.m809exceptionOrNullimpl(objA) != null) {
                cVar2.b.c(list2);
            }
            return Result.m805boximpl(objA);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e extends SuspendLambda implements Function2 {
        Object a;
        int b;
        final /* synthetic */ String d;
        final /* synthetic */ List e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, List list, Continuation continuation) {
            super(2, continuation);
            this.d = str;
            this.e = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return c.this.new e(this.d, this.e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0099, code lost:
        
            if (r11.a(r1, r10) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r10.b
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L14
                kotlin.b.b(r11)
                goto L9c
            L14:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r10)
                return r2
            L1a:
                java.lang.Object r1 = r10.a
                java.util.List r1 = (java.util.List) r1
                kotlin.b.b(r11)
                kotlin.Result r11 = (kotlin.Result) r11
                r11.getValue()
                goto L89
            L27:
                kotlin.b.b(r11)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                io.bidmachine.analytics.internal.z.c r11 = io.bidmachine.analytics.internal.z.c.this
                java.lang.String r5 = r10.d
                java.util.List r6 = r10.e
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Iterator r6 = r6.iterator()
            L3e:
                boolean r8 = r6.hasNext()
                if (r8 == 0) goto L55
                java.lang.Object r8 = r6.next()
                r9 = r8
                io.bidmachine.analytics.internal.g.e r9 = (io.bidmachine.analytics.internal.p008g.e) r9
                io.bidmachine.analytics.internal.g.h r9 = r9.b()
                if (r9 == 0) goto L3e
                r7.add(r8)
                goto L3e
            L55:
                io.bidmachine.analytics.internal.z.c.a(r11, r5, r7)
                java.util.List r11 = r10.e
                io.bidmachine.analytics.internal.z.c r5 = io.bidmachine.analytics.internal.z.c.this
                java.util.Iterator r11 = r11.iterator()
            L60:
                boolean r6 = r11.hasNext()
                if (r6 == 0) goto L7a
                java.lang.Object r6 = r11.next()
                io.bidmachine.analytics.internal.g.e r6 = (io.bidmachine.analytics.internal.p008g.e) r6
                java.lang.Object r7 = io.bidmachine.analytics.internal.z.c.a(r5, r6)
                boolean r7 = kotlin.Result.m812isFailureimpl(r7)
                if (r7 == 0) goto L60
                r1.add(r6)
                goto L60
            L7a:
                io.bidmachine.analytics.internal.z.c r11 = io.bidmachine.analytics.internal.z.c.this
                java.lang.String r5 = r10.d
                r10.a = r1
                r10.b = r4
                java.lang.Object r11 = io.bidmachine.analytics.internal.z.c.a(r11, r5, r10)
                if (r11 != r0) goto L89
                goto L9b
            L89:
                boolean r11 = r1.isEmpty()
                if (r11 != 0) goto L9c
                io.bidmachine.analytics.internal.z.c r11 = io.bidmachine.analytics.internal.z.c.this
                r10.a = r2
                r10.b = r3
                java.lang.Object r10 = io.bidmachine.analytics.internal.z.c.a(r11, r1, r10)
                if (r10 != r0) goto L9c
            L9b:
                return r0
            L9c:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.z.c.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public c(f fVar, a aVar, io.bidmachine.analytics.internal.H.e eVar) {
        this.a = aVar;
        this.b = eVar;
        this.c = aVar.c().getName();
        this.d = abc.b(new ss1("AnalyticsMonitor: " + aVar.c().getName()).plus(rv.b()).plus(fVar.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(io.bidmachine.analytics.internal.p008g.e eVar) {
        try {
            px8 px8Var = Result.Companion;
            h hVarB = eVar.b();
            io.bidmachine.analytics.internal.H.e eVar2 = this.b;
            if (hVarB != null) {
                return eVar2.a(eVar);
            }
            Object objA = eVar2.a(eVar.d(), eVar.e());
            if (Result.m812isFailureimpl(objA)) {
                objA = null;
            }
            io.bidmachine.analytics.internal.p008g.e eVar3 = (io.bidmachine.analytics.internal.p008g.e) objA;
            if (eVar3 == null) {
                return this.b.a(eVar);
            }
            return this.b.b(io.bidmachine.analytics.internal.p008g.e.a(eVar, eVar3.c(), null, 0L, null, null, null, (this.a.c().getUniqueOnly() && Intrinsics.b(eVar.a(), eVar3.a())) ? false : true, 62, null));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final void b(String str, List list) {
        ki1.C(this.d, null, null, new e(str, list, null), 3);
    }

    public final String a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(String str, List list) {
        try {
            px8 px8Var = Result.Companion;
            io.bidmachine.analytics.internal.H.e eVar = this.b;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((io.bidmachine.analytics.internal.p008g.e) it.next()).e());
            }
            return Result.m806constructorimpl(Result.m805boximpl(eVar.a(str, arrayList)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Continuation continuation) {
        b bVar;
        Object obj;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj2 = bVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bVar.d;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj2);
                px8 px8Var = Result.Companion;
                Object objA = this.b.a(str);
                if (Result.m813isSuccessimpl(objA)) {
                    List list = (List) objA;
                    if (!list.isEmpty()) {
                        bVar.a = objA;
                        bVar.d = 1;
                        if (a(list, bVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                obj = objA;
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = bVar.a;
                kotlin.b.b(obj2);
            }
            return Result.m806constructorimpl(Result.m805boximpl(obj));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, Continuation continuation) {
        C0466c c0466c;
        if (continuation instanceof C0466c) {
            c0466c = (C0466c) continuation;
            int i2 = c0466c.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0466c.d = i2 - Integer.MIN_VALUE;
            } else {
                c0466c = new C0466c(continuation);
            }
        } else {
            c0466c = new C0466c(continuation);
        }
        Object obj = c0466c.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c0466c.d;
        if (i3 == 0) {
            kotlin.b.b(obj);
            Object objA = this.b.a(list);
            if (Result.m813isSuccessimpl(objA)) {
                nc2 nc2VarG = ki1.g(this.d, null, null, new d(list, null), 3);
                c0466c.a = objA;
                c0466c.d = 1;
                if (nc2VarG.m(c0466c) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}

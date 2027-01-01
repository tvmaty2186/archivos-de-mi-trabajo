package io.bidmachine.rendering.internal.event;

import defpackage.b1c;
import defpackage.dd1;
import defpackage.e1b;
import defpackage.ed3;
import defpackage.fd3;
import defpackage.j2b;
import defpackage.k16;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mq5;
import defpackage.u5c;
import defpackage.ws1;
import defpackage.x5c;
import defpackage.yc3;
import defpackage.zyb;
import defpackage.zz0;
import io.bidmachine.rendering.model.EventTaskType;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.model.ExecutionMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public final String a;
    public final zyb b;
    public final io.bidmachine.rendering.internal.event.c c;
    public final ws1 d;
    public final io.bidmachine.rendering.internal.d e;
    public final Map f;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.event.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0473b extends SuspendLambda implements Function2 {
        Object a;
        int b;
        private /* synthetic */ Object c;
        final /* synthetic */ List d;
        final /* synthetic */ ExecutionMode e;
        final /* synthetic */ Function0 f;
        final /* synthetic */ b g;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.event.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0474b extends SuspendLambda implements Function2 {
            Object a;
            int b;
            private /* synthetic */ Object c;
            final /* synthetic */ x5c d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0474b(x5c x5cVar, Continuation continuation) {
                super(2, continuation);
                this.d = x5cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation continuation) {
                return ((C0474b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C0474b c0474b = new C0474b(this.d, continuation);
                c0474b.c = obj;
                return c0474b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.b;
                try {
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        x5c x5cVar = this.d;
                        this.c = x5cVar;
                        this.a = this;
                        this.b = 1;
                        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                        zz0Var.v();
                        x5cVar.a(new e1b(zz0Var, 4));
                        obj = zz0Var.s();
                        if (obj == m55.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(this);
                        }
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.b.b(obj);
                    }
                    return (Unit) obj;
                } catch (Throwable unused) {
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0473b(List list, ExecutionMode executionMode, Function0 function0, b bVar, Continuation continuation) {
            super(2, continuation);
            this.d = list;
            this.e = executionMode;
            this.f = function0;
            this.g = bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((C0473b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C0473b c0473b = new C0473b(this.d, this.e, this.f, this.g, continuation);
            c0473b.c = obj;
            return c0473b;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x007e  */
        /* JADX WARN: Code duplicated, block: B:27:0x0090  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008e -> B:28:0x0091). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r12.b
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1c
                java.lang.Object r1 = r12.a
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r12.c
                ws1 r2 = (defpackage.ws1) r2
                kotlin.b.b(r13)     // Catch: java.lang.Throwable -> L78
                goto L91
            L1c:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r12)
                return r2
            L22:
                kotlin.b.b(r13)     // Catch: java.lang.Throwable -> L9f
                goto L9d
            L27:
                kotlin.b.b(r13)
                java.lang.Object r13 = r12.c
                ws1 r13 = (defpackage.ws1) r13
                java.util.List r1 = r12.d
                io.bidmachine.rendering.internal.event.b r5 = r12.g
                java.util.ArrayList r6 = new java.util.ArrayList
                r7 = 10
                int r7 = defpackage.dd1.o(r1, r7)
                r6.<init>(r7)
                java.util.Iterator r1 = r1.iterator()
            L41:
                boolean r7 = r1.hasNext()
                if (r7 == 0) goto L64
                java.lang.Object r7 = r1.next()
                x5c r7 = (defpackage.x5c) r7
                ws1 r8 = r5.d
                io.bidmachine.rendering.internal.d r9 = r5.e
                ns1 r9 = r9.b()
                kotlinx.coroutines.CoroutineStart r10 = kotlinx.coroutines.CoroutineStart.LAZY
                io.bidmachine.rendering.internal.event.b$b$b r11 = new io.bidmachine.rendering.internal.event.b$b$b
                r11.<init>(r7, r2)
                nc2 r7 = defpackage.ki1.f(r8, r9, r10, r11)
                r6.add(r7)
                goto L41
            L64:
                io.bidmachine.rendering.model.ExecutionMode r1 = r12.e
                int[] r2 = defpackage.n0c.a
                int r1 = r1.ordinal()
                r1 = r2[r1]
                if (r1 == r4) goto L94
                if (r1 == r3) goto L73
                goto L9f
            L73:
                java.util.Iterator r1 = r6.iterator()
                r2 = r13
            L78:
                boolean r13 = r1.hasNext()
                if (r13 == 0) goto L9f
                java.lang.Object r13 = r1.next()
                mc2 r13 = (defpackage.mc2) r13
                r12.c = r2     // Catch: java.lang.Throwable -> L78
                r12.a = r1     // Catch: java.lang.Throwable -> L78
                r12.b = r3     // Catch: java.lang.Throwable -> L78
                java.lang.Object r13 = r13.m(r12)     // Catch: java.lang.Throwable -> L78
                if (r13 != r0) goto L91
                goto L9c
            L91:
                kotlin.Unit r13 = (kotlin.Unit) r13     // Catch: java.lang.Throwable -> L78
                goto L78
            L94:
                r12.b = r4     // Catch: java.lang.Throwable -> L9f
                java.lang.Object r13 = defpackage.hya.l(r6, r12)     // Catch: java.lang.Throwable -> L9f
                if (r13 != r0) goto L9d
            L9c:
                return r0
            L9d:
                java.util.List r13 = (java.util.List) r13     // Catch: java.lang.Throwable -> L9f
            L9f:
                kotlin.jvm.functions.Function0 r12 = r12.f
                r12.invoke()
                kotlin.Unit r12 = kotlin.Unit.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.event.b.C0473b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends Lambda implements Function0 {
        final /* synthetic */ u5c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(u5c u5cVar) {
            super(0);
            this.a = u5cVar;
        }

        public final void a() {
            ((e1b) this.a).a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends Lambda implements Function0 {
        final /* synthetic */ u5c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(u5c u5cVar) {
            super(0);
            this.a = u5cVar;
        }

        public final void a() {
            ((e1b) this.a).a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class f extends Lambda implements Function0 {
        final /* synthetic */ u5c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(u5c u5cVar) {
            super(0);
            this.a = u5cVar;
        }

        public final void a() {
            ((e1b) this.a).a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class g extends Lambda implements Function0 {
        final /* synthetic */ u5c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(u5c u5cVar) {
            super(0);
            this.a = u5cVar;
        }

        public final void a() {
            ((e1b) this.a).a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class h extends Lambda implements Function0 {
        final /* synthetic */ u5c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(u5c u5cVar) {
            super(0);
            this.a = u5cVar;
        }

        public final void a() {
            ((e1b) this.a).a();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class i extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ EventType c;
        final /* synthetic */ Object d;
        final /* synthetic */ List e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(EventType eventType, Object obj, List list, Continuation continuation) {
            super(2, continuation);
            this.c = eventType;
            this.d = obj;
            this.e = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((i) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new i(this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            yc3 yc3Var;
            String string;
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            Map map = b.this.f;
            if (map == null || (yc3Var = (yc3) map.get(this.c)) == null) {
                return Unit.a;
            }
            List list = yc3Var.c;
            final String str = yc3Var.b;
            if (str == null || StringsKt.V(str)) {
                b.a(b.this, this.c, list, this.e);
            } else {
                io.bidmachine.rendering.internal.event.c cVar = b.this.c;
                EventType eventType = this.c;
                Object obj2 = this.d;
                String str2 = (obj2 == null || (string = obj2.toString()) == null) ? null : string;
                k16 k16Var = new k16(b.this, this.c, list, this.e);
                eventType.getClass();
                try {
                    EventTaskType eventTaskType = EventTaskType.RequestPermission;
                    if (StringsKt.V(str)) {
                        io.bidmachine.rendering.internal.event.c.k("request permission url", eventType, eventTaskType);
                        k16Var.invoke(null);
                    } else {
                        cVar.j(eventTaskType, eventType, new Function0() { // from class: io.bidmachine.rendering.internal.event.d$s
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final String invoke() {
                                return str;
                            }
                        });
                        cVar.a.j(cVar.b, eventType, str2, list, str, k16Var);
                    }
                } catch (Throwable th) {
                    mq5.h(th);
                    try {
                        k16Var.invoke(null);
                        Unit unit = Unit.a;
                    } catch (Throwable unused) {
                    }
                }
            }
            return Unit.a;
        }
    }

    public b(String str, zyb zybVar, io.bidmachine.rendering.internal.event.c cVar, b1c b1cVar, io.bidmachine.rendering.internal.d dVar, Map map) {
        str.getClass();
        zybVar.getClass();
        b1cVar.getClass();
        dVar.getClass();
        this.a = str;
        this.b = zybVar;
        this.c = cVar;
        this.d = b1cVar;
        this.e = dVar;
        this.f = map;
    }

    public static final void a(b bVar, EventType eventType, List list, List list2) {
        bVar.getClass();
        ExecutionMode executionMode = ExecutionMode.Sequence;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(bVar, (ed3) it.next(), eventType, list2, 0));
        }
        bVar.c(executionMode, arrayList, d.a);
    }

    public final void b(EventType eventType, Object obj, List list) {
        eventType.getClass();
        ki1.C(this.d, this.e.a(), null, new i(eventType, obj, list, null), 2);
    }

    public final void c(ExecutionMode executionMode, List list, Function0 function0) {
        ki1.C(this.d, this.e.b(), null, new C0473b(list, executionMode, function0, this, null), 2);
    }

    public final void d(List list, ExecutionMode executionMode, EventType eventType, List list2, Function0 function0) {
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(this, eventType, (fd3) it.next(), list2));
        }
        c(executionMode, arrayList, function0);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends Lambda implements Function0 {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }

        public final void a() {
        }
    }
}

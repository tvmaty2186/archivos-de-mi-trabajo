package io.bidmachine.analytics.internal.r;

import android.content.Context;
import defpackage.abc;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.px8;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.y02;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.p008g.h;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends io.bidmachine.analytics.internal.p009h.d {
    private final Lazy d = kotlin.a.b(d.a);
    private xh5 e;
    private C0450a f;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.r.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0450a {
        private final long a;
        private final List b;
        private final io.bidmachine.analytics.internal.p009h.c c;

        public C0450a(long j, List list, io.bidmachine.analytics.internal.p009h.c cVar) {
            this.a = j;
            this.b = list;
            this.c = cVar;
        }

        public final io.bidmachine.analytics.internal.p009h.c a() {
            return this.c;
        }

        public final long b() {
            return this.a;
        }

        public final List c() {
            return this.b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends SuspendLambda implements Function2 {
        Object a;
        Object b;
        Object c;
        int d;
        private /* synthetic */ Object e;
        final /* synthetic */ C0450a f;
        final /* synthetic */ a g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0450a c0450a, a aVar, Continuation continuation) {
            super(2, continuation);
            this.f = c0450a;
            this.g = aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            b bVar = new b(this.f, this.g, continuation);
            bVar.e = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0062  */
        /* JADX WARN: Code duplicated, block: B:19:0x0079  */
        /* JADX WARN: Code duplicated, block: B:22:0x0082  */
        /* JADX WARN: Code duplicated, block: B:25:0x0087  */
        /* JADX WARN: Code duplicated, block: B:26:0x008a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b6 -> B:11:0x003f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r10.d
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L37
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L17
                java.lang.Object r1 = r10.e
                ws1 r1 = (defpackage.ws1) r1
                kotlin.b.b(r11)
                goto L3f
            L17:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r10)
                return r4
            L1d:
                java.lang.Object r1 = r10.c
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r5 = r10.b
                java.util.Collection r5 = (java.util.Collection) r5
                java.lang.Object r6 = r10.a
                io.bidmachine.analytics.internal.r.a r6 = (io.bidmachine.analytics.internal.r.a) r6
                java.lang.Object r7 = r10.e
                ws1 r7 = (defpackage.ws1) r7
                kotlin.b.b(r11)
                kotlin.Result r11 = (kotlin.Result) r11
                java.lang.Object r11 = r11.getValue()
                goto L7c
            L37:
                kotlin.b.b(r11)
                java.lang.Object r11 = r10.e
                r1 = r11
                ws1 r1 = (defpackage.ws1) r1
            L3f:
                boolean r11 = defpackage.abc.C(r1)
                if (r11 == 0) goto Lb8
                io.bidmachine.analytics.internal.r.a$a r11 = r10.f
                java.util.List r11 = r11.c()
                io.bidmachine.analytics.internal.r.a r5 = r10.g
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r11 = r11.iterator()
                r9 = r1
                r1 = r11
                r11 = r9
                r9 = r6
                r6 = r5
                r5 = r9
            L5c:
                boolean r7 = r1.hasNext()
                if (r7 == 0) goto L8c
                java.lang.Object r7 = r1.next()
                io.bidmachine.analytics.ReaderConfig$Rule r7 = (io.bidmachine.analytics.ReaderConfig.Rule) r7
                r10.e = r11
                r10.a = r6
                r10.b = r5
                r10.c = r1
                r10.d = r3
                java.lang.Object r7 = io.bidmachine.analytics.internal.r.a.a(r6, r7, r10)
                if (r7 != r0) goto L79
                goto Lb5
            L79:
                r9 = r7
                r7 = r11
                r11 = r9
            L7c:
                boolean r8 = kotlin.Result.m812isFailureimpl(r11)
                if (r8 == 0) goto L83
                r11 = r4
            L83:
                io.bidmachine.analytics.internal.h.c$a r11 = (io.bidmachine.analytics.internal.h.c.a) r11
                if (r11 == 0) goto L8a
                r5.add(r11)
            L8a:
                r11 = r7
                goto L5c
            L8c:
                java.util.List r5 = (java.util.List) r5
                io.bidmachine.analytics.internal.r.a r1 = r10.g
                boolean r1 = r1.c()
                if (r1 == 0) goto L9f
                io.bidmachine.analytics.internal.r.a$a r1 = r10.f
                io.bidmachine.analytics.internal.h.c r1 = r1.a()
                r1.a(r5)
            L9f:
                io.bidmachine.analytics.internal.r.a$a r1 = r10.f
                long r5 = r1.b()
                r10.e = r11
                r10.a = r4
                r10.b = r4
                r10.c = r4
                r10.d = r2
                java.lang.Object r1 = defpackage.l8c.e(r5, r10)
                if (r1 != r0) goto Lb6
            Lb5:
                return r0
            Lb6:
                r1 = r11
                goto L3f
            Lb8:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.r.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends ContinuationImpl {
        Object a;
        Object b;
        /* synthetic */ Object c;
        int e;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            Object objB = a.this.b(null, this);
            return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Result.m805boximpl(objB);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function0 {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ws1 invoke() {
            return abc.b(f.plus(rv.b(), io.bidmachine.analytics.internal.I.f.g.a().c()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ReaderConfig.Rule rule, Continuation continuation) throws Throwable {
        c cVar;
        Object objH;
        h.a aVar;
        String strA;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.e = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cVar.e;
        try {
            if (i3 == 0) {
                kotlin.b.b(objA);
                px8 px8Var = Result.Companion;
                cVar.a = this;
                cVar.b = rule;
                cVar.e = 1;
                objA = a(rule, cVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rule = (ReaderConfig.Rule) cVar.b;
                this = (a) cVar.a;
                kotlin.b.b(objA);
            }
            objH = Result.m806constructorimpl((String) objA);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        ReaderConfig.Rule rule2 = rule;
        String str = (String) (Result.m812isFailureimpl(objH) ? null : objH);
        if (str != null) {
            return Result.m806constructorimpl(new io.bidmachine.analytics.internal.h.c.a(rule2, str, null, 4, null));
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl instanceof CancellationException) {
            throw thM809exceptionOrNullimpl;
        }
        if (thM809exceptionOrNullimpl instanceof FileNotFoundException) {
            aVar = h.a.READER_NO_CONTENT;
        } else if (thM809exceptionOrNullimpl instanceof SecurityException) {
            aVar = h.a.READER_NO_ACCESS;
        } else {
            aVar = thM809exceptionOrNullimpl instanceof IllegalStateException ? h.a.READER_BAD_CONTENT : h.a.READER_INVALID;
        }
        if (thM809exceptionOrNullimpl == null || (strA = g.a(thM809exceptionOrNullimpl)) == null) {
            strA = "";
        }
        return Result.m806constructorimpl(new io.bidmachine.analytics.internal.h.c.a(rule2, null, new h(this.a(), aVar, strA), 2, null));
    }

    public abstract Object a(ReaderConfig.Rule rule, Continuation continuation);

    public boolean c() {
        return true;
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void e(Context context) {
        xh5 xh5Var = this.e;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void f(Context context) {
        xh5 xh5Var = this.e;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        C0450a c0450a = this.f;
        if (c0450a == null) {
            return;
        }
        this.e = ki1.C(b(), null, null, new b(c0450a, this, null), 3);
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(C0450a c0450a) {
        this.f = c0450a;
    }

    public final ws1 b() {
        return (ws1) this.d.getValue();
    }
}

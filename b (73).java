package io.bidmachine.analytics.internal.t;

import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.px8;
import defpackage.ws1;
import defpackage.xh5;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    private final e a;
    private final f b;
    private final ws1 c;
    private xh5 d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface a {
        b a();
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.t.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0453b extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0453b(String str, Continuation continuation) {
            super(2, continuation);
            this.d = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((C0453b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C0453b c0453b = b.this.new C0453b(this.d, continuation);
            c0453b.b = obj;
            return c0453b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            Unit unit = null;
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            f fVar = b.this.b;
            b bVar = b.this;
            String str = this.d;
            synchronized (fVar) {
                try {
                    px8 px8Var = Result.Companion;
                    InputStream inputStreamA = bVar.b.a(StringsKt__StringsKt.split$default(io.bidmachine.analytics.internal.I.g.b(str), new String[]{" "}, false, 0, 6, null));
                    BufferedReader bufferedReader = inputStreamA != null ? new BufferedReader(new InputStreamReader(inputStreamA, Charsets.UTF_8), 8192) : null;
                    if (bufferedReader != null) {
                        try {
                            bVar.a(str, ki1.D(bufferedReader));
                            Unit unit2 = Unit.a;
                            bufferedReader.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                l8c.b(bufferedReader, th);
                                throw th2;
                            }
                        }
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                        unit = Unit.a;
                    }
                    Result.m806constructorimpl(unit);
                } catch (Throwable th3) {
                    px8 px8Var2 = Result.Companion;
                    Result.m806constructorimpl(new Result.Failure(th3));
                }
            }
            return Unit.a;
        }
    }

    public b(e eVar, f fVar, ws1 ws1Var) {
        this.a = eVar;
        this.b = fVar;
        this.c = ws1Var;
    }

    private final boolean b() {
        xh5 xh5Var = this.d;
        return xh5Var != null && xh5Var.isActive();
    }

    public final void a() {
        xh5 xh5Var = this.d;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        this.d = null;
        synchronized (this.b) {
            try {
                px8 px8Var = Result.Companion;
                this.b.a();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th));
            }
        }
    }

    public final void a(String str) {
        xh5 xh5Var = this.d;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        this.d = ki1.C(this.c, null, null, new C0453b(str, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, Sequence sequence) {
        Iterator it = sequence.iterator();
        while (b() && it.hasNext()) {
            this.a.a(str, (String) it.next());
        }
    }
}

package io.bidmachine.rendering.internal.meanbackground;

import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f {
    public final io.bidmachine.util.log.a a;

    public f(io.bidmachine.util.log.a aVar) {
        aVar.getClass();
        this.a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(final String str, Function1 function1, ContinuationImpl continuationImpl) {
        l$b l_b;
        final long jCurrentTimeMillis;
        if (continuationImpl instanceof l$b) {
            l_b = (l$b) continuationImpl;
            int i2 = l_b.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l_b.f = i2 - Integer.MIN_VALUE;
            } else {
                l_b = new l$b(this, continuationImpl);
            }
        } else {
            l_b = new l$b(this, continuationImpl);
        }
        Object objInvoke = l_b.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = l_b.f;
        if (i3 == 0) {
            kotlin.b.b(objInvoke);
            jCurrentTimeMillis = System.currentTimeMillis();
            l_b.a = this;
            l_b.b = str;
            l_b.c = jCurrentTimeMillis;
            l_b.f = 1;
            objInvoke = function1.invoke(l_b);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j = l_b.c;
            String str2 = (String) l_b.b;
            f fVar = (f) l_b.a;
            kotlin.b.b(objInvoke);
            jCurrentTimeMillis = j;
            str = str2;
            this = fVar;
        }
        this.a.a("MeanPerformanceMeasurer", new Function0() { // from class: io.bidmachine.rendering.internal.meanbackground.l$c
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" took ");
                return jl5.g(System.currentTimeMillis() - jCurrentTimeMillis, " ms", sb);
            }
        });
        return objInvoke;
    }
}

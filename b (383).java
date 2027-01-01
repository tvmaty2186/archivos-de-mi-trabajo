package com.crazymaple.apm.runtime;

import com.crazymaple.apm.SpanResult;
import defpackage.js;
import defpackage.js1;
import defpackage.lk6;
import defpackage.px8;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements lk6 {
    public final long a;
    public final Map b;
    public final Function0 c;
    public final js d;
    public final long e;
    public final AtomicBoolean f;

    public b(Map map, js jsVar) {
        TrackedMethodSpan$1 trackedMethodSpan$1 = TrackedMethodSpan$1.INSTANCE;
        trackedMethodSpan$1.getClass();
        this.a = 2000L;
        this.b = map;
        this.c = trackedMethodSpan$1;
        this.d = jsVar;
        this.e = ((Number) trackedMethodSpan$1.invoke()).longValue();
        this.f = new AtomicBoolean(false);
    }

    @Override // defpackage.lk6
    public final void a(SpanResult spanResult, Map map) {
        spanResult.getClass();
        if (this.f.compareAndSet(false, true)) {
            long jLongValue = ((Number) this.c.invoke()).longValue();
            long j = this.e;
            long j2 = jLongValue - j;
            if (j2 < 0) {
                j2 = 0;
            }
            if (j2 < this.a) {
                return;
            }
            try {
                px8 px8Var = Result.Companion;
                this.d.invoke(Long.valueOf(j), Long.valueOf(jLongValue), Long.valueOf(j2), spanResult, kotlin.collections.b.k(this.b, map));
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }
}

package io.bidmachine.internal;

import android.content.Context;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.en4;
import defpackage.fh5;
import defpackage.js1;
import defpackage.px8;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends Thread {
    public final long a;
    public final Function0 b;
    public final Function1 c;
    public final Function1 d;
    public volatile long e;
    public volatile int f;
    public volatile WeakReference g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public fh5 f3193h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(long j) {
        super("bm:s:0:" + j);
        K$a k$a = new Function0() { // from class: io.bidmachine.internal.K$a
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Long invoke() {
                return Long.valueOf(System.currentTimeMillis());
            }
        };
        K$b k$b = new Function1() { // from class: io.bidmachine.internal.K$b
            public final void a(long j2) throws InterruptedException {
                Thread.sleep(j2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InterruptedException {
                a(((Number) obj).longValue());
                return Unit.a;
            }
        };
        K$c k$c = new Function1() { // from class: io.bidmachine.internal.K$c
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final fh5 invoke(Context context) {
                context.getClass();
                return new fh5(context);
            }
        };
        k$a.getClass();
        k$b.getClass();
        k$c.getClass();
        this.a = j;
        this.b = k$a;
        this.c = k$b;
        this.d = k$c;
    }

    public final String a() {
        long jLongValue = ((Number) this.b.invoke()).longValue();
        return "bm:s:" + this.f + ':' + this.a + ':' + (this.e < this.a ? "" : String.valueOf(this.e - this.a)) + ':' + (jLongValue - this.a);
    }

    public final void c(int i2) {
        if (i2 < this.f) {
            return;
        }
        if (i2 != 2) {
            this.f = i2;
            return;
        }
        this.e = ((Number) this.b.invoke()).longValue();
        this.f = i2;
        try {
            interrupt();
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }

    public final void d() {
        fh5 fh5Var;
        Context context;
        try {
            setName(a());
        } catch (Throwable unused) {
        }
        try {
            px8 px8Var = Result.Companion;
            WeakReference weakReference = this.g;
            if (weakReference == null || (context = (Context) weakReference.get()) == null) {
                fh5Var = null;
            } else {
                fh5Var = this.f3193h;
                if (fh5Var == null) {
                    fh5Var = (fh5) this.d.invoke(context);
                    this.f3193h = fh5Var;
                }
            }
            if (fh5Var != null) {
                long jLongValue = this.e;
                if (jLongValue == 0) {
                    jLongValue = ((Number) this.b.invoke()).longValue();
                }
                long j = this.a;
                fh5Var.a(new en4(j, jLongValue - j, jLongValue != 0));
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (this.f < 2) {
            d();
            try {
                this.c.invoke(200L);
            } catch (InterruptedException unused) {
                if (this.f == 2) {
                    d();
                    this.c.invoke(Long.valueOf(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS));
                    Unit unit = Unit.a;
                }
            }
        }
        d();
        try {
            this.c.invoke(Long.valueOf(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS));
            Unit unit2 = Unit.a;
        } catch (Throwable unused2) {
        }
    }
}

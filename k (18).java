package io.bidmachine.internal;

import defpackage.d5c;
import defpackage.f7c;
import defpackage.v6c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k {
    public final w$b a;
    public final w$b b;
    public final w$b c;
    public final w$b d;
    public final w$b e;

    public k(w$b w_b, w$b w_b2, w$b w_b3, w$b w_b4, w$b w_b5) {
        w_b.getClass();
        w_b2.getClass();
        w_b3.getClass();
        w_b4.getClass();
        w_b5.getClass();
        this.a = w_b;
        this.b = w_b2;
        this.c = w_b3;
        this.d = w_b4;
        this.e = w_b5;
    }

    public static void a(w$b w_b, Function0 function0, Function0 function1, Function0 function2) {
        int i2 = f7c.a[w_b.ordinal()];
        if (i2 == 1) {
            function0.invoke();
        } else if (i2 == 2) {
            function1.invoke();
        } else {
            if (i2 != 3) {
                return;
            }
            function2.invoke();
        }
    }

    public static void b(k kVar, Function0 function0, Function0 function1) {
        w$l w_l = new Function0() { // from class: io.bidmachine.internal.w$l
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }

            public final void a() {
            }
        };
        kVar.getClass();
        w_l.getClass();
        a(kVar.a, function0, function1, w_l);
    }

    public final void c(final Runnable runnable, final Runnable runnable2, final Runnable runnable3) {
        a(this.a, new Function0() { // from class: io.bidmachine.internal.w$m
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                runnable.run();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, new Function0() { // from class: io.bidmachine.internal.w$n
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                runnable2.run();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, new Function0() { // from class: io.bidmachine.internal.w$o
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                runnable3.run();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        });
    }

    public final void d(final d5c d5cVar, final v6c v6cVar) {
        a(this.d, new Function0() { // from class: io.bidmachine.internal.w$f
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                d5cVar.run();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, new Function0() { // from class: io.bidmachine.internal.w$g
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final void a() {
                v6cVar.run();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }, w$e.a);
    }

    public final void e(Function0 function0, Function0 function1) {
        a(this.d, function0, function1, w$e.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a == kVar.a && this.b == kVar.b && this.c == kVar.c && this.d == kVar.d && this.e == kVar.e;
    }

    public final void f(Function0 function0, Function0 function1) {
        a(this.b, function0, function1, new Function0() { // from class: io.bidmachine.internal.w$h
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }

            public final void a() {
            }
        });
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PrivacyGroupRestrictions(sensitiveId=" + this.a + ", network=" + this.b + ", preciseLocation=" + this.c + ", deviceFingerprint=" + this.d + ", demographics=" + this.e + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ k(w$b w_b, w$b w_b2, w$b w_b3, int i2) {
        w$b w_b4 = w$b.SUPPRESS;
        this(w_b4, (i2 & 2) != 0 ? w_b4 : w_b, (i2 & 4) != 0 ? w_b4 : w_b2, (i2 & 8) != 0 ? w_b4 : w_b3, w_b4);
    }
}

package io.bidmachine.rendering.internal;

import defpackage.b46;
import defpackage.ns1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f3246i = new d(new Function0() { // from class: io.bidmachine.rendering.internal.j$a
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ns1 invoke() {
            pa2 pa2Var = ow2.a;
            return b46.a;
        }
    }, new Function0() { // from class: io.bidmachine.rendering.internal.j$b
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ns1 invoke() {
            pa2 pa2Var = ow2.a;
            return b46.a.e;
        }
    }, new Function0() { // from class: io.bidmachine.rendering.internal.j$c
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ns1 invoke() {
            pa2 pa2Var = ow2.a;
            return u82.b;
        }
    }, new Function0() { // from class: io.bidmachine.rendering.internal.j$d
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ns1 invoke() {
            return ow2.a;
        }
    });
    public final Function0 a;
    public final Function0 b;
    public final Function0 c;
    public final Function0 d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3247h;

    public d(Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        this.a = function0;
        this.b = function1;
        this.c = function2;
        this.d = function3;
        this.e = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.j$h
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ns1 invoke() {
                return (ns1) this.a.a.invoke();
            }
        });
        this.f = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.j$i
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ns1 invoke() {
                return (ns1) this.a.b.invoke();
            }
        });
        this.g = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.j$g
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ns1 invoke() {
                return (ns1) this.a.c.invoke();
            }
        });
        this.f3247h = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.internal.j$f
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ns1 invoke() {
                return (ns1) this.a.d.invoke();
            }
        });
    }

    public final ns1 a() {
        return (ns1) this.f3247h.getValue();
    }

    public final ns1 b() {
        return (ns1) this.g.getValue();
    }
}

package io.bidmachine.util;

import defpackage.b46;
import defpackage.ns1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public static final b g = new b(new Function0<ns1>() { // from class: io.bidmachine.util.SdkDispatchers$Companion$default$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ns1 invoke() {
            pa2 pa2Var = ow2.a;
            return b46.a;
        }
    }, new Function0<ns1>() { // from class: io.bidmachine.util.SdkDispatchers$Companion$default$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ns1 invoke() {
            pa2 pa2Var = ow2.a;
            return u82.b;
        }
    }, new Function0<ns1>() { // from class: io.bidmachine.util.SdkDispatchers$Companion$default$3
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ns1 invoke() {
            return ow2.a;
        }
    });
    public final Function0 a;
    public final Function0 b;
    public final Function0 c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public b(Function0 function0, Function0 function1, Function0 function2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.a = function0;
        this.b = function1;
        this.c = function2;
        this.d = kotlin.a.b(new Function0<ns1>() { // from class: io.bidmachine.util.SdkDispatchers$main$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ns1 invoke() {
                return (ns1) this.this$0.a.invoke();
            }
        });
        this.e = kotlin.a.b(new Function0<ns1>() { // from class: io.bidmachine.util.SdkDispatchers$io$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ns1 invoke() {
                return (ns1) this.this$0.b.invoke();
            }
        });
        this.f = kotlin.a.b(new Function0<ns1>() { // from class: io.bidmachine.util.SdkDispatchers$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ns1 invoke() {
                return (ns1) this.this$0.c.invoke();
            }
        });
    }

    public final ns1 a() {
        return (ns1) this.e.getValue();
    }

    public final ns1 b() {
        return (ns1) this.d.getValue();
    }
}

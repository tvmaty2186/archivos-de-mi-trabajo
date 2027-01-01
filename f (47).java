package androidx.compose.ui.semantics;

import defpackage.ta9;
import defpackage.za9;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public final String a;
    public final Function2 b;

    public f(String str, Function2 function2) {
        function2.getClass();
        this.a = str;
        this.b = function2;
    }

    public final void a(za9 za9Var, KProperty kProperty, Object obj) {
        za9Var.getClass();
        kProperty.getClass();
        ((ta9) za9Var).a.put(this, obj);
    }

    public final String toString() {
        return "SemanticsPropertyKey: " + this.a;
    }

    public /* synthetic */ f(String str) {
        this(str, SemanticsPropertyKey$1.INSTANCE);
    }
}

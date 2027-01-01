package androidx.compose.ui;

import defpackage.am6;
import defpackage.bm6;
import defpackage.ij6;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements bm6 {
    public final bm6 a;
    public final bm6 b;

    public a(bm6 bm6Var, bm6 bm6Var2) {
        bm6Var2.getClass();
        this.a = bm6Var;
        this.b = bm6Var2;
    }

    @Override // defpackage.bm6
    public final Object a(Object obj, Function2 function2) {
        function2.getClass();
        return this.b.a(this.a.a(obj, function2), function2);
    }

    @Override // defpackage.bm6
    public final boolean b(Function1 function1) {
        function1.getClass();
        return this.a.b(function1) && this.b.b(function1);
    }

    @Override // defpackage.bm6
    public final Object d(Object obj, Function2 function2) {
        return this.a.d(this.b.d(obj, function2), function2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && Intrinsics.b(this.b, aVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return ij6.i(']', (String) a("", new Function2<String, am6, String>() { // from class: androidx.compose.ui.CombinedModifier$toString$1
            @Override // kotlin.jvm.functions.Function2
            @NotNull
            public final String invoke(@NotNull String str, @NotNull am6 am6Var) {
                str.getClass();
                am6Var.getClass();
                if (str.length() == 0) {
                    return am6Var.toString();
                }
                return str + ", " + am6Var;
            }
        }), new StringBuilder("["));
    }
}

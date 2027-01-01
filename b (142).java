package androidx.compose.runtime.saveable;

import defpackage.c59;
import defpackage.ck6;
import defpackage.ee6;
import defpackage.ep9;
import defpackage.gx8;
import defpackage.rl7;
import defpackage.s57;
import defpackage.s62;
import defpackage.sr8;
import defpackage.t59;
import defpackage.u59;
import defpackage.zg0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements u59, sr8 {
    public t59 a;
    public c59 b;
    public String c;
    public Object d;
    public Object[] e;
    public rl7 f;
    public final Function0 g = new Function0<Object>() { // from class: androidx.compose.runtime.saveable.SaveableHolder$valueProvider$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final Object invoke() {
            b bVar = this.this$0;
            t59 t59Var = bVar.a;
            Object obj = bVar.d;
            if (obj != null) {
                return ((Function2) ((ee6) t59Var).b).invoke(bVar, obj);
            }
            zg0.p("Value should be initialized");
            return null;
        }
    };

    public b(t59 t59Var, c59 c59Var, String str, Object obj, Object[] objArr) {
        this.a = t59Var;
        this.b = c59Var;
        this.c = str;
        this.d = obj;
        this.e = objArr;
    }

    @Override // defpackage.sr8
    public final void a() {
        b();
    }

    public final void b() {
        String strA;
        c59 c59Var = this.b;
        if (this.f != null) {
            gx8.l("entry(", this.f, ") is not null");
            return;
        }
        if (c59Var != null) {
            Function0 function0 = this.g;
            Object objInvoke = function0.invoke();
            if (objInvoke == null || c59Var.b(objInvoke)) {
                this.f = c59Var.a(this.c, function0);
                return;
            }
            if (objInvoke instanceof ep9) {
                ep9 ep9Var = (ep9) objInvoke;
                if (ep9Var.getPolicy() == s62.c || ep9Var.getPolicy() == ck6.e || ep9Var.getPolicy() == s57.d) {
                    strA = "MutableState containing " + ep9Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strA = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strA = a.a(objInvoke);
            }
            throw new IllegalArgumentException(strA);
        }
    }

    @Override // defpackage.sr8
    public final void c() {
        rl7 rl7Var = this.f;
        if (rl7Var != null) {
            rl7Var.i0();
        }
    }

    @Override // defpackage.sr8
    public final void d() {
        rl7 rl7Var = this.f;
        if (rl7Var != null) {
            rl7Var.i0();
        }
    }
}

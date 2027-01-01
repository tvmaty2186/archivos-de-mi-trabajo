package defpackage;

import com.newleaf.app.android.victor.util.f;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w69 implements e92 {
    public final ds5 a;
    public final Function1 b;
    public v69 c;
    public final k17 d;

    public w69(ds5 ds5Var, Function1 function1) {
        ds5Var.getClass();
        this.a = ds5Var;
        this.b = function1;
        this.d = new k17(this, 11);
        ds5Var.getLifecycle().a(this);
    }

    @Override // defpackage.e92
    public final void onStart(ds5 ds5Var) {
        ds5Var.getClass();
        mr6 mr6Var = f.a;
        f.a.observe(ds5Var, this.d);
    }

    @Override // defpackage.e92
    public final void onStop(ds5 ds5Var) {
        ds5Var.getClass();
        f.a.removeObserver(this.d);
    }
}

package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vw2 implements rm9 {
    public final Context a;

    public vw2(Context context) {
        this.a = context;
    }

    @Override // defpackage.rm9
    public final Object c(Continuation continuation) {
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        tn2 tn2Var = new tn2(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new jm9(tn2Var, tn2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vw2) {
            return Intrinsics.b(this.a, ((vw2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

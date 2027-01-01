package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tab extends vab {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f4187i;

    public tab(dk8 dk8Var, Method method, double d) {
        super(dk8Var, "number", method);
        this.f4187i = d;
    }

    @Override // defpackage.vab
    public final Object a(Context context, Object obj) {
        return Double.valueOf(obj == null ? this.f4187i : ((Double) obj).doubleValue());
    }

    public tab(ek8 ek8Var, Method method, int i2, double d) {
        super(ek8Var, "number", method, i2);
        this.f4187i = d;
    }
}

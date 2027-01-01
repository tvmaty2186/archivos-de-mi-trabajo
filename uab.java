package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class uab extends vab {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4276i;

    public uab(dk8 dk8Var, Method method, float f) {
        super(dk8Var, "number", method);
        this.f4276i = f;
    }

    @Override // defpackage.vab
    public final Object a(Context context, Object obj) {
        return Float.valueOf(obj == null ? this.f4276i : ((Double) obj).floatValue());
    }

    public uab(ek8 ek8Var, Method method, int i2, float f) {
        super(ek8Var, "number", method, i2);
        this.f4276i = f;
    }
}

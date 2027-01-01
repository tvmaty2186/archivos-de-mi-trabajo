package defpackage;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rab extends vab {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4027i;

    public rab(dk8 dk8Var, Method method, boolean z) {
        super(dk8Var, "boolean", method);
        this.f4027i = z;
    }

    @Override // defpackage.vab
    public final Object a(Context context, Object obj) {
        return obj == null ? this.f4027i : ((Boolean) obj).booleanValue() ? Boolean.TRUE : Boolean.FALSE;
    }
}

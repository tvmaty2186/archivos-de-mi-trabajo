package defpackage;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle$State;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xh3 extends mr6 {
    public static final int START_VERSION = -1;

    @Override // defpackage.vv5
    public int getVersion() {
        return super.getVersion();
    }

    @Override // defpackage.vv5
    public void observe(@NonNull ds5 ds5Var, @NonNull jc7 jc7Var) {
        if (ds5Var.getLifecycle().b() == Lifecycle$State.DESTROYED) {
            return;
        }
        try {
            wh3 wh3Var = new wh3(this, ds5Var, jc7Var);
            Field declaredField = vv5.class.getDeclaredField("mObservers");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Method declaredMethod = obj.getClass().getDeclaredMethod("putIfAbsent", Object.class, Object.class);
            declaredMethod.setAccessible(true);
            tv5 tv5Var = (tv5) declaredMethod.invoke(obj, jc7Var, wh3Var);
            if (tv5Var != null && !tv5Var.c(ds5Var)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
            if (tv5Var != null) {
                return;
            }
            ds5Var.getLifecycle().a(wh3Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Lifecycle$State observerActiveLevel() {
        return Lifecycle$State.CREATED;
    }
}

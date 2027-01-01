package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kx5 {
    public static final pb8 a;

    static {
        Object objH;
        pb8 pb8Var;
        try {
            px8 px8Var = Result.Companion;
            ClassLoader classLoader = ds5.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof pb8) {
                        pb8Var = (pb8) objInvoke;
                        break;
                    }
                } else if (!(annotations[i2] instanceof ff2)) {
                    i2++;
                }
                pb8Var = null;
                break;
            }
            objH = Result.m806constructorimpl(pb8Var);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        pb8 aw9Var = (pb8) (Result.m812isFailureimpl(objH) ? null : objH);
        if (aw9Var == null) {
            aw9Var = new aw9(new jx5(0));
        }
        a = aw9Var;
    }
}

package defpackage;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class s59 {
    public static final List a = cd1.i(Application.class, e59.class);
    public static final List b = a.b(e59.class);

    public static final Constructor a(Class cls, List list) {
        list.getClass();
        f1 f1VarM = mq5.M(cls.getConstructors());
        while (f1VarM.hasNext()) {
            Constructor constructor = (Constructor) f1VarM.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listN = oz.N(parameterTypes);
            if (list.equals(listN)) {
                return constructor;
            }
            if (list.size() == listN.size() && listN.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final xab b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (xab) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            x7c.o(ij6.m(cls, "Failed to access "), e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            x7c.o(ij6.m(cls, "An exception happened in constructor of "), e3.getCause());
            return null;
        }
    }
}

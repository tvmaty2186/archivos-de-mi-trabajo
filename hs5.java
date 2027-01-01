package defpackage;

import androidx.lifecycle.LifecycleObserver;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.collections.a;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hs5 {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static void a(Constructor constructor, LifecycleObserver lifecycleObserver) {
        try {
            Object objNewInstance = constructor.newInstance(lifecycleObserver);
            objNewInstance.getClass();
            jl5.r(objNewInstance);
            throw null;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x0104 A[EDGE_INSN: B:60:0x0104->B:34:0x0096 BREAK  A[LOOP:0: B:47:0x00d0->B:69:0x00d0]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0102 A[SYNTHETIC] */
    public static int b(Class cls) {
        Constructor<?> declaredConstructor;
        f1 f1VarM;
        Class cls2;
        HashMap map = a;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i2 = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r4 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r4 != null ? r4.getName() : "";
                name.getClass();
                if (name.length() != 0) {
                    canonicalName.getClass();
                    canonicalName = canonicalName.substring(name.length() + 1);
                }
                canonicalName.getClass();
                String strConcat = d.u(canonicalName, ".", "_", false).concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    strConcat = name + '.' + strConcat;
                }
                declaredConstructor = Class.forName(strConcat).getDeclaredConstructor(cls);
                if (!declaredConstructor.isAccessible()) {
                    declaredConstructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                declaredConstructor = null;
            } catch (NoSuchMethodException e) {
                kd4.k(e);
                return 0;
            }
            HashMap map2 = b;
            if (declaredConstructor == null) {
                if (!i81.c.b(cls)) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && LifecycleObserver.class.isAssignableFrom(superclass)) {
                        superclass.getClass();
                        if (b(superclass) != 1) {
                            Object obj = map2.get(superclass);
                            obj.getClass();
                            arrayList = new ArrayList((Collection) obj);
                            f1VarM = mq5.M(cls.getInterfaces());
                            while (true) {
                                if (f1VarM.hasNext()) {
                                    if (arrayList != null) {
                                        map2.put(cls, arrayList);
                                        break;
                                    }
                                } else {
                                    cls2 = (Class) f1VarM.next();
                                    if (cls2 == null) {
                                    }
                                }
                            }
                        }
                    } else {
                        f1VarM = mq5.M(cls.getInterfaces());
                        while (true) {
                            if (f1VarM.hasNext()) {
                                if (arrayList != null) {
                                    map2.put(cls, arrayList);
                                    break;
                                }
                            } else {
                                cls2 = (Class) f1VarM.next();
                                if (cls2 == null && LifecycleObserver.class.isAssignableFrom(cls2)) {
                                    cls2.getClass();
                                    if (b(cls2) != 1) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        Object obj2 = map2.get(cls2);
                                        obj2.getClass();
                                        arrayList.addAll((Collection) obj2);
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                map2.put(cls, a.b(declaredConstructor));
            }
            i2 = 2;
        }
        map.put(cls, Integer.valueOf(i2));
        return i2;
    }
}

package defpackage;

import android.view.View;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManager;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class wab {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static vab a(dk8 dk8Var, Method method, Class cls) {
        String str = "mixed";
        if (cls == Dynamic.class) {
            return new qab(dk8Var, str, method, 4);
        }
        if (cls == Boolean.TYPE) {
            return new rab(dk8Var, method, dk8Var.defaultBoolean());
        }
        int i2 = 1;
        int i3 = 0;
        if (cls == Integer.TYPE) {
            return "Color".equals(dk8Var.customType()) ? new sab(dk8Var, method, dk8Var.defaultInt(), 0) : new sab(dk8Var, method, dk8Var.defaultInt(), 1);
        }
        if (cls == Float.TYPE) {
            return new uab(dk8Var, method, dk8Var.defaultFloat());
        }
        if (cls == Double.TYPE) {
            return new tab(dk8Var, method, dk8Var.defaultDouble());
        }
        if (cls == String.class) {
            return new qab(dk8Var, "String", method, 6);
        }
        if (cls == Boolean.class) {
            return new qab(dk8Var, "boolean", method, i2);
        }
        if (cls == Integer.class) {
            return "Color".equals(dk8Var.customType()) ? new qab(dk8Var, str, method, 2) : new qab(dk8Var, "number", method, 3);
        }
        if (cls == ReadableArray.class) {
            return new qab(dk8Var, "Array", method, i3);
        }
        if (cls == ReadableMap.class) {
            return new qab(dk8Var, "Map", method, 5);
        }
        StringBuilder sb = new StringBuilder("Unrecognized type: ");
        sb.append(cls);
        String name = method.getDeclaringClass().getName();
        String name2 = method.getName();
        sb.append(" for method: ");
        sb.append(name);
        sb.append(SubSlotAdStatusManager.SPLIT_S);
        sb.append(name2);
        throw new RuntimeException(sb.toString());
    }

    public static void b(ek8 ek8Var, Method method, Class cls, HashMap map) {
        String[] strArrNames = ek8Var.names();
        String str = "mixed";
        if (cls == Dynamic.class) {
            for (int i2 = 0; i2 < strArrNames.length; i2++) {
                map.put(strArrNames[i2], new qab(ek8Var, str, method, i2, 4));
            }
            return;
        }
        String str2 = "Color";
        if (cls == Integer.TYPE) {
            for (int i3 = 0; i3 < strArrNames.length; i3++) {
                if ("Color".equals(ek8Var.customType())) {
                    map.put(strArrNames[i3], new sab(ek8Var, method, i3, ek8Var.defaultInt(), 0));
                } else {
                    map.put(strArrNames[i3], new sab(ek8Var, method, i3, ek8Var.defaultInt(), 1));
                }
            }
            return;
        }
        if (cls == Float.TYPE) {
            for (int i4 = 0; i4 < strArrNames.length; i4++) {
                map.put(strArrNames[i4], new uab(ek8Var, method, i4, ek8Var.defaultFloat()));
            }
            return;
        }
        if (cls == Double.TYPE) {
            for (int i5 = 0; i5 < strArrNames.length; i5++) {
                map.put(strArrNames[i5], new tab(ek8Var, method, i5, ek8Var.defaultDouble()));
            }
            return;
        }
        if (cls == Integer.class) {
            int i6 = 0;
            while (i6 < strArrNames.length) {
                if (str2.equals(ek8Var.customType())) {
                    map.put(strArrNames[i6], new qab(ek8Var, str, method, i6, 2));
                } else {
                    map.put(strArrNames[i6], new qab(ek8Var, "number", method, i6, 3));
                }
                i6++;
                str2 = str2;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("Unrecognized type: ");
        sb.append(cls);
        String name = method.getDeclaringClass().getName();
        String name2 = method.getName();
        sb.append(" for method: ");
        sb.append(name);
        sb.append(SubSlotAdStatusManager.SPLIT_S);
        sb.append(name2);
        throw new RuntimeException(sb.toString());
    }

    public static Map c(Class cls) {
        if (cls != null) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (cls2 != yk8.class) {
                }
            }
            HashMap map = a;
            Map map2 = (Map) map.get(cls);
            if (map2 != null) {
                return map2;
            }
            HashMap map3 = new HashMap(c(cls.getSuperclass()));
            for (Method method : cls.getDeclaredMethods()) {
                dk8 dk8Var = (dk8) method.getAnnotation(dk8.class);
                if (dk8Var != null) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length != 1) {
                        my5.j("Wrong number of args for prop setter: ", cls.getName(), SubSlotAdStatusManager.SPLIT_S, method.getName());
                        return null;
                    }
                    map3.put(dk8Var.name(), a(dk8Var, method, parameterTypes[0]));
                }
                ek8 ek8Var = (ek8) method.getAnnotation(ek8.class);
                if (ek8Var != null) {
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes2.length != 2) {
                        my5.j("Wrong number of args for group prop setter: ", cls.getName(), SubSlotAdStatusManager.SPLIT_S, method.getName());
                        return null;
                    }
                    if (parameterTypes2[0] != Integer.TYPE) {
                        my5.j("Second argument should be property index: ", cls.getName(), SubSlotAdStatusManager.SPLIT_S, method.getName());
                        return null;
                    }
                    b(ek8Var, method, parameterTypes2[1], map3);
                }
            }
            map.put(cls, map3);
            return map3;
        }
        return b;
    }

    public static Map d(Class cls) {
        char c;
        if (cls == ViewManager.class) {
            return b;
        }
        HashMap map = a;
        Map map2 = (Map) map.get(cls);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap(d(cls.getSuperclass()));
        Method[] declaredMethods = cls.getDeclaredMethods();
        char c2 = 0;
        int i2 = 0;
        while (i2 < declaredMethods.length) {
            Method method = declaredMethods[i2];
            dk8 dk8Var = (dk8) method.getAnnotation(dk8.class);
            if (dk8Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 2) {
                    my5.j("Wrong number of args for prop setter: ", cls.getName(), SubSlotAdStatusManager.SPLIT_S, method.getName());
                    return null;
                }
                if (!View.class.isAssignableFrom(parameterTypes[c2])) {
                    my5.j("First param should be a view subclass to be updated: ", cls.getName(), SubSlotAdStatusManager.SPLIT_S, method.getName());
                    return null;
                }
                map3.put(dk8Var.name(), a(dk8Var, method, parameterTypes[1]));
            }
            ek8 ek8Var = (ek8) method.getAnnotation(ek8.class);
            if (ek8Var != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                c = c2;
                if (parameterTypes2.length != 3) {
                    my5.j("Wrong number of args for group prop setter: ", cls.getName(), SubSlotAdStatusManager.SPLIT_S, method.getName());
                    return null;
                }
                if (!View.class.isAssignableFrom(parameterTypes2[c])) {
                    my5.j("First param should be a view subclass to be updated: ", cls.getName(), SubSlotAdStatusManager.SPLIT_S, method.getName());
                    return null;
                }
                if (parameterTypes2[1] != Integer.TYPE) {
                    my5.j("Second argument should be property index: ", cls.getName(), SubSlotAdStatusManager.SPLIT_S, method.getName());
                    return null;
                }
                b(ek8Var, method, parameterTypes2[2], map3);
            } else {
                c = c2;
            }
            i2++;
            c2 = c;
        }
        map.put(cls, map3);
        return map3;
    }
}

package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class yk3 {
    public static final WeakHashMap e = new WeakHashMap();
    public final boolean a;
    public final Field b;
    public final Method[] c;
    public final String d;

    public yk3(String str, Field field) {
        this.b = field;
        this.d = str == null ? null : str.intern();
        this.a = m02.d(field.getType());
        ArrayList arrayList = new ArrayList();
        for (Method method : field.getDeclaringClass().getDeclaredMethods()) {
            if (ofa.d0(method.getName()).equals("set" + ofa.d0(field.getName())) && method.getParameterTypes().length == 1) {
                arrayList.add(method);
            }
        }
        this.c = (Method[]) arrayList.toArray(new Method[0]);
    }

    public static Object a(Field field, Object obj) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException e2) {
            zg0.t(e2);
            return null;
        }
    }

    public static yk3 b(Enum r3) {
        try {
            yk3 yk3VarC = c(r3.getClass().getField(r3.name()));
            mq5.k(yk3VarC != null, "enum constant missing @Value or @NullValue annotation: %s", r3);
            return yk3VarC;
        } catch (NoSuchFieldException e2) {
            kd4.k(e2);
            return null;
        }
    }

    public static yk3 c(Field field) {
        String strValue = null;
        if (field == null) {
            return null;
        }
        WeakHashMap weakHashMap = e;
        synchronized (weakHashMap) {
            try {
                yk3 yk3Var = (yk3) weakHashMap.get(field);
                boolean zIsEnumConstant = field.isEnumConstant();
                if (yk3Var == null && (zIsEnumConstant || !Modifier.isStatic(field.getModifiers()))) {
                    if (zIsEnumConstant) {
                        dza dzaVar = (dza) field.getAnnotation(dza.class);
                        if (dzaVar != null) {
                            strValue = dzaVar.value();
                        } else if (((ab7) field.getAnnotation(ab7.class)) == null) {
                            return null;
                        }
                    } else {
                        ml5 ml5Var = (ml5) field.getAnnotation(ml5.class);
                        if (ml5Var == null) {
                            return null;
                        }
                        strValue = ml5Var.value();
                        field.setAccessible(true);
                    }
                    if ("##default".equals(strValue)) {
                        strValue = field.getName();
                    }
                    yk3Var = new yk3(strValue, field);
                    weakHashMap.put(field, yk3Var);
                }
                return yk3Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(Object obj, Field field, Object obj2) {
        if (!Modifier.isFinal(field.getModifiers())) {
            try {
                field.set(obj, obj2);
                return;
            } catch (IllegalAccessException e2) {
                zg0.t(e2);
                return;
            } catch (SecurityException e3) {
                zg0.t(e3);
                return;
            }
        }
        Object objA = a(field, obj);
        if (obj2 == null) {
            if (objA == null) {
                return;
            }
        } else if (obj2.equals(objA)) {
            return;
        }
        StringBuilder sb = new StringBuilder("expected final value <");
        sb.append(objA);
        sb.append("> but was <");
        sb.append(obj2);
        String name = field.getName();
        String name2 = obj.getClass().getName();
        sb.append("> on ");
        sb.append(name);
        sb.append(" field in ");
        sb.append(name2);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void e(Object obj, Object obj2) {
        Method[] methodArr = this.c;
        if (methodArr.length > 0) {
            for (Method method : methodArr) {
                if (obj2 == null || method.getParameterTypes()[0].isAssignableFrom(obj2.getClass())) {
                    try {
                        method.invoke(obj, obj2);
                        return;
                    } catch (IllegalAccessException | InvocationTargetException unused) {
                        continue;
                    }
                }
            }
        }
        d(obj, this.b, obj2);
    }
}

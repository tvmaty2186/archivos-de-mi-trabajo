package defpackage;

import com.google.api.client.util.DateTime;
import com.mbridge.msdk.MBridgeConstans;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class m02 {
    public static final ConcurrentHashMap a;

    static {
        Boolean bool = new Boolean(true);
        String str = new String();
        Character ch = new Character((char) 0);
        Byte b = new Byte((byte) 0);
        Short sh = new Short((short) 0);
        Integer num = new Integer(0);
        Float f = new Float(0.0f);
        Long l = new Long(0L);
        Double d = new Double(0.0d);
        BigInteger bigInteger = new BigInteger(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        BigDecimal bigDecimal = new BigDecimal(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        DateTime dateTime = new DateTime(0L);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        concurrentHashMap.put(Boolean.class, bool);
        concurrentHashMap.put(String.class, str);
        concurrentHashMap.put(Character.class, ch);
        concurrentHashMap.put(Byte.class, b);
        concurrentHashMap.put(Short.class, sh);
        concurrentHashMap.put(Integer.class, num);
        concurrentHashMap.put(Float.class, f);
        concurrentHashMap.put(Long.class, l);
        concurrentHashMap.put(Double.class, d);
        concurrentHashMap.put(BigInteger.class, bigInteger);
        concurrentHashMap.put(BigDecimal.class, bigDecimal);
        concurrentHashMap.put(DateTime.class, dateTime);
    }

    public static Object a(Object obj) {
        Object objL;
        if (obj == null || d(obj.getClass())) {
            return obj;
        }
        if (obj instanceof c74) {
            return ((c74) obj).clone();
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            objL = Array.newInstance(cls.getComponentType(), Array.getLength(obj));
        } else if (obj instanceof ty) {
            objL = ((ty) obj).clone();
        } else {
            if ("java.util.Arrays$ArrayList".equals(cls.getName())) {
                Object[] array = ((List) obj).toArray();
                b(array, array);
                return Arrays.asList(array);
            }
            objL = tv.L(cls);
        }
        b(obj, objL);
        return objL;
    }

    public static void b(Object obj, Object obj2) {
        int i2;
        Class<?> cls = obj.getClass();
        int i3 = 0;
        xz8.i(cls == obj2.getClass());
        if (cls.isArray()) {
            xz8.i(Array.getLength(obj) == Array.getLength(obj2));
            Iterator it = tv.K(obj).iterator();
            while (it.hasNext()) {
                Array.set(obj2, i3, a(it.next()));
                i3++;
            }
            return;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            Collection collection = (Collection) obj;
            if (ArrayList.class.isAssignableFrom(cls)) {
                ((ArrayList) obj2).ensureCapacity(collection.size());
            }
            Collection collection2 = (Collection) obj2;
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                collection2.add(a(it2.next()));
            }
            return;
        }
        boolean zIsAssignableFrom = c74.class.isAssignableFrom(cls);
        if (zIsAssignableFrom || !Map.class.isAssignableFrom(cls)) {
            a81 a81VarB = zIsAssignableFrom ? ((c74) obj).classInfo : a81.b(cls, false);
            Iterator it3 = a81VarB.c.iterator();
            while (it3.hasNext()) {
                yk3 yk3VarA = a81VarB.a((String) it3.next());
                if (!Modifier.isFinal(yk3VarA.b.getModifiers()) && (!zIsAssignableFrom || !yk3VarA.a)) {
                    Object objA = yk3.a(yk3VarA.b, obj);
                    if (objA != null) {
                        yk3VarA.e(obj2, a(objA));
                    }
                }
            }
            return;
        }
        if (!ty.class.isAssignableFrom(cls)) {
            Map map = (Map) obj2;
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                map.put(entry.getKey(), a(entry.getValue()));
            }
            return;
        }
        ty tyVar = (ty) obj2;
        ty tyVar2 = (ty) obj;
        int i4 = tyVar2.a;
        while (i3 < i4) {
            Object obj3 = null;
            if (i3 >= 0 && i3 < tyVar2.a && (i2 = (i3 << 1) + 1) >= 0) {
                obj3 = tyVar2.b[i2];
            }
            Object objA2 = a(obj3);
            int i5 = tyVar.a;
            if (i3 < 0 || i3 >= i5) {
                kd4.l();
                return;
            }
            int i6 = (i3 << 1) + 1;
            if (i6 >= 0) {
                Object obj4 = tyVar.b[i6];
            }
            tyVar.b[i6] = objA2;
            i3++;
        }
    }

    public static boolean c(Object obj) {
        return obj != null && obj == a.get(obj.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(Class cls) {
        boolean z = cls instanceof WildcardType;
        Object obj = cls;
        if (z) {
            WildcardType wildcardType = (WildcardType) cls;
            Object[] lowerBounds = wildcardType.getLowerBounds();
            obj = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        if (obj instanceof Class) {
            Class cls2 = (Class) obj;
            if (cls2.isPrimitive() || cls2 == Character.class || cls2 == String.class || cls2 == Integer.class || cls2 == Long.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Float.class || cls2 == Double.class || cls2 == BigInteger.class || cls2 == BigDecimal.class || cls2 == DateTime.class || cls2 == Boolean.class) {
                return true;
            }
        }
        return false;
    }

    public static Map e(Object obj) {
        if (obj == null || c(obj)) {
            return Collections.EMPTY_MAP;
        }
        return obj instanceof Map ? (Map) obj : new n12(obj, false);
    }

    public static Collection f(Type type) {
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            type = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
        }
        Class cls = type instanceof Class ? (Class) type : null;
        if (type == null || (type instanceof GenericArrayType) || (cls != null && (cls.isArray() || cls.isAssignableFrom(ArrayList.class)))) {
            return new ArrayList();
        }
        if (cls == null) {
            ho3.g(type, "unable to create new instance of type: ");
            return null;
        }
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        return cls.isAssignableFrom(TreeSet.class) ? new TreeSet() : (Collection) tv.L(cls);
    }

    public static Map g(Class cls) {
        if (cls == null || cls.isAssignableFrom(ty.class)) {
            return ty.b();
        }
        return cls.isAssignableFrom(TreeMap.class) ? new TreeMap() : (Map) tv.L(cls);
    }

    public static Object h(Class cls) {
        Object objL;
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        int i2 = 0;
        if (cls.isArray()) {
            Class componentType = cls;
            do {
                componentType = componentType.getComponentType();
                i2++;
            } while (componentType.isArray());
            objL = Array.newInstance((Class<?>) componentType, new int[i2]);
        } else if (cls.isEnum()) {
            yk3 yk3VarA = a81.b(cls, false).a(null);
            Object[] objArr = {cls};
            if (yk3VarA == null) {
                j2b.o(yk7.B("enum missing constant with @NullValue annotation: %s", objArr));
                return null;
            }
            Field field = yk3VarA.b;
            objL = Enum.valueOf(field.getDeclaringClass(), field.getName());
        } else {
            objL = tv.L(cls);
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objL);
        return objPutIfAbsent == null ? objL : objPutIfAbsent;
    }

    public static Serializable i(Type type, String str) {
        Class cls = type instanceof Class ? (Class) type : null;
        if (type == null || cls != null) {
            if (cls == Void.class) {
                return null;
            }
            if (str == null || cls == null || cls.isAssignableFrom(String.class)) {
                return str;
            }
            if (cls == Character.class || cls == Character.TYPE) {
                if (str.length() == 1) {
                    return Character.valueOf(str.charAt(0));
                }
                zg0.p(ij6.m(cls, "expected type Character/char but got "));
                return null;
            }
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return Boolean.valueOf(str);
            }
            if (cls == Byte.class || cls == Byte.TYPE) {
                return Byte.valueOf(str);
            }
            if (cls == Short.class || cls == Short.TYPE) {
                return Short.valueOf(str);
            }
            if (cls == Integer.class || cls == Integer.TYPE) {
                return Integer.valueOf(str);
            }
            if (cls == Long.class || cls == Long.TYPE) {
                return Long.valueOf(str);
            }
            if (cls == Float.class || cls == Float.TYPE) {
                return Float.valueOf(str);
            }
            if (cls == Double.class || cls == Double.TYPE) {
                return Double.valueOf(str);
            }
            if (cls == DateTime.class) {
                return DateTime.parseRfc3339(str);
            }
            if (cls == BigInteger.class) {
                return new BigInteger(str);
            }
            if (cls == BigDecimal.class) {
                return new BigDecimal(str);
            }
            if (cls.isEnum()) {
                if (a81.b(cls, false).c.contains(str)) {
                    Field field = a81.b(cls, false).a(str).b;
                    return Enum.valueOf(field.getDeclaringClass(), field.getName());
                }
                zg0.p(yz0.h("given enum name ", str, " not part of enumeration"));
                return null;
            }
        }
        ho3.g(type, "expected primitive class, but got: ");
        return null;
    }

    public static Type j(List list, Type type) {
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            type = lowerBounds.length != 0 ? lowerBounds[0] : wildcardType.getUpperBounds()[0];
        }
        while (type instanceof TypeVariable) {
            Type typeB0 = tv.b0(list, (TypeVariable) type);
            if (typeB0 != null) {
                type = typeB0;
            }
            if (type instanceof TypeVariable) {
                type = ((TypeVariable) type).getBounds()[0];
            }
        }
        return type;
    }
}

package defpackage;

import com.google.api.client.json.JsonToken;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class hk5 implements Closeable {
    private static WeakHashMap<Class<?>, Field> cachedTypemapFields = new WeakHashMap<>();
    private static final Lock lock = new ReentrantLock();

    public static Field a(Class cls) {
        Field field = null;
        if (cls == null) {
            return null;
        }
        Lock lock2 = lock;
        lock2.lock();
        try {
            if (cachedTypemapFields.containsKey(cls)) {
                Field field2 = cachedTypemapFields.get(cls);
                lock2.unlock();
                return field2;
            }
            Iterator it = Collections.unmodifiableCollection(a81.b(cls, false).b.values()).iterator();
            while (it.hasNext()) {
                Field field3 = ((yk3) it.next()).b;
                jk5 jk5Var = (jk5) field3.getAnnotation(jk5.class);
                if (jk5Var != null) {
                    boolean z = true;
                    mq5.k(field == null, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    mq5.k(m02.d(field3.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, field3.getType());
                    ik5[] ik5VarArrTypeDefinitions = jk5Var.typeDefinitions();
                    HashSet hashSet = new HashSet();
                    if (ik5VarArrTypeDefinitions.length <= 0) {
                        z = false;
                    }
                    xz8.j(z, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (ik5 ik5Var : ik5VarArrTypeDefinitions) {
                        mq5.k(hashSet.add(ik5Var.key()), "Class contains two @TypeDef annotations with identical key: %s", ik5Var.key());
                    }
                    field = field3;
                }
            }
            cachedTypemapFields.put(cls, field);
            lock.unlock();
            return field;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public final void b(Object obj, ArrayList arrayList) {
        if (obj instanceof i74) {
            ((i74) obj).setFactory(getFactory());
        }
        JsonToken jsonTokenH = h();
        Class<?> cls = obj.getClass();
        a81 a81VarB = a81.b(cls, false);
        boolean zIsAssignableFrom = c74.class.isAssignableFrom(cls);
        if (!zIsAssignableFrom && Map.class.isAssignableFrom(cls)) {
            Map map = (Map) obj;
            Type typeR = tv.r(cls, Map.class, 1);
            JsonToken jsonTokenH2 = h();
            while (jsonTokenH2 == JsonToken.FIELD_NAME) {
                String text = getText();
                nextToken();
                map.put(text, c(null, typeR, arrayList, true));
                jsonTokenH2 = nextToken();
            }
            return;
        }
        while (jsonTokenH == JsonToken.FIELD_NAME) {
            String text2 = getText();
            nextToken();
            yk3 yk3VarA = a81VarB.a(text2);
            if (yk3VarA != null) {
                Field field = yk3VarA.b;
                if (Modifier.isFinal(field.getModifiers()) && !yk3VarA.a) {
                    zg0.p("final array/object fields are not supported");
                    return;
                }
                int size = arrayList.size();
                arrayList.add(field.getGenericType());
                Object objC = c(field, field.getGenericType(), arrayList, true);
                arrayList.remove(size);
                yk3VarA.e(obj, objC);
            } else if (zIsAssignableFrom) {
                ((c74) obj).set(text2, c(null, null, arrayList, true));
            } else {
                skipChildren();
            }
            jsonTokenH = nextToken();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [hk5] */
    public final Object c(Field field, Type type, ArrayList arrayList, boolean z) {
        ?? r8;
        Object objG;
        Class clsRef;
        Type typeR;
        Type typeJ = m02.j(arrayList, type);
        Class cls = typeJ instanceof Class ? (Class) typeJ : null;
        if (typeJ instanceof ParameterizedType) {
            cls = (Class) ((ParameterizedType) typeJ).getRawType();
        }
        if (cls == Void.class) {
            skipChildren();
            return null;
        }
        JsonToken currentToken = getCurrentToken();
        try {
            int i2 = gk5.a[currentToken.ordinal()];
            Class cls2 = Double.TYPE;
            Class cls3 = Float.TYPE;
            Class<Collection> cls4 = Collection.class;
            boolean z2 = true;
            try {
                switch (i2) {
                    case 1:
                    case 4:
                    case 5:
                        mq5.k(!tv.G(typeJ), "expected object or map type but got %s", typeJ);
                        Field fieldA = z ? a(cls) : null;
                        boolean z3 = cls != null && tv.H(cls, Map.class);
                        if (fieldA != null) {
                            objG = new i74();
                        } else {
                            objG = (z3 || cls == null) ? m02.g(cls) : tv.L(cls);
                        }
                        int size = arrayList.size();
                        if (typeJ != null) {
                            arrayList.add(typeJ);
                        }
                        if (z3 && !c74.class.isAssignableFrom(cls)) {
                            Type typeR2 = Map.class.isAssignableFrom(cls) ? tv.r(typeJ, Map.class, 1) : null;
                            if (typeR2 != null) {
                                Map map = (Map) objG;
                                JsonToken jsonTokenH = h();
                                while (jsonTokenH == JsonToken.FIELD_NAME) {
                                    String text = getText();
                                    nextToken();
                                    map.put(text, c(field, typeR2, arrayList, true));
                                    jsonTokenH = nextToken();
                                }
                                return objG;
                            }
                        }
                        b(objG, arrayList);
                        if (typeJ != null) {
                            arrayList.remove(size);
                        }
                        if (fieldA == null) {
                            return objG;
                        }
                        Object obj = ((i74) objG).get(fieldA.getName());
                        xz8.j(obj != null, "No value specified for @JsonPolymorphicTypeMap field");
                        String string = obj.toString();
                        ik5[] ik5VarArrTypeDefinitions = ((jk5) fieldA.getAnnotation(jk5.class)).typeDefinitions();
                        int length = ik5VarArrTypeDefinitions.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                clsRef = null;
                                break;
                            }
                            ik5 ik5Var = ik5VarArrTypeDefinitions[i3];
                            if (ik5Var.key().equals(string)) {
                                clsRef = ik5Var.ref();
                                break;
                            }
                            i3++;
                        }
                        if (clsRef == null) {
                            z2 = false;
                        }
                        xz8.j(z2, "No TypeDef annotation found with key: " + string);
                        vj5 factory = getFactory();
                        hk5 hk5VarCreateJsonParser = factory.createJsonParser(factory.toString(objG));
                        hk5VarCreateJsonParser.d();
                        return hk5VarCreateJsonParser.c(field, clsRef, arrayList, false);
                    case 2:
                    case 3:
                        boolean zG = tv.G(typeJ);
                        mq5.k(typeJ == null || zG || (cls != null && tv.H(cls, cls4)), "expected collection or array type but got %s", typeJ);
                        Collection collectionF = m02.f(typeJ);
                        if (zG) {
                            typeR = tv.s(typeJ);
                        } else {
                            typeR = (cls == null || !Iterable.class.isAssignableFrom(cls)) ? null : tv.r(typeJ, Iterable.class, 0);
                        }
                        Type typeJ2 = m02.j(arrayList, typeR);
                        JsonToken jsonTokenH2 = h();
                        while (jsonTokenH2 != JsonToken.END_ARRAY) {
                            collectionF.add(c(field, typeJ2, arrayList, true));
                            jsonTokenH2 = nextToken();
                        }
                        return zG ? tv.g0(collectionF, tv.B(arrayList, typeJ2)) : collectionF;
                    case 6:
                    case 7:
                        if (typeJ != null && cls != Boolean.TYPE && (cls == null || !cls.isAssignableFrom(Boolean.class))) {
                            z2 = false;
                        }
                        mq5.k(z2, "expected type Boolean or boolean but got %s", typeJ);
                        return currentToken == JsonToken.VALUE_TRUE ? Boolean.TRUE : Boolean.FALSE;
                    case 8:
                    case 9:
                        if (field != null && field.getAnnotation(nk5.class) != null) {
                            z2 = false;
                        }
                        xz8.j(z2, "number type formatted as a JSON number cannot use @JsonString annotation");
                        if (cls != null && !cls.isAssignableFrom(BigDecimal.class)) {
                            if (cls == BigInteger.class) {
                                return getBigIntegerValue();
                            }
                            if (cls != Double.class && cls != cls2) {
                                if (cls != Long.class && cls != Long.TYPE) {
                                    if (cls != Float.class && cls != cls3) {
                                        if (cls != Integer.class && cls != Integer.TYPE) {
                                            if (cls != Short.class && cls != Short.TYPE) {
                                                if (cls != Byte.class && cls != Byte.TYPE) {
                                                    throw new IllegalArgumentException("expected numeric type but got " + typeJ);
                                                }
                                                return Byte.valueOf(getByteValue());
                                            }
                                            return Short.valueOf(getShortValue());
                                        }
                                        return Integer.valueOf(getIntValue());
                                    }
                                    return Float.valueOf(getFloatValue());
                                }
                                return Long.valueOf(getLongValue());
                            }
                            return Double.valueOf(getDoubleValue());
                        }
                        return getDecimalValue();
                    case 10:
                        String lowerCase = getText().trim().toLowerCase(Locale.US);
                        if ((cls != cls3 && cls != Float.class && cls != cls2 && cls != Double.class) || (!lowerCase.equals("nan") && !lowerCase.equals("infinity") && !lowerCase.equals("-infinity"))) {
                            if (cls != null && Number.class.isAssignableFrom(cls) && (field == null || field.getAnnotation(nk5.class) == null)) {
                                z2 = false;
                            }
                            xz8.j(z2, "number field formatted as a JSON string must use the @JsonString annotation");
                        }
                        return m02.i(typeJ, getText());
                    case 11:
                        if (cls != null && cls.isPrimitive()) {
                            z2 = false;
                        }
                        xz8.j(z2, "primitive number field but found a JSON null");
                        if (cls != null && (cls.getModifiers() & 1536) != 0) {
                            if (tv.H(cls, cls4)) {
                                return m02.h(m02.f(typeJ).getClass());
                            }
                            if (tv.H(cls, Map.class)) {
                                return m02.h(m02.g(cls).getClass());
                            }
                        }
                        return m02.h(tv.B(arrayList, typeJ));
                    default:
                        throw new IllegalArgumentException("unexpected JSON node type: " + currentToken);
                }
            } catch (IllegalArgumentException e) {
                e = e;
                r8 = cls4;
                StringBuilder sb = new StringBuilder();
                String currentName = r8.getCurrentName();
                if (currentName != null) {
                    sb.append("key ");
                    sb.append(currentName);
                }
                if (field != null) {
                    if (currentName != null) {
                        sb.append(", ");
                    }
                    sb.append("field ");
                    sb.append(field);
                }
                throw new IllegalArgumentException(sb.toString(), e);
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            r8 = this;
        }
    }

    public final JsonToken d() {
        JsonToken currentToken = getCurrentToken();
        if (currentToken == null) {
            currentToken = nextToken();
        }
        xz8.j(currentToken != null, "no JSON input found");
        return currentToken;
    }

    public abstract BigInteger getBigIntegerValue();

    public abstract byte getByteValue();

    public abstract String getCurrentName();

    public abstract JsonToken getCurrentToken();

    public abstract BigDecimal getDecimalValue();

    public abstract double getDoubleValue();

    public abstract vj5 getFactory();

    public abstract float getFloatValue();

    public abstract int getIntValue();

    public abstract long getLongValue();

    public abstract short getShortValue();

    public abstract String getText();

    public final JsonToken h() {
        JsonToken jsonTokenD = d();
        int i2 = gk5.a[jsonTokenD.ordinal()];
        boolean z = true;
        if (i2 != 1) {
            return i2 != 2 ? jsonTokenD : nextToken();
        }
        JsonToken jsonTokenNextToken = nextToken();
        if (jsonTokenNextToken != JsonToken.FIELD_NAME && jsonTokenNextToken != JsonToken.END_OBJECT) {
            z = false;
        }
        xz8.j(z, jsonTokenNextToken);
        return jsonTokenNextToken;
    }

    public abstract JsonToken nextToken();

    public Object parse(Type type, boolean z, kz1 kz1Var) throws IOException {
        try {
            if (!Void.class.equals(type)) {
                d();
            }
            return c(null, type, new ArrayList(), true);
        } finally {
            if (z) {
                close();
            }
        }
    }

    public final <T> T parseAndClose(Class<T> cls, kz1 kz1Var) throws IOException {
        try {
            return (T) parse((Class) cls, kz1Var);
        } finally {
            close();
        }
    }

    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls, kz1 kz1Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        JsonToken jsonTokenH = h();
        while (jsonTokenH != JsonToken.END_ARRAY) {
            collection.add(c(null, cls, arrayList, true));
            jsonTokenH = nextToken();
        }
    }

    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2, kz1 kz1Var) throws IOException {
        try {
            return parseArray(cls, cls2, kz1Var);
        } finally {
            close();
        }
    }

    public abstract hk5 skipChildren();

    public final String skipToKey(Set<String> set) throws IOException {
        JsonToken jsonTokenH = h();
        while (jsonTokenH == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (set.contains(text)) {
                return text;
            }
            skipChildren();
            jsonTokenH = nextToken();
        }
        return null;
    }

    public final <T> T parseAndClose(Class<T> cls) throws IOException {
        return (T) parseAndClose((Class) cls, (kz1) null);
    }

    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2) throws IOException {
        return parseArrayAndClose(cls, cls2, (kz1) null);
    }

    public final void parseAndClose(Object obj) throws IOException {
        parseAndClose(obj, (kz1) null);
    }

    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls) throws IOException {
        parseArrayAndClose(collection, cls, (kz1) null);
    }

    public final void parseAndClose(Object obj, kz1 kz1Var) throws IOException {
        try {
            parse(obj, kz1Var);
        } finally {
            close();
        }
    }

    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls, kz1 kz1Var) throws IOException {
        try {
            parseArray(collection, cls, kz1Var);
        } finally {
            close();
        }
    }

    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2, kz1 kz1Var) throws IOException {
        Collection<T> collectionF = m02.f(cls);
        parseArray(collectionF, cls2, kz1Var);
        return collectionF;
    }

    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls) throws IOException {
        parseArray(collection, cls, (kz1) null);
    }

    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2) throws IOException {
        return parseArray(cls, cls2, (kz1) null);
    }

    public final void skipToKey(String str) throws IOException {
        skipToKey(Collections.singleton(str));
    }

    public final <T> T parse(Class<T> cls, kz1 kz1Var) throws IOException {
        return (T) parse(cls, false, kz1Var);
    }

    public Object parse(Type type, boolean z) throws IOException {
        return parse(type, z, null);
    }

    public final <T> T parse(Class<T> cls) throws IOException {
        return (T) parse((Class) cls, (kz1) null);
    }

    public final void parse(Object obj) throws IOException {
        parse(obj, (kz1) null);
    }

    public final void parse(Object obj, kz1 kz1Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj.getClass());
        b(obj, arrayList);
    }
}

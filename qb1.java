package defpackage;

import android.app.Activity;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.tapjoy.TJKeyValueStorageKt;
import com.tiktok.open.sdk.auth.constants.Keys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class qb1 {
    public static final AtomicLong a = new AtomicLong(0);
    public static final Object b = new Object();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final ConcurrentHashMap.KeySetView e = ConcurrentHashMap.newKeySet();
    public static final ConcurrentHashMap f = new ConcurrentHashMap();

    public static Object a(Object obj) {
        if (obj == null || (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number)) {
            return obj;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap(t76.b(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), a(entry.getValue()));
            }
            return new LinkedHashMap(linkedHashMap);
        }
        if (!(obj instanceof List)) {
            return obj.toString();
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(dd1.o(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void b(nj9 nj9Var, String str, boolean z, mj9 mj9Var) {
        String str2;
        ConcurrentHashMap.KeySetView keySetView = e;
        keySetView.getClass();
        Iterator it = keySetView.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                j2b.c();
                return;
            }
            try {
                px8 px8Var = Result.Companion;
                throw null;
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
        Collection<oj9> collectionValues = d.values();
        collectionValues.getClass();
        for (oj9 oj9Var : collectionValues) {
            if (oj9Var.c.equals(j(nj9Var)) && ((str2 = oj9Var.d) == null || str2.equals(str))) {
                String str3 = oj9Var.a;
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("subscriptionId", str3);
                WritableMap writableMapCreateMap2 = Arguments.createMap();
                writableMapCreateMap2.putString("type", nj9Var.a);
                String str4 = nj9Var.b;
                if (str4 != null) {
                    writableMapCreateMap2.putString("pageSessionId", str4);
                }
                writableMapCreateMap.putMap(Keys.WebAuth.QUERY_SCOPE, writableMapCreateMap2);
                writableMapCreateMap.putString(TJKeyValueStorageKt.KEY, str);
                writableMapCreateMap.putDouble("revision", mj9Var.b);
                writableMapCreateMap.putBoolean("removed", z);
                writableMapCreateMap.putMap("snapshot", k(z ? null : mj9Var));
                writableMapCreateMap.putString("source", mj9Var.d);
                writableMapCreateMap.putDouble("updatedAt", mj9Var.c);
                try {
                    px8 px8Var3 = Result.Companion;
                    oj9Var.e.invoke(writableMapCreateMap);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    js1.u(th2);
                }
            }
        }
    }

    public static String c(nj9 nj9Var, String str) {
        nj9Var.getClass();
        str.getClass();
        return js1.i(j(nj9Var), "|", str);
    }

    public static Pair d(ReadableMap readableMap, ReactApplicationContext reactApplicationContext) {
        String string;
        if (readableMap != null && (string = readableMap.getString(TJKeyValueStorageKt.KEY)) != null) {
            if (StringsKt.V(string)) {
                string = null;
            }
            if (string != null) {
                return new Pair(string, e(readableMap, reactApplicationContext));
            }
        }
        return null;
    }

    public static nj9 e(ReadableMap readableMap, ReactApplicationContext reactApplicationContext) {
        String string;
        Activity currentActivity;
        Activity currentActivity2;
        String str = null;
        if (readableMap == null || (string = readableMap.getString("type")) == null || StringsKt.V(string)) {
            string = null;
        }
        ConcurrentHashMap concurrentHashMap = f;
        if (string == null || string.equals("page")) {
            if (reactApplicationContext != null && (currentActivity = reactApplicationContext.getCurrentActivity()) != null) {
                str = (String) concurrentHashMap.get(Integer.valueOf(System.identityHashCode(currentActivity)));
            }
            return new nj9("page", str);
        }
        if (string.equals("process")) {
            return new nj9("process", null);
        }
        if (reactApplicationContext != null && (currentActivity2 = reactApplicationContext.getCurrentActivity()) != null) {
            str = (String) concurrentHashMap.get(Integer.valueOf(System.identityHashCode(currentActivity2)));
        }
        return new nj9("page", str);
    }

    public static WritableArray f(List list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (Object obj : list) {
            if (obj == null) {
                writableArrayCreateArray.pushNull();
            } else if (obj instanceof Boolean) {
                writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                writableArrayCreateArray.pushDouble(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                writableArrayCreateArray.pushDouble(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                writableArrayCreateArray.pushDouble(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                writableArrayCreateArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                writableArrayCreateArray.pushString((String) obj);
            } else if (obj instanceof Map) {
                writableArrayCreateArray.pushMap(g((Map) obj));
            } else if (obj instanceof List) {
                writableArrayCreateArray.pushArray(f((List) obj));
            } else {
                writableArrayCreateArray.pushString(obj.toString());
            }
        }
        return writableArrayCreateArray;
    }

    public static WritableMap g(Map map) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof String) {
                h(writableMapCreateMap, (String) key, value);
            }
        }
        return writableMapCreateMap;
    }

    public static void h(WritableMap writableMap, String str, Object obj) {
        if (obj == null) {
            writableMap.putNull(str);
            return;
        }
        if (obj instanceof Boolean) {
            writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            writableMap.putDouble(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableMap.putDouble(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            writableMap.putDouble(str, ((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            writableMap.putDouble(str, ((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof String) {
            writableMap.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Map) {
            writableMap.putMap(str, g((Map) obj));
        } else if (obj instanceof List) {
            writableMap.putArray(str, f((List) obj));
        } else {
            writableMap.putString(str, obj.toString());
        }
    }

    public static LinkedHashMap i(ReadableMap readableMap) {
        Object objValueOf;
        ReadableArray array;
        Object objValueOf2;
        ReadableMap map;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            int i2 = pb1.$EnumSwitchMapping$0[readableMap.getType(strNextKey).ordinal()];
            if (i2 == 1) {
                objValueOf = Boolean.valueOf(readableMap.getBoolean(strNextKey));
            } else if (i2 == 2) {
                objValueOf = Double.valueOf(readableMap.getDouble(strNextKey));
            } else if (i2 != 3) {
                objValueOf = null;
                if (i2 == 4) {
                    ReadableMap map2 = readableMap.getMap(strNextKey);
                    if (map2 != null) {
                        objValueOf = i(map2);
                    }
                } else if (i2 == 6 && (array = readableMap.getArray(strNextKey)) != null) {
                    IntRange intRangeJ = jg8.j(0, array.size());
                    ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
                    e05 it = intRangeJ.iterator();
                    while (it.c) {
                        int iNextInt = it.nextInt();
                        int i3 = pb1.$EnumSwitchMapping$0[array.getType(iNextInt).ordinal()];
                        if (i3 == 1) {
                            objValueOf2 = Boolean.valueOf(array.getBoolean(iNextInt));
                        } else if (i3 == 2) {
                            objValueOf2 = Double.valueOf(array.getDouble(iNextInt));
                        } else if (i3 != 3) {
                            objValueOf2 = (i3 == 4 && (map = array.getMap(iNextInt)) != null) ? i(map) : null;
                        } else {
                            objValueOf2 = array.getString(iNextInt);
                        }
                        arrayList.add(objValueOf2);
                    }
                    objValueOf = arrayList;
                }
            } else {
                objValueOf = readableMap.getString(strNextKey);
            }
            linkedHashMap.put(strNextKey, objValueOf);
        }
        return linkedHashMap;
    }

    public static String j(nj9 nj9Var) {
        nj9Var.getClass();
        String str = nj9Var.a;
        if (!str.equals("page")) {
            return str.equals("process") ? "process|*" : "unknown|".concat(str);
        }
        String str2 = nj9Var.b;
        if (str2 == null) {
            str2 = "";
        }
        return "page|".concat(str2);
    }

    public static WritableMap k(mj9 mj9Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (mj9Var == null) {
            writableMapCreateMap.putBoolean("exists", false);
            return writableMapCreateMap;
        }
        writableMapCreateMap.putBoolean("exists", true);
        writableMapCreateMap.putDouble("revision", mj9Var.b);
        writableMapCreateMap.putDouble("updatedAt", mj9Var.c);
        writableMapCreateMap.putString("source", mj9Var.d);
        h(writableMapCreateMap, "value", mj9Var.a);
        return writableMapCreateMap;
    }
}

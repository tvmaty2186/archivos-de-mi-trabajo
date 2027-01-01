package defpackage;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a81 {
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public final boolean a;
    public final IdentityHashMap b = new IdentityHashMap();
    public final List c;

    public a81(Class cls, boolean z) {
        this.a = z;
        xz8.j((z && cls.isEnum()) ? false : true, "cannot ignore case on an enum: " + cls);
        TreeSet treeSet = new TreeSet(new se7(9));
        for (Field field : cls.getDeclaredFields()) {
            yk3 yk3VarC = yk3.c(field);
            if (yk3VarC != null) {
                String strIntern = yk3VarC.d;
                strIntern = z ? strIntern.toLowerCase(Locale.US).intern() : strIntern;
                yk3 yk3Var = (yk3) this.b.get(strIntern);
                mq5.k(yk3Var == null, "two fields have the same %sname <%s>: %s and %s", z ? "case-insensitive " : "", strIntern, field, yk3Var == null ? null : yk3Var.b);
                this.b.put(strIntern, yk3VarC);
                treeSet.add(strIntern);
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            a81 a81VarB = b(superclass, z);
            treeSet.addAll(a81VarB.c);
            for (Map.Entry entry : a81VarB.b.entrySet()) {
                String str = (String) entry.getKey();
                if (!this.b.containsKey(str)) {
                    this.b.put(str, entry.getValue());
                }
            }
        }
        this.c = treeSet.isEmpty() ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(treeSet));
    }

    public static a81 b(Class cls, boolean z) {
        if (cls == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = z ? e : d;
        a81 a81Var = (a81) concurrentHashMap.get(cls);
        if (a81Var != null) {
            return a81Var;
        }
        a81 a81Var2 = new a81(cls, z);
        a81 a81Var3 = (a81) concurrentHashMap.putIfAbsent(cls, a81Var2);
        return a81Var3 == null ? a81Var2 : a81Var3;
    }

    public final yk3 a(String str) {
        if (str != null) {
            if (this.a) {
                str = str.toLowerCase(Locale.US);
            }
            str = str.intern();
        }
        return (yk3) this.b.get(str);
    }
}

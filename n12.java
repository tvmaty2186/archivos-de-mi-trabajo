package defpackage;

import java.lang.reflect.Field;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class n12 extends AbstractMap {
    public final Object a;
    public final a81 b;

    public n12(Object obj, boolean z) {
        this.a = obj;
        this.b = a81.b(obj.getClass(), z);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new oy(this, 2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        yk3 yk3VarA;
        if ((obj instanceof String) && (yk3VarA = this.b.a((String) obj)) != null) {
            return yk3.a(yk3VarA.b, this.a);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        yk3 yk3VarA = this.b.a(str);
        xz8.o(yk3VarA, "no field of key " + str);
        Field field = yk3VarA.b;
        Object obj3 = this.a;
        Object objA = yk3.a(field, obj3);
        obj2.getClass();
        yk3VarA.e(obj3, obj2);
        return objA;
    }
}

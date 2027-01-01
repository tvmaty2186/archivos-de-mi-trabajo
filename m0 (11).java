package com.google.common.collect;

import defpackage.lv4;
import defpackage.rv;
import defpackage.yu4;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class m0 {
    public Object[] a;
    public int b = 0;
    public lv4 c;

    public m0(int i2) {
        this.a = new Object[i2 * 2];
    }

    public final ImmutableMap a(boolean z) {
        lv4 lv4Var;
        lv4 lv4Var2;
        if (z && (lv4Var2 = this.c) != null) {
            throw lv4Var2.a();
        }
        RegularImmutableMap regularImmutableMapCreate = RegularImmutableMap.create(this.b, this.a, this);
        if (!z || (lv4Var = this.c) == null) {
            return regularImmutableMapCreate;
        }
        throw lv4Var.a();
    }

    public ImmutableMap b() {
        return a(false);
    }

    public ImmutableMap c() {
        return a(true);
    }

    public m0 d(m0 m0Var) {
        m0Var.getClass();
        e(this.b + m0Var.b);
        System.arraycopy(m0Var.a, 0, this.a, this.b * 2, m0Var.b * 2);
        this.b += m0Var.b;
        return this;
    }

    public final void e(int i2) {
        int i3 = i2 * 2;
        Object[] objArr = this.a;
        if (i3 > objArr.length) {
            this.a = Arrays.copyOf(objArr, yu4.c(objArr.length, i3));
        }
    }

    public m0 f(Object obj, Object obj2) {
        e(this.b + 1);
        rv.j(obj, obj2);
        Object[] objArr = this.a;
        int i2 = this.b;
        objArr[i2 * 2] = obj;
        objArr[(i2 * 2) + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public m0 g(Iterable iterable) {
        if (iterable instanceof Collection) {
            e(((Collection) iterable).size() + this.b);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            f(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public void h(Map map) {
        g(map.entrySet());
    }
}

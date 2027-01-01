package com.tapjoy.internal;

import defpackage.j2b;
import java.io.Closeable;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class t implements Closeable {
    public final LinkedHashMap a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        v vVar = (v) this;
        vVar.a(3);
        while (true) {
            vVar.e();
            int i2 = vVar.f2489i;
            if (i2 == 4 || i2 == 2) {
                break;
            }
            vVar.e();
            if (vVar.f2489i != 5) {
                j2b.h("Expected a name but was ".concat(x.a(vVar.e())));
                return null;
            }
            String str = vVar.j;
            vVar.e();
            vVar.f2489i = 0;
            vVar.k = null;
            vVar.j = null;
            linkedHashMap.put(str, b());
        }
        vVar.a(4);
        return linkedHashMap;
    }

    public final Object b() {
        v vVar = (v) this;
        int iE = vVar.e();
        int iA = y.a(iE);
        if (iA == 0) {
            LinkedList linkedList = new LinkedList();
            vVar.a(1);
            while (true) {
                vVar.e();
                int i2 = vVar.f2489i;
                if (i2 == 4 || i2 == 2) {
                    break;
                }
                linkedList.add(b());
            }
            vVar.a(2);
            return linkedList;
        }
        if (iA == 2) {
            return a();
        }
        if (iA == 5) {
            vVar.e();
            int i3 = vVar.f2489i;
            if (i3 != 6 && i3 != 7) {
                j2b.h("Expected a string but was ".concat(x.a(vVar.e())));
                return null;
            }
            String str = vVar.k;
            vVar.e();
            vVar.f2489i = 0;
            vVar.k = null;
            vVar.j = null;
            return str;
        }
        if (iA == 6) {
            vVar.e();
            int i4 = vVar.f2489i;
            if (i4 != 6 && i4 != 7) {
                j2b.h("Expected a string but was ".concat(x.a(vVar.e())));
                return null;
            }
            String str2 = vVar.k;
            vVar.e();
            vVar.f2489i = 0;
            vVar.k = null;
            vVar.j = null;
            return new i0(str2);
        }
        if (iA == 7) {
            vVar.e();
            int i5 = vVar.f2489i;
            if (i5 != 8) {
                j2b.h("Expected a boolean but was ".concat(x.a(i5)));
                return null;
            }
            boolean z = vVar.k == "true";
            vVar.e();
            vVar.f2489i = 0;
            vVar.k = null;
            vVar.j = null;
            return Boolean.valueOf(z);
        }
        if (iA != 8) {
            j2b.h("Expected a value but was ".concat(x.a(iE)));
            return null;
        }
        vVar.e();
        int i6 = vVar.f2489i;
        if (i6 != 9) {
            j2b.h("Expected null but was ".concat(x.a(i6)));
            return null;
        }
        vVar.e();
        vVar.f2489i = 0;
        vVar.k = null;
        vVar.j = null;
        return null;
    }
}

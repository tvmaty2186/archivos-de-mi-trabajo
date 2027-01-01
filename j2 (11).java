package com.explorestack.protobuf;

import defpackage.kd4;
import defpackage.m53;
import defpackage.sn9;
import defpackage.x7c;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j2 {
    public sn9 a;
    public boolean b;
    public boolean c;
    public boolean d;

    public static Object e(k2 k2Var, Object obj) {
        if (obj != null && k2Var.getLiteJavaType() == WireFormat$JavaType.MESSAGE) {
            if (k2Var.isRepeated()) {
                if (!(obj instanceof List)) {
                    x7c.j(obj.getClass(), "Repeated field should contains a List but actually contains type: ");
                    return null;
                }
                List arrayList = (List) obj;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj2 = arrayList.get(i2);
                    Object objBuild = obj2 instanceof MessageLite.Builder ? ((MessageLite.Builder) obj2).build() : obj2;
                    if (objBuild != obj2) {
                        if (arrayList == obj) {
                            arrayList = new ArrayList(arrayList);
                        }
                        arrayList.set(i2, objBuild);
                    }
                }
                return arrayList;
            }
            if (obj instanceof MessageLite.Builder) {
                return ((MessageLite.Builder) obj).build();
            }
        }
        return obj;
    }

    public static void f(sn9 sn9Var) {
        for (int i2 = 0; i2 < sn9Var.b.size(); i2++) {
            Map.Entry entryC = sn9Var.c(i2);
            entryC.setValue(e((k2) entryC.getKey(), entryC.getValue()));
        }
        for (Map.Entry entry : sn9Var.d()) {
            entry.setValue(e((k2) entry.getKey(), entry.getValue()));
        }
    }

    public static void i(k2 k2Var, Object obj) {
        if (l2.t(k2Var.getLiteType(), obj)) {
            return;
        }
        if (k2Var.getLiteType().getJavaType() == WireFormat$JavaType.MESSAGE && (obj instanceof MessageLite.Builder)) {
            return;
        }
        m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(k2Var.getNumber()), k2Var.getLiteType().getJavaType(), obj.getClass().getName()});
    }

    public final void a() {
        if (this.c) {
            return;
        }
        this.a = l2.d(this.a, true);
        this.c = true;
    }

    public final Object b(k2 k2Var) {
        return e(k2Var, this.a.get(k2Var));
    }

    public final Object c(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        if (!fieldDescriptor.isRepeated()) {
            zg0.p("getRepeatedField() can only be called on repeated fields.");
            return null;
        }
        Object obj = this.a.get(fieldDescriptor);
        if (obj != null) {
            return ((List) obj).get(i2);
        }
        kd4.l();
        return null;
    }

    public final void d(Map.Entry entry) {
        k2 k2Var = (k2) entry.getKey();
        Object value = entry.getValue();
        if (k2Var.isRepeated()) {
            Object objB = b(k2Var);
            if (objB == null) {
                objB = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objB).add(l2.f(it.next()));
            }
            this.a.put(k2Var, objB);
            return;
        }
        if (k2Var.getLiteJavaType() != WireFormat$JavaType.MESSAGE) {
            this.a.put(k2Var, l2.f(value));
            return;
        }
        Object objB2 = b(k2Var);
        if (objB2 == null) {
            this.a.put(k2Var, l2.f(value));
        } else if (objB2 instanceof MessageLite.Builder) {
            k2Var.internalMergeFrom((MessageLite.Builder) objB2, (MessageLite) value);
        } else {
            this.a.put(k2Var, k2Var.internalMergeFrom(((MessageLite) objB2).toBuilder(), (MessageLite) value).build());
        }
    }

    public final void g(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        a();
        if (!fieldDescriptor.isRepeated()) {
            i(fieldDescriptor, obj);
        } else {
            if (!(obj instanceof List)) {
                zg0.p("Wrong object type used with protocol message reflection.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                i(fieldDescriptor, obj2);
                this.d = this.d || (obj2 instanceof MessageLite.Builder);
            }
            obj = arrayList;
        }
        this.d = this.d || (obj instanceof MessageLite.Builder);
        this.a.put(fieldDescriptor, obj);
    }

    public final void h(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
        a();
        if (!fieldDescriptor.isRepeated()) {
            zg0.p("getRepeatedField() can only be called on repeated fields.");
            return;
        }
        this.d = this.d || (obj instanceof MessageLite.Builder);
        Object objB = b(fieldDescriptor);
        if (objB == null) {
            kd4.l();
        } else {
            i(fieldDescriptor, obj);
            ((List) objB).set(i2, obj);
        }
    }
}

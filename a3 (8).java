package com.explorestack.protobuf;

import defpackage.j2b;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a3 extends w1 {
    public final y2 a;
    public final Class b;
    public final Message c;
    public final java.lang.reflect.Method d;

    public a3(v2 v2Var, Class cls, Message message) {
        if (Message.class.isAssignableFrom(cls) && !cls.isInstance(message)) {
            zg0.p("Bad messageDefaultInstance for ".concat(cls.getName()));
            throw null;
        }
        this.a = v2Var;
        this.b = cls;
        this.c = message;
        if (!p4.class.isAssignableFrom(cls)) {
            this.d = null;
        } else {
            this.d = GeneratedMessage.getMethodOrDie(cls, "valueOf", Descriptors.EnumValueDescriptor.class);
            GeneratedMessage.getMethodOrDie(cls, "getValueDescriptor", new Class[0]);
        }
    }

    @Override // com.explorestack.protobuf.w1
    public final Object a(Object obj) {
        Descriptors.FieldDescriptor fieldDescriptorB = b();
        if (!fieldDescriptorB.isRepeated()) {
            return c(obj);
        }
        if (fieldDescriptorB.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE && fieldDescriptorB.getJavaType() != Descriptors.FieldDescriptor.JavaType.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(c(it.next()));
        }
        return arrayList;
    }

    @Override // com.explorestack.protobuf.w1
    public final Descriptors.FieldDescriptor b() {
        y2 y2Var = this.a;
        if (y2Var == null) {
            j2b.h("getDescriptor() called before internalInit()");
            return null;
        }
        v2 v2Var = (v2) y2Var;
        if (v2Var.a == null) {
            synchronized (v2Var) {
                try {
                    if (v2Var.a == null) {
                        v2Var.a = v2Var.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return v2Var.a;
    }

    @Override // com.explorestack.protobuf.w1
    public final Object c(Object obj) {
        int i2 = s2.a[b().getJavaType().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return GeneratedMessage.invokeOrDie(this.d, null, (Descriptors.EnumValueDescriptor) obj);
            }
        } else if (!this.b.isInstance(obj)) {
            return this.c.newBuilderForType().mergeFrom((Message) obj).build();
        }
        return obj;
    }
}

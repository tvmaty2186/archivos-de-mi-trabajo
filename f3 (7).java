package com.explorestack.protobuf;

import defpackage.kd4;
import defpackage.sn9;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f3 extends d3 implements MessageOrBuilder {
    public j2 a;

    public final void c(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        List arrayList;
        if (!fieldDescriptor.isExtension()) {
            addRepeatedField(fieldDescriptor, obj);
            return;
        }
        m(fieldDescriptor);
        g();
        j2 j2Var = this.a;
        j2Var.a();
        if (!fieldDescriptor.isRepeated()) {
            zg0.p("addRepeatedField() can only be called on repeated fields.");
            return;
        }
        j2Var.d = j2Var.d || (obj instanceof MessageLite.Builder);
        j2.i(fieldDescriptor, obj);
        Object objB = j2Var.b(fieldDescriptor);
        if (objB == null) {
            arrayList = new ArrayList();
            j2Var.a.put(fieldDescriptor, arrayList);
        } else {
            arrayList = (List) objB;
        }
        arrayList.add(obj);
        onChanged();
    }

    public final void e() {
        this.a = null;
        clear();
    }

    public final void f(Descriptors.FieldDescriptor fieldDescriptor) {
        if (!fieldDescriptor.isExtension()) {
            clearField(fieldDescriptor);
            return;
        }
        m(fieldDescriptor);
        g();
        j2 j2Var = this.a;
        j2Var.a();
        j2Var.a.remove(fieldDescriptor);
        if (j2Var.a.isEmpty()) {
            j2Var.b = false;
        }
        onChanged();
    }

    public final void g() {
        if (this.a == null) {
            l2 l2Var = l2.d;
            sn9 sn9Var = new sn9(16);
            j2 j2Var = new j2();
            j2Var.a = sn9Var;
            j2Var.c = true;
            this.a = j2Var;
        }
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.MessageOrBuilder
    public final Map getAllFields() {
        Object objUnmodifiableMap;
        Map mapB = b();
        j2 j2Var = this.a;
        if (j2Var != null) {
            boolean z = j2Var.b;
            sn9 sn9Var = j2Var.a;
            if (z) {
                sn9 sn9VarD = l2.d(sn9Var, false);
                if (j2Var.a.d) {
                    sn9VarD.f();
                    objUnmodifiableMap = sn9VarD;
                } else {
                    j2.f(sn9VarD);
                    objUnmodifiableMap = sn9VarD;
                }
            } else if (!sn9Var.d) {
                objUnmodifiableMap = sn9Var;
                objUnmodifiableMap = Collections.unmodifiableMap(sn9Var);
            }
            objUnmodifiableMap = sn9Var;
            mapB.putAll(objUnmodifiableMap);
        }
        return Collections.unmodifiableMap(mapB);
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.MessageOrBuilder
    public final Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        if (!fieldDescriptor.isExtension()) {
            return super.getField(fieldDescriptor);
        }
        m(fieldDescriptor);
        j2 j2Var = this.a;
        Object objB = j2Var == null ? null : j2Var.b(fieldDescriptor);
        if (objB == null) {
            return fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? r1.b(fieldDescriptor.getMessageType()) : fieldDescriptor.getDefaultValue();
        }
        return objB;
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder getFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor) {
        if (!fieldDescriptor.isExtension()) {
            return super.getFieldBuilder(fieldDescriptor);
        }
        m(fieldDescriptor);
        if (fieldDescriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            zg0.v("getFieldBuilder() called on a non-Message type.");
            return null;
        }
        g();
        Object obj = this.a.a.get(fieldDescriptor);
        if (obj == null) {
            q1 q1Var = new q1(fieldDescriptor.getMessageType());
            this.a.g(fieldDescriptor, q1Var);
            onChanged();
            return q1Var;
        }
        if (obj instanceof Message.Builder) {
            return (Message.Builder) obj;
        }
        if (!(obj instanceof Message)) {
            zg0.v("getRepeatedFieldBuilder() called on a non-Message type.");
            return null;
        }
        Message.Builder builder = ((Message) obj).toBuilder();
        this.a.g(fieldDescriptor, builder);
        onChanged();
        return builder;
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.MessageOrBuilder
    public final Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        if (!fieldDescriptor.isExtension()) {
            return super.getRepeatedField(fieldDescriptor, i2);
        }
        m(fieldDescriptor);
        j2 j2Var = this.a;
        if (j2Var == null) {
            kd4.l();
            return null;
        }
        if (j2Var.d) {
            j2Var.a();
        }
        Object objC = j2Var.c(fieldDescriptor, i2);
        return objC instanceof MessageLite.Builder ? ((MessageLite.Builder) objC).build() : objC;
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        if (!fieldDescriptor.isExtension()) {
            return super.getRepeatedFieldBuilder(fieldDescriptor, i2);
        }
        m(fieldDescriptor);
        g();
        if (fieldDescriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            zg0.v("getRepeatedFieldBuilder() called on a non-Message type.");
            return null;
        }
        Object objC = this.a.c(fieldDescriptor, i2);
        if (objC instanceof Message.Builder) {
            return (Message.Builder) objC;
        }
        if (!(objC instanceof Message)) {
            zg0.v("getRepeatedFieldBuilder() called on a non-Message type.");
            return null;
        }
        Message.Builder builder = ((Message) objC).toBuilder();
        this.a.h(fieldDescriptor, i2, builder);
        onChanged();
        return builder;
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.MessageOrBuilder
    public final int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        if (!fieldDescriptor.isExtension()) {
            return super.getRepeatedFieldCount(fieldDescriptor);
        }
        m(fieldDescriptor);
        j2 j2Var = this.a;
        if (j2Var == null) {
            return 0;
        }
        j2Var.getClass();
        if (!fieldDescriptor.isRepeated()) {
            zg0.p("getRepeatedField() can only be called on repeated fields.");
            return 0;
        }
        Object objB = j2Var.b(fieldDescriptor);
        if (objB == null) {
            return 0;
        }
        return ((List) objB).size();
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.MessageOrBuilder
    public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        if (!fieldDescriptor.isExtension()) {
            return super.hasField(fieldDescriptor);
        }
        m(fieldDescriptor);
        j2 j2Var = this.a;
        if (j2Var != null) {
            if (fieldDescriptor.isRepeated()) {
                zg0.p("hasField() can only be called on non-repeated fields.");
                return false;
            }
            if (j2Var.a.get(fieldDescriptor) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        j2 j2Var = this.a;
        if (j2Var == null) {
            return true;
        }
        int i2 = 0;
        while (true) {
            int size = j2Var.a.b.size();
            sn9 sn9Var = j2Var.a;
            if (i2 >= size) {
                Iterator it = sn9Var.d().iterator();
                while (it.hasNext()) {
                    if (!l2.s((Map.Entry) it.next())) {
                        break;
                    }
                }
                return true;
            }
            if (!l2.s(sn9Var.c(i2))) {
                break;
            }
            i2++;
        }
        return false;
    }

    public final void j(GeneratedMessageV3.ExtendableMessage extendableMessage) {
        sn9 sn9Var;
        if (extendableMessage.extensions != null) {
            g();
            j2 j2Var = this.a;
            l2 l2Var = extendableMessage.extensions;
            j2Var.a();
            int i2 = 0;
            while (true) {
                int size = l2Var.a.b.size();
                sn9Var = l2Var.a;
                if (i2 >= size) {
                    break;
                }
                j2Var.d(sn9Var.c(i2));
                i2++;
            }
            Iterator it = sn9Var.d().iterator();
            while (it.hasNext()) {
                j2Var.d((Map.Entry) it.next());
            }
            onChanged();
        }
    }

    public final void k(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        if (!fieldDescriptor.isExtension()) {
            setField(fieldDescriptor, obj);
            return;
        }
        m(fieldDescriptor);
        g();
        this.a.g(fieldDescriptor, obj);
        onChanged();
    }

    public final void l(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
        if (!fieldDescriptor.isExtension()) {
            setRepeatedField(fieldDescriptor, i2, obj);
            return;
        }
        m(fieldDescriptor);
        g();
        this.a.h(fieldDescriptor, i2, obj);
        onChanged();
    }

    public final void m(Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.getContainingType() == getDescriptorForType()) {
            return;
        }
        zg0.p("FieldDescriptor does not match message type.");
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
    public final Message.Builder newBuilderForField(Descriptors.FieldDescriptor fieldDescriptor) {
        return fieldDescriptor.isExtension() ? new q1(fieldDescriptor.getMessageType()) : super.newBuilderForField(fieldDescriptor);
    }
}

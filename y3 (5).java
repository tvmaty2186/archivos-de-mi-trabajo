package com.explorestack.protobuf;

import defpackage.my5;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class y3 extends AbstractMessage.Builder {
    public final a4 a;
    public Object b;
    public Object c;
    public boolean d;
    public boolean e;

    public y3(a4 a4Var, Object obj, Object obj2, boolean z, boolean z2) {
        this.a = a4Var;
        this.b = obj;
        this.c = obj2;
        this.d = z;
        this.e = z2;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b4 build() {
        b4 b4Var = new b4(this.a, this.b, this.c);
        if (b4Var.isInitialized()) {
            return b4Var;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) b4Var);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message buildPartial() {
        return new b4(this.a, this.b, this.c);
    }

    public final void c(Descriptors.FieldDescriptor fieldDescriptor) {
        Descriptors.Descriptor containingType = fieldDescriptor.getContainingType();
        a4 a4Var = this.a;
        if (containingType == a4Var.e) {
            return;
        }
        my5.j("Wrong FieldDescriptor \"", fieldDescriptor.getFullName(), "\" used in message \"", a4Var.e.getFullName());
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        c(fieldDescriptor);
        int number = fieldDescriptor.getNumber();
        a4 a4Var = this.a;
        if (number == 1) {
            this.b = a4Var.b;
            this.d = false;
            return this;
        }
        this.c = a4Var.d;
        this.e = false;
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final y3 mo379clone() {
        return new y3(this.a, this.b, this.c, this.d, this.e);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Map getAllFields() {
        TreeMap treeMap = new TreeMap();
        for (Descriptors.FieldDescriptor fieldDescriptor : this.a.e.getFields()) {
            if (hasField(fieldDescriptor)) {
                treeMap.put(fieldDescriptor, getField(fieldDescriptor));
            }
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        a4 a4Var = this.a;
        return new b4(a4Var, a4Var.b, a4Var.d);
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return this.a.e;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        c(fieldDescriptor);
        Object obj = fieldDescriptor.getNumber() == 1 ? this.b : this.c;
        return fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.ENUM ? fieldDescriptor.m385getEnumType().findValueByNumberCreatingIfUnknown(((Integer) obj).intValue()) : obj;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return k5.c;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        c(fieldDescriptor);
        return fieldDescriptor.getNumber() == 1 ? this.d : this.e;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        Object obj = this.c;
        if (this.a.c.getJavaType() == WireFormat$JavaType.MESSAGE) {
            return ((MessageLite) obj).isInitialized();
        }
        return true;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder newBuilderForField(Descriptors.FieldDescriptor fieldDescriptor) {
        c(fieldDescriptor);
        if (fieldDescriptor.getNumber() == 2 && fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            return ((Message) this.c).newBuilderForType();
        }
        throw new RuntimeException("\"" + fieldDescriptor.getFullName() + "\" is not a message value field.");
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        c(fieldDescriptor);
        if (fieldDescriptor.getNumber() == 1) {
            this.b = obj;
            this.d = true;
            return this;
        }
        if (fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.ENUM) {
            obj = Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).getNumber());
        } else if (fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && obj != null) {
            a4 a4Var = this.a;
            if (!a4Var.d.getClass().isInstance(obj)) {
                obj = ((Message) a4Var.d).toBuilder().mergeFrom((Message) obj).build();
            }
        }
        this.c = obj;
        this.e = true;
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite buildPartial() {
        return new b4(this.a, this.b, this.c);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        a4 a4Var = this.a;
        return new b4(a4Var, a4Var.b, a4Var.d);
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setUnknownFields(k5 k5Var) {
        return this;
    }
}

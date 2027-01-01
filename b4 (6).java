package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.my5;
import java.io.IOException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b4 extends AbstractMessage {
    public final Object a;
    public final Object b;
    public final a4 c;
    public volatile int d;

    public b4(j jVar, a2 a2Var, a4 a4Var) throws InvalidProtocolBufferException {
        this.d = -1;
        try {
            this.c = a4Var;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntryA = c4.a(jVar, a2Var, a4Var);
            this.a = simpleImmutableEntryA.getKey();
            this.b = simpleImmutableEntryA.getValue();
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(this);
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
        }
    }

    public final void b(Descriptors.FieldDescriptor fieldDescriptor) {
        Descriptors.Descriptor containingType = fieldDescriptor.getContainingType();
        a4 a4Var = this.c;
        if (containingType == a4Var.e) {
            return;
        }
        my5.j("Wrong FieldDescriptor \"", fieldDescriptor.getFullName(), "\" used in message \"", a4Var.e.getFullName());
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final y3 newBuilderForType() {
        a4 a4Var = this.c;
        return new y3(a4Var, a4Var.b, a4Var.d, false, false);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Map getAllFields() {
        TreeMap treeMap = new TreeMap();
        for (Descriptors.FieldDescriptor fieldDescriptor : this.c.e.getFields()) {
            b(fieldDescriptor);
            treeMap.put(fieldDescriptor, getField(fieldDescriptor));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        a4 a4Var = this.c;
        return new b4(a4Var, a4Var.b, a4Var.d);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return this.c.e;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        b(fieldDescriptor);
        Object obj = fieldDescriptor.getNumber() == 1 ? this.a : this.b;
        return fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.ENUM ? fieldDescriptor.m385getEnumType().findValueByNumberCreatingIfUnknown(((Integer) obj).intValue()) : obj;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final il7 getParserForType() {
        return this.c.f;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public final int getSerializedSize() {
        if (this.d != -1) {
            return this.d;
        }
        a4 a4Var = this.c;
        Object obj = this.a;
        Object obj2 = this.b;
        int iG = l2.g(a4Var.c, 2, obj2) + l2.g(a4Var.a, 1, obj);
        this.d = iG;
        return iG;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return k5.c;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        b(fieldDescriptor);
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        if (this.c.c.getJavaType() == WireFormat$JavaType.MESSAGE) {
            return ((MessageLite) this.b).isInitialized();
        }
        return true;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final Message.Builder toBuilder() {
        return new y3(this.c, this.a, this.b, true, true);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public final void writeTo(n nVar) {
        a4 a4Var = this.c;
        l2.A(nVar, a4Var.a, 1, this.a);
        l2.A(nVar, a4Var.c, 2, this.b);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        a4 a4Var = this.c;
        return new b4(a4Var, a4Var.b, a4Var.d);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final MessageLite.Builder toBuilder() {
        return new y3(this.c, this.a, this.b, true, true);
    }

    public b4(a4 a4Var, Object obj, Object obj2) {
        this.d = -1;
        this.a = obj;
        this.b = obj2;
        this.c = a4Var;
    }

    public b4(Descriptors.Descriptor descriptor, WireFormat$FieldType wireFormat$FieldType, WireFormat$FieldType wireFormat$FieldType2, Serializable serializable) {
        this.d = -1;
        this.a = "";
        this.b = serializable;
        this.c = new a4(descriptor, this, wireFormat$FieldType, wireFormat$FieldType2);
    }
}

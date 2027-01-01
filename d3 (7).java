package com.explorestack.protobuf;

import defpackage.u35;
import defpackage.u64;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d3 extends AbstractMessage.Builder {
    private e3 builderParent;
    private boolean isClean;
    private u64 meAsParent;
    private k5 unknownFields = k5.c;

    public d3(e3 e3Var) {
        this.builderParent = e3Var;
    }

    public d3 addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        t3.b(internalGetFieldAccessorTable(), fieldDescriptor).c(this, obj);
        return this;
    }

    public final TreeMap b() {
        TreeMap treeMap = new TreeMap();
        List<Descriptors.FieldDescriptor> fields = internalGetFieldAccessorTable().a.getFields();
        int fieldCount = 0;
        while (fieldCount < fields.size()) {
            Descriptors.FieldDescriptor oneofFieldDescriptor = fields.get(fieldCount);
            Descriptors.OneofDescriptor containingOneof = oneofFieldDescriptor.getContainingOneof();
            if (containingOneof != null) {
                fieldCount += containingOneof.getFieldCount() - 1;
                if (hasOneof(containingOneof)) {
                    oneofFieldDescriptor = getOneofFieldDescriptor(containingOneof);
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                }
            } else if (oneofFieldDescriptor.isRepeated()) {
                List list = (List) getField(oneofFieldDescriptor);
                if (!list.isEmpty()) {
                    treeMap.put(oneofFieldDescriptor, list);
                }
            } else if (hasField(oneofFieldDescriptor)) {
                treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
            }
            fieldCount++;
        }
        return treeMap;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public d3 clear() {
        this.unknownFields = k5.c;
        onChanged();
        return this;
    }

    public d3 clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        t3.b(internalGetFieldAccessorTable(), fieldDescriptor).h(this);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public d3 clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        GeneratedMessageV3.invokeOrDie(t3.a(internalGetFieldAccessorTable(), oneofDescriptor).d, this, new Object[0]);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public d3 mo379clone() {
        d3 d3Var = (d3) getDefaultInstanceForType().newBuilderForType();
        d3Var.mergeFrom(buildPartial());
        return d3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    public void dispose() {
        this.builderParent = null;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        return Collections.unmodifiableMap(b());
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        Object objP = t3.b(internalGetFieldAccessorTable(), fieldDescriptor).p(this);
        return fieldDescriptor.isRepeated() ? Collections.unmodifiableList((List) objP) : objP;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).a(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        j3 j3VarA = t3.a(internalGetFieldAccessorTable(), oneofDescriptor);
        Descriptors.FieldDescriptor fieldDescriptor = j3VarA.e;
        if (fieldDescriptor != null) {
            if (hasField(fieldDescriptor)) {
                return fieldDescriptor;
            }
            return null;
        }
        int number = ((u35) GeneratedMessageV3.invokeOrDie(j3VarA.c, this, new Object[0])).getNumber();
        if (number > 0) {
            return j3VarA.a.findFieldByNumber(number);
        }
        return null;
    }

    public e3 getParentForChildren() {
        if (this.meAsParent == null) {
            this.meAsParent = new u64(this);
        }
        return this.meAsParent;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).b(this, i2);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).i(this, i2);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).o(this);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).f(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageOrBuilder
    public boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        j3 j3VarA = t3.a(internalGetFieldAccessorTable(), oneofDescriptor);
        Descriptors.FieldDescriptor fieldDescriptor = j3VarA.e;
        if (fieldDescriptor != null) {
            return hasField(fieldDescriptor);
        }
        return ((u35) GeneratedMessageV3.invokeOrDie(j3VarA.c, this, new Object[0])).getNumber() != 0;
    }

    public abstract t3 internalGetFieldAccessorTable();

    public d4 internalGetMapField(int i2) {
        throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
    }

    public d4 internalGetMutableMapField(int i2) {
        throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
    }

    public boolean isClean() {
        return this.isClean;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    public void markClean() {
        this.isClean = true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public d3 mergeUnknownFields(k5 k5Var) {
        k5 k5Var2 = this.unknownFields;
        i5 i5VarB = k5.b();
        i5VarB.i(k5Var2);
        i5VarB.i(k5Var);
        return setUnknownFields(i5VarB.build());
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public Message.Builder newBuilderForField(Descriptors.FieldDescriptor fieldDescriptor) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).n();
    }

    public void onBuilt() {
        if (this.builderParent != null) {
            markClean();
        }
    }

    public final void onChanged() {
        e3 e3Var;
        if (!this.isClean || (e3Var = this.builderParent) == null) {
            return;
        }
        e3Var.markDirty();
        this.isClean = false;
    }

    public d3 setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        t3.b(internalGetFieldAccessorTable(), fieldDescriptor).j(this, obj);
        return this;
    }

    public d3 setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
        t3.b(internalGetFieldAccessorTable(), fieldDescriptor).m(this, i2, obj);
        return this;
    }

    public d3 setUnknownFields(k5 k5Var) {
        this.unknownFields = k5Var;
        onChanged();
        return this;
    }

    public d3 setUnknownFieldsProto3(k5 k5Var) {
        this.unknownFields = k5Var;
        onChanged();
        return this;
    }
}

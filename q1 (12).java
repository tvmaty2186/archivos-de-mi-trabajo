package com.explorestack.protobuf;

import defpackage.kd4;
import defpackage.zg0;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class q1 extends AbstractMessage.Builder {
    public final Descriptors.Descriptor a;
    public final Descriptors.FieldDescriptor[] c;
    public l2 b = new l2();
    public k5 d = k5.c;

    public q1(Descriptors.Descriptor descriptor) {
        this.a = descriptor;
        this.c = new Descriptors.FieldDescriptor[descriptor.toProto().getOneofDeclCount()];
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        l(fieldDescriptor);
        i();
        this.b.a(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final r1 build() {
        if (isInitialized()) {
            return buildPartial();
        }
        l2 l2Var = this.b;
        Descriptors.FieldDescriptor[] fieldDescriptorArr = this.c;
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) new r1(this.a, l2Var, (Descriptors.FieldDescriptor[]) Arrays.copyOf(fieldDescriptorArr, fieldDescriptorArr.length), this.d));
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final r1 buildPartial() {
        Descriptors.Descriptor descriptor = this.a;
        if (descriptor.getOptions().getMapEntry()) {
            for (Descriptors.FieldDescriptor fieldDescriptor : descriptor.getFields()) {
                if (fieldDescriptor.isOptional() && !this.b.q(fieldDescriptor)) {
                    Descriptors.FieldDescriptor.JavaType javaType = fieldDescriptor.getJavaType();
                    Descriptors.FieldDescriptor.JavaType javaType2 = Descriptors.FieldDescriptor.JavaType.MESSAGE;
                    l2 l2Var = this.b;
                    if (javaType == javaType2) {
                        l2Var.y(fieldDescriptor, r1.b(fieldDescriptor.getMessageType()));
                    } else {
                        l2Var.y(fieldDescriptor, fieldDescriptor.getDefaultValue());
                    }
                }
            }
        }
        this.b.v();
        l2 l2Var2 = this.b;
        Descriptors.FieldDescriptor[] fieldDescriptorArr = this.c;
        return new r1(descriptor, l2Var2, (Descriptors.FieldDescriptor[]) Arrays.copyOf(fieldDescriptorArr, fieldDescriptorArr.length), this.d);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        f(fieldDescriptor);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        if (oneofDescriptor.getContainingType() != this.a) {
            zg0.p("OneofDescriptor does not match message type.");
            return null;
        }
        Descriptors.FieldDescriptor fieldDescriptor = this.c[oneofDescriptor.getIndex()];
        if (fieldDescriptor != null) {
            f(fieldDescriptor);
        }
        return this;
    }

    public final void e() {
        l2 l2Var = this.b;
        if (l2Var.b) {
            this.b = new l2();
        } else {
            l2Var.a.clear();
            l2Var.c = false;
        }
        this.d = k5.c;
    }

    public final void f(Descriptors.FieldDescriptor fieldDescriptor) {
        l(fieldDescriptor);
        i();
        Descriptors.OneofDescriptor containingOneof = fieldDescriptor.getContainingOneof();
        if (containingOneof != null) {
            int index = containingOneof.getIndex();
            Descriptors.FieldDescriptor[] fieldDescriptorArr = this.c;
            if (fieldDescriptorArr[index] == fieldDescriptor) {
                fieldDescriptorArr[index] = null;
            }
        }
        this.b.b(fieldDescriptor);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final q1 mo379clone() {
        q1 q1Var = new q1(this.a);
        q1Var.b.w(this.b);
        q1Var.k(this.d);
        Descriptors.FieldDescriptor[] fieldDescriptorArr = q1Var.c;
        Descriptors.FieldDescriptor[] fieldDescriptorArr2 = this.c;
        System.arraycopy(fieldDescriptorArr2, 0, fieldDescriptorArr, 0, fieldDescriptorArr2.length);
        return q1Var;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Map getAllFields() {
        return this.b.j();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return r1.b(this.a);
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return this.a;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        l(fieldDescriptor);
        Object objK = this.b.k(fieldDescriptor);
        if (objK != null) {
            return objK;
        }
        if (fieldDescriptor.isRepeated()) {
            return Collections.EMPTY_LIST;
        }
        return fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? r1.b(fieldDescriptor.getMessageType()) : fieldDescriptor.getDefaultValue();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder getFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor) {
        throw new UnsupportedOperationException("getFieldBuilder() called on a dynamic message type.");
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        if (oneofDescriptor.getContainingType() == this.a) {
            return this.c[oneofDescriptor.getIndex()];
        }
        zg0.p("OneofDescriptor does not match message type.");
        return null;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        l(fieldDescriptor);
        return this.b.n(fieldDescriptor, i2);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a dynamic message type.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        l(fieldDescriptor);
        return this.b.o(fieldDescriptor);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.d;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        l(fieldDescriptor);
        return this.b.q(fieldDescriptor);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        if (oneofDescriptor.getContainingType() == this.a) {
            return this.c[oneofDescriptor.getIndex()] != null;
        }
        zg0.p("OneofDescriptor does not match message type.");
        return false;
    }

    public final void i() {
        l2 l2Var = this.b;
        if (l2Var.b) {
            this.b = l2Var.clone();
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return r1.c(this.a, this.b);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final q1 mergeFrom(Message message) {
        if (!(message instanceof r1)) {
            return (q1) super.mergeFrom(message);
        }
        r1 r1Var = (r1) message;
        Descriptors.FieldDescriptor[] fieldDescriptorArr = r1Var.c;
        if (r1Var.a != this.a) {
            zg0.p("mergeFrom(Message) can only merge messages of the same type.");
            return null;
        }
        i();
        this.b.w(r1Var.b);
        k(r1Var.d);
        int i2 = 0;
        while (true) {
            Descriptors.FieldDescriptor[] fieldDescriptorArr2 = this.c;
            if (i2 >= fieldDescriptorArr2.length) {
                return this;
            }
            Descriptors.FieldDescriptor fieldDescriptor = fieldDescriptorArr2[i2];
            if (fieldDescriptor == null) {
                fieldDescriptorArr2[i2] = fieldDescriptorArr[i2];
            } else {
                Descriptors.FieldDescriptor fieldDescriptor2 = fieldDescriptorArr[i2];
                if (fieldDescriptor2 != null && fieldDescriptor != fieldDescriptor2) {
                    this.b.b(fieldDescriptor);
                    fieldDescriptorArr2[i2] = fieldDescriptorArr[i2];
                }
            }
            i2++;
        }
    }

    public final void k(k5 k5Var) {
        k5 k5Var2 = this.d;
        i5 i5VarB = k5.b();
        i5VarB.i(k5Var2);
        i5VarB.i(k5Var);
        this.d = i5VarB.build();
    }

    public final void l(Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.getContainingType() == this.a) {
            return;
        }
        zg0.p("FieldDescriptor does not match message type.");
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        k(k5Var);
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder newBuilderForField(Descriptors.FieldDescriptor fieldDescriptor) {
        l(fieldDescriptor);
        if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            return new q1(fieldDescriptor.getMessageType());
        }
        zg0.p("newBuilderForField is only valid for fields with message type.");
        return null;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        l(fieldDescriptor);
        i();
        if (fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.ENUM) {
            if (fieldDescriptor.isRepeated()) {
                for (Object obj2 : (List) obj) {
                    Charset charset = w3.a;
                    obj2.getClass();
                    if (!(obj2 instanceof Descriptors.EnumValueDescriptor)) {
                        zg0.p("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
                        return null;
                    }
                }
            } else {
                Charset charset2 = w3.a;
                obj.getClass();
                if (!(obj instanceof Descriptors.EnumValueDescriptor)) {
                    zg0.p("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
                    return null;
                }
            }
        }
        Descriptors.OneofDescriptor containingOneof = fieldDescriptor.getContainingOneof();
        if (containingOneof != null) {
            int index = containingOneof.getIndex();
            Descriptors.FieldDescriptor[] fieldDescriptorArr = this.c;
            Descriptors.FieldDescriptor fieldDescriptor2 = fieldDescriptorArr[index];
            if (fieldDescriptor2 != null && fieldDescriptor2 != fieldDescriptor) {
                this.b.b(fieldDescriptor2);
            }
            fieldDescriptorArr[index] = fieldDescriptor;
        } else if (fieldDescriptor.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO3 && !fieldDescriptor.isRepeated() && fieldDescriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE && obj.equals(fieldDescriptor.getDefaultValue())) {
            this.b.b(fieldDescriptor);
            return this;
        }
        this.b.y(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
        l(fieldDescriptor);
        i();
        l2 l2Var = this.b;
        l2Var.getClass();
        if (!fieldDescriptor.isRepeated()) {
            zg0.p("getRepeatedField() can only be called on repeated fields.");
            return null;
        }
        Object objK = l2Var.k(fieldDescriptor);
        if (objK == null) {
            kd4.l();
            return null;
        }
        l2.z(fieldDescriptor, obj);
        ((List) objK).set(i2, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setUnknownFields(k5 k5Var) {
        this.d = k5Var;
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeUnknownFields(k5 k5Var) {
        k(k5Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        return r1.b(this.a);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        if (oneofDescriptor.getContainingType() == this.a) {
            Descriptors.FieldDescriptor fieldDescriptor = this.c[oneofDescriptor.getIndex()];
            if (fieldDescriptor != null) {
                f(fieldDescriptor);
            }
            return this;
        }
        zg0.p("OneofDescriptor does not match message type.");
        return null;
    }
}

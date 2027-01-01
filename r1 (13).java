package com.explorestack.protobuf;

import defpackage.il7;
import defpackage.sn9;
import defpackage.zg0;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class r1 extends AbstractMessage {
    public final Descriptors.Descriptor a;
    public final l2 b;
    public final Descriptors.FieldDescriptor[] c;
    public final k5 d;
    public int e = -1;

    public r1(Descriptors.Descriptor descriptor, l2 l2Var, Descriptors.FieldDescriptor[] fieldDescriptorArr, k5 k5Var) {
        this.a = descriptor;
        this.b = l2Var;
        this.c = fieldDescriptorArr;
        this.d = k5Var;
    }

    public static r1 b(Descriptors.Descriptor descriptor) {
        return new r1(descriptor, l2.d, new Descriptors.FieldDescriptor[descriptor.toProto().getOneofDeclCount()], k5.c);
    }

    public static boolean c(Descriptors.Descriptor descriptor, l2 l2Var) {
        for (Descriptors.FieldDescriptor fieldDescriptor : descriptor.getFields()) {
            if (fieldDescriptor.isRequired() && !l2Var.q(fieldDescriptor)) {
                return false;
            }
        }
        return l2Var.r();
    }

    public final void d(Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.getContainingType() == this.a) {
            return;
        }
        zg0.p("FieldDescriptor does not match message type.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Map getAllFields() {
        return this.b.j();
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return b(this.a);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return this.a;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        d(fieldDescriptor);
        Object objK = this.b.k(fieldDescriptor);
        if (objK != null) {
            return objK;
        }
        if (fieldDescriptor.isRepeated()) {
            return Collections.EMPTY_LIST;
        }
        return fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? b(fieldDescriptor.getMessageType()) : fieldDescriptor.getDefaultValue();
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        if (oneofDescriptor.getContainingType() == this.a) {
            return this.c[oneofDescriptor.getIndex()];
        }
        zg0.p("OneofDescriptor does not match message type.");
        return null;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final il7 getParserForType() {
        return new p1(this);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        d(fieldDescriptor);
        return this.b.n(fieldDescriptor, i2);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        d(fieldDescriptor);
        return this.b.o(fieldDescriptor);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public final int getSerializedSize() {
        int iP;
        int serializedSize;
        int i2 = this.e;
        if (i2 != -1) {
            return i2;
        }
        boolean messageSetWireFormat = this.a.getOptions().getMessageSetWireFormat();
        k5 k5Var = this.d;
        l2 l2Var = this.b;
        if (messageSetWireFormat) {
            iP = l2Var.l();
            serializedSize = k5Var.a();
        } else {
            iP = l2Var.p();
            serializedSize = k5Var.getSerializedSize();
        }
        int i3 = serializedSize + iP;
        this.e = i3;
        return i3;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.d;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        d(fieldDescriptor);
        return this.b.q(fieldDescriptor);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public final boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        if (oneofDescriptor.getContainingType() == this.a) {
            return this.c[oneofDescriptor.getIndex()] != null;
        }
        zg0.p("OneofDescriptor does not match message type.");
        return false;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return c(this.a, this.b);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final Message.Builder newBuilderForType() {
        return new q1(this.a);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final Message.Builder toBuilder() {
        return new q1(this.a).mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public final void writeTo(n nVar) throws IOException {
        boolean messageSetWireFormat = this.a.getOptions().getMessageSetWireFormat();
        k5 k5Var = this.d;
        int i2 = 0;
        l2 l2Var = this.b;
        if (messageSetWireFormat) {
            sn9 sn9Var = l2Var.a;
            while (i2 < sn9Var.b.size()) {
                l2.D(sn9Var.c(i2), nVar);
                i2++;
            }
            Iterator it = sn9Var.d().iterator();
            while (it.hasNext()) {
                l2.D((Map.Entry) it.next(), nVar);
            }
            k5Var.c(nVar);
            return;
        }
        sn9 sn9Var2 = l2Var.a;
        while (i2 < sn9Var2.b.size()) {
            Map.Entry entryC = sn9Var2.c(i2);
            l2.C((k2) entryC.getKey(), entryC.getValue(), nVar);
            i2++;
        }
        for (Map.Entry entry : sn9Var2.d()) {
            l2.C((k2) entry.getKey(), entry.getValue(), nVar);
        }
        k5Var.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        return b(this.a);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final MessageLite.Builder newBuilderForType() {
        return new q1(this.a);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public final MessageLite.Builder toBuilder() {
        return new q1(this.a).mergeFrom(this);
    }
}

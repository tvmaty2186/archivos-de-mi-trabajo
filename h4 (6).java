package com.explorestack.protobuf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface h4 {
    void a(z1 z1Var, Descriptors.Descriptor descriptor, int i2);

    h4 addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj);

    h4 b(Descriptors.FieldDescriptor fieldDescriptor, r1 r1Var);

    Message c(j jVar, a2 a2Var, Descriptors.FieldDescriptor fieldDescriptor);

    MessageReflection$MergeTarget$ContainerType d();

    Message e(j jVar, a2 a2Var, Descriptors.FieldDescriptor fieldDescriptor);

    Object f();

    void g(z1 z1Var, String str);

    Descriptors.Descriptor getDescriptorForType();

    Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

    WireFormat$Utf8Validation h(Descriptors.FieldDescriptor fieldDescriptor);

    boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

    boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

    h4 setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj);
}

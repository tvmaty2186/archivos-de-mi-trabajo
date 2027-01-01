package com.explorestack.protobuf.adcom;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.p4;
import defpackage.cg;
import defpackage.j2b;
import defpackage.p57;
import defpackage.w35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum DeliveryMethod implements p4 {
    DELIVERY_METHOD_INVALID(0),
    DELIVERY_METHOD_STREAMING(1),
    DELIVERY_METHOD_PROGRESSIVE(2),
    DELIVERY_METHOD_DOWNLOAD(3),
    UNRECOGNIZED(-1);

    public static final int DELIVERY_METHOD_DOWNLOAD_VALUE = 3;
    public static final int DELIVERY_METHOD_INVALID_VALUE = 0;
    public static final int DELIVERY_METHOD_PROGRESSIVE_VALUE = 2;
    public static final int DELIVERY_METHOD_STREAMING_VALUE = 1;
    private final int value;
    private static final w35 internalValueMap = new p57(7);
    private static final DeliveryMethod[] VALUES = values();

    DeliveryMethod(int i2) {
        this.value = i2;
    }

    public static DeliveryMethod forNumber(int i2) {
        if (i2 == 0) {
            return DELIVERY_METHOD_INVALID;
        }
        if (i2 == 1) {
            return DELIVERY_METHOD_STREAMING;
        }
        if (i2 == 2) {
            return DELIVERY_METHOD_PROGRESSIVE;
        }
        if (i2 != 3) {
            return null;
        }
        return DELIVERY_METHOD_DOWNLOAD;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return cg.F0.getEnumTypes().get(8);
    }

    public static w35 internalGetValueMap() {
        return internalValueMap;
    }

    public static DeliveryMethod valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
        if (enumValueDescriptor.getType() == getDescriptor()) {
            return enumValueDescriptor.getIndex() == -1 ? UNRECOGNIZED : VALUES[enumValueDescriptor.getIndex()];
        }
        zg0.p("EnumValueDescriptor is not for this type.");
        return null;
    }

    public final Descriptors.EnumDescriptor getDescriptorForType() {
        return getDescriptor();
    }

    @Override // defpackage.u35
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        zg0.p("Can't get the number of an unknown enum value.");
        return 0;
    }

    public final Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this != UNRECOGNIZED) {
            return getDescriptor().getValues().get(ordinal());
        }
        j2b.h("Can't get the descriptor of an unrecognized enum value.");
        return null;
    }

    @Deprecated
    public static DeliveryMethod valueOf(int i2) {
        return forNumber(i2);
    }
}

package com.explorestack.protobuf.adcom;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.p4;
import defpackage.cg;
import defpackage.j2b;
import defpackage.w35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum DeviceType implements p4 {
    DEVICE_TYPE_INVALID(0),
    DEVICE_TYPE_MOBILE(1),
    DEVICE_TYPE_CTV(3),
    DEVICE_TYPE_PHONE_DEVICE(4),
    DEVICE_TYPE_TABLET(5),
    DEVICE_TYPE_TV_BOX(7),
    UNRECOGNIZED(-1);

    public static final int DEVICE_TYPE_CTV_VALUE = 3;
    public static final int DEVICE_TYPE_INVALID_VALUE = 0;
    public static final int DEVICE_TYPE_MOBILE_VALUE = 1;
    public static final int DEVICE_TYPE_PHONE_DEVICE_VALUE = 4;
    public static final int DEVICE_TYPE_TABLET_VALUE = 5;
    public static final int DEVICE_TYPE_TV_BOX_VALUE = 7;
    private final int value;
    private static final w35 internalValueMap = new w35() { // from class: com.explorestack.protobuf.adcom.DeviceType.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public DeviceType m400findValueByNumber(int i2) {
            return DeviceType.forNumber(i2);
        }
    };
    private static final DeviceType[] VALUES = values();

    DeviceType(int i2) {
        this.value = i2;
    }

    public static DeviceType forNumber(int i2) {
        if (i2 == 0) {
            return DEVICE_TYPE_INVALID;
        }
        if (i2 == 1) {
            return DEVICE_TYPE_MOBILE;
        }
        if (i2 == 3) {
            return DEVICE_TYPE_CTV;
        }
        if (i2 == 4) {
            return DEVICE_TYPE_PHONE_DEVICE;
        }
        if (i2 == 5) {
            return DEVICE_TYPE_TABLET;
        }
        if (i2 != 7) {
            return null;
        }
        return DEVICE_TYPE_TV_BOX;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return cg.F0.getEnumTypes().get(9);
    }

    public static w35 internalGetValueMap() {
        return internalValueMap;
    }

    public static DeviceType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
    public static DeviceType valueOf(int i2) {
        return forNumber(i2);
    }
}

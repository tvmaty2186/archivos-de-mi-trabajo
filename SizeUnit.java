package com.explorestack.protobuf.adcom;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.p4;
import defpackage.cg;
import defpackage.j2b;
import defpackage.w35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum SizeUnit implements p4 {
    SIZE_UNIT_INVALID(0),
    SIZE_UNIT_DIPS(1),
    SIZE_UNIT_INCHES(2),
    SIZE_UNIT_CENTIMETERS(3),
    UNRECOGNIZED(-1);

    public static final int SIZE_UNIT_CENTIMETERS_VALUE = 3;
    public static final int SIZE_UNIT_DIPS_VALUE = 1;
    public static final int SIZE_UNIT_INCHES_VALUE = 2;
    public static final int SIZE_UNIT_INVALID_VALUE = 0;
    private final int value;
    private static final w35 internalValueMap = new w35() { // from class: com.explorestack.protobuf.adcom.SizeUnit.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public SizeUnit m415findValueByNumber(int i2) {
            return SizeUnit.forNumber(i2);
        }
    };
    private static final SizeUnit[] VALUES = values();

    SizeUnit(int i2) {
        this.value = i2;
    }

    public static SizeUnit forNumber(int i2) {
        if (i2 == 0) {
            return SIZE_UNIT_INVALID;
        }
        if (i2 == 1) {
            return SIZE_UNIT_DIPS;
        }
        if (i2 == 2) {
            return SIZE_UNIT_INCHES;
        }
        if (i2 != 3) {
            return null;
        }
        return SIZE_UNIT_CENTIMETERS;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return cg.F0.getEnumTypes().get(28);
    }

    public static w35 internalGetValueMap() {
        return internalValueMap;
    }

    public static SizeUnit valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
    public static SizeUnit valueOf(int i2) {
        return forNumber(i2);
    }
}

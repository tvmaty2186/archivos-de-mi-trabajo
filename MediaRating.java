package com.explorestack.protobuf.adcom;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.p4;
import defpackage.cg;
import defpackage.ib9;
import defpackage.j2b;
import defpackage.w35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum MediaRating implements p4 {
    MEDIA_RATING_INVALID(0),
    MEDIA_RATING_ALL_AUDIENCES(1),
    MEDIA_RATING_EVERYONE_OVER_AGE_12(2),
    MEDIA_RATING_MATURE_AUDIENCES(3),
    UNRECOGNIZED(-1);

    public static final int MEDIA_RATING_ALL_AUDIENCES_VALUE = 1;
    public static final int MEDIA_RATING_EVERYONE_OVER_AGE_12_VALUE = 2;
    public static final int MEDIA_RATING_INVALID_VALUE = 0;
    public static final int MEDIA_RATING_MATURE_AUDIENCES_VALUE = 3;
    private final int value;
    private static final w35 internalValueMap = new ib9(13);
    private static final MediaRating[] VALUES = values();

    MediaRating(int i2) {
        this.value = i2;
    }

    public static MediaRating forNumber(int i2) {
        if (i2 == 0) {
            return MEDIA_RATING_INVALID;
        }
        if (i2 == 1) {
            return MEDIA_RATING_ALL_AUDIENCES;
        }
        if (i2 == 2) {
            return MEDIA_RATING_EVERYONE_OVER_AGE_12;
        }
        if (i2 != 3) {
            return null;
        }
        return MEDIA_RATING_MATURE_AUDIENCES;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return cg.F0.getEnumTypes().get(19);
    }

    public static w35 internalGetValueMap() {
        return internalValueMap;
    }

    public static MediaRating valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
    public static MediaRating valueOf(int i2) {
        return forNumber(i2);
    }
}

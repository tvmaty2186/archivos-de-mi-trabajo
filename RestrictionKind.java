package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.p4;
import defpackage.j2b;
import defpackage.w35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum RestrictionKind implements p4 {
    RESTRICTION_KIND_NONE(0),
    RESTRICTION_KIND_COPPA(1),
    RESTRICTION_KIND_NON_PERSONALIZED(2),
    RESTRICTION_KIND_GDPR_NO_CONSENT(3),
    RESTRICTION_KIND_CCPA_OPT_OUT(4),
    UNRECOGNIZED(-1);

    public static final int RESTRICTION_KIND_CCPA_OPT_OUT_VALUE = 4;
    public static final int RESTRICTION_KIND_COPPA_VALUE = 1;
    public static final int RESTRICTION_KIND_GDPR_NO_CONSENT_VALUE = 3;
    public static final int RESTRICTION_KIND_NONE_VALUE = 0;
    public static final int RESTRICTION_KIND_NON_PERSONALIZED_VALUE = 2;
    private final int value;
    private static final w35 internalValueMap = new w35() { // from class: io.bidmachine.protobuf.sdk.RestrictionKind.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public RestrictionKind m795findValueByNumber(int i2) {
            return RestrictionKind.forNumber(i2);
        }
    };
    private static final RestrictionKind[] VALUES = values();

    RestrictionKind(int i2) {
        this.value = i2;
    }

    public static RestrictionKind forNumber(int i2) {
        if (i2 == 0) {
            return RESTRICTION_KIND_NONE;
        }
        if (i2 == 1) {
            return RESTRICTION_KIND_COPPA;
        }
        if (i2 == 2) {
            return RESTRICTION_KIND_NON_PERSONALIZED;
        }
        if (i2 == 3) {
            return RESTRICTION_KIND_GDPR_NO_CONSENT;
        }
        if (i2 != 4) {
            return null;
        }
        return RESTRICTION_KIND_CCPA_OPT_OUT;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return SDKContextProto.getDescriptor().getEnumTypes().get(0);
    }

    public static w35 internalGetValueMap() {
        return internalValueMap;
    }

    public static RestrictionKind valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
    public static RestrictionKind valueOf(int i2) {
        return forNumber(i2);
    }
}

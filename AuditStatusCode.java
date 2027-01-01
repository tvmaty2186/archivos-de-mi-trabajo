package com.explorestack.protobuf.adcom;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.p4;
import defpackage.cg;
import defpackage.j2b;
import defpackage.u57;
import defpackage.w35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum AuditStatusCode implements p4 {
    AUDIT_STATUS_CODE_INVALID(0),
    AUDIT_STATUS_CODE_PENDING_AUDIT(1),
    AUDIT_STATUS_CODE_PRE_APPROVED(2),
    AUDIT_STATUS_CODE_APPROVED(3),
    AUDIT_STATUS_CODE_DENIED(4),
    AUDIT_STATUS_CODE_CHANGED(5),
    UNRECOGNIZED(-1);

    public static final int AUDIT_STATUS_CODE_APPROVED_VALUE = 3;
    public static final int AUDIT_STATUS_CODE_CHANGED_VALUE = 5;
    public static final int AUDIT_STATUS_CODE_DENIED_VALUE = 4;
    public static final int AUDIT_STATUS_CODE_INVALID_VALUE = 0;
    public static final int AUDIT_STATUS_CODE_PENDING_AUDIT_VALUE = 1;
    public static final int AUDIT_STATUS_CODE_PRE_APPROVED_VALUE = 2;
    private final int value;
    private static final w35 internalValueMap = new u57(4);
    private static final AuditStatusCode[] VALUES = values();

    AuditStatusCode(int i2) {
        this.value = i2;
    }

    public static AuditStatusCode forNumber(int i2) {
        if (i2 == 0) {
            return AUDIT_STATUS_CODE_INVALID;
        }
        if (i2 == 1) {
            return AUDIT_STATUS_CODE_PENDING_AUDIT;
        }
        if (i2 == 2) {
            return AUDIT_STATUS_CODE_PRE_APPROVED;
        }
        if (i2 == 3) {
            return AUDIT_STATUS_CODE_APPROVED;
        }
        if (i2 == 4) {
            return AUDIT_STATUS_CODE_DENIED;
        }
        if (i2 != 5) {
            return null;
        }
        return AUDIT_STATUS_CODE_CHANGED;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return cg.F0.getEnumTypes().get(0);
    }

    public static w35 internalGetValueMap() {
        return internalValueMap;
    }

    public static AuditStatusCode valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
    public static AuditStatusCode valueOf(int i2) {
        return forNumber(i2);
    }
}

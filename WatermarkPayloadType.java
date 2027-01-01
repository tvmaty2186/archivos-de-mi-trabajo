package io.bidmachine.protobuf.rendering;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.p4;
import defpackage.j2b;
import defpackage.w35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum WatermarkPayloadType implements p4 {
    WM_PAYLOAD_UNSPECIFIED(0),
    WM_PAYLOAD_BID_ID(1),
    WM_PAYLOAD_RAW_CRID(2),
    UNRECOGNIZED(-1);

    public static final int WM_PAYLOAD_BID_ID_VALUE = 1;
    public static final int WM_PAYLOAD_RAW_CRID_VALUE = 2;
    public static final int WM_PAYLOAD_UNSPECIFIED_VALUE = 0;
    private final int value;
    private static final w35 internalValueMap = new w35() { // from class: io.bidmachine.protobuf.rendering.WatermarkPayloadType.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public WatermarkPayloadType m789findValueByNumber(int i2) {
            return WatermarkPayloadType.forNumber(i2);
        }
    };
    private static final WatermarkPayloadType[] VALUES = values();

    WatermarkPayloadType(int i2) {
        this.value = i2;
    }

    public static WatermarkPayloadType forNumber(int i2) {
        if (i2 == 0) {
            return WM_PAYLOAD_UNSPECIFIED;
        }
        if (i2 == 1) {
            return WM_PAYLOAD_BID_ID;
        }
        if (i2 != 2) {
            return null;
        }
        return WM_PAYLOAD_RAW_CRID;
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return RenderingProto.getDescriptor().getEnumTypes().get(1);
    }

    public static w35 internalGetValueMap() {
        return internalValueMap;
    }

    public static WatermarkPayloadType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
    public static WatermarkPayloadType valueOf(int i2) {
        return forNumber(i2);
    }
}

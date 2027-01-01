package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.p4;
import defpackage.j2b;
import defpackage.w35;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum ErrorReasonAnalytics implements p4 {
    ERROR_REASON_ANALYTICS_INVALID(0),
    ERROR_REASON_ANALYTICS_UNDEFINED(2000),
    ERROR_REASON_ANALYTICS_MONITOR_UNDEFINED(2100),
    ERROR_REASON_ANALYTICS_MONITOR_NO_CONTENT(ERROR_REASON_ANALYTICS_MONITOR_NO_CONTENT_VALUE),
    ERROR_REASON_ANALYTICS_MONITOR_BAD_CONTENT(ERROR_REASON_ANALYTICS_MONITOR_BAD_CONTENT_VALUE),
    ERROR_REASON_ANALYTICS_READER_UNDEFINED(ERROR_REASON_ANALYTICS_READER_UNDEFINED_VALUE),
    ERROR_REASON_ANALYTICS_READER_NO_CONTENT(ERROR_REASON_ANALYTICS_READER_NO_CONTENT_VALUE),
    ERROR_REASON_ANALYTICS_READER_BAD_CONTENT(ERROR_REASON_ANALYTICS_READER_BAD_CONTENT_VALUE),
    ERROR_REASON_ANALYTICS_READER_NO_ACCESS(ERROR_REASON_ANALYTICS_READER_NO_ACCESS_VALUE),
    UNRECOGNIZED(-1);

    public static final int ERROR_REASON_ANALYTICS_INVALID_VALUE = 0;
    public static final int ERROR_REASON_ANALYTICS_MONITOR_BAD_CONTENT_VALUE = 2102;
    public static final int ERROR_REASON_ANALYTICS_MONITOR_NO_CONTENT_VALUE = 2101;
    public static final int ERROR_REASON_ANALYTICS_MONITOR_UNDEFINED_VALUE = 2100;
    public static final int ERROR_REASON_ANALYTICS_READER_BAD_CONTENT_VALUE = 2202;
    public static final int ERROR_REASON_ANALYTICS_READER_NO_ACCESS_VALUE = 2203;
    public static final int ERROR_REASON_ANALYTICS_READER_NO_CONTENT_VALUE = 2201;
    public static final int ERROR_REASON_ANALYTICS_READER_UNDEFINED_VALUE = 2200;
    public static final int ERROR_REASON_ANALYTICS_UNDEFINED_VALUE = 2000;
    private final int value;
    private static final w35 internalValueMap = new w35() { // from class: io.bidmachine.protobuf.sdk.ErrorReasonAnalytics.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public ErrorReasonAnalytics m790findValueByNumber(int i2) {
            return ErrorReasonAnalytics.forNumber(i2);
        }
    };
    private static final ErrorReasonAnalytics[] VALUES = values();

    ErrorReasonAnalytics(int i2) {
        this.value = i2;
    }

    public static ErrorReasonAnalytics forNumber(int i2) {
        if (i2 == 0) {
            return ERROR_REASON_ANALYTICS_INVALID;
        }
        if (i2 == 2000) {
            return ERROR_REASON_ANALYTICS_UNDEFINED;
        }
        switch (i2) {
            case 2100:
                return ERROR_REASON_ANALYTICS_MONITOR_UNDEFINED;
            case ERROR_REASON_ANALYTICS_MONITOR_NO_CONTENT_VALUE:
                return ERROR_REASON_ANALYTICS_MONITOR_NO_CONTENT;
            case ERROR_REASON_ANALYTICS_MONITOR_BAD_CONTENT_VALUE:
                return ERROR_REASON_ANALYTICS_MONITOR_BAD_CONTENT;
            default:
                switch (i2) {
                    case ERROR_REASON_ANALYTICS_READER_UNDEFINED_VALUE:
                        return ERROR_REASON_ANALYTICS_READER_UNDEFINED;
                    case ERROR_REASON_ANALYTICS_READER_NO_CONTENT_VALUE:
                        return ERROR_REASON_ANALYTICS_READER_NO_CONTENT;
                    case ERROR_REASON_ANALYTICS_READER_BAD_CONTENT_VALUE:
                        return ERROR_REASON_ANALYTICS_READER_BAD_CONTENT;
                    case ERROR_REASON_ANALYTICS_READER_NO_ACCESS_VALUE:
                        return ERROR_REASON_ANALYTICS_READER_NO_ACCESS;
                    default:
                        return null;
                }
        }
    }

    public static final Descriptors.EnumDescriptor getDescriptor() {
        return SDKErrorsProto.getDescriptor().getEnumTypes().get(0);
    }

    public static w35 internalGetValueMap() {
        return internalValueMap;
    }

    public static ErrorReasonAnalytics valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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
    public static ErrorReasonAnalytics valueOf(int i2) {
        return forNumber(i2);
    }
}

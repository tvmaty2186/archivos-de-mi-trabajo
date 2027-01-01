package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o5 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int CLIENT_FAILURE_TYPE_FIELD_NUMBER = 1;
    private static final o5 DEFAULT_INSTANCE;
    private static volatile Parser<o5> PARSER;
    private int bitField0_;
    private int clientFailureType_;

    static {
        o5 o5Var = new o5();
        DEFAULT_INSTANCE = o5Var;
        GeneratedMessageLite.registerDefaultInstance(o5.class, o5Var);
    }

    public static void a(o5 o5Var, MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes) {
        o5Var.getClass();
        o5Var.clientFailureType_ = metricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes.getNumber();
        o5Var.bitField0_ |= 1;
    }

    public static l5 c() {
        return (l5) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (d5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new o5();
            case 2:
                return new l5(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"bitField0_", "clientFailureType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<o5> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (o5.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                cp.g();
            case 7:
                return null;
        }
    }
}

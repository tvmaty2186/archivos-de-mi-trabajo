package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c2 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int BATTERY_STATUS_FIELD_NUMBER = 2;
    private static final c2 DEFAULT_INSTANCE;
    public static final int LOW_POW_MODE_FIELD_NUMBER = 3;
    public static final int MAX_BATTERY_LEVEL_FIELD_NUMBER = 1;
    private static volatile Parser<c2> PARSER;
    private int batteryStatus_;
    private int bitField0_;
    private boolean lowPowMode_;
    private int maxBatteryLevel_;

    static {
        c2 c2Var = new c2();
        DEFAULT_INSTANCE = c2Var;
        GeneratedMessageLite.registerDefaultInstance(c2.class, c2Var);
    }

    public static void a(c2 c2Var, BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus) {
        c2Var.getClass();
        c2Var.batteryStatus_ = bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.getNumber();
        c2Var.bitField0_ |= 2;
    }

    public static void b(c2 c2Var, boolean z) {
        c2Var.bitField0_ |= 4;
        c2Var.lowPowMode_ = z;
    }

    public static void c(c2 c2Var, int i2) {
        c2Var.bitField0_ |= 1;
        c2Var.maxBatteryLevel_ = i2;
    }

    public static b2 e() {
        return (b2) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (i1.a[methodToInvoke.ordinal()]) {
            case 1:
                return new c2();
            case 2:
                return new b2(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဌ\u0001\u0003ဇ\u0002", new Object[]{"bitField0_", "maxBatteryLevel_", "batteryStatus_", "lowPowMode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<c2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (c2.class) {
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

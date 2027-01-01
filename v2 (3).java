package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v2 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final v2 DEFAULT_INSTANCE;
    public static final int MCC_FIELD_NUMBER = 3;
    public static final int MNC_FIELD_NUMBER = 4;
    private static volatile Parser<v2> PARSER = null;
    public static final int RESTRICTED_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private int mcc_;
    private int mnc_;
    private boolean restricted_;
    private int type_;

    static {
        v2 v2Var = new v2();
        DEFAULT_INSTANCE = v2Var;
        GeneratedMessageLite.registerDefaultInstance(v2.class, v2Var);
    }

    public static void a(v2 v2Var, int i2) {
        v2Var.bitField0_ |= 4;
        v2Var.mcc_ = i2;
    }

    public static void b(v2 v2Var, int i2) {
        v2Var.bitField0_ |= 8;
        v2Var.mnc_ = i2;
    }

    public static void c(v2 v2Var, boolean z) {
        v2Var.bitField0_ |= 2;
        v2Var.restricted_ = z;
    }

    public static void d(v2 v2Var, BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType) {
        v2Var.getClass();
        v2Var.type_ = bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.getNumber();
        v2Var.bitField0_ |= 1;
    }

    public static s2 f() {
        return (s2) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (i1.a[methodToInvoke.ordinal()]) {
            case 1:
                return new v2();
            case 2:
                return new s2(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဋ\u0002\u0004ဋ\u0003", new Object[]{"bitField0_", "type_", "restricted_", "mcc_", "mnc_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<v2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (v2.class) {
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

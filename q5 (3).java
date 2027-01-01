package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q5 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final q5 DEFAULT_INSTANCE;
    private static volatile Parser<q5> PARSER = null;
    public static final int SERVER_HTTP_STATUS_FIELD_NUMBER = 1;
    private int bitField0_;
    private int serverHttpStatus_;

    static {
        q5 q5Var = new q5();
        DEFAULT_INSTANCE = q5Var;
        GeneratedMessageLite.registerDefaultInstance(q5.class, q5Var);
    }

    public static void a(q5 q5Var, int i2) {
        q5Var.bitField0_ |= 1;
        q5Var.serverHttpStatus_ = i2;
    }

    public static p5 c() {
        return (p5) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (d5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new q5();
            case 2:
                return new p5(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဋ\u0000", new Object[]{"bitField0_", "serverHttpStatus_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<q5> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (q5.class) {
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

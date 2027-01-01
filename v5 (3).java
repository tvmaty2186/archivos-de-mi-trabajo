package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v5 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final v5 DEFAULT_INSTANCE;
    public static final int FAILURE_FIELD_NUMBER = 2;
    public static final int LATENCY_MS_FIELD_NUMBER = 3;
    private static volatile Parser<v5> PARSER = null;
    public static final int SUCCESS_FIELD_NUMBER = 1;
    private int bitField0_;
    private int initStatusCase_ = 0;
    private Object initStatus_;
    private long latencyMs_;

    static {
        v5 v5Var = new v5();
        DEFAULT_INSTANCE = v5Var;
        GeneratedMessageLite.registerDefaultInstance(v5.class, v5Var);
    }

    public static void a(v5 v5Var, r5 r5Var) {
        v5Var.getClass();
        r5Var.getClass();
        v5Var.initStatus_ = r5Var;
        v5Var.initStatusCase_ = 2;
    }

    public static void b(v5 v5Var, long j) {
        v5Var.bitField0_ |= 1;
        v5Var.latencyMs_ = j;
    }

    public static void c(v5 v5Var, t5 t5Var) {
        v5Var.getClass();
        t5Var.getClass();
        v5Var.initStatus_ = t5Var;
        v5Var.initStatusCase_ = 1;
    }

    public static u5 e() {
        return (u5) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (d5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new v5();
            case 2:
                return new u5(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003ဃ\u0000", new Object[]{"initStatus_", "initStatusCase_", "bitField0_", t5.class, r5.class, "latencyMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<v5> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (v5.class) {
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

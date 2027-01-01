package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p2 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final p2 DEFAULT_INSTANCE;
    public static final int IMP_COUNTS_FIELD_NUMBER = 4;
    public static final int LAST_IMP_TS_FIELD_NUMBER = 2;
    private static volatile Parser<p2> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_START_TS_FIELD_NUMBER = 3;
    private o2 impCounts_;
    private long lastImpTs_;
    private String sessionId_ = "";
    private long sessionStartTs_;

    static {
        p2 p2Var = new p2();
        DEFAULT_INSTANCE = p2Var;
        GeneratedMessageLite.registerDefaultInstance(p2.class, p2Var);
    }

    public static void a(p2 p2Var, o2 o2Var) {
        p2Var.getClass();
        o2Var.getClass();
        p2Var.impCounts_ = o2Var;
    }

    public static void b(p2 p2Var, long j) {
        p2Var.lastImpTs_ = j;
    }

    public static void c(p2 p2Var, String str) {
        p2Var.getClass();
        str.getClass();
        p2Var.sessionId_ = str;
    }

    public static void d(p2 p2Var, long j) {
        p2Var.sessionStartTs_ = j;
    }

    public static m2 f() {
        return (m2) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (i1.a[methodToInvoke.ordinal()]) {
            case 1:
                return new p2();
            case 2:
                return new m2(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\t", new Object[]{"sessionId_", "lastImpTs_", "sessionStartTs_", "impCounts_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<p2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (p2.class) {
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

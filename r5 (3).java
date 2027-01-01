package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r5 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int CLIENT_ERROR_FIELD_NUMBER = 2;
    private static final r5 DEFAULT_INSTANCE;
    private static volatile Parser<r5> PARSER = null;
    public static final int SERVER_ERROR_FIELD_NUMBER = 1;
    private int errorTypeCase_ = 0;
    private Object errorType_;

    static {
        r5 r5Var = new r5();
        DEFAULT_INSTANCE = r5Var;
        GeneratedMessageLite.registerDefaultInstance(r5.class, r5Var);
    }

    public static void a(r5 r5Var, o5 o5Var) {
        r5Var.getClass();
        o5Var.getClass();
        r5Var.errorType_ = o5Var;
        r5Var.errorTypeCase_ = 2;
    }

    public static void b(r5 r5Var, q5 q5Var) {
        r5Var.getClass();
        q5Var.getClass();
        r5Var.errorType_ = q5Var;
        r5Var.errorTypeCase_ = 1;
    }

    public static k5 d() {
        return (k5) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (d5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new r5();
            case 2:
                return new k5(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"errorType_", "errorTypeCase_", q5.class, o5.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<r5> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (r5.class) {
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

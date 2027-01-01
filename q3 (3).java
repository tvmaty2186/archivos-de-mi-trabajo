package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q3 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final q3 DEFAULT_INSTANCE;
    public static final int EVENT_ID_FIELD_NUMBER = 2;
    public static final int LEVELPLAY_FIELD_NUMBER = 4;
    public static final int MAX_FIELD_NUMBER = 3;
    private static volatile Parser<q3> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private Object platform_;
    private int platformCase_ = 0;
    private String sessionId_ = "";
    private String eventId_ = "";

    static {
        q3 q3Var = new q3();
        DEFAULT_INSTANCE = q3Var;
        GeneratedMessageLite.registerDefaultInstance(q3.class, q3Var);
    }

    public static void a(q3 q3Var, String str) {
        q3Var.getClass();
        str.getClass();
        q3Var.eventId_ = str;
    }

    public static void b(q3 q3Var, w3 w3Var) {
        q3Var.getClass();
        w3Var.getClass();
        q3Var.platform_ = w3Var;
        q3Var.platformCase_ = 3;
    }

    public static void c(q3 q3Var, String str) {
        q3Var.getClass();
        str.getClass();
        q3Var.sessionId_ = str;
    }

    public static p3 e() {
        return (p3) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (o3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new q3();
            case 2:
                return new p3(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003<\u0000\u0004<\u0000", new Object[]{"platform_", "platformCase_", "sessionId_", "eventId_", w3.class, u3.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<q3> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (q3.class) {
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

    public final String getEventId() {
        return this.eventId_;
    }

    public final String getSessionId() {
        return this.sessionId_;
    }
}

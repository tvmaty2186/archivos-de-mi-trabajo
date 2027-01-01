package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a7 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int ADVERTISING_ID_FIELD_NUMBER = 3;
    public static final int APP_BACKGROUNDING_INTERACTION_FIELD_NUMBER = 103;
    public static final int APP_FIELD_NUMBER = 5;
    public static final int APP_FOREGROUNDING_INTERACTION_FIELD_NUMBER = 102;
    public static final int CLICK_INTERACTION_FIELD_NUMBER = 101;
    public static final int CLIENT_TIMESTAMP_FIELD_NUMBER = 2;
    private static final a7 DEFAULT_INSTANCE;
    public static final int DEVICE_FIELD_NUMBER = 4;
    public static final int IMP_INTERACTION_FIELD_NUMBER = 100;
    public static final int MREF_FIELD_NUMBER = 1;
    public static final int NETWORK_FIELD_NUMBER = 6;
    private static volatile Parser<a7> PARSER = null;
    public static final int SDK_FIELD_NUMBER = 7;
    private y5 app_;
    private long clientTimestamp_;
    private n6 device_;
    private Object infoExt_;
    private v6 network_;
    private r6 sdk_;
    private int infoExtCase_ = 0;
    private String mref_ = "";
    private String advertisingId_ = "";

    static {
        a7 a7Var = new a7();
        DEFAULT_INSTANCE = a7Var;
        GeneratedMessageLite.registerDefaultInstance(a7.class, a7Var);
    }

    public static void a(a7 a7Var, String str) {
        a7Var.getClass();
        a7Var.advertisingId_ = str;
    }

    public static void b(a7 a7Var, y5 y5Var) {
        a7Var.getClass();
        y5Var.getClass();
        a7Var.app_ = y5Var;
    }

    public static void c(a7 a7Var, a6 a6Var) {
        a7Var.getClass();
        a6Var.getClass();
        a7Var.infoExt_ = a6Var;
        a7Var.infoExtCase_ = 103;
    }

    public static void d(a7 a7Var, c6 c6Var) {
        a7Var.getClass();
        c6Var.getClass();
        a7Var.infoExt_ = c6Var;
        a7Var.infoExtCase_ = 102;
    }

    public static void e(a7 a7Var, j6 j6Var) {
        a7Var.getClass();
        j6Var.getClass();
        a7Var.infoExt_ = j6Var;
        a7Var.infoExtCase_ = 101;
    }

    public static void f(a7 a7Var, long j) {
        a7Var.clientTimestamp_ = j;
    }

    public static void g(a7 a7Var, n6 n6Var) {
        a7Var.getClass();
        n6Var.getClass();
        a7Var.device_ = n6Var;
    }

    public static void h(a7 a7Var, p6 p6Var) {
        a7Var.getClass();
        p6Var.getClass();
        a7Var.infoExt_ = p6Var;
        a7Var.infoExtCase_ = 100;
    }

    public static void i(a7 a7Var, String str) {
        a7Var.getClass();
        str.getClass();
        a7Var.mref_ = str;
    }

    public static void j(a7 a7Var, v6 v6Var) {
        a7Var.getClass();
        v6Var.getClass();
        a7Var.network_ = v6Var;
    }

    public static void k(a7 a7Var, r6 r6Var) {
        a7Var.getClass();
        r6Var.getClass();
        a7Var.sdk_ = r6Var;
    }

    public static d6 m() {
        return (d6) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (w5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new a7();
            case 2:
                return new d6(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001g\u000b\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003Ȉ\u0004\t\u0005\t\u0006\t\u0007\td<\u0000e<\u0000f<\u0000g<\u0000", new Object[]{"infoExt_", "infoExtCase_", "mref_", "clientTimestamp_", "advertisingId_", "device_", "app_", "network_", "sdk_", p6.class, j6.class, c6.class, a6.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<a7> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (a7.class) {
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

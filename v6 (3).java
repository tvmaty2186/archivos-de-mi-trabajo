package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v6 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int CARRIER_FIELD_NUMBER = 2;
    public static final int CONNECTION_TYPE_FIELD_NUMBER = 1;
    private static final v6 DEFAULT_INSTANCE;
    private static volatile Parser<v6> PARSER;
    private String carrier_ = "";
    private int connectionType_;

    static {
        v6 v6Var = new v6();
        DEFAULT_INSTANCE = v6Var;
        GeneratedMessageLite.registerDefaultInstance(v6.class, v6Var);
    }

    public static void a(v6 v6Var, String str) {
        v6Var.getClass();
        v6Var.carrier_ = str;
    }

    public static void b(v6 v6Var, UserIntent$UserAdInteractionExt$Network$ConnectionType userIntent$UserAdInteractionExt$Network$ConnectionType) {
        v6Var.getClass();
        v6Var.connectionType_ = userIntent$UserAdInteractionExt$Network$ConnectionType.getNumber();
    }

    public static s6 d() {
        return (s6) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (w5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new v6();
            case 2:
                return new s6(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"connectionType_", "carrier_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<v6> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (v6.class) {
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

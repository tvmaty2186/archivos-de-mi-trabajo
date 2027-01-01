package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r6 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int ADAPTER_VER_FIELD_NUMBER = 2;
    public static final int CORE_VER_FIELD_NUMBER = 1;
    private static final r6 DEFAULT_INSTANCE;
    private static volatile Parser<r6> PARSER;
    private String coreVer_ = "";
    private String adapterVer_ = "";

    static {
        r6 r6Var = new r6();
        DEFAULT_INSTANCE = r6Var;
        GeneratedMessageLite.registerDefaultInstance(r6.class, r6Var);
    }

    public static void a(r6 r6Var) {
        r6Var.getClass();
        r6Var.coreVer_ = BuildConfig.SDK_VERSION_NAME;
    }

    public static q6 c() {
        return (q6) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (w5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new r6();
            case 2:
                return new q6(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"coreVer_", "adapterVer_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<r6> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (r6.class) {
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

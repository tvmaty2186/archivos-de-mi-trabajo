package com.moloco.sdk;

import android.os.Build;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n6 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final n6 DEFAULT_INSTANCE;
    public static final int MODEL_FIELD_NUMBER = 3;
    public static final int OS_FIELD_NUMBER = 1;
    public static final int OS_VER_FIELD_NUMBER = 2;
    private static volatile Parser<n6> PARSER = null;
    public static final int SCREEN_SCALE_FIELD_NUMBER = 4;
    private int os_;
    private float screenScale_;
    private String osVer_ = "";
    private String model_ = "";

    static {
        n6 n6Var = new n6();
        DEFAULT_INSTANCE = n6Var;
        GeneratedMessageLite.registerDefaultInstance(n6.class, n6Var);
    }

    public static void a(n6 n6Var, String str) {
        n6Var.getClass();
        n6Var.model_ = str;
    }

    public static void b(n6 n6Var, UserIntent$UserAdInteractionExt$Device$OsType userIntent$UserAdInteractionExt$Device$OsType) {
        n6Var.getClass();
        n6Var.os_ = userIntent$UserAdInteractionExt$Device$OsType.getNumber();
    }

    public static void c(n6 n6Var) {
        String str = Build.VERSION.RELEASE;
        n6Var.getClass();
        str.getClass();
        n6Var.osVer_ = str;
    }

    public static void d(n6 n6Var, float f) {
        n6Var.screenScale_ = f;
    }

    public static k6 f() {
        return (k6) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (w5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new n6();
            case 2:
                return new k6(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004\u0001", new Object[]{"os_", "osVer_", "model_", "screenScale_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<n6> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (n6.class) {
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

package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o2 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int BANNER_FIELD_NUMBER = 4;
    private static final o2 DEFAULT_INSTANCE;
    public static final int INTERSTITIAL_FIELD_NUMBER = 1;
    public static final int MREC_FIELD_NUMBER = 3;
    public static final int NATIVE_FIELD_NUMBER = 5;
    private static volatile Parser<o2> PARSER = null;
    public static final int REWARDED_FIELD_NUMBER = 2;
    private int banner_;
    private int interstitial_;
    private int mrec_;
    private int native_;
    private int rewarded_;

    static {
        o2 o2Var = new o2();
        DEFAULT_INSTANCE = o2Var;
        GeneratedMessageLite.registerDefaultInstance(o2.class, o2Var);
    }

    public static void a(o2 o2Var, int i2) {
        o2Var.banner_ = i2;
    }

    public static void b(o2 o2Var, int i2) {
        o2Var.interstitial_ = i2;
    }

    public static void c(o2 o2Var, int i2) {
        o2Var.mrec_ = i2;
    }

    public static void d(o2 o2Var, int i2) {
        o2Var.native_ = i2;
    }

    public static void e(o2 o2Var, int i2) {
        o2Var.rewarded_ = i2;
    }

    public static n2 g() {
        return (n2) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (i1.a[methodToInvoke.ordinal()]) {
            case 1:
                return new o2();
            case 2:
                return new n2(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004\u0005\u0004", new Object[]{"interstitial_", "rewarded_", "mrec_", "banner_", "native_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<o2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (o2.class) {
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

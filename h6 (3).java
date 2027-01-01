package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h6 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final h6 DEFAULT_INSTANCE;
    private static volatile Parser<h6> PARSER = null;
    public static final int POS_FIELD_NUMBER = 2;
    public static final int SIZE_FIELD_NUMBER = 3;
    public static final int TYPE_FIELD_NUMBER = 1;
    private x6 pos_;
    private z6 size_;
    private int type_;

    static {
        h6 h6Var = new h6();
        DEFAULT_INSTANCE = h6Var;
        GeneratedMessageLite.registerDefaultInstance(h6.class, h6Var);
    }

    public static void a(h6 h6Var, x6 x6Var) {
        h6Var.getClass();
        x6Var.getClass();
        h6Var.pos_ = x6Var;
    }

    public static void b(h6 h6Var, z6 z6Var) {
        h6Var.getClass();
        z6Var.getClass();
        h6Var.size_ = z6Var;
    }

    public static void c(h6 h6Var, UserIntent$UserAdInteractionExt$Button$Type userIntent$UserAdInteractionExt$Button$Type) {
        h6Var.getClass();
        h6Var.type_ = userIntent$UserAdInteractionExt$Button$Type.getNumber();
    }

    public static e6 e() {
        return (e6) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (w5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new h6();
            case 2:
                return new e6(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\t\u0003\t", new Object[]{"type_", "pos_", "size_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<h6> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (h6.class) {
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

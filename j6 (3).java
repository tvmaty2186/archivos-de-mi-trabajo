package com.moloco.sdk;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j6 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int BUTTONS_FIELD_NUMBER = 5;
    public static final int CLICK_POS_FIELD_NUMBER = 1;
    private static final j6 DEFAULT_INSTANCE;
    private static volatile Parser<j6> PARSER = null;
    public static final int SCREEN_SIZE_FIELD_NUMBER = 2;
    public static final int VIEW_POS_FIELD_NUMBER = 3;
    public static final int VIEW_SIZE_FIELD_NUMBER = 4;
    private Internal.ProtobufList<h6> buttons_ = GeneratedMessageLite.emptyProtobufList();
    private x6 clickPos_;
    private z6 screenSize_;
    private x6 viewPos_;
    private z6 viewSize_;

    static {
        j6 j6Var = new j6();
        DEFAULT_INSTANCE = j6Var;
        GeneratedMessageLite.registerDefaultInstance(j6.class, j6Var);
    }

    public static void a(j6 j6Var, ArrayList arrayList) {
        Internal.ProtobufList<h6> protobufList = j6Var.buttons_;
        if (!protobufList.isModifiable()) {
            j6Var.buttons_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
        AbstractMessageLite.addAll((Iterable) arrayList, (List) j6Var.buttons_);
    }

    public static void b(j6 j6Var, x6 x6Var) {
        j6Var.getClass();
        x6Var.getClass();
        j6Var.clickPos_ = x6Var;
    }

    public static void c(j6 j6Var, z6 z6Var) {
        j6Var.getClass();
        j6Var.screenSize_ = z6Var;
    }

    public static void d(j6 j6Var, x6 x6Var) {
        j6Var.getClass();
        x6Var.getClass();
        j6Var.viewPos_ = x6Var;
    }

    public static void e(j6 j6Var, z6 z6Var) {
        j6Var.getClass();
        z6Var.getClass();
        j6Var.viewSize_ = z6Var;
    }

    public static i6 g() {
        return (i6) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (w5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new j6();
            case 2:
                return new i6(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\t\u0002\t\u0003\t\u0004\t\u0005\u001b", new Object[]{"clickPos_", "screenSize_", "viewPos_", "viewSize_", "buttons_", h6.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<j6> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (j6.class) {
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

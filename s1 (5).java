package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s1 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int ACCESSIBILITY_CAPTIONING_ENABLED_FIELD_NUMBER = 1;
    public static final int ACCESSIBILITY_LARGE_POINTER_ICON_FIELD_NUMBER = 2;
    private static final s1 DEFAULT_INSTANCE;
    public static final int FONT_SCALE_FIELD_NUMBER = 4;
    private static volatile Parser<s1> PARSER = null;
    public static final int REDUCE_BRIGHT_COLORS_ACTIVATED_FIELD_NUMBER = 3;
    private boolean accessibilityCaptioningEnabled_;
    private boolean accessibilityLargePointerIcon_;
    private int bitField0_;
    private float fontScale_;
    private boolean reduceBrightColorsActivated_;

    static {
        s1 s1Var = new s1();
        DEFAULT_INSTANCE = s1Var;
        GeneratedMessageLite.registerDefaultInstance(s1.class, s1Var);
    }

    public static void a(s1 s1Var, boolean z) {
        s1Var.bitField0_ |= 1;
        s1Var.accessibilityCaptioningEnabled_ = z;
    }

    public static void b(s1 s1Var, boolean z) {
        s1Var.bitField0_ |= 2;
        s1Var.accessibilityLargePointerIcon_ = z;
    }

    public static void c(s1 s1Var, float f) {
        s1Var.bitField0_ |= 8;
        s1Var.fontScale_ = f;
    }

    public static void d(s1 s1Var, boolean z) {
        s1Var.bitField0_ |= 4;
        s1Var.reduceBrightColorsActivated_ = z;
    }

    public static r1 f() {
        return (r1) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (i1.a[methodToInvoke.ordinal()]) {
            case 1:
                return new s1();
            case 2:
                return new r1(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ခ\u0003", new Object[]{"bitField0_", "accessibilityCaptioningEnabled_", "accessibilityLargePointerIcon_", "reduceBrightColorsActivated_", "fontScale_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<s1> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (s1.class) {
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

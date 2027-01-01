package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x2 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int CCPA_FIELD_NUMBER = 1;
    public static final int COPPA_FIELD_NUMBER = 3;
    private static final x2 DEFAULT_INSTANCE;
    public static final int GDPR_FIELD_NUMBER = 2;
    private static volatile Parser<x2> PARSER = null;
    public static final int TCF_CONSENT_STRING_FIELD_NUMBER = 5;
    public static final int US_PRIVACY_FIELD_NUMBER = 4;
    private int bitField0_;
    private boolean ccpa_;
    private boolean coppa_;
    private boolean gdpr_;
    private String usPrivacy_ = "";
    private String tcfConsentString_ = "";

    static {
        x2 x2Var = new x2();
        DEFAULT_INSTANCE = x2Var;
        GeneratedMessageLite.registerDefaultInstance(x2.class, x2Var);
    }

    public static void a(x2 x2Var, boolean z) {
        x2Var.bitField0_ |= 1;
        x2Var.ccpa_ = z;
    }

    public static void b(x2 x2Var, boolean z) {
        x2Var.bitField0_ |= 4;
        x2Var.coppa_ = z;
    }

    public static void c(x2 x2Var, boolean z) {
        x2Var.bitField0_ |= 2;
        x2Var.gdpr_ = z;
    }

    public static void d(x2 x2Var, String str) {
        x2Var.getClass();
        x2Var.bitField0_ |= 16;
        x2Var.tcfConsentString_ = str;
    }

    public static void e(x2 x2Var, String str) {
        x2Var.getClass();
        str.getClass();
        x2Var.bitField0_ |= 8;
        x2Var.usPrivacy_ = str;
    }

    public static w2 g() {
        return (w2) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (i1.a[methodToInvoke.ordinal()]) {
            case 1:
                return new x2();
            case 2:
                return new w2(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ለ\u0003\u0005ለ\u0004", new Object[]{"bitField0_", "ccpa_", "gdpr_", "coppa_", "usPrivacy_", "tcfConsentString_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<x2> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (x2.class) {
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

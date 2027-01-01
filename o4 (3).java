package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o4 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int APP_BACKGROUND_TRACKING_URL_FIELD_NUMBER = 3;
    public static final int APP_FOREGROUND_TRACKING_URL_FIELD_NUMBER = 4;
    private static final o4 DEFAULT_INSTANCE;
    public static final int EVENT_COLLECTION_ENABLED_FIELD_NUMBER = 1;
    public static final int MREF_COLLECTION_ENABLED_FIELD_NUMBER = 2;
    private static volatile Parser<o4> PARSER;
    private String appBackgroundTrackingUrl_ = "";
    private String appForegroundTrackingUrl_ = "";
    private boolean eventCollectionEnabled_;
    private boolean mrefCollectionEnabled_;

    static {
        o4 o4Var = new o4();
        DEFAULT_INSTANCE = o4Var;
        GeneratedMessageLite.registerDefaultInstance(o4.class, o4Var);
    }

    public static o4 d() {
        return DEFAULT_INSTANCE;
    }

    public final String b() {
        return this.appBackgroundTrackingUrl_;
    }

    public final String c() {
        return this.appForegroundTrackingUrl_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (x3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new o4();
            case 2:
                return new n4(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003Ȉ\u0004Ȉ", new Object[]{"eventCollectionEnabled_", "mrefCollectionEnabled_", "appBackgroundTrackingUrl_", "appForegroundTrackingUrl_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<o4> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (o4.class) {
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

    public final boolean e() {
        return this.eventCollectionEnabled_;
    }

    public final boolean f() {
        return this.mrefCollectionEnabled_;
    }
}

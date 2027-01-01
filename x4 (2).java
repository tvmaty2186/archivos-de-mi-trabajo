package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x4 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final x4 DEFAULT_INSTANCE;
    public static final int ENABLED_FIELD_NUMBER = 1;
    private static volatile Parser<x4> PARSER = null;
    public static final int POLLING_INTERVAL_SECONDS_FIELD_NUMBER = 3;
    public static final int URL_FIELD_NUMBER = 2;
    private boolean enabled_;
    private int pollingIntervalSeconds_;
    private String url_ = "";

    static {
        x4 x4Var = new x4();
        DEFAULT_INSTANCE = x4Var;
        GeneratedMessageLite.registerDefaultInstance(x4.class, x4Var);
    }

    public static x4 b() {
        return DEFAULT_INSTANCE;
    }

    public final int c() {
        return this.pollingIntervalSeconds_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (x3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new x4();
            case 2:
                return new w4(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002Ȉ\u0003\u0004", new Object[]{"enabled_", "url_", "pollingIntervalSeconds_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<x4> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (x4.class) {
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

    public final String getUrl() {
        return this.url_;
    }
}

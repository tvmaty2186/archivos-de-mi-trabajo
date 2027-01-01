package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j3 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final j3 DEFAULT_INSTANCE;
    public static final int MIN_STREAMING_PLAYABLE_DURATION_ON_TIMEOUT_SECS_FIELD_NUMBER = 2;
    private static volatile Parser<j3> PARSER = null;
    public static final int STREAMING_CHUNK_SIZE_KILOBYTES_FIELD_NUMBER = 1;
    private int bitField0_;
    private double minStreamingPlayableDurationOnTimeoutSecs_;
    private long streamingChunkSizeKilobytes_;

    static {
        j3 j3Var = new j3();
        DEFAULT_INSTANCE = j3Var;
        GeneratedMessageLite.registerDefaultInstance(j3.class, j3Var);
    }

    public static j3 b() {
        return DEFAULT_INSTANCE;
    }

    public final double c() {
        return this.minStreamingPlayableDurationOnTimeoutSecs_;
    }

    public final long d() {
        return this.streamingChunkSizeKilobytes_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (d3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new j3();
            case 2:
                return new i3(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002က\u0001", new Object[]{"bitField0_", "streamingChunkSizeKilobytes_", "minStreamingPlayableDurationOnTimeoutSecs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<j3> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (j3.class) {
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

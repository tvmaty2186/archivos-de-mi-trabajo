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
public final class j5 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int COUNTS_FIELD_NUMBER = 1;
    private static final j5 DEFAULT_INSTANCE;
    public static final int DURATIONS_FIELD_NUMBER = 2;
    private static volatile Parser<j5> PARSER;
    private Internal.ProtobufList<g5> counts_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<i5> durations_ = GeneratedMessageLite.emptyProtobufList();

    static {
        j5 j5Var = new j5();
        DEFAULT_INSTANCE = j5Var;
        GeneratedMessageLite.registerDefaultInstance(j5.class, j5Var);
    }

    public static void a(j5 j5Var, ArrayList arrayList) {
        Internal.ProtobufList<g5> protobufList = j5Var.counts_;
        if (!protobufList.isModifiable()) {
            j5Var.counts_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
        AbstractMessageLite.addAll((Iterable) arrayList, (List) j5Var.counts_);
    }

    public static void b(j5 j5Var, ArrayList arrayList) {
        Internal.ProtobufList<i5> protobufList = j5Var.durations_;
        if (!protobufList.isModifiable()) {
            j5Var.durations_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
        AbstractMessageLite.addAll((Iterable) arrayList, (List) j5Var.durations_);
    }

    public static e5 d() {
        return (e5) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (d5.a[methodToInvoke.ordinal()]) {
            case 1:
                return new j5();
            case 2:
                return new e5(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"counts_", g5.class, "durations_", i5.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<j5> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (j5.class) {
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

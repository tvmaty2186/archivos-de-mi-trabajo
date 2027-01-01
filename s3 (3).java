package com.moloco.sdk;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s3 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    private static final s3 DEFAULT_INSTANCE;
    public static final int DEVICE_ID_FIELD_NUMBER = 1;
    public static final int EVENTS_FIELD_NUMBER = 6;
    public static final int IDFV_FIELD_NUMBER = 2;
    public static final int OS_FIELD_NUMBER = 3;
    private static volatile Parser<s3> PARSER = null;
    public static final int PUBLISHER_APP_ID_FIELD_NUMBER = 5;
    public static final int PUBLISHER_ID_FIELD_NUMBER = 4;
    private String deviceId_ = "";
    private String idfv_ = "";
    private String os_ = "";
    private String publisherId_ = "";
    private String publisherAppId_ = "";
    private Internal.ProtobufList<q3> events_ = GeneratedMessageLite.emptyProtobufList();

    static {
        s3 s3Var = new s3();
        DEFAULT_INSTANCE = s3Var;
        GeneratedMessageLite.registerDefaultInstance(s3.class, s3Var);
    }

    public static void a(s3 s3Var, Iterable iterable) {
        Internal.ProtobufList<q3> protobufList = s3Var.events_;
        if (!protobufList.isModifiable()) {
            s3Var.events_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
        AbstractMessageLite.addAll(iterable, (List) s3Var.events_);
    }

    public static void b(s3 s3Var, String str) {
        s3Var.getClass();
        s3Var.deviceId_ = str;
    }

    public static void c(s3 s3Var) {
        s3Var.getClass();
        s3Var.os_ = "Android";
    }

    public static void d(s3 s3Var, String str) {
        s3Var.getClass();
        str.getClass();
        s3Var.publisherAppId_ = str;
    }

    public static void e(s3 s3Var, String str) {
        s3Var.getClass();
        str.getClass();
        s3Var.publisherId_ = str;
    }

    public static r3 g() {
        return (r3) DEFAULT_INSTANCE.createBuilder();
    }

    public static s3 h(byte[] bArr) {
        return (s3) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (o3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new s3();
            case 2:
                return new r3(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u001b", new Object[]{"deviceId_", "idfv_", "os_", "publisherId_", "publisherAppId_", "events_", q3.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<s3> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (s3.class) {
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

    public final List getEventsList() {
        return this.events_;
    }
}

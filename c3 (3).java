package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c3 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int ACCESSIBILITY_INFO_FIELD_NUMBER = 11;
    public static final int AD_INFO_FIELD_NUMBER = 8;
    public static final int AUDIO_INFO_FIELD_NUMBER = 10;
    public static final int BATTERY_INFO_FIELD_NUMBER = 9;
    private static final c3 DEFAULT_INSTANCE;
    public static final int DEVICE_FIELD_NUMBER = 3;
    public static final int DIR_INFO_FIELD_NUMBER = 6;
    public static final int IDFV_FIELD_NUMBER = 1;
    public static final int IMP_LVL_REV_DATA_FIELD_NUMBER = 12;
    public static final int INFO_FIELD_NUMBER = 4;
    public static final int MEMORY_INFO_FIELD_NUMBER = 5;
    public static final int NETWORK_INFO_FIELD_NUMBER = 7;
    private static volatile Parser<c3> PARSER = null;
    public static final int PRIVACY_FIELD_NUMBER = 2;
    public static final int TEST_CONFIG_FIELD_NUMBER = 13;
    private s1 accessibilityInfo_;
    private u1 adInfo_;
    private y1 audioInfo_;
    private c2 batteryInfo_;
    private int bitField0_;
    private h2 device_;
    private j2 dirInfo_;
    private String idfv_ = "";
    private p2 impLvlRevData_;
    private z2 info_;
    private r2 memoryInfo_;
    private v2 networkInfo_;
    private x2 privacy_;
    private b3 testConfig_;

    static {
        c3 c3Var = new c3();
        DEFAULT_INSTANCE = c3Var;
        GeneratedMessageLite.registerDefaultInstance(c3.class, c3Var);
    }

    public static void a(c3 c3Var, s1 s1Var) {
        c3Var.getClass();
        s1Var.getClass();
        c3Var.accessibilityInfo_ = s1Var;
        c3Var.bitField0_ |= 256;
    }

    public static void b(c3 c3Var, u1 u1Var) {
        c3Var.getClass();
        u1Var.getClass();
        c3Var.adInfo_ = u1Var;
        c3Var.bitField0_ |= 32;
    }

    public static void c(c3 c3Var, y1 y1Var) {
        c3Var.getClass();
        y1Var.getClass();
        c3Var.audioInfo_ = y1Var;
        c3Var.bitField0_ |= 128;
    }

    public static void d(c3 c3Var, c2 c2Var) {
        c3Var.getClass();
        c2Var.getClass();
        c3Var.batteryInfo_ = c2Var;
        c3Var.bitField0_ |= 64;
    }

    public static void e(c3 c3Var, h2 h2Var) {
        c3Var.getClass();
        h2Var.getClass();
        c3Var.device_ = h2Var;
    }

    public static void f(c3 c3Var, j2 j2Var) {
        c3Var.getClass();
        j2Var.getClass();
        c3Var.dirInfo_ = j2Var;
        c3Var.bitField0_ |= 8;
    }

    public static void g(c3 c3Var, p2 p2Var) {
        c3Var.getClass();
        p2Var.getClass();
        c3Var.impLvlRevData_ = p2Var;
        c3Var.bitField0_ |= 512;
    }

    public static void h(c3 c3Var, z2 z2Var) {
        c3Var.getClass();
        z2Var.getClass();
        c3Var.info_ = z2Var;
        c3Var.bitField0_ |= 2;
    }

    public static void i(c3 c3Var, r2 r2Var) {
        c3Var.getClass();
        r2Var.getClass();
        c3Var.memoryInfo_ = r2Var;
        c3Var.bitField0_ |= 4;
    }

    public static void j(c3 c3Var, v2 v2Var) {
        c3Var.getClass();
        v2Var.getClass();
        c3Var.networkInfo_ = v2Var;
        c3Var.bitField0_ |= 16;
    }

    public static void k(c3 c3Var, x2 x2Var) {
        c3Var.getClass();
        x2Var.getClass();
        c3Var.privacy_ = x2Var;
    }

    public static void l(c3 c3Var, b3 b3Var) {
        c3Var.getClass();
        b3Var.getClass();
        c3Var.testConfig_ = b3Var;
        c3Var.bitField0_ |= 1024;
    }

    public static d2 n() {
        return (d2) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (i1.a[methodToInvoke.ordinal()]) {
            case 1:
                return new c3();
            case 2:
                return new d2(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001ለ\u0000\u0002\t\u0003\t\u0004ဉ\u0001\u0005ဉ\u0002\u0006ဉ\u0003\u0007ဉ\u0004\bဉ\u0005\tဉ\u0006\nဉ\u0007\u000bဉ\b\fဉ\t\rဉ\n", new Object[]{"bitField0_", "idfv_", "privacy_", "device_", "info_", "memoryInfo_", "dirInfo_", "networkInfo_", "adInfo_", "batteryInfo_", "audioInfo_", "accessibilityInfo_", "impLvlRevData_", "testConfig_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<c3> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (c3.class) {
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

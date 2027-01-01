package com.moloco.sdk;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import defpackage.cp;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s4 extends GeneratedMessageLite implements MessageLiteOrBuilder {
    public static final int CITY_FIELD_NUMBER = 6;
    public static final int COUNTRY_ISO2_CODE_FIELD_NUMBER = 2;
    public static final int COUNTRY_ISO3_CODE_FIELD_NUMBER = 1;
    private static final s4 DEFAULT_INSTANCE;
    public static final int LATITUDE_FIELD_NUMBER = 3;
    public static final int LONGITUDE_FIELD_NUMBER = 4;
    private static volatile Parser<s4> PARSER = null;
    public static final int REGION_FIELD_NUMBER = 7;
    public static final int ZIP_CODE_FIELD_NUMBER = 5;
    private float latitude_;
    private float longitude_;
    private String countryIso3Code_ = "";
    private String countryIso2Code_ = "";
    private String zipCode_ = "";
    private String city_ = "";
    private String region_ = "";

    static {
        s4 s4Var = new s4();
        DEFAULT_INSTANCE = s4Var;
        GeneratedMessageLite.registerDefaultInstance(s4.class, s4Var);
    }

    public final String b() {
        return this.city_;
    }

    public final String c() {
        return this.countryIso2Code_;
    }

    public final String d() {
        return this.countryIso3Code_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (x3.a[methodToInvoke.ordinal()]) {
            case 1:
                return new s4();
            case 2:
                return new r4(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0001\u0004\u0001\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"countryIso3Code_", "countryIso2Code_", "latitude_", "longitude_", "zipCode_", "city_", "region_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<s4> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (s4.class) {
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

    public final float e() {
        return this.latitude_;
    }

    public final float f() {
        return this.longitude_;
    }

    public final String g() {
        return this.zipCode_;
    }
}

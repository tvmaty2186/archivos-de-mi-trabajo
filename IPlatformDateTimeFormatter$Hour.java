package com.facebook.hermes.intl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.gx8;
import defpackage.pp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum IPlatformDateTimeFormatter$Hour {
    NUMERIC,
    DIGIT2,
    UNDEFINED;

    public String getSkeleonSymbol12() {
        int i2 = pp4.f3897h[ordinal()];
        if (i2 == 1) {
            return "h";
        }
        if (i2 == 2) {
            return "hh";
        }
        if (i2 == 3) {
            return "";
        }
        gx8.c();
        return null;
    }

    public String getSkeleonSymbol24() {
        int i2 = pp4.f3897h[ordinal()];
        if (i2 == 1) {
            return CampaignEx.JSON_KEY_AD_K;
        }
        if (i2 == 2) {
            return "kk";
        }
        if (i2 == 3) {
            return "";
        }
        gx8.c();
        return null;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i2 = pp4.f3897h[ordinal()];
        if (i2 == 1) {
            return "numeric";
        }
        if (i2 == 2) {
            return "2-digit";
        }
        if (i2 == 3) {
            return "";
        }
        gx8.c();
        return null;
    }
}

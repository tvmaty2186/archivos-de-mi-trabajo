package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;
import defpackage.dv9;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_CompanionData.class)
public abstract class CompanionData {
    private String companionId = "";

    @NonNull
    public static CompanionData create(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull AdViewData.Type type) {
        CompanionData companionDataCreate = create(str2, str3, str4, type, 0.0d);
        companionDataCreate.companionId = str;
        return companionDataCreate;
    }

    @NonNull
    public abstract String clickThroughUrl();

    @NonNull
    public String companionId() {
        return this.companionId;
    }

    public abstract double companionScaleTolerance();

    @NonNull
    public abstract String size();

    @NonNull
    public abstract String src();

    @NonNull
    public final String toString() {
        String strCompanionId = companionId();
        String size = size();
        String strSrc = src();
        String strClickThroughUrl = clickThroughUrl();
        String strValueOf = String.valueOf(type());
        double dCompanionScaleTolerance = companionScaleTolerance();
        int length = String.valueOf(strCompanionId).length();
        int length2 = String.valueOf(size).length();
        int length3 = String.valueOf(strSrc).length();
        int length4 = String.valueOf(strClickThroughUrl).length();
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 6 + length3 + 18 + length4 + 7 + strValueOf.length() + 26 + String.valueOf(dCompanionScaleTolerance).length() + 1);
        dv9.x(sb, "CompanionData [companionId=", strCompanionId, ", size=", size);
        dv9.x(sb, ", src=", strSrc, ", clickThroughUrl=", strClickThroughUrl);
        js1.s(sb, ", type=", strValueOf, ", companionScaleTolerance=");
        sb.append(dCompanionScaleTolerance);
        sb.append("]");
        return sb.toString();
    }

    @NonNull
    public abstract AdViewData.Type type();

    private static CompanionData create(String str, String str2, String str3, AdViewData.Type type, double d) {
        return new AutoValue_CompanionData(str, str2, str3, type, d);
    }

    @NonNull
    public static CompanionData create(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull AdViewData.Type type, double d) {
        CompanionData companionDataCreate = create(str2, str3, str4, type, d);
        companionDataCreate.companionId = str;
        return companionDataCreate;
    }
}

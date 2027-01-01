package com.cms.ad.sdk.api;

import com.appsflyer.AppsFlyerProperties;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\f\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/cms/ad/sdk/api/AdValue;", "", AppsFlyerProperties.CURRENCY_CODE, "", "precisionType", "valueMicros", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCurrencyCode", "()Ljava/lang/String;", "getPrecisionType", "getValueMicros", "toString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdValue {
    private static final int UNKONWN = 0;

    @NotNull
    private final String currencyCode;

    @NotNull
    private final String precisionType;

    @NotNull
    private final String valueMicros;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int ESTIMATED = 1;
    private static final int PUBLISHER_PROVIDED = 2;
    private static final int PRECISE = 3;

    public AdValue(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        qub.D(str, str2, str3);
        this.currencyCode = str;
        this.precisionType = str2;
        this.valueMicros = str3;
    }

    public static /* synthetic */ AdValue copy$default(AdValue adValue, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adValue.currencyCode;
        }
        if ((i2 & 2) != 0) {
            str2 = adValue.precisionType;
        }
        if ((i2 & 4) != 0) {
            str3 = adValue.valueMicros;
        }
        return adValue.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrecisionType() {
        return this.precisionType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValueMicros() {
        return this.valueMicros;
    }

    @NotNull
    public final AdValue copy(@NotNull String currencyCode, @NotNull String precisionType, @NotNull String valueMicros) {
        currencyCode.getClass();
        precisionType.getClass();
        valueMicros.getClass();
        return new AdValue(currencyCode, precisionType, valueMicros);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdValue)) {
            return false;
        }
        AdValue adValue = (AdValue) other;
        return Intrinsics.b(this.currencyCode, adValue.currencyCode) && Intrinsics.b(this.precisionType, adValue.precisionType) && Intrinsics.b(this.valueMicros, adValue.valueMicros);
    }

    @NotNull
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    public final String getPrecisionType() {
        return this.precisionType;
    }

    @NotNull
    public final String getValueMicros() {
        return this.valueMicros;
    }

    public int hashCode() {
        return this.valueMicros.hashCode() + y02.d(this.currencyCode.hashCode() * 31, 31, this.precisionType);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdValue(currencyCode='");
        sb.append(this.currencyCode);
        sb.append("', precisionType='");
        sb.append(this.precisionType);
        sb.append("', valueMicros='");
        return dv9.l(sb, this.valueMicros, "')");
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/cms/ad/sdk/api/AdValue$Companion;", "", "<init>", "()V", "UNKONWN", "", "getUNKONWN", "()I", "ESTIMATED", "getESTIMATED", "PUBLISHER_PROVIDED", "getPUBLISHER_PROVIDED", "PRECISE", "getPRECISE", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getESTIMATED() {
            return AdValue.ESTIMATED;
        }

        public final int getPRECISE() {
            return AdValue.PRECISE;
        }

        public final int getPUBLISHER_PROVIDED() {
            return AdValue.PUBLISHER_PROVIDED;
        }

        public final int getUNKONWN() {
            return AdValue.UNKONWN;
        }

        private Companion() {
        }
    }
}

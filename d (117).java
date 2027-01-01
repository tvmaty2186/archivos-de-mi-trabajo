package com.moloco.sdk.internal.client_metrics_data;

import com.appsflyer.AdRevenueScheme;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum d {
    Reason("reason"),
    AdType("ad_type"),
    Result("result"),
    Country(AdRevenueScheme.COUNTRY),
    RetryAttempt("attempt"),
    Step("step"),
    CreativeType("creative_type"),
    MissingFields("missing_fields"),
    ParentViewType("parent_view_type");

    public static final /* synthetic */ EnumEntries l = a.a(a());

    @NotNull
    public final String a;

    d(String str) {
        this.a = str;
    }

    @NotNull
    public static EnumEntries b() {
        return l;
    }

    @NotNull
    public final String c() {
        return this.a;
    }
}

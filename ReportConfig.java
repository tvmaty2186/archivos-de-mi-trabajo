package com.cms.ad.sdk.serviceconfig;

import com.cms.ad.sdk.api.Const;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.v10;
import defpackage.y02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/ReportConfig;", "", TJAdUnitConstants.String.SIZE, "", "timeInterval", "", "realTimeUploadPointList", "", "", "noUploadPointList", "useNewUrl", "", "<init>", "(IJLjava/util/List;Ljava/util/List;Z)V", "getSize", "()I", "getTimeInterval", "()J", "getRealTimeUploadPointList", "()Ljava/util/List;", "getNoUploadPointList", "getUseNewUrl", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<String> noUploadPointList;

    @NotNull
    private final List<String> realTimeUploadPointList;
    private final int size;
    private final long timeInterval;
    private final boolean useNewUrl;

    public ReportConfig(int i2, long j, @NotNull List<String> list, @NotNull List<String> list2, boolean z) {
        list.getClass();
        list2.getClass();
        this.size = i2;
        this.timeInterval = j;
        this.realTimeUploadPointList = list;
        this.noUploadPointList = list2;
        this.useNewUrl = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportConfig copy$default(ReportConfig reportConfig, int i2, long j, List list, List list2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = reportConfig.size;
        }
        if ((i3 & 2) != 0) {
            j = reportConfig.timeInterval;
        }
        if ((i3 & 4) != 0) {
            list = reportConfig.realTimeUploadPointList;
        }
        if ((i3 & 8) != 0) {
            list2 = reportConfig.noUploadPointList;
        }
        if ((i3 & 16) != 0) {
            z = reportConfig.useNewUrl;
        }
        boolean z2 = z;
        List list3 = list;
        return reportConfig.copy(i2, j, list3, list2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimeInterval() {
        return this.timeInterval;
    }

    @NotNull
    public final List<String> component3() {
        return this.realTimeUploadPointList;
    }

    @NotNull
    public final List<String> component4() {
        return this.noUploadPointList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUseNewUrl() {
        return this.useNewUrl;
    }

    @NotNull
    public final ReportConfig copy(int size, long timeInterval, @NotNull List<String> realTimeUploadPointList, @NotNull List<String> noUploadPointList, boolean useNewUrl) {
        realTimeUploadPointList.getClass();
        noUploadPointList.getClass();
        return new ReportConfig(size, timeInterval, realTimeUploadPointList, noUploadPointList, useNewUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportConfig)) {
            return false;
        }
        ReportConfig reportConfig = (ReportConfig) other;
        return this.size == reportConfig.size && this.timeInterval == reportConfig.timeInterval && Intrinsics.b(this.realTimeUploadPointList, reportConfig.realTimeUploadPointList) && Intrinsics.b(this.noUploadPointList, reportConfig.noUploadPointList) && this.useNewUrl == reportConfig.useNewUrl;
    }

    @NotNull
    public final List<String> getNoUploadPointList() {
        return this.noUploadPointList;
    }

    @NotNull
    public final List<String> getRealTimeUploadPointList() {
        return this.realTimeUploadPointList;
    }

    public final int getSize() {
        return this.size;
    }

    public final long getTimeInterval() {
        return this.timeInterval;
    }

    public final boolean getUseNewUrl() {
        return this.useNewUrl;
    }

    public int hashCode() {
        return Boolean.hashCode(this.useNewUrl) + dv9.a(dv9.a(y02.c(Integer.hashCode(this.size) * 31, 31, this.timeInterval), 31, this.realTimeUploadPointList), 31, this.noUploadPointList);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ReportConfig(size=");
        sb.append(this.size);
        sb.append(", timeInterval=");
        sb.append(this.timeInterval);
        sb.append(", realTimeUploadPointList=");
        sb.append(this.realTimeUploadPointList);
        sb.append(", noUploadPointList=");
        sb.append(this.noUploadPointList);
        sb.append(", useNewUrl=");
        return v10.k(sb, this.useNewUrl, ')');
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/ReportConfig$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cms/ad/sdk/serviceconfig/ReportConfig;", "json", "Lorg/json/JSONObject;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ReportConfig fromJson(@NotNull JSONObject json) {
            json.getClass();
            JSONArray jSONArrayOptJSONArray = json.optJSONArray("real_time_upload_point_list");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i2);
                    strOptString.getClass();
                    arrayList.add(strOptString);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = json.optJSONArray("no_upload_point_list");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i3);
                    strOptString2.getClass();
                    arrayList2.add(strOptString2);
                }
            }
            return new ReportConfig(json.optInt(TJAdUnitConstants.String.SIZE, 15), json.optLong("time_interval", Const.REPORT_TIME_INTERVAL), arrayList, arrayList2, Intrinsics.b(json.opt("use_new_url"), Boolean.TRUE));
        }

        private Companion() {
        }
    }

    public /* synthetic */ ReportConfig(int i2, long j, List list, List list2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, j, list, list2, (i3 & 16) != 0 ? false : z);
    }
}

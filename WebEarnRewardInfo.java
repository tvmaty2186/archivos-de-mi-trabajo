package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/bean/WebEarnRewardInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "activityId", "", "activityUrl", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActivityId", "()Ljava/lang/String;", "getActivityUrl", "getVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebEarnRewardInfo extends BaseBean {

    @SerializedName("activity_id")
    @NotNull
    private final String activityId;

    @SerializedName("activity_url")
    @NotNull
    private final String activityUrl;

    @NotNull
    private final String version;

    public WebEarnRewardInfo(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        qub.D(str, str2, str3);
        this.activityId = str;
        this.activityUrl = str2;
        this.version = str3;
    }

    public static /* synthetic */ WebEarnRewardInfo copy$default(WebEarnRewardInfo webEarnRewardInfo, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = webEarnRewardInfo.activityId;
        }
        if ((i2 & 2) != 0) {
            str2 = webEarnRewardInfo.activityUrl;
        }
        if ((i2 & 4) != 0) {
            str3 = webEarnRewardInfo.version;
        }
        return webEarnRewardInfo.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActivityUrl() {
        return this.activityUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final WebEarnRewardInfo copy(@NotNull String activityId, @NotNull String activityUrl, @NotNull String version) {
        activityId.getClass();
        activityUrl.getClass();
        version.getClass();
        return new WebEarnRewardInfo(activityId, activityUrl, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebEarnRewardInfo)) {
            return false;
        }
        WebEarnRewardInfo webEarnRewardInfo = (WebEarnRewardInfo) other;
        return Intrinsics.b(this.activityId, webEarnRewardInfo.activityId) && Intrinsics.b(this.activityUrl, webEarnRewardInfo.activityUrl) && Intrinsics.b(this.version, webEarnRewardInfo.version);
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    @NotNull
    public final String getActivityUrl() {
        return this.activityUrl;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.version.hashCode() + y02.d(this.activityId.hashCode() * 31, 31, this.activityUrl);
    }

    @NotNull
    public String toString() {
        String str = this.activityId;
        String str2 = this.activityUrl;
        return dv9.l(dv9.o("WebEarnRewardInfo(activityId=", str, ", activityUrl=", str2, ", version="), this.version, ")");
    }
}

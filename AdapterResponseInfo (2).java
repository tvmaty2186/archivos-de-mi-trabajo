package com.cms.ad.sdk.api;

import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\u000e\u001a\u00020\u0003H\u0096\u0080\u0004J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/cms/ad/sdk/api/AdapterResponseInfo;", "", "adSourceName", "", "adSourceId", "adSourceInstanceName", "adSourceInstanceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdSourceName", "()Ljava/lang/String;", "getAdSourceId", "getAdSourceInstanceName", "getAdSourceInstanceId", "toString", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdapterResponseInfo {

    @Nullable
    private final String adSourceId;

    @Nullable
    private final String adSourceInstanceId;

    @Nullable
    private final String adSourceInstanceName;

    @Nullable
    private final String adSourceName;

    public AdapterResponseInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.adSourceName = str;
        this.adSourceId = str2;
        this.adSourceInstanceName = str3;
        this.adSourceInstanceId = str4;
    }

    public static /* synthetic */ AdapterResponseInfo copy$default(AdapterResponseInfo adapterResponseInfo, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adapterResponseInfo.adSourceName;
        }
        if ((i2 & 2) != 0) {
            str2 = adapterResponseInfo.adSourceId;
        }
        if ((i2 & 4) != 0) {
            str3 = adapterResponseInfo.adSourceInstanceName;
        }
        if ((i2 & 8) != 0) {
            str4 = adapterResponseInfo.adSourceInstanceId;
        }
        return adapterResponseInfo.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdSourceName() {
        return this.adSourceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdSourceId() {
        return this.adSourceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdSourceInstanceName() {
        return this.adSourceInstanceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAdSourceInstanceId() {
        return this.adSourceInstanceId;
    }

    @NotNull
    public final AdapterResponseInfo copy(@Nullable String adSourceName, @Nullable String adSourceId, @Nullable String adSourceInstanceName, @Nullable String adSourceInstanceId) {
        return new AdapterResponseInfo(adSourceName, adSourceId, adSourceInstanceName, adSourceInstanceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdapterResponseInfo)) {
            return false;
        }
        AdapterResponseInfo adapterResponseInfo = (AdapterResponseInfo) other;
        return Intrinsics.b(this.adSourceName, adapterResponseInfo.adSourceName) && Intrinsics.b(this.adSourceId, adapterResponseInfo.adSourceId) && Intrinsics.b(this.adSourceInstanceName, adapterResponseInfo.adSourceInstanceName) && Intrinsics.b(this.adSourceInstanceId, adapterResponseInfo.adSourceInstanceId);
    }

    @Nullable
    public final String getAdSourceId() {
        return this.adSourceId;
    }

    @Nullable
    public final String getAdSourceInstanceId() {
        return this.adSourceInstanceId;
    }

    @Nullable
    public final String getAdSourceInstanceName() {
        return this.adSourceInstanceName;
    }

    @Nullable
    public final String getAdSourceName() {
        return this.adSourceName;
    }

    public int hashCode() {
        String str = this.adSourceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.adSourceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.adSourceInstanceName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.adSourceInstanceId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdapterResponseInfo(adSourceName=");
        sb.append(this.adSourceName);
        sb.append(", adSourceId=");
        sb.append(this.adSourceId);
        sb.append(", adSourceInstanceName=");
        sb.append(this.adSourceInstanceName);
        sb.append(", adSourceInstanceId=");
        return ij6.i(')', this.adSourceInstanceId, sb);
    }
}

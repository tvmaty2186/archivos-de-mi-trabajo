package com.cms.ad.sdk.store;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\n\u0010\u001a\u001a\u00020\u0005H\u0096\u0080\u0004J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003Je\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/cms/ad/sdk/store/AdPoint;", "", "id", "", "eventName", "", "eventTime", "pointId", "subSlotLinkId", "subSlotId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "data", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getEventName", "()Ljava/lang/String;", "getEventTime", "getPointId", "getSubSlotLinkId", "getSubSlotId", "getAdUnitId", "getData", "setData", "(Ljava/lang/String;)V", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdPoint {

    @Nullable
    private final String adUnitId;

    @NotNull
    private String data;

    @Nullable
    private final String eventName;

    @Nullable
    private final String eventTime;
    private final int id;

    @Nullable
    private final String pointId;

    @Nullable
    private final String subSlotId;

    @Nullable
    private final String subSlotLinkId;

    public /* synthetic */ AdPoint(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? "" : str5, (i3 & 64) != 0 ? "" : str6, str7);
    }

    public static /* synthetic */ AdPoint copy$default(AdPoint adPoint, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = adPoint.id;
        }
        if ((i3 & 2) != 0) {
            str = adPoint.eventName;
        }
        if ((i3 & 4) != 0) {
            str2 = adPoint.eventTime;
        }
        if ((i3 & 8) != 0) {
            str3 = adPoint.pointId;
        }
        if ((i3 & 16) != 0) {
            str4 = adPoint.subSlotLinkId;
        }
        if ((i3 & 32) != 0) {
            str5 = adPoint.subSlotId;
        }
        if ((i3 & 64) != 0) {
            str6 = adPoint.adUnitId;
        }
        if ((i3 & 128) != 0) {
            str7 = adPoint.data;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return adPoint.copy(i2, str, str2, str3, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventTime() {
        return this.eventTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPointId() {
        return this.pointId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubSlotLinkId() {
        return this.subSlotLinkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubSlotId() {
        return this.subSlotId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final AdPoint copy(int id, @Nullable String eventName, @Nullable String eventTime, @Nullable String pointId, @Nullable String subSlotLinkId, @Nullable String subSlotId, @Nullable String adUnitId, @NotNull String data) {
        data.getClass();
        return new AdPoint(id, eventName, eventTime, pointId, subSlotLinkId, subSlotId, adUnitId, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdPoint)) {
            return false;
        }
        AdPoint adPoint = (AdPoint) other;
        return this.id == adPoint.id && Intrinsics.b(this.eventName, adPoint.eventName) && Intrinsics.b(this.eventTime, adPoint.eventTime) && Intrinsics.b(this.pointId, adPoint.pointId) && Intrinsics.b(this.subSlotLinkId, adPoint.subSlotLinkId) && Intrinsics.b(this.subSlotId, adPoint.subSlotId) && Intrinsics.b(this.adUnitId, adPoint.adUnitId) && Intrinsics.b(this.data, adPoint.data);
    }

    @Nullable
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    @Nullable
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final String getEventTime() {
        return this.eventTime;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final String getPointId() {
        return this.pointId;
    }

    @Nullable
    public final String getSubSlotId() {
        return this.subSlotId;
    }

    @Nullable
    public final String getSubSlotLinkId() {
        return this.subSlotLinkId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.eventName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eventTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pointId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subSlotLinkId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subSlotId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.adUnitId;
        return this.data.hashCode() + ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final void setData(@NotNull String str) {
        str.getClass();
        this.data = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("(id=");
        sb.append(this.id);
        sb.append(", eventName=");
        sb.append(this.eventName);
        sb.append(", eventTime=");
        sb.append(this.eventTime);
        sb.append(", pointId=");
        sb.append(this.pointId);
        sb.append(", subSlotLinkId=");
        sb.append(this.subSlotLinkId);
        sb.append(", subSlotId=");
        sb.append(this.subSlotId);
        sb.append(", adUnitId=");
        sb.append(this.adUnitId);
        sb.append(", data='");
        return dv9.l(sb, this.data, "')");
    }

    public AdPoint(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @NotNull String str7) {
        str7.getClass();
        this.id = i2;
        this.eventName = str;
        this.eventTime = str2;
        this.pointId = str3;
        this.subSlotLinkId = str4;
        this.subSlotId = str5;
        this.adUnitId = str6;
        this.data = str7;
    }
}

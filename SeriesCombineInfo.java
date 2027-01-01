package com.newleaf.app.android.victor.hall.bean;

import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\tHÆ\u0003J\t\u0010?\u001a\u00020\u000bHÆ\u0003J\t\u0010@\u001a\u00020\u000bHÆ\u0003J\t\u0010A\u001a\u00020\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u000bHÆ\u0003J\t\u0010F\u001a\u00020\u000bHÆ\u0003J\t\u0010G\u001a\u00020\u000bHÆ\u0003J\u0011\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003J\t\u0010I\u001a\u00020\u000bHÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jô\u0001\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010NJ\u0014\u0010O\u001a\u00020P2\b\u0010Q\u001a\u0004\u0018\u00010RHÖ\u0083\u0004J\n\u0010S\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010T\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010'\"\u0004\b(\u0010)R\u0016\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0016\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0016\u0010\u0011\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0016\u0010\u0012\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010'R\u0016\u0010\u0013\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0016\u0010\u0017\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001eR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001e¨\u0006U"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "title", NotificationCompat.CATEGORY_RECOMMENDATION, "lastWatched", "pic", "collectCount", "", "isCollect", "", "readCount", "totalCount", "creatorUid", "creatorNickname", "creatorAvatar", "viewStatus", "isCreatedByMe", "jumpType", "list", "", "Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineBookInfo;", "auditStatus", "auditRejectReasonId", "auditRejectReason", "markText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getRecommendation", "getLastWatched", "getPic", "getCollectCount", "()J", "setCollectCount", "(J)V", "()I", "setCollect", "(I)V", "getReadCount", "getTotalCount", "getCreatorUid", "getCreatorNickname", "getCreatorAvatar", "getViewStatus", "getJumpType", "getList", "()Ljava/util/List;", "getAuditStatus", "getAuditRejectReasonId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAuditRejectReason", "getMarkText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SeriesCombineInfo extends BaseBean {

    @SerializedName("reason")
    @Nullable
    private final String auditRejectReason;

    @SerializedName("reason_text_id")
    @Nullable
    private final Integer auditRejectReasonId;

    @SerializedName("audit_status")
    private final int auditStatus;

    @SerializedName("collect_count")
    private long collectCount;

    @SerializedName("creator_avatar")
    @Nullable
    private final String creatorAvatar;

    @SerializedName("creator_nickname")
    @Nullable
    private final String creatorNickname;

    @SerializedName("creator_uid")
    @Nullable
    private final String creatorUid;

    @SerializedName(alternate = {"id"}, value = "playlist_id")
    @Nullable
    private final String id;

    @SerializedName("is_collect")
    private int isCollect;

    @SerializedName("is_created_by_me")
    private final int isCreatedByMe;

    @SerializedName("jump_type")
    private final int jumpType;

    @SerializedName("last_watched")
    @Nullable
    private final String lastWatched;

    @Nullable
    private final List<SeriesCombineBookInfo> list;

    @SerializedName("mark_text")
    @Nullable
    private final String markText;

    @Nullable
    private final String pic;

    @SerializedName("read_count")
    private final int readCount;

    @Nullable
    private final String recommendation;

    @Nullable
    private final String title;

    @SerializedName("total_count")
    private final int totalCount;

    @SerializedName("view_status")
    private final int viewStatus;

    public /* synthetic */ SeriesCombineInfo(String str, String str2, String str3, String str4, String str5, long j, int i2, int i3, int i4, String str6, String str7, String str8, int i5, int i6, int i7, List list, int i8, Integer num, String str9, String str10, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : str2, (i9 & 4) != 0 ? null : str3, (i9 & 8) != 0 ? null : str4, (i9 & 16) != 0 ? null : str5, (i9 & 32) != 0 ? 0L : j, (i9 & 64) != 0 ? 0 : i2, (i9 & 128) != 0 ? 0 : i3, (i9 & 256) != 0 ? 0 : i4, (i9 & 512) != 0 ? null : str6, (i9 & 1024) != 0 ? null : str7, (i9 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : str8, (i9 & 4096) != 0 ? 0 : i5, (i9 & 8192) != 0 ? 0 : i6, (i9 & 16384) != 0 ? 0 : i7, (i9 & 32768) != 0 ? null : list, (i9 & 65536) != 0 ? -1 : i8, (i9 & 131072) != 0 ? null : num, (i9 & 262144) != 0 ? null : str9, (i9 & 524288) != 0 ? null : str10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeriesCombineInfo copy$default(SeriesCombineInfo seriesCombineInfo, String str, String str2, String str3, String str4, String str5, long j, int i2, int i3, int i4, String str6, String str7, String str8, int i5, int i6, int i7, List list, int i8, Integer num, String str9, String str10, int i9, Object obj) {
        String str11;
        String str12;
        String str13 = (i9 & 1) != 0 ? seriesCombineInfo.id : str;
        String str14 = (i9 & 2) != 0 ? seriesCombineInfo.title : str2;
        String str15 = (i9 & 4) != 0 ? seriesCombineInfo.recommendation : str3;
        String str16 = (i9 & 8) != 0 ? seriesCombineInfo.lastWatched : str4;
        String str17 = (i9 & 16) != 0 ? seriesCombineInfo.pic : str5;
        long j2 = (i9 & 32) != 0 ? seriesCombineInfo.collectCount : j;
        int i10 = (i9 & 64) != 0 ? seriesCombineInfo.isCollect : i2;
        int i11 = (i9 & 128) != 0 ? seriesCombineInfo.readCount : i3;
        int i12 = (i9 & 256) != 0 ? seriesCombineInfo.totalCount : i4;
        String str18 = (i9 & 512) != 0 ? seriesCombineInfo.creatorUid : str6;
        String str19 = (i9 & 1024) != 0 ? seriesCombineInfo.creatorNickname : str7;
        String str20 = (i9 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? seriesCombineInfo.creatorAvatar : str8;
        int i13 = (i9 & 4096) != 0 ? seriesCombineInfo.viewStatus : i5;
        String str21 = str13;
        int i14 = (i9 & 8192) != 0 ? seriesCombineInfo.isCreatedByMe : i6;
        int i15 = (i9 & 16384) != 0 ? seriesCombineInfo.jumpType : i7;
        List list2 = (i9 & 32768) != 0 ? seriesCombineInfo.list : list;
        int i16 = (i9 & 65536) != 0 ? seriesCombineInfo.auditStatus : i8;
        Integer num2 = (i9 & 131072) != 0 ? seriesCombineInfo.auditRejectReasonId : num;
        String str22 = (i9 & 262144) != 0 ? seriesCombineInfo.auditRejectReason : str9;
        if ((i9 & 524288) != 0) {
            str12 = str22;
            str11 = seriesCombineInfo.markText;
        } else {
            str11 = str10;
            str12 = str22;
        }
        return seriesCombineInfo.copy(str21, str14, str15, str16, str17, j2, i10, i11, i12, str18, str19, str20, i13, i14, i15, list2, i16, num2, str12, str11);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCreatorUid() {
        return this.creatorUid;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCreatorNickname() {
        return this.creatorNickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCreatorAvatar() {
        return this.creatorAvatar;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getViewStatus() {
        return this.viewStatus;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getIsCreatedByMe() {
        return this.isCreatedByMe;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getJumpType() {
        return this.jumpType;
    }

    @Nullable
    public final List<SeriesCombineBookInfo> component16() {
        return this.list;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getAuditStatus() {
        return this.auditStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getAuditRejectReasonId() {
        return this.auditRejectReasonId;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getAuditRejectReason() {
        return this.auditRejectReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getMarkText() {
        return this.markText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRecommendation() {
        return this.recommendation;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastWatched() {
        return this.lastWatched;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCollectCount() {
        return this.collectCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIsCollect() {
        return this.isCollect;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getReadCount() {
        return this.readCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final SeriesCombineInfo copy(@Nullable String id, @Nullable String title, @Nullable String recommendation, @Nullable String lastWatched, @Nullable String pic, long collectCount, int isCollect, int readCount, int totalCount, @Nullable String creatorUid, @Nullable String creatorNickname, @Nullable String creatorAvatar, int viewStatus, int isCreatedByMe, int jumpType, @Nullable List<SeriesCombineBookInfo> list, int auditStatus, @Nullable Integer auditRejectReasonId, @Nullable String auditRejectReason, @Nullable String markText) {
        return new SeriesCombineInfo(id, title, recommendation, lastWatched, pic, collectCount, isCollect, readCount, totalCount, creatorUid, creatorNickname, creatorAvatar, viewStatus, isCreatedByMe, jumpType, list, auditStatus, auditRejectReasonId, auditRejectReason, markText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeriesCombineInfo)) {
            return false;
        }
        SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) other;
        return Intrinsics.b(this.id, seriesCombineInfo.id) && Intrinsics.b(this.title, seriesCombineInfo.title) && Intrinsics.b(this.recommendation, seriesCombineInfo.recommendation) && Intrinsics.b(this.lastWatched, seriesCombineInfo.lastWatched) && Intrinsics.b(this.pic, seriesCombineInfo.pic) && this.collectCount == seriesCombineInfo.collectCount && this.isCollect == seriesCombineInfo.isCollect && this.readCount == seriesCombineInfo.readCount && this.totalCount == seriesCombineInfo.totalCount && Intrinsics.b(this.creatorUid, seriesCombineInfo.creatorUid) && Intrinsics.b(this.creatorNickname, seriesCombineInfo.creatorNickname) && Intrinsics.b(this.creatorAvatar, seriesCombineInfo.creatorAvatar) && this.viewStatus == seriesCombineInfo.viewStatus && this.isCreatedByMe == seriesCombineInfo.isCreatedByMe && this.jumpType == seriesCombineInfo.jumpType && Intrinsics.b(this.list, seriesCombineInfo.list) && this.auditStatus == seriesCombineInfo.auditStatus && Intrinsics.b(this.auditRejectReasonId, seriesCombineInfo.auditRejectReasonId) && Intrinsics.b(this.auditRejectReason, seriesCombineInfo.auditRejectReason) && Intrinsics.b(this.markText, seriesCombineInfo.markText);
    }

    @Nullable
    public final String getAuditRejectReason() {
        return this.auditRejectReason;
    }

    @Nullable
    public final Integer getAuditRejectReasonId() {
        return this.auditRejectReasonId;
    }

    public final int getAuditStatus() {
        return this.auditStatus;
    }

    public final long getCollectCount() {
        return this.collectCount;
    }

    @Nullable
    public final String getCreatorAvatar() {
        return this.creatorAvatar;
    }

    @Nullable
    public final String getCreatorNickname() {
        return this.creatorNickname;
    }

    @Nullable
    public final String getCreatorUid() {
        return this.creatorUid;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    @Nullable
    public final String getLastWatched() {
        return this.lastWatched;
    }

    @Nullable
    public final List<SeriesCombineBookInfo> getList() {
        return this.list;
    }

    @Nullable
    public final String getMarkText() {
        return this.markText;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    public final int getReadCount() {
        return this.readCount;
    }

    @Nullable
    public final String getRecommendation() {
        return this.recommendation;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final int getViewStatus() {
        return this.viewStatus;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.recommendation;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastWatched;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pic;
        int iD = ij6.d(this.totalCount, ij6.d(this.readCount, ij6.d(this.isCollect, y02.c((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.collectCount), 31), 31), 31);
        String str6 = this.creatorUid;
        int iHashCode5 = (iD + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.creatorNickname;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.creatorAvatar;
        int iD2 = ij6.d(this.jumpType, ij6.d(this.isCreatedByMe, ij6.d(this.viewStatus, (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31, 31), 31), 31);
        List<SeriesCombineBookInfo> list = this.list;
        int iD3 = ij6.d(this.auditStatus, (iD2 + (list == null ? 0 : list.hashCode())) * 31, 31);
        Integer num = this.auditRejectReasonId;
        int iHashCode7 = (iD3 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.auditRejectReason;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.markText;
        return iHashCode8 + (str10 != null ? str10.hashCode() : 0);
    }

    public final int isCollect() {
        return this.isCollect;
    }

    public final int isCreatedByMe() {
        return this.isCreatedByMe;
    }

    public final void setCollect(int i2) {
        this.isCollect = i2;
    }

    public final void setCollectCount(long j) {
        this.collectCount = j;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.recommendation;
        String str4 = this.lastWatched;
        String str5 = this.pic;
        long j = this.collectCount;
        int i2 = this.isCollect;
        int i3 = this.readCount;
        int i4 = this.totalCount;
        String str6 = this.creatorUid;
        String str7 = this.creatorNickname;
        String str8 = this.creatorAvatar;
        int i5 = this.viewStatus;
        int i6 = this.isCreatedByMe;
        int i7 = this.jumpType;
        List<SeriesCombineBookInfo> list = this.list;
        int i8 = this.auditStatus;
        Integer num = this.auditRejectReasonId;
        String str9 = this.auditRejectReason;
        String str10 = this.markText;
        StringBuilder sbO = dv9.o("SeriesCombineInfo(id=", str, ", title=", str2, ", recommendation=");
        dv9.x(sbO, str3, ", lastWatched=", str4, ", pic=");
        qub.y(sbO, str5, ", collectCount=", j);
        v10.p(i2, i3, ", isCollect=", ", readCount=", sbO);
        v10.r(i4, ", totalCount=", ", creatorUid=", str6, sbO);
        dv9.x(sbO, ", creatorNickname=", str7, ", creatorAvatar=", str8);
        v10.p(i5, i6, ", viewStatus=", ", isCreatedByMe=", sbO);
        sbO.append(", jumpType=");
        sbO.append(i7);
        sbO.append(", list=");
        sbO.append(list);
        sbO.append(", auditStatus=");
        sbO.append(i8);
        sbO.append(", auditRejectReasonId=");
        sbO.append(num);
        dv9.x(sbO, ", auditRejectReason=", str9, ", markText=", str10);
        sbO.append(")");
        return sbO.toString();
    }

    public SeriesCombineInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, long j, int i2, int i3, int i4, @Nullable String str6, @Nullable String str7, @Nullable String str8, int i5, int i6, int i7, @Nullable List<SeriesCombineBookInfo> list, int i8, @Nullable Integer num, @Nullable String str9, @Nullable String str10) {
        this.id = str;
        this.title = str2;
        this.recommendation = str3;
        this.lastWatched = str4;
        this.pic = str5;
        this.collectCount = j;
        this.isCollect = i2;
        this.readCount = i3;
        this.totalCount = i4;
        this.creatorUid = str6;
        this.creatorNickname = str7;
        this.creatorAvatar = str8;
        this.viewStatus = i5;
        this.isCreatedByMe = i6;
        this.jumpType = i7;
        this.list = list;
        this.auditStatus = i8;
        this.auditRejectReasonId = num;
        this.auditRejectReason = str9;
        this.markText = str10;
    }

    public SeriesCombineInfo() {
        this(null, null, null, null, null, 0L, 0, 0, 0, null, null, null, 0, 0, 0, null, 0, null, null, null, 1048575, null);
    }
}

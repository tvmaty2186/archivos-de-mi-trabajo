package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0006HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010B\u001a\u00020\u0006HÆ\u0003J¤\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010DJ\u0014\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010HHÖ\u0083\u0004J\n\u0010I\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010J\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b\t\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\u0011\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010\u001d¨\u0006K"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AppLinkDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "scheme", "", "bookId", "book_type", "", "chapterId", "uid", "isFromH5", "pushType", "linkInfo", "ad_type", "h5_identifier", "fromType", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", CampaignEx.JSON_KEY_LANDING_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;I)V", "getScheme", "()Ljava/lang/String;", "setScheme", "(Ljava/lang/String;)V", "getBookId", "setBookId", "getBook_type", "()I", "setBook_type", "(I)V", "getChapterId", "setChapterId", "getUid", "setUid", "()Ljava/lang/Integer;", "setFromH5", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPushType", "setPushType", "getLinkInfo", "setLinkInfo", "getAd_type", "setAd_type", "getH5_identifier", "setH5_identifier", "getFromType", "setFromType", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "setStart_play", "(Lcom/newleaf/app/android/victor/bean/StartPlay;)V", "getLanding_type", "setLanding_type", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;I)Lcom/newleaf/app/android/victor/bean/AppLinkDetail;", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AppLinkDetail extends BaseBean {

    @Nullable
    private String ad_type;

    @Nullable
    private String bookId;
    private int book_type;

    @Nullable
    private String chapterId;
    private int fromType;

    @Nullable
    private String h5_identifier;

    @Nullable
    private Integer isFromH5;
    private int landing_type;

    @Nullable
    private String linkInfo;

    @Nullable
    private Integer pushType;

    @Nullable
    private String scheme;

    @Nullable
    private StartPlay start_play;

    @Nullable
    private String uid;

    public /* synthetic */ AppLinkDetail(String str, String str2, int i2, String str3, String str4, Integer num, Integer num2, String str5, String str6, String str7, int i3, StartPlay startPlay, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? null : str2, i2, (i5 & 8) != 0 ? null : str3, (i5 & 16) != 0 ? null : str4, (i5 & 32) != 0 ? 0 : num, (i5 & 64) != 0 ? 1 : num2, (i5 & 128) != 0 ? "" : str5, (i5 & 256) != 0 ? "" : str6, (i5 & 512) != 0 ? "" : str7, (i5 & 1024) != 0 ? 0 : i3, (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : startPlay, (i5 & 4096) != 0 ? 1 : i4);
    }

    public static /* synthetic */ AppLinkDetail copy$default(AppLinkDetail appLinkDetail, String str, String str2, int i2, String str3, String str4, Integer num, Integer num2, String str5, String str6, String str7, int i3, StartPlay startPlay, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = appLinkDetail.scheme;
        }
        return appLinkDetail.copy(str, (i5 & 2) != 0 ? appLinkDetail.bookId : str2, (i5 & 4) != 0 ? appLinkDetail.book_type : i2, (i5 & 8) != 0 ? appLinkDetail.chapterId : str3, (i5 & 16) != 0 ? appLinkDetail.uid : str4, (i5 & 32) != 0 ? appLinkDetail.isFromH5 : num, (i5 & 64) != 0 ? appLinkDetail.pushType : num2, (i5 & 128) != 0 ? appLinkDetail.linkInfo : str5, (i5 & 256) != 0 ? appLinkDetail.ad_type : str6, (i5 & 512) != 0 ? appLinkDetail.h5_identifier : str7, (i5 & 1024) != 0 ? appLinkDetail.fromType : i3, (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? appLinkDetail.start_play : startPlay, (i5 & 4096) != 0 ? appLinkDetail.landing_type : i4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getH5_identifier() {
        return this.h5_identifier;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getFromType() {
        return this.fromType;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getLanding_type() {
        return this.landing_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getIsFromH5() {
        return this.isFromH5;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPushType() {
        return this.pushType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLinkInfo() {
        return this.linkInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAd_type() {
        return this.ad_type;
    }

    @NotNull
    public final AppLinkDetail copy(@Nullable String scheme, @Nullable String bookId, int book_type, @Nullable String chapterId, @Nullable String uid, @Nullable Integer isFromH5, @Nullable Integer pushType, @Nullable String linkInfo, @Nullable String ad_type, @Nullable String h5_identifier, int fromType, @Nullable StartPlay start_play, int landing_type) {
        return new AppLinkDetail(scheme, bookId, book_type, chapterId, uid, isFromH5, pushType, linkInfo, ad_type, h5_identifier, fromType, start_play, landing_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppLinkDetail)) {
            return false;
        }
        AppLinkDetail appLinkDetail = (AppLinkDetail) other;
        return Intrinsics.b(this.scheme, appLinkDetail.scheme) && Intrinsics.b(this.bookId, appLinkDetail.bookId) && this.book_type == appLinkDetail.book_type && Intrinsics.b(this.chapterId, appLinkDetail.chapterId) && Intrinsics.b(this.uid, appLinkDetail.uid) && Intrinsics.b(this.isFromH5, appLinkDetail.isFromH5) && Intrinsics.b(this.pushType, appLinkDetail.pushType) && Intrinsics.b(this.linkInfo, appLinkDetail.linkInfo) && Intrinsics.b(this.ad_type, appLinkDetail.ad_type) && Intrinsics.b(this.h5_identifier, appLinkDetail.h5_identifier) && this.fromType == appLinkDetail.fromType && Intrinsics.b(this.start_play, appLinkDetail.start_play) && this.landing_type == appLinkDetail.landing_type;
    }

    @Nullable
    public final String getAd_type() {
        return this.ad_type;
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    public final int getFromType() {
        return this.fromType;
    }

    @Nullable
    public final String getH5_identifier() {
        return this.h5_identifier;
    }

    public final int getLanding_type() {
        return this.landing_type;
    }

    @Nullable
    public final String getLinkInfo() {
        return this.linkInfo;
    }

    @Nullable
    public final Integer getPushType() {
        return this.pushType;
    }

    @Nullable
    public final String getScheme() {
        return this.scheme;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        String str = this.scheme;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bookId;
        int iD = ij6.d(this.book_type, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.chapterId;
        int iHashCode2 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.uid;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.isFromH5;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pushType;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.linkInfo;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ad_type;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h5_identifier;
        int iD2 = ij6.d(this.fromType, (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        StartPlay startPlay = this.start_play;
        return Integer.hashCode(this.landing_type) + ((iD2 + (startPlay != null ? startPlay.hashCode() : 0)) * 31);
    }

    @Nullable
    public final Integer isFromH5() {
        return this.isFromH5;
    }

    public final void setAd_type(@Nullable String str) {
        this.ad_type = str;
    }

    public final void setBookId(@Nullable String str) {
        this.bookId = str;
    }

    public final void setBook_type(int i2) {
        this.book_type = i2;
    }

    public final void setChapterId(@Nullable String str) {
        this.chapterId = str;
    }

    public final void setFromH5(@Nullable Integer num) {
        this.isFromH5 = num;
    }

    public final void setFromType(int i2) {
        this.fromType = i2;
    }

    public final void setH5_identifier(@Nullable String str) {
        this.h5_identifier = str;
    }

    public final void setLanding_type(int i2) {
        this.landing_type = i2;
    }

    public final void setLinkInfo(@Nullable String str) {
        this.linkInfo = str;
    }

    public final void setPushType(@Nullable Integer num) {
        this.pushType = num;
    }

    public final void setScheme(@Nullable String str) {
        this.scheme = str;
    }

    public final void setStart_play(@Nullable StartPlay startPlay) {
        this.start_play = startPlay;
    }

    public final void setUid(@Nullable String str) {
        this.uid = str;
    }

    @NotNull
    public String toString() {
        String str = this.scheme;
        String str2 = this.bookId;
        int i2 = this.book_type;
        String str3 = this.chapterId;
        String str4 = this.uid;
        Integer num = this.isFromH5;
        Integer num2 = this.pushType;
        String str5 = this.linkInfo;
        String str6 = this.ad_type;
        String str7 = this.h5_identifier;
        int i3 = this.fromType;
        StartPlay startPlay = this.start_play;
        int i4 = this.landing_type;
        StringBuilder sbO = dv9.o("AppLinkDetail(scheme=", str, ", bookId=", str2, ", book_type=");
        y02.p(i2, ", chapterId=", str3, ", uid=", sbO);
        sbO.append(str4);
        sbO.append(", isFromH5=");
        sbO.append(num);
        sbO.append(", pushType=");
        sbO.append(num2);
        sbO.append(", linkInfo=");
        sbO.append(str5);
        sbO.append(", ad_type=");
        dv9.x(sbO, str6, ", h5_identifier=", str7, ", fromType=");
        sbO.append(i3);
        sbO.append(", start_play=");
        sbO.append(startPlay);
        sbO.append(", landing_type=");
        return js1.k(sbO, ")", i4);
    }

    public AppLinkDetail(@Nullable String str, int i2) {
        this(str, null, i2, null, null, null, null, null, null, null, 0, null, 0, 8186, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2) {
        this(str, str2, i2, null, null, null, null, null, null, null, 0, null, 0, 8184, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3) {
        this(str, str2, i2, str3, null, null, null, null, null, null, 0, null, 0, 8176, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, i2, str3, str4, null, null, null, null, null, 0, null, 0, 8160, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable Integer num) {
        this(str, str2, i2, str3, str4, num, null, null, null, null, 0, null, 0, 8128, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2) {
        this(str, str2, i2, str3, str4, num, num2, null, null, null, 0, null, 0, 8064, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2, @Nullable String str5) {
        this(str, str2, i2, str3, str4, num, num2, str5, null, null, 0, null, 0, 7936, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2, @Nullable String str5, @Nullable String str6) {
        this(str, str2, i2, str3, str4, num, num2, str5, str6, null, 0, null, 0, 7680, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, i2, str3, str4, num, num2, str5, str6, str7, 0, null, 0, 7168, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2, @Nullable String str5, @Nullable String str6, @Nullable String str7, int i3) {
        this(str, str2, i2, str3, str4, num, num2, str5, str6, str7, i3, null, 0, 6144, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2, @Nullable String str5, @Nullable String str6, @Nullable String str7, int i3, @Nullable StartPlay startPlay) {
        this(str, str2, i2, str3, str4, num, num2, str5, str6, str7, i3, startPlay, 0, 4096, null);
    }

    public AppLinkDetail(@Nullable String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Integer num2, @Nullable String str5, @Nullable String str6, @Nullable String str7, int i3, @Nullable StartPlay startPlay, int i4) {
        this.scheme = str;
        this.bookId = str2;
        this.book_type = i2;
        this.chapterId = str3;
        this.uid = str4;
        this.isFromH5 = num;
        this.pushType = num2;
        this.linkInfo = str5;
        this.ad_type = str6;
        this.h5_identifier = str7;
        this.fromType = i3;
        this.start_play = startPlay;
        this.landing_type = i4;
    }

    public AppLinkDetail(int i2) {
        this(null, null, i2, null, null, null, null, null, null, null, 0, null, 0, 8187, null);
    }
}

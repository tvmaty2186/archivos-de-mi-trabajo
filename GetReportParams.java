package com.newleaf.app.android.victor.webReward;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJ\t\u0010-\u001a\u00020\nHÆ\u0003J\u009c\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010/J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u00020\nHÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00066"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/GetReportParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "pageName", "", "sceneName", "prePageName", "bookId", "tBookId", "chapId", "chapOrderId", "", "clipId", "playTraceId", "reportInfo", "trigger_timing", "check_in_popup_type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)V", "getPageName", "()Ljava/lang/String;", "getSceneName", "getPrePageName", "getBookId", "getTBookId", "getChapId", "getChapOrderId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getClipId", "getPlayTraceId", "getReportInfo", "getTrigger_timing", "getCheck_in_popup_type", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)Lcom/newleaf/app/android/victor/webReward/GetReportParams;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetReportParams extends BaseBean {

    @Nullable
    private final String bookId;

    @Nullable
    private final String chapId;

    @Nullable
    private final Integer chapOrderId;
    private final int check_in_popup_type;

    @Nullable
    private final String clipId;

    @Nullable
    private final String pageName;

    @Nullable
    private final String playTraceId;

    @Nullable
    private final String prePageName;

    @Nullable
    private final String reportInfo;

    @Nullable
    private final String sceneName;

    @Nullable
    private final String tBookId;

    @Nullable
    private final Integer trigger_timing;

    public /* synthetic */ GetReportParams(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, Integer num2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? null : str5, (i3 & 32) != 0 ? null : str6, (i3 & 64) != 0 ? null : num, (i3 & 128) != 0 ? null : str7, (i3 & 256) != 0 ? null : str8, (i3 & 512) != 0 ? null : str9, (i3 & 1024) != 0 ? null : num2, (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? -1 : i2);
    }

    public static /* synthetic */ GetReportParams copy$default(GetReportParams getReportParams, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, Integer num2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = getReportParams.pageName;
        }
        if ((i3 & 2) != 0) {
            str2 = getReportParams.sceneName;
        }
        if ((i3 & 4) != 0) {
            str3 = getReportParams.prePageName;
        }
        if ((i3 & 8) != 0) {
            str4 = getReportParams.bookId;
        }
        if ((i3 & 16) != 0) {
            str5 = getReportParams.tBookId;
        }
        if ((i3 & 32) != 0) {
            str6 = getReportParams.chapId;
        }
        if ((i3 & 64) != 0) {
            num = getReportParams.chapOrderId;
        }
        if ((i3 & 128) != 0) {
            str7 = getReportParams.clipId;
        }
        if ((i3 & 256) != 0) {
            str8 = getReportParams.playTraceId;
        }
        if ((i3 & 512) != 0) {
            str9 = getReportParams.reportInfo;
        }
        if ((i3 & 1024) != 0) {
            num2 = getReportParams.trigger_timing;
        }
        if ((i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            i2 = getReportParams.check_in_popup_type;
        }
        Integer num3 = num2;
        int i4 = i2;
        String str10 = str8;
        String str11 = str9;
        Integer num4 = num;
        String str12 = str7;
        String str13 = str5;
        String str14 = str6;
        return getReportParams.copy(str, str2, str3, str4, str13, str14, num4, str12, str10, str11, num3, i4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getTrigger_timing() {
        return this.trigger_timing;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getCheck_in_popup_type() {
        return this.check_in_popup_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSceneName() {
        return this.sceneName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrePageName() {
        return this.prePageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTBookId() {
        return this.tBookId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChapId() {
        return this.chapId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getChapOrderId() {
        return this.chapOrderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getClipId() {
        return this.clipId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPlayTraceId() {
        return this.playTraceId;
    }

    @NotNull
    public final GetReportParams copy(@Nullable String pageName, @Nullable String sceneName, @Nullable String prePageName, @Nullable String bookId, @Nullable String tBookId, @Nullable String chapId, @Nullable Integer chapOrderId, @Nullable String clipId, @Nullable String playTraceId, @Nullable String reportInfo, @Nullable Integer trigger_timing, int check_in_popup_type) {
        return new GetReportParams(pageName, sceneName, prePageName, bookId, tBookId, chapId, chapOrderId, clipId, playTraceId, reportInfo, trigger_timing, check_in_popup_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetReportParams)) {
            return false;
        }
        GetReportParams getReportParams = (GetReportParams) other;
        return Intrinsics.b(this.pageName, getReportParams.pageName) && Intrinsics.b(this.sceneName, getReportParams.sceneName) && Intrinsics.b(this.prePageName, getReportParams.prePageName) && Intrinsics.b(this.bookId, getReportParams.bookId) && Intrinsics.b(this.tBookId, getReportParams.tBookId) && Intrinsics.b(this.chapId, getReportParams.chapId) && Intrinsics.b(this.chapOrderId, getReportParams.chapOrderId) && Intrinsics.b(this.clipId, getReportParams.clipId) && Intrinsics.b(this.playTraceId, getReportParams.playTraceId) && Intrinsics.b(this.reportInfo, getReportParams.reportInfo) && Intrinsics.b(this.trigger_timing, getReportParams.trigger_timing) && this.check_in_popup_type == getReportParams.check_in_popup_type;
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    @Nullable
    public final String getChapId() {
        return this.chapId;
    }

    @Nullable
    public final Integer getChapOrderId() {
        return this.chapOrderId;
    }

    public final int getCheck_in_popup_type() {
        return this.check_in_popup_type;
    }

    @Nullable
    public final String getClipId() {
        return this.clipId;
    }

    @Nullable
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    public final String getPlayTraceId() {
        return this.playTraceId;
    }

    @Nullable
    public final String getPrePageName() {
        return this.prePageName;
    }

    @Nullable
    public final String getReportInfo() {
        return this.reportInfo;
    }

    @Nullable
    public final String getSceneName() {
        return this.sceneName;
    }

    @Nullable
    public final String getTBookId() {
        return this.tBookId;
    }

    @Nullable
    public final Integer getTrigger_timing() {
        return this.trigger_timing;
    }

    public int hashCode() {
        String str = this.pageName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sceneName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.prePageName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bookId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tBookId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.chapId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.chapOrderId;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.clipId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.playTraceId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.reportInfo;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num2 = this.trigger_timing;
        return Integer.hashCode(this.check_in_popup_type) + ((iHashCode10 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.pageName;
        String str2 = this.sceneName;
        String str3 = this.prePageName;
        String str4 = this.bookId;
        String str5 = this.tBookId;
        String str6 = this.chapId;
        Integer num = this.chapOrderId;
        String str7 = this.clipId;
        String str8 = this.playTraceId;
        String str9 = this.reportInfo;
        Integer num2 = this.trigger_timing;
        int i2 = this.check_in_popup_type;
        StringBuilder sbO = dv9.o("GetReportParams(pageName=", str, ", sceneName=", str2, ", prePageName=");
        dv9.x(sbO, str3, ", bookId=", str4, ", tBookId=");
        dv9.x(sbO, str5, ", chapId=", str6, ", chapOrderId=");
        sbO.append(num);
        sbO.append(", clipId=");
        sbO.append(str7);
        sbO.append(", playTraceId=");
        dv9.x(sbO, str8, ", reportInfo=", str9, ", trigger_timing=");
        sbO.append(num2);
        sbO.append(", check_in_popup_type=");
        sbO.append(i2);
        sbO.append(")");
        return sbO.toString();
    }

    public GetReportParams(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num2, int i2) {
        this.pageName = str;
        this.sceneName = str2;
        this.prePageName = str3;
        this.bookId = str4;
        this.tBookId = str5;
        this.chapId = str6;
        this.chapOrderId = num;
        this.clipId = str7;
        this.playTraceId = str8;
        this.reportInfo = str9;
        this.trigger_timing = num2;
        this.check_in_popup_type = i2;
    }

    public GetReportParams() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0, 4095, null);
    }
}

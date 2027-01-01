package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Js\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\bHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/WebShareReport;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "sceneName", "", "pageName", "story_id", "chap_id", "chap_order_id", "", "t_book_id", "play_trace_id", "user_scene", "report_info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSceneName", "()Ljava/lang/String;", "getPageName", "getStory_id", "getChap_id", "getChap_order_id", "()I", "getT_book_id", "getPlay_trace_id", "getUser_scene", "getReport_info", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebShareReport extends BaseBean {

    @Nullable
    private final String chap_id;
    private final int chap_order_id;

    @Nullable
    private final String pageName;

    @Nullable
    private final String play_trace_id;

    @Nullable
    private final String report_info;

    @Nullable
    private final String sceneName;

    @Nullable
    private final String story_id;

    @Nullable
    private final String t_book_id;

    @Nullable
    private final String user_scene;

    public /* synthetic */ WebShareReport(String str, String str2, String str3, String str4, int i2, String str5, String str6, String str7, String str8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i3 & 16) != 0 ? -1 : i2, str5, str6, str7, str8);
    }

    public static /* synthetic */ WebShareReport copy$default(WebShareReport webShareReport, String str, String str2, String str3, String str4, int i2, String str5, String str6, String str7, String str8, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = webShareReport.sceneName;
        }
        if ((i3 & 2) != 0) {
            str2 = webShareReport.pageName;
        }
        if ((i3 & 4) != 0) {
            str3 = webShareReport.story_id;
        }
        if ((i3 & 8) != 0) {
            str4 = webShareReport.chap_id;
        }
        if ((i3 & 16) != 0) {
            i2 = webShareReport.chap_order_id;
        }
        if ((i3 & 32) != 0) {
            str5 = webShareReport.t_book_id;
        }
        if ((i3 & 64) != 0) {
            str6 = webShareReport.play_trace_id;
        }
        if ((i3 & 128) != 0) {
            str7 = webShareReport.user_scene;
        }
        if ((i3 & 256) != 0) {
            str8 = webShareReport.report_info;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        int i4 = i2;
        String str13 = str3;
        return webShareReport.copy(str, str2, str13, str4, i4, str11, str12, str9, str10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSceneName() {
        return this.sceneName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStory_id() {
        return this.story_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChap_id() {
        return this.chap_id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getChap_order_id() {
        return this.chap_order_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlay_trace_id() {
        return this.play_trace_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUser_scene() {
        return this.user_scene;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getReport_info() {
        return this.report_info;
    }

    @NotNull
    public final WebShareReport copy(@Nullable String sceneName, @Nullable String pageName, @Nullable String story_id, @Nullable String chap_id, int chap_order_id, @Nullable String t_book_id, @Nullable String play_trace_id, @Nullable String user_scene, @Nullable String report_info) {
        return new WebShareReport(sceneName, pageName, story_id, chap_id, chap_order_id, t_book_id, play_trace_id, user_scene, report_info);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebShareReport)) {
            return false;
        }
        WebShareReport webShareReport = (WebShareReport) other;
        return Intrinsics.b(this.sceneName, webShareReport.sceneName) && Intrinsics.b(this.pageName, webShareReport.pageName) && Intrinsics.b(this.story_id, webShareReport.story_id) && Intrinsics.b(this.chap_id, webShareReport.chap_id) && this.chap_order_id == webShareReport.chap_order_id && Intrinsics.b(this.t_book_id, webShareReport.t_book_id) && Intrinsics.b(this.play_trace_id, webShareReport.play_trace_id) && Intrinsics.b(this.user_scene, webShareReport.user_scene) && Intrinsics.b(this.report_info, webShareReport.report_info);
    }

    @Nullable
    public final String getChap_id() {
        return this.chap_id;
    }

    public final int getChap_order_id() {
        return this.chap_order_id;
    }

    @Nullable
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    public final String getPlay_trace_id() {
        return this.play_trace_id;
    }

    @Nullable
    public final String getReport_info() {
        return this.report_info;
    }

    @Nullable
    public final String getSceneName() {
        return this.sceneName;
    }

    @Nullable
    public final String getStory_id() {
        return this.story_id;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final String getUser_scene() {
        return this.user_scene;
    }

    public int hashCode() {
        String str = this.sceneName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.story_id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.chap_id;
        int iD = ij6.d(this.chap_order_id, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.t_book_id;
        int iHashCode4 = (iD + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.play_trace_id;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.user_scene;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.report_info;
        return iHashCode6 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.sceneName;
        String str2 = this.pageName;
        String str3 = this.story_id;
        String str4 = this.chap_id;
        int i2 = this.chap_order_id;
        String str5 = this.t_book_id;
        String str6 = this.play_trace_id;
        String str7 = this.user_scene;
        String str8 = this.report_info;
        StringBuilder sbO = dv9.o("WebShareReport(sceneName=", str, ", pageName=", str2, ", story_id=");
        dv9.x(sbO, str3, ", chap_id=", str4, ", chap_order_id=");
        y02.p(i2, ", t_book_id=", str5, ", play_trace_id=", sbO);
        dv9.x(sbO, str6, ", user_scene=", str7, ", report_info=");
        return dv9.l(sbO, str8, ")");
    }

    public WebShareReport(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.sceneName = str;
        this.pageName = str2;
        this.story_id = str3;
        this.chap_id = str4;
        this.chap_order_id = i2;
        this.t_book_id = str5;
        this.play_trace_id = str6;
        this.user_scene = str7;
        this.report_info = str8;
    }
}

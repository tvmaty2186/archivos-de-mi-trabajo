package com.newleaf.app.android.victor.common;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bq\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0016J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u0015J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u0015J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001f\u0010\u0015J\u0011\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b \u0010\u0015J\u0011\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b!\u0010\u0015J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u0015J\u0010\u0010$\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b$\u0010\u0016J\u0010\u0010%\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b%\u0010\u0016J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u0015J\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b)\u0010\u0016J\u0010\u0010*\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\u0016J\u0010\u0010+\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b+\u0010\u0016J\u0010\u0010,\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b,\u0010\u0016J\u0010\u0010-\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b-\u0010\u0016J\u0012\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b.\u0010/J\u008c\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b2\u0010\u0015J\u0010\u00103\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b3\u0010\u0016J\u001a\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b7\u00108R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010;\u001a\u0004\b<\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b=\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b>\u0010\u0015R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010?\u001a\u0004\b@\u0010(R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\bA\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\bB\u0010\u0016R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\bC\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\bD\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\bE\u0010\u0016R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bG\u0010/¨\u0006H"}, d2 = {"Lcom/newleaf/app/android/victor/common/VictorNoticeData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lep4;", "", "remindId", "", "messageType", "uiStyle", CampaignEx.JSON_KEY_DESC, "", "pics", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "existsUnread", "showSecond", "jumpType", "appPage", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "jumpParam", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/util/List;IIIIILcom/newleaf/app/android/victor/bean/BannerJumpParam;)V", "title", "()Ljava/lang/String;", "()I", "actionType", "bookId", "tBookId", "reportInfo", "url", "bookType", "getVoteId", "activityUrl", "activityId", "activityVersion", "getActorId", "getMsgType", "component1", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "component9", "component10", "component11", "()Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "copy", "(Ljava/lang/String;IILjava/lang/String;Ljava/util/List;IIIIILcom/newleaf/app/android/victor/bean/BannerJumpParam;)Lcom/newleaf/app/android/victor/common/VictorNoticeData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRemindId", "I", "getMessageType", "getUiStyle", "getDesc", "Ljava/util/List;", "getPics", "getPriority", "getExistsUnread", "getShowSecond", "getJumpType", "getAppPage", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "getJumpParam", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VictorNoticeData extends BaseBean implements ep4 {

    @SerializedName("app_page")
    private final int appPage;

    @Nullable
    private final String desc;

    @SerializedName("exists_unread")
    private final int existsUnread;

    @SerializedName("jump_param")
    @Nullable
    private final BannerJumpParam jumpParam;

    @SerializedName("jump_type")
    private final int jumpType;

    @SerializedName("message_type")
    private final int messageType;

    @Nullable
    private final List<String> pics;
    private final int priority;

    @SerializedName("remind_id")
    @Nullable
    private final String remindId;

    @SerializedName("show_second")
    private final int showSecond;

    @SerializedName("ui_style")
    private final int uiStyle;

    public VictorNoticeData(@Nullable String str, int i2, int i3, @Nullable String str2, @Nullable List<String> list, int i4, int i5, int i6, int i7, int i8, @Nullable BannerJumpParam bannerJumpParam) {
        this.remindId = str;
        this.messageType = i2;
        this.uiStyle = i3;
        this.desc = str2;
        this.pics = list;
        this.priority = i4;
        this.existsUnread = i5;
        this.showSecond = i6;
        this.jumpType = i7;
        this.appPage = i8;
        this.jumpParam = bannerJumpParam;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VictorNoticeData copy$default(VictorNoticeData victorNoticeData, String str, int i2, int i3, String str2, List list, int i4, int i5, int i6, int i7, int i8, BannerJumpParam bannerJumpParam, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = victorNoticeData.remindId;
        }
        if ((i9 & 2) != 0) {
            i2 = victorNoticeData.messageType;
        }
        if ((i9 & 4) != 0) {
            i3 = victorNoticeData.uiStyle;
        }
        if ((i9 & 8) != 0) {
            str2 = victorNoticeData.desc;
        }
        if ((i9 & 16) != 0) {
            list = victorNoticeData.pics;
        }
        if ((i9 & 32) != 0) {
            i4 = victorNoticeData.priority;
        }
        if ((i9 & 64) != 0) {
            i5 = victorNoticeData.existsUnread;
        }
        if ((i9 & 128) != 0) {
            i6 = victorNoticeData.showSecond;
        }
        if ((i9 & 256) != 0) {
            i7 = victorNoticeData.jumpType;
        }
        if ((i9 & 512) != 0) {
            i8 = victorNoticeData.appPage;
        }
        if ((i9 & 1024) != 0) {
            bannerJumpParam = victorNoticeData.jumpParam;
        }
        int i10 = i8;
        BannerJumpParam bannerJumpParam2 = bannerJumpParam;
        int i11 = i6;
        int i12 = i7;
        int i13 = i4;
        int i14 = i5;
        List list2 = list;
        int i15 = i3;
        return victorNoticeData.copy(str, i2, i15, str2, list2, i13, i14, i11, i12, i10, bannerJumpParam2);
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: actionType, reason: from getter */
    public int getJump_type() {
        return this.jumpType;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityId() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getActivity_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityUrl() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getActivity_url();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityVersion() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getVersion();
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: appPage, reason: from getter */
    public int getApp_page() {
        return this.appPage;
    }

    @Override // defpackage.ep4
    @Nullable
    /* JADX INFO: renamed from: bookId */
    public String getBook_id() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getBook_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: bookType */
    public int getBook_type() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getBook_type();
        }
        return 1;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRemindId() {
        return this.remindId;
    }

    public final int component10() {
        return this.appPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final BannerJumpParam getJumpParam() {
        return this.jumpParam;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMessageType() {
        return this.messageType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUiStyle() {
        return this.uiStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final List<String> component5() {
        return this.pics;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getExistsUnread() {
        return this.existsUnread;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getShowSecond() {
        return this.showSecond;
    }

    public final int component9() {
        return this.jumpType;
    }

    @NotNull
    public final VictorNoticeData copy(@Nullable String remindId, int messageType, int uiStyle, @Nullable String desc, @Nullable List<String> pics, int priority, int existsUnread, int showSecond, int jumpType, int appPage, @Nullable BannerJumpParam jumpParam) {
        return new VictorNoticeData(remindId, messageType, uiStyle, desc, pics, priority, existsUnread, showSecond, jumpType, appPage, jumpParam);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VictorNoticeData)) {
            return false;
        }
        VictorNoticeData victorNoticeData = (VictorNoticeData) other;
        return Intrinsics.b(this.remindId, victorNoticeData.remindId) && this.messageType == victorNoticeData.messageType && this.uiStyle == victorNoticeData.uiStyle && Intrinsics.b(this.desc, victorNoticeData.desc) && Intrinsics.b(this.pics, victorNoticeData.pics) && this.priority == victorNoticeData.priority && this.existsUnread == victorNoticeData.existsUnread && this.showSecond == victorNoticeData.showSecond && this.jumpType == victorNoticeData.jumpType && this.appPage == victorNoticeData.appPage && Intrinsics.b(this.jumpParam, victorNoticeData.jumpParam);
    }

    @Override // defpackage.ep4
    @Nullable
    public String getActorId() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getActorId();
        }
        return null;
    }

    public final int getAppPage() {
        return this.appPage;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    public final int getExistsUnread() {
        return this.existsUnread;
    }

    @Nullable
    public final BannerJumpParam getJumpParam() {
        return this.jumpParam;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    public final int getMessageType() {
        return this.messageType;
    }

    @Override // defpackage.ep4
    public int getMsgType() {
        return this.messageType;
    }

    @Nullable
    public final List<String> getPics() {
        return this.pics;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getPlayListId() {
        return null;
    }

    public final int getPriority() {
        return this.priority;
    }

    @Nullable
    public final String getRemindId() {
        return this.remindId;
    }

    public final int getShowSecond() {
        return this.showSecond;
    }

    public final int getUiStyle() {
        return this.uiStyle;
    }

    @Override // defpackage.ep4
    @Nullable
    public String getVoteId() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getVote_id();
        }
        return null;
    }

    public int hashCode() {
        String str = this.remindId;
        int iD = ij6.d(this.uiStyle, ij6.d(this.messageType, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.desc;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.pics;
        int iD2 = ij6.d(this.appPage, ij6.d(this.jumpType, ij6.d(this.showSecond, ij6.d(this.existsUnread, ij6.d(this.priority, (iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31), 31), 31), 31), 31);
        BannerJumpParam bannerJumpParam = this.jumpParam;
        return iD2 + (bannerJumpParam != null ? bannerJumpParam.hashCode() : 0);
    }

    @Override // defpackage.ep4
    public /* bridge */ boolean isDirectShowBookDetailDialog() {
        return false;
    }

    @Override // defpackage.ep4
    @Nullable
    public String reportInfo() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getReport();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String tBookId() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getT_book_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String title() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getBook_title();
        }
        return null;
    }

    @NotNull
    public String toString() {
        String str = this.remindId;
        int i2 = this.messageType;
        int i3 = this.uiStyle;
        String str2 = this.desc;
        List<String> list = this.pics;
        int i4 = this.priority;
        int i5 = this.existsUnread;
        int i6 = this.showSecond;
        int i7 = this.jumpType;
        int i8 = this.appPage;
        BannerJumpParam bannerJumpParam = this.jumpParam;
        StringBuilder sbL = v10.l(i2, "VictorNoticeData(remindId=", str, ", messageType=", ", uiStyle=");
        y02.p(i3, ", desc=", str2, ", pics=", sbL);
        sbL.append(list);
        sbL.append(", priority=");
        sbL.append(i4);
        sbL.append(", existsUnread=");
        dv9.r(i5, i6, ", showSecond=", ", jumpType=", sbL);
        dv9.r(i7, i8, ", appPage=", ", jumpParam=", sbL);
        sbL.append(bannerJumpParam);
        sbL.append(")");
        return sbL.toString();
    }

    @Override // defpackage.ep4
    @Nullable
    public String url() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getUrl();
        }
        return null;
    }

    public /* synthetic */ VictorNoticeData(String str, int i2, int i3, String str2, List list, int i4, int i5, int i6, int i7, int i8, BannerJumpParam bannerJumpParam, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, str2, (i9 & 16) != 0 ? null : list, i4, i5, i6, i7, i8, (i9 & 1024) != 0 ? null : bannerJumpParam);
    }
}

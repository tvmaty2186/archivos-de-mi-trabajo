package com.newleaf.app.android.victor.profile.message.common;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.actor.bean.ActorInfoEntity;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B£\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\u001bJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001f\u0010\u001bJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b \u0010\u001bJ\u0011\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u001cJ\u0011\u0010#\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b#\u0010\u001bJ\u0011\u0010$\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b$\u0010\u001bJ\u0011\u0010%\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u0011\u0010&\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b&\u0010\u001bJ\u0011\u0010'\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b'\u0010\u001bJ\u0011\u0010(\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b(\u0010\u001bJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010*\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b*\u0010\u001cJ\u0010\u0010+\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b-\u0010\u001cJ\u0010\u0010.\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b.\u0010\u001cJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b/\u0010\u001bJ\u0012\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b0\u0010\u001bJ\u0012\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b1\u0010\u001bJ\u0010\u00102\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b2\u0010\u001cJ\u0010\u00103\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b3\u0010\u001cJ\u0010\u00104\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b4\u0010\u001cJ\u0012\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b9\u00108J\u0012\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b:\u0010\u001bJÂ\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b=\u0010\u001bJ\u0010\u0010>\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b>\u0010\u001cJ\u001a\u0010B\u001a\u00020A2\b\u0010@\u001a\u0004\u0018\u00010?HÖ\u0003¢\u0006\u0004\bB\u0010CR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010D\u001a\u0004\bE\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010F\u001a\u0004\bG\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010H\u001a\u0004\bI\u0010,R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010F\u001a\u0004\bJ\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010F\u001a\u0004\bK\u0010\u001cR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010D\u001a\u0004\bL\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010D\u001a\u0004\bM\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bN\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010F\u001a\u0004\b\u000e\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010F\u001a\u0004\bO\u0010\u001cR\u001a\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010F\u001a\u0004\bP\u0010\u001cR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010Q\u001a\u0004\bR\u00106R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010S\u001a\u0004\bT\u00108R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010S\u001a\u0004\bU\u00108R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010D\u001a\u0004\bV\u0010\u001b¨\u0006W"}, d2 = {"Lcom/newleaf/app/android/victor/profile/message/common/MessageInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lep4;", "", "remindId", "", "messageType", "", "createTime", "tabType", "uiStyle", "title", CampaignEx.JSON_KEY_DESC, "bookCover", "isRead", "jumpType", "appPage", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "jumpParam", "", "Lcom/newleaf/app/android/victor/hall/bean/TagBean;", "tagList", "Lcom/newleaf/app/android/victor/actor/bean/ActorInfoEntity;", "actorList", "imagePic", "<init>", "(Ljava/lang/String;IJIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILcom/newleaf/app/android/victor/bean/BannerJumpParam;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "()Ljava/lang/String;", "()I", "actionType", "bookId", "tBookId", "reportInfo", "url", "bookType", "getVoteId", "activityUrl", "activityId", "activityVersion", "getActorId", "getPlayListId", "component1", "component2", "component3", "()J", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "component13", "()Ljava/util/List;", "component14", "component15", "copy", "(Ljava/lang/String;IJIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILcom/newleaf/app/android/victor/bean/BannerJumpParam;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/newleaf/app/android/victor/profile/message/common/MessageInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRemindId", "I", "getMessageType", "J", "getCreateTime", "getTabType", "getUiStyle", "getTitle", "getDesc", "getBookCover", "getJumpType", "getAppPage", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "getJumpParam", "Ljava/util/List;", "getTagList", "getActorList", "getImagePic", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MessageInfo extends BaseBean implements ep4 {

    @SerializedName("actor_list")
    @Nullable
    private final List<ActorInfoEntity> actorList;

    @SerializedName("app_page")
    private final int appPage;

    @SerializedName("book_cover")
    @Nullable
    private final String bookCover;

    @SerializedName("create_time")
    private final long createTime;

    @Nullable
    private final String desc;

    @SerializedName("image_pic")
    @Nullable
    private final String imagePic;

    @SerializedName("is_read")
    private final int isRead;

    @SerializedName("jump_param")
    @Nullable
    private final BannerJumpParam jumpParam;

    @SerializedName("jump_type")
    private final int jumpType;

    @SerializedName("message_type")
    private final int messageType;

    @SerializedName("remind_id")
    @Nullable
    private final String remindId;

    @SerializedName("tab_type")
    private final int tabType;

    @SerializedName("tag_list")
    @Nullable
    private final List<TagBean> tagList;

    @Nullable
    private final String title;

    @SerializedName("ui_style")
    private final int uiStyle;

    public /* synthetic */ MessageInfo(String str, int i2, long j, int i3, int i4, String str2, String str3, String str4, int i5, int i6, int i7, BannerJumpParam bannerJumpParam, List list, List list2, String str5, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, j, i3, i4, str2, str3, str4, i5, i6, i7, (i8 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : bannerJumpParam, (i8 & 4096) != 0 ? null : list, (i8 & 8192) != 0 ? null : list2, (i8 & 16384) != 0 ? null : str5);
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
    public String getBookId() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getBook_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: bookType */
    public int getBookType() {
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
        return this.jumpType;
    }

    public final int component11() {
        return this.appPage;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final BannerJumpParam getJumpParam() {
        return this.jumpParam;
    }

    @Nullable
    public final List<TagBean> component13() {
        return this.tagList;
    }

    @Nullable
    public final List<ActorInfoEntity> component14() {
        return this.actorList;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getImagePic() {
        return this.imagePic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMessageType() {
        return this.messageType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTabType() {
        return this.tabType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getUiStyle() {
        return this.uiStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBookCover() {
        return this.bookCover;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getIsRead() {
        return this.isRead;
    }

    @NotNull
    public final MessageInfo copy(@Nullable String remindId, int messageType, long createTime, int tabType, int uiStyle, @Nullable String title, @Nullable String desc, @Nullable String bookCover, int isRead, int jumpType, int appPage, @Nullable BannerJumpParam jumpParam, @Nullable List<TagBean> tagList, @Nullable List<ActorInfoEntity> actorList, @Nullable String imagePic) {
        return new MessageInfo(remindId, messageType, createTime, tabType, uiStyle, title, desc, bookCover, isRead, jumpType, appPage, jumpParam, tagList, actorList, imagePic);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageInfo)) {
            return false;
        }
        MessageInfo messageInfo = (MessageInfo) other;
        return Intrinsics.b(this.remindId, messageInfo.remindId) && this.messageType == messageInfo.messageType && this.createTime == messageInfo.createTime && this.tabType == messageInfo.tabType && this.uiStyle == messageInfo.uiStyle && Intrinsics.b(this.title, messageInfo.title) && Intrinsics.b(this.desc, messageInfo.desc) && Intrinsics.b(this.bookCover, messageInfo.bookCover) && this.isRead == messageInfo.isRead && this.jumpType == messageInfo.jumpType && this.appPage == messageInfo.appPage && Intrinsics.b(this.jumpParam, messageInfo.jumpParam) && Intrinsics.b(this.tagList, messageInfo.tagList) && Intrinsics.b(this.actorList, messageInfo.actorList) && Intrinsics.b(this.imagePic, messageInfo.imagePic);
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

    @Nullable
    public final List<ActorInfoEntity> getActorList() {
        return this.actorList;
    }

    public final int getAppPage() {
        return this.appPage;
    }

    @Nullable
    public final String getBookCover() {
        return this.bookCover;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final String getImagePic() {
        return this.imagePic;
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
    public /* bridge */ int getMsgType() {
        return 0;
    }

    @Override // defpackage.ep4
    @Nullable
    public String getPlayListId() {
        BannerJumpParam bannerJumpParam = this.jumpParam;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getPlaylistId();
        }
        return null;
    }

    @Nullable
    public final String getRemindId() {
        return this.remindId;
    }

    public final int getTabType() {
        return this.tabType;
    }

    @Nullable
    public final List<TagBean> getTagList() {
        return this.tagList;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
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
        int iD = ij6.d(this.uiStyle, ij6.d(this.tabType, y02.c(ij6.d(this.messageType, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.createTime), 31), 31);
        String str2 = this.title;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bookCover;
        int iD2 = ij6.d(this.appPage, ij6.d(this.jumpType, ij6.d(this.isRead, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31), 31);
        BannerJumpParam bannerJumpParam = this.jumpParam;
        int iHashCode3 = (iD2 + (bannerJumpParam == null ? 0 : bannerJumpParam.hashCode())) * 31;
        List<TagBean> list = this.tagList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<ActorInfoEntity> list2 = this.actorList;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str5 = this.imagePic;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // defpackage.ep4
    public /* bridge */ boolean isDirectShowBookDetailDialog() {
        return false;
    }

    public final int isRead() {
        return this.isRead;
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
        long j = this.createTime;
        int i3 = this.tabType;
        int i4 = this.uiStyle;
        String str2 = this.title;
        String str3 = this.desc;
        String str4 = this.bookCover;
        int i5 = this.isRead;
        int i6 = this.jumpType;
        int i7 = this.appPage;
        BannerJumpParam bannerJumpParam = this.jumpParam;
        List<TagBean> list = this.tagList;
        List<ActorInfoEntity> list2 = this.actorList;
        String str5 = this.imagePic;
        StringBuilder sbL = v10.l(i2, "MessageInfo(remindId=", str, ", messageType=", ", createTime=");
        yz0.r(sbL, j, ", tabType=", i3);
        v10.r(i4, ", uiStyle=", ", title=", str2, sbL);
        dv9.x(sbL, ", desc=", str3, ", bookCover=", str4);
        v10.p(i5, i6, ", isRead=", ", jumpType=", sbL);
        sbL.append(", appPage=");
        sbL.append(i7);
        sbL.append(", jumpParam=");
        sbL.append(bannerJumpParam);
        sbL.append(", tagList=");
        sbL.append(list);
        sbL.append(", actorList=");
        sbL.append(list2);
        return ij6.q(sbL, ", imagePic=", str5, ")");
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

    public MessageInfo(@Nullable String str, int i2, long j, int i3, int i4, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i5, int i6, int i7, @Nullable BannerJumpParam bannerJumpParam, @Nullable List<TagBean> list, @Nullable List<ActorInfoEntity> list2, @Nullable String str5) {
        this.remindId = str;
        this.messageType = i2;
        this.createTime = j;
        this.tabType = i3;
        this.uiStyle = i4;
        this.title = str2;
        this.desc = str3;
        this.bookCover = str4;
        this.isRead = i5;
        this.jumpType = i6;
        this.appPage = i7;
        this.jumpParam = bannerJumpParam;
        this.tagList = list;
        this.actorList = list2;
        this.imagePic = str5;
    }
}

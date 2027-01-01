package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.util.SBUtil;
import com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
import defpackage.qc4;
import defpackage.xz8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BO\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0011J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0011J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0011J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u001bJ\u0011\u0010!\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b!\u0010\u0011J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0011J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\"\u0010\u0011J\u000f\u0010#\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010$\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u001bJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b%\u0010\u0011J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010\u0011J\u0012\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b'\u0010\u0011J\u0010\u0010(\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001bJ\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001bJ\u0012\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010+J^\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b.\u0010\u0011J\u0010\u0010/\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b/\u0010\u001bJ\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b2\u00103R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b8\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b9\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b:\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b;\u0010\u001bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b=\u0010+¨\u0006>"}, d2 = {"Lcom/newleaf/app/android/victor/bean/BannerDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lcom/newleaf/app/android/victor/xbanner/entity/BaseBannerInfo;", "Lep4;", "", "id", "", "title", "pic", "new_pic", "jump_type", "app_page", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "jump_param", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/newleaf/app/android/victor/bean/BannerJumpParam;)V", "getVoteId", "()Ljava/lang/String;", "activityUrl", "activityId", "activityVersion", "getActorId", "", "getXBannerUrl", "()Ljava/lang/Object;", "getXBannerTitle", "actionType", "()I", "appPage", "bookId", "tBookId", "reportInfo", "bookType", "url", "getPreloadUrl", "getPreloadChapterId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "()Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/newleaf/app/android/victor/bean/BannerJumpParam;)Lcom/newleaf/app/android/victor/bean/BannerDetail;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Ljava/lang/String;", "getTitle", "getPic", "getNew_pic", "getJump_type", "getApp_page", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "getJump_param", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BannerDetail extends BaseBean implements BaseBannerInfo, ep4 {
    private final int app_page;

    @SerializedName("b_id")
    private final int id;

    @Nullable
    private final BannerJumpParam jump_param;
    private final int jump_type;

    @Nullable
    private final String new_pic;

    @Nullable
    private final String pic;

    @Nullable
    private final String title;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/newleaf/app/android/victor/bean/BannerDetail$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PlayInfo>> {
    }

    public /* synthetic */ BannerDetail(int i2, String str, String str2, String str3, int i3, int i4, BannerJumpParam bannerJumpParam, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? null : str2, (i5 & 8) != 0 ? null : str3, i3, i4, (i5 & 64) != 0 ? null : bannerJumpParam);
    }

    public static /* synthetic */ BannerDetail copy$default(BannerDetail bannerDetail, int i2, String str, String str2, String str3, int i3, int i4, BannerJumpParam bannerJumpParam, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = bannerDetail.id;
        }
        if ((i5 & 2) != 0) {
            str = bannerDetail.title;
        }
        if ((i5 & 4) != 0) {
            str2 = bannerDetail.pic;
        }
        if ((i5 & 8) != 0) {
            str3 = bannerDetail.new_pic;
        }
        if ((i5 & 16) != 0) {
            i3 = bannerDetail.jump_type;
        }
        if ((i5 & 32) != 0) {
            i4 = bannerDetail.app_page;
        }
        if ((i5 & 64) != 0) {
            bannerJumpParam = bannerDetail.jump_param;
        }
        int i6 = i4;
        BannerJumpParam bannerJumpParam2 = bannerJumpParam;
        int i7 = i3;
        String str4 = str2;
        return bannerDetail.copy(i2, str, str4, str3, i7, i6, bannerJumpParam2);
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: actionType, reason: from getter */
    public int getJump_type() {
        return this.jump_type;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityId() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getActivity_id();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityUrl() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getActivity_url();
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String activityVersion() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getVersion();
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: appPage, reason: from getter */
    public int getApp_page() {
        return this.app_page;
    }

    @Override // defpackage.ep4
    @Nullable
    /* JADX INFO: renamed from: bookId */
    public String getBook_id() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getBook_id();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: bookType */
    public int getBook_type() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getBook_type();
            }
        } catch (Exception unused) {
        }
        return 1;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNew_pic() {
        return this.new_pic;
    }

    public final int component5() {
        return this.jump_type;
    }

    public final int component6() {
        return this.app_page;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BannerJumpParam getJump_param() {
        return this.jump_param;
    }

    @NotNull
    public final BannerDetail copy(int id, @Nullable String title, @Nullable String pic, @Nullable String new_pic, int jump_type, int app_page, @Nullable BannerJumpParam jump_param) {
        return new BannerDetail(id, title, pic, new_pic, jump_type, app_page, jump_param);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerDetail)) {
            return false;
        }
        BannerDetail bannerDetail = (BannerDetail) other;
        return this.id == bannerDetail.id && Intrinsics.b(this.title, bannerDetail.title) && Intrinsics.b(this.pic, bannerDetail.pic) && Intrinsics.b(this.new_pic, bannerDetail.new_pic) && this.jump_type == bannerDetail.jump_type && this.app_page == bannerDetail.app_page && Intrinsics.b(this.jump_param, bannerDetail.jump_param);
    }

    @Override // defpackage.ep4
    @Nullable
    public String getActorId() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getActorId();
        }
        return null;
    }

    public final int getApp_page() {
        return this.app_page;
    }

    public final int getId() {
        return this.id;
    }

    @Nullable
    public final BannerJumpParam getJump_param() {
        return this.jump_param;
    }

    public final int getJump_type() {
        return this.jump_type;
    }

    @Override // defpackage.ep4
    public /* bridge */ int getMsgType() {
        return 0;
    }

    @Nullable
    public final String getNew_pic() {
        return this.new_pic;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getPlayListId() {
        return null;
    }

    @Nullable
    public final String getPreloadChapterId() {
        Preload preLoad;
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null && (preLoad = bannerJumpParam.getPreLoad()) != null) {
                return preLoad.getChapter_id();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Nullable
    public final String getPreloadUrl() {
        String play_info;
        Preload preLoad;
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam == null || (preLoad = bannerJumpParam.getPreLoad()) == null || (play_info = preLoad.getPlay_info()) == null) {
                play_info = "";
            }
            String playURL = ((PlayInfo) ((List) qc4.a.fromJson(xz8.z(SBUtil.PRIVATE_KEY_VERSION, play_info), new a().getType())).get(0)).getPlayURL();
            if (playURL == null) {
                return null;
            }
            return playURL;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Override // defpackage.ep4
    @Nullable
    public String getVoteId() {
        BannerJumpParam bannerJumpParam = this.jump_param;
        if (bannerJumpParam != null) {
            return bannerJumpParam.getVote_id();
        }
        return null;
    }

    @Override // com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo
    @NotNull
    public String getXBannerTitle() {
        String str = this.title;
        return str == null ? "" : str;
    }

    @Override // com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo
    @NotNull
    public Object getXBannerUrl() {
        String str = this.pic;
        return str == null ? "" : str;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pic;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.new_pic;
        int iD = ij6.d(this.app_page, ij6.d(this.jump_type, (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31);
        BannerJumpParam bannerJumpParam = this.jump_param;
        return iD + (bannerJumpParam != null ? bannerJumpParam.hashCode() : 0);
    }

    @Override // defpackage.ep4
    public /* bridge */ boolean isDirectShowBookDetailDialog() {
        return false;
    }

    @Override // defpackage.ep4
    @Nullable
    public String reportInfo() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getReport();
            }
            return null;
        } catch (Exception unused) {
            return " ";
        }
    }

    @Override // defpackage.ep4
    @Nullable
    public String tBookId() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getT_book_id();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public String title() {
        return this.title;
    }

    @NotNull
    public String toString() {
        int i2 = this.id;
        String str = this.title;
        String str2 = this.pic;
        String str3 = this.new_pic;
        int i3 = this.jump_type;
        int i4 = this.app_page;
        BannerJumpParam bannerJumpParam = this.jump_param;
        StringBuilder sbN = dv9.n(i2, "BannerDetail(id=", ", title=", str, ", pic=");
        dv9.x(sbN, str2, ", new_pic=", str3, ", jump_type=");
        dv9.r(i3, i4, ", app_page=", ", jump_param=", sbN);
        sbN.append(bannerJumpParam);
        sbN.append(")");
        return sbN.toString();
    }

    @Override // defpackage.ep4
    @Nullable
    public String url() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getUrl();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public BannerDetail(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, int i3, int i4, @Nullable BannerJumpParam bannerJumpParam) {
        this.id = i2;
        this.title = str;
        this.pic = str2;
        this.new_pic = str3;
        this.jump_type = i3;
        this.app_page = i4;
        this.jump_param = bannerJumpParam;
    }
}

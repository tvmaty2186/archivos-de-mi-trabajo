package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import defpackage.dv9;
import defpackage.ep4;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002Bq\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u0015J\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0010\u0010 \u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u0015J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u0015J\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u0015J\u0010\u0010%\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b%\u0010\u001aJ\u0010\u0010&\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b&\u0010\u001aJ\u0010\u0010'\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b'\u0010\u001aJ\u0010\u0010(\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b(\u0010\u001aJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b)\u0010*J\u008a\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b-\u0010\u0015J\u0010\u0010.\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b.\u0010\u001aJ\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b5\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b6\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b7\u0010\u0015R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b9\u0010\"R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u00104\u001a\u0004\b:\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b;\u0010\u0015R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010\u001aR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b>\u0010\u001aR\"\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010<\u001a\u0004\b?\u0010\u001a\"\u0004\b@\u0010AR\"\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010<\u001a\u0004\bB\u0010\u001a\"\u0004\bC\u0010AR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010D\u001a\u0004\bE\u0010*\"\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lep4;", "", "chapter_id", "ad_image", "ad_title", "", "ad_contents", "ad_button", "ad_special_image", "", "pop_up_times", "pop_up_second", "jump_type", "app_page", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "jump_param", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIIILcom/newleaf/app/android/victor/bean/BannerJumpParam;)V", "bookId", "()Ljava/lang/String;", "tBookId", "url", "reportInfo", "actionType", "()I", "appPage", "title", "bookType", "component1", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIIILcom/newleaf/app/android/victor/bean/BannerJumpParam;)Lcom/newleaf/app/android/victor/hall/bean/AdvertPopBean;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getChapter_id", "getAd_image", "getAd_title", "Ljava/util/List;", "getAd_contents", "getAd_button", "getAd_special_image", "I", "getPop_up_times", "getPop_up_second", "getJump_type", "setJump_type", "(I)V", "getApp_page", "setApp_page", "Lcom/newleaf/app/android/victor/bean/BannerJumpParam;", "getJump_param", "setJump_param", "(Lcom/newleaf/app/android/victor/bean/BannerJumpParam;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdvertPopBean extends BaseBean implements ep4 {

    @NotNull
    private final String ad_button;

    @Nullable
    private final List<String> ad_contents;

    @NotNull
    private final String ad_image;

    @Nullable
    private final String ad_special_image;

    @NotNull
    private final String ad_title;
    private int app_page;

    @NotNull
    private final String chapter_id;

    @Nullable
    private BannerJumpParam jump_param;
    private int jump_type;
    private final int pop_up_second;
    private final int pop_up_times;

    public AdvertPopBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable List<String> list, @NotNull String str4, @Nullable String str5, int i2, int i3, int i4, int i5, @Nullable BannerJumpParam bannerJumpParam) {
        ij6.w(str, str2, str3, str4);
        this.chapter_id = str;
        this.ad_image = str2;
        this.ad_title = str3;
        this.ad_contents = list;
        this.ad_button = str4;
        this.ad_special_image = str5;
        this.pop_up_times = i2;
        this.pop_up_second = i3;
        this.jump_type = i4;
        this.app_page = i5;
        this.jump_param = bannerJumpParam;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdvertPopBean copy$default(AdvertPopBean advertPopBean, String str, String str2, String str3, List list, String str4, String str5, int i2, int i3, int i4, int i5, BannerJumpParam bannerJumpParam, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = advertPopBean.chapter_id;
        }
        if ((i6 & 2) != 0) {
            str2 = advertPopBean.ad_image;
        }
        if ((i6 & 4) != 0) {
            str3 = advertPopBean.ad_title;
        }
        if ((i6 & 8) != 0) {
            list = advertPopBean.ad_contents;
        }
        if ((i6 & 16) != 0) {
            str4 = advertPopBean.ad_button;
        }
        if ((i6 & 32) != 0) {
            str5 = advertPopBean.ad_special_image;
        }
        if ((i6 & 64) != 0) {
            i2 = advertPopBean.pop_up_times;
        }
        if ((i6 & 128) != 0) {
            i3 = advertPopBean.pop_up_second;
        }
        if ((i6 & 256) != 0) {
            i4 = advertPopBean.jump_type;
        }
        if ((i6 & 512) != 0) {
            i5 = advertPopBean.app_page;
        }
        if ((i6 & 1024) != 0) {
            bannerJumpParam = advertPopBean.jump_param;
        }
        int i7 = i5;
        BannerJumpParam bannerJumpParam2 = bannerJumpParam;
        int i8 = i3;
        int i9 = i4;
        String str6 = str5;
        int i10 = i2;
        String str7 = str4;
        String str8 = str3;
        return advertPopBean.copy(str, str2, str8, list, str7, str6, i10, i8, i9, i7, bannerJumpParam2);
    }

    @Override // defpackage.ep4
    /* JADX INFO: renamed from: actionType, reason: from getter */
    public int getJump_type() {
        return this.jump_type;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityId() {
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityUrl() {
        return null;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String activityVersion() {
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
    public String getBookId() {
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
    public int getBookType() {
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getBook_type();
            }
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    public final int component10() {
        return this.app_page;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final BannerJumpParam getJump_param() {
        return this.jump_param;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAd_image() {
        return this.ad_image;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAd_title() {
        return this.ad_title;
    }

    @Nullable
    public final List<String> component4() {
        return this.ad_contents;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAd_button() {
        return this.ad_button;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAd_special_image() {
        return this.ad_special_image;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPop_up_times() {
        return this.pop_up_times;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPop_up_second() {
        return this.pop_up_second;
    }

    public final int component9() {
        return this.jump_type;
    }

    @NotNull
    public final AdvertPopBean copy(@NotNull String chapter_id, @NotNull String ad_image, @NotNull String ad_title, @Nullable List<String> ad_contents, @NotNull String ad_button, @Nullable String ad_special_image, int pop_up_times, int pop_up_second, int jump_type, int app_page, @Nullable BannerJumpParam jump_param) {
        chapter_id.getClass();
        ad_image.getClass();
        ad_title.getClass();
        ad_button.getClass();
        return new AdvertPopBean(chapter_id, ad_image, ad_title, ad_contents, ad_button, ad_special_image, pop_up_times, pop_up_second, jump_type, app_page, jump_param);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvertPopBean)) {
            return false;
        }
        AdvertPopBean advertPopBean = (AdvertPopBean) other;
        return Intrinsics.b(this.chapter_id, advertPopBean.chapter_id) && Intrinsics.b(this.ad_image, advertPopBean.ad_image) && Intrinsics.b(this.ad_title, advertPopBean.ad_title) && Intrinsics.b(this.ad_contents, advertPopBean.ad_contents) && Intrinsics.b(this.ad_button, advertPopBean.ad_button) && Intrinsics.b(this.ad_special_image, advertPopBean.ad_special_image) && this.pop_up_times == advertPopBean.pop_up_times && this.pop_up_second == advertPopBean.pop_up_second && this.jump_type == advertPopBean.jump_type && this.app_page == advertPopBean.app_page && Intrinsics.b(this.jump_param, advertPopBean.jump_param);
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getActorId() {
        return null;
    }

    @NotNull
    public final String getAd_button() {
        return this.ad_button;
    }

    @Nullable
    public final List<String> getAd_contents() {
        return this.ad_contents;
    }

    @NotNull
    public final String getAd_image() {
        return this.ad_image;
    }

    @Nullable
    public final String getAd_special_image() {
        return this.ad_special_image;
    }

    @NotNull
    public final String getAd_title() {
        return this.ad_title;
    }

    public final int getApp_page() {
        return this.app_page;
    }

    @NotNull
    public final String getChapter_id() {
        return this.chapter_id;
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

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getPlayListId() {
        return null;
    }

    public final int getPop_up_second() {
        return this.pop_up_second;
    }

    public final int getPop_up_times() {
        return this.pop_up_times;
    }

    @Override // defpackage.ep4
    @Nullable
    public /* bridge */ String getVoteId() {
        return null;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(this.chapter_id.hashCode() * 31, 31, this.ad_image), 31, this.ad_title);
        List<String> list = this.ad_contents;
        int iD2 = y02.d((iD + (list == null ? 0 : list.hashCode())) * 31, 31, this.ad_button);
        String str = this.ad_special_image;
        int iD3 = ij6.d(this.app_page, ij6.d(this.jump_type, ij6.d(this.pop_up_second, ij6.d(this.pop_up_times, (iD2 + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31);
        BannerJumpParam bannerJumpParam = this.jump_param;
        return iD3 + (bannerJumpParam != null ? bannerJumpParam.hashCode() : 0);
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

    public final void setApp_page(int i2) {
        this.app_page = i2;
    }

    public final void setJump_param(@Nullable BannerJumpParam bannerJumpParam) {
        this.jump_param = bannerJumpParam;
    }

    public final void setJump_type(int i2) {
        this.jump_type = i2;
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
        try {
            BannerJumpParam bannerJumpParam = this.jump_param;
            if (bannerJumpParam != null) {
                return bannerJumpParam.getBook_title();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @NotNull
    public String toString() {
        String str = this.chapter_id;
        String str2 = this.ad_image;
        String str3 = this.ad_title;
        List<String> list = this.ad_contents;
        String str4 = this.ad_button;
        String str5 = this.ad_special_image;
        int i2 = this.pop_up_times;
        int i3 = this.pop_up_second;
        int i4 = this.jump_type;
        int i5 = this.app_page;
        BannerJumpParam bannerJumpParam = this.jump_param;
        StringBuilder sbO = dv9.o("AdvertPopBean(chapter_id=", str, ", ad_image=", str2, ", ad_title=");
        js1.t(sbO, str3, ", ad_contents=", list, ", ad_button=");
        dv9.x(sbO, str4, ", ad_special_image=", str5, ", pop_up_times=");
        dv9.r(i2, i3, ", pop_up_second=", ", jump_type=", sbO);
        dv9.r(i4, i5, ", app_page=", ", jump_param=", sbO);
        sbO.append(bannerJumpParam);
        sbO.append(")");
        return sbO.toString();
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

    public /* synthetic */ AdvertPopBean(String str, String str2, String str3, List list, String str4, String str5, int i2, int i3, int i4, int i5, BannerJumpParam bannerJumpParam, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, str4, str5, i2, i3, (i6 & 256) != 0 ? 0 : i4, (i6 & 512) != 0 ? 0 : i5, (i6 & 1024) != 0 ? null : bannerJumpParam);
    }
}

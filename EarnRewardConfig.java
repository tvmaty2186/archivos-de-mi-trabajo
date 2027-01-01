package com.newleaf.app.android.victor.rewards;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b4\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\t\u0010>\u001a\u00020\bHÆ\u0003J\t\u0010?\u001a\u00020\bHÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003HÆ\u0003J\t\u0010A\u001a\u00020\bHÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J\t\u0010D\u001a\u00020\u0016HÆ\u0003J\t\u0010E\u001a\u00020\u0018HÆ\u0003J\t\u0010F\u001a\u00020\u0018HÆ\u0003J\t\u0010G\u001a\u00020\u0016HÆ\u0003J\t\u0010H\u001a\u00020\u0018HÆ\u0003J\t\u0010I\u001a\u00020\u0018HÆ\u0003Já\u0001\u0010J\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u0018HÆ\u0001J\u0014\u0010K\u001a\u00020\u00162\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0083\u0004J\n\u0010N\u001a\u00020\bHÖ\u0081\u0004J\n\u0010O\u001a\u00020\u0018HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u0012\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0019\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0011\u0010\u001a\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b4\u00100R\u0011\u0010\u001b\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b5\u00102R\u0011\u0010\u001c\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b6\u00102¨\u0006P"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/EarnRewardConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "list", "", "Lcom/newleaf/app/android/victor/rewards/EarnRewardDetail;", "app_list", "Lcom/newleaf/app/android/victor/appchannel/AppInfoBean;", "day", "", "next_day", "checked", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "day_extra", "next_day_extra", "checked_extra", "banner_list", "Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;", "bonus", "bonus_expire_day", "total_bonus", "unverified", "", "email", "", "url", "available", "whatsapp_phone", "whatsapp_msg", "<init>", "(Ljava/util/List;Ljava/util/List;IIILcom/newleaf/app/android/victor/bean/Account;IIILjava/util/List;IIIZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getList", "()Ljava/util/List;", "getApp_list", "getDay", "()I", "getNext_day", "getChecked", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getDay_extra", "getNext_day_extra", "getChecked_extra", "getBanner_list", "getBonus", "getBonus_expire_day", "getTotal_bonus", "getUnverified", "()Z", "getEmail", "()Ljava/lang/String;", "getUrl", "getAvailable", "getWhatsapp_phone", "getWhatsapp_msg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EarnRewardConfig extends BaseBean {

    @Nullable
    private final Account account;

    @Nullable
    private final List<AppInfoBean> app_list;
    private final boolean available;

    @Nullable
    private final List<HallBannerInfo> banner_list;
    private final int bonus;
    private final int bonus_expire_day;
    private final int checked;
    private final int checked_extra;
    private final int day;
    private final int day_extra;

    @NotNull
    private final String email;

    @Nullable
    private final List<EarnRewardDetail> list;
    private final int next_day;
    private final int next_day_extra;
    private final int total_bonus;
    private final boolean unverified;

    @NotNull
    private final String url;

    @NotNull
    private final String whatsapp_msg;

    @NotNull
    private final String whatsapp_phone;

    public /* synthetic */ EarnRewardConfig(List list, List list2, int i2, int i3, int i4, Account account, int i5, int i6, int i7, List list3, int i8, int i9, int i10, boolean z, String str, String str2, boolean z2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, i2, i3, i4, account, i5, i6, i7, list3, i8, i9, i10, (i11 & 8192) != 0 ? false : z, (i11 & 16384) != 0 ? "" : str, (32768 & i11) != 0 ? "" : str2, (65536 & i11) != 0 ? false : z2, (131072 & i11) != 0 ? "" : str3, (i11 & 262144) != 0 ? "" : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EarnRewardConfig copy$default(EarnRewardConfig earnRewardConfig, List list, List list2, int i2, int i3, int i4, Account account, int i5, int i6, int i7, List list3, int i8, int i9, int i10, boolean z, String str, String str2, boolean z2, String str3, String str4, int i11, Object obj) {
        String str5;
        String str6;
        List list4 = (i11 & 1) != 0 ? earnRewardConfig.list : list;
        List list5 = (i11 & 2) != 0 ? earnRewardConfig.app_list : list2;
        int i12 = (i11 & 4) != 0 ? earnRewardConfig.day : i2;
        int i13 = (i11 & 8) != 0 ? earnRewardConfig.next_day : i3;
        int i14 = (i11 & 16) != 0 ? earnRewardConfig.checked : i4;
        Account account2 = (i11 & 32) != 0 ? earnRewardConfig.account : account;
        int i15 = (i11 & 64) != 0 ? earnRewardConfig.day_extra : i5;
        int i16 = (i11 & 128) != 0 ? earnRewardConfig.next_day_extra : i6;
        int i17 = (i11 & 256) != 0 ? earnRewardConfig.checked_extra : i7;
        List list6 = (i11 & 512) != 0 ? earnRewardConfig.banner_list : list3;
        int i18 = (i11 & 1024) != 0 ? earnRewardConfig.bonus : i8;
        int i19 = (i11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? earnRewardConfig.bonus_expire_day : i9;
        int i20 = (i11 & 4096) != 0 ? earnRewardConfig.total_bonus : i10;
        boolean z3 = (i11 & 8192) != 0 ? earnRewardConfig.unverified : z;
        List list7 = list4;
        String str7 = (i11 & 16384) != 0 ? earnRewardConfig.email : str;
        String str8 = (i11 & 32768) != 0 ? earnRewardConfig.url : str2;
        boolean z4 = (i11 & 65536) != 0 ? earnRewardConfig.available : z2;
        String str9 = (i11 & 131072) != 0 ? earnRewardConfig.whatsapp_phone : str3;
        if ((i11 & 262144) != 0) {
            str6 = str9;
            str5 = earnRewardConfig.whatsapp_msg;
        } else {
            str5 = str4;
            str6 = str9;
        }
        return earnRewardConfig.copy(list7, list5, i12, i13, i14, account2, i15, i16, i17, list6, i18, i19, i20, z3, str7, str8, z4, str6, str5);
    }

    @Nullable
    public final List<EarnRewardDetail> component1() {
        return this.list;
    }

    @Nullable
    public final List<HallBannerInfo> component10() {
        return this.banner_list;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getBonus_expire_day() {
        return this.bonus_expire_day;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getTotal_bonus() {
        return this.total_bonus;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getUnverified() {
        return this.unverified;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getWhatsapp_phone() {
        return this.whatsapp_phone;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getWhatsapp_msg() {
        return this.whatsapp_msg;
    }

    @Nullable
    public final List<AppInfoBean> component2() {
        return this.app_list;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNext_day() {
        return this.next_day;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getChecked() {
        return this.checked;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDay_extra() {
        return this.day_extra;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getNext_day_extra() {
        return this.next_day_extra;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getChecked_extra() {
        return this.checked_extra;
    }

    @NotNull
    public final EarnRewardConfig copy(@Nullable List<EarnRewardDetail> list, @Nullable List<AppInfoBean> app_list, int day, int next_day, int checked, @Nullable Account account, int day_extra, int next_day_extra, int checked_extra, @Nullable List<HallBannerInfo> banner_list, int bonus, int bonus_expire_day, int total_bonus, boolean unverified, @NotNull String email, @NotNull String url, boolean available, @NotNull String whatsapp_phone, @NotNull String whatsapp_msg) {
        email.getClass();
        url.getClass();
        whatsapp_phone.getClass();
        whatsapp_msg.getClass();
        return new EarnRewardConfig(list, app_list, day, next_day, checked, account, day_extra, next_day_extra, checked_extra, banner_list, bonus, bonus_expire_day, total_bonus, unverified, email, url, available, whatsapp_phone, whatsapp_msg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EarnRewardConfig)) {
            return false;
        }
        EarnRewardConfig earnRewardConfig = (EarnRewardConfig) other;
        return Intrinsics.b(this.list, earnRewardConfig.list) && Intrinsics.b(this.app_list, earnRewardConfig.app_list) && this.day == earnRewardConfig.day && this.next_day == earnRewardConfig.next_day && this.checked == earnRewardConfig.checked && Intrinsics.b(this.account, earnRewardConfig.account) && this.day_extra == earnRewardConfig.day_extra && this.next_day_extra == earnRewardConfig.next_day_extra && this.checked_extra == earnRewardConfig.checked_extra && Intrinsics.b(this.banner_list, earnRewardConfig.banner_list) && this.bonus == earnRewardConfig.bonus && this.bonus_expire_day == earnRewardConfig.bonus_expire_day && this.total_bonus == earnRewardConfig.total_bonus && this.unverified == earnRewardConfig.unverified && Intrinsics.b(this.email, earnRewardConfig.email) && Intrinsics.b(this.url, earnRewardConfig.url) && this.available == earnRewardConfig.available && Intrinsics.b(this.whatsapp_phone, earnRewardConfig.whatsapp_phone) && Intrinsics.b(this.whatsapp_msg, earnRewardConfig.whatsapp_msg);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final List<AppInfoBean> getApp_list() {
        return this.app_list;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final List<HallBannerInfo> getBanner_list() {
        return this.banner_list;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getBonus_expire_day() {
        return this.bonus_expire_day;
    }

    public final int getChecked() {
        return this.checked;
    }

    public final int getChecked_extra() {
        return this.checked_extra;
    }

    public final int getDay() {
        return this.day;
    }

    public final int getDay_extra() {
        return this.day_extra;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final List<EarnRewardDetail> getList() {
        return this.list;
    }

    public final int getNext_day() {
        return this.next_day;
    }

    public final int getNext_day_extra() {
        return this.next_day_extra;
    }

    public final int getTotal_bonus() {
        return this.total_bonus;
    }

    public final boolean getUnverified() {
        return this.unverified;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getWhatsapp_msg() {
        return this.whatsapp_msg;
    }

    @NotNull
    public final String getWhatsapp_phone() {
        return this.whatsapp_phone;
    }

    public int hashCode() {
        List<EarnRewardDetail> list = this.list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AppInfoBean> list2 = this.app_list;
        int iD = ij6.d(this.checked, ij6.d(this.next_day, ij6.d(this.day, (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31, 31), 31), 31);
        Account account = this.account;
        int iD2 = ij6.d(this.checked_extra, ij6.d(this.next_day_extra, ij6.d(this.day_extra, (iD + (account == null ? 0 : account.hashCode())) * 31, 31), 31), 31);
        List<HallBannerInfo> list3 = this.banner_list;
        return this.whatsapp_msg.hashCode() + y02.d(qub.a(y02.d(y02.d(qub.a(ij6.d(this.total_bonus, ij6.d(this.bonus_expire_day, ij6.d(this.bonus, (iD2 + (list3 != null ? list3.hashCode() : 0)) * 31, 31), 31), 31), 31, this.unverified), 31, this.email), 31, this.url), 31, this.available), 31, this.whatsapp_phone);
    }

    @NotNull
    public String toString() {
        List<EarnRewardDetail> list = this.list;
        List<AppInfoBean> list2 = this.app_list;
        int i2 = this.day;
        int i3 = this.next_day;
        int i4 = this.checked;
        Account account = this.account;
        int i5 = this.day_extra;
        int i6 = this.next_day_extra;
        int i7 = this.checked_extra;
        List<HallBannerInfo> list3 = this.banner_list;
        int i8 = this.bonus;
        int i9 = this.bonus_expire_day;
        int i10 = this.total_bonus;
        boolean z = this.unverified;
        String str = this.email;
        String str2 = this.url;
        boolean z2 = this.available;
        String str3 = this.whatsapp_phone;
        String str4 = this.whatsapp_msg;
        StringBuilder sb = new StringBuilder("EarnRewardConfig(list=");
        sb.append(list);
        sb.append(", app_list=");
        sb.append(list2);
        sb.append(", day=");
        dv9.r(i2, i3, ", next_day=", ", checked=", sb);
        sb.append(i4);
        sb.append(", account=");
        sb.append(account);
        sb.append(", day_extra=");
        dv9.r(i5, i6, ", next_day_extra=", ", checked_extra=", sb);
        sb.append(i7);
        sb.append(", banner_list=");
        sb.append(list3);
        sb.append(", bonus=");
        dv9.r(i8, i9, ", bonus_expire_day=", ", total_bonus=", sb);
        sb.append(i10);
        sb.append(", unverified=");
        sb.append(z);
        sb.append(", email=");
        dv9.x(sb, str, ", url=", str2, ", available=");
        sb.append(z2);
        sb.append(", whatsapp_phone=");
        sb.append(str3);
        sb.append(", whatsapp_msg=");
        return dv9.l(sb, str4, ")");
    }

    public EarnRewardConfig(@Nullable List<EarnRewardDetail> list, @Nullable List<AppInfoBean> list2, int i2, int i3, int i4, @Nullable Account account, int i5, int i6, int i7, @Nullable List<HallBannerInfo> list3, int i8, int i9, int i10, boolean z, @NotNull String str, @NotNull String str2, boolean z2, @NotNull String str3, @NotNull String str4) {
        ij6.w(str, str2, str3, str4);
        this.list = list;
        this.app_list = list2;
        this.day = i2;
        this.next_day = i3;
        this.checked = i4;
        this.account = account;
        this.day_extra = i5;
        this.next_day_extra = i6;
        this.checked_extra = i7;
        this.banner_list = list3;
        this.bonus = i8;
        this.bonus_expire_day = i9;
        this.total_bonus = i10;
        this.unverified = z;
        this.email = str;
        this.url = str2;
        this.available = z2;
        this.whatsapp_phone = str3;
        this.whatsapp_msg = str4;
    }
}

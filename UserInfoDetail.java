package com.newleaf.app.android.victor.bean;

import com.google.android.gms.common.Scopes;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\u0018\u00002\u00020\u0001BÓ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010(\"\u0004\b1\u0010*R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010(\"\u0004\b9\u0010*R \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010$\"\u0004\b;\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010$R\u0016\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010(R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER \u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010$\"\u0004\bG\u0010&R\u0011\u0010\u0018\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bH\u0010?R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010$R\u0016\u0010\u001a\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010?R\u0011\u0010\u001b\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bK\u0010?R\u0011\u0010\u001c\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bL\u0010?¨\u0006M"}, d2 = {"Lcom/newleaf/app/android/victor/bean/UserInfoDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "uid", "", "uname", "", "sid", "", "pic", "coins", "bonus", "is_pay", "ads_free_status", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "ad_mode", "loginEmail", Scopes.OPEN_ID, "originalLoginSid", "manageThirdPaySwitch", "", "vip_limit_time_popup", "Lcom/newleaf/app/android/victor/bean/VipLimitTimePopup;", "coinVisibilityFrequency", "sub_entrance_switch", "bindPhone", "phoneBindSwitch", "sub_cancel_survey_switch", "sub_paused_switch", "<init>", "(JLjava/lang/String;ILjava/lang/String;IIIILcom/newleaf/app/android/victor/bean/Account;ILjava/lang/String;Ljava/lang/String;IZLcom/newleaf/app/android/victor/bean/VipLimitTimePopup;Ljava/lang/String;ZLjava/lang/String;ZZZ)V", "getUid", "()J", "setUid", "(J)V", "getUname", "()Ljava/lang/String;", "setUname", "(Ljava/lang/String;)V", "getSid", "()I", "setSid", "(I)V", "getPic", "setPic", "getCoins", "setCoins", "getBonus", "setBonus", "set_pay", "getAds_free_status", "setAds_free_status", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "getAd_mode", "setAd_mode", "getLoginEmail", "setLoginEmail", "getOpenid", "getOriginalLoginSid", "getManageThirdPaySwitch", "()Z", "setManageThirdPaySwitch", "(Z)V", "getVip_limit_time_popup", "()Lcom/newleaf/app/android/victor/bean/VipLimitTimePopup;", "setVip_limit_time_popup", "(Lcom/newleaf/app/android/victor/bean/VipLimitTimePopup;)V", "getCoinVisibilityFrequency", "setCoinVisibilityFrequency", "getSub_entrance_switch", "getBindPhone", "getPhoneBindSwitch", "getSub_cancel_survey_switch", "getSub_paused_switch", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserInfoDetail extends BaseBean {

    @Nullable
    private Account account;
    private int ad_mode;
    private int ads_free_status;

    @SerializedName("bind_phone")
    @Nullable
    private final String bindPhone;
    private int bonus;

    @SerializedName("coin_visibility_frequency")
    @Nullable
    private String coinVisibilityFrequency;
    private int coins;
    private int is_pay;

    @SerializedName("login_email")
    @Nullable
    private String loginEmail;

    @SerializedName("manage_third_pay_switch")
    private boolean manageThirdPaySwitch;

    @Nullable
    private final String openid;

    @SerializedName("last_login_sid")
    private final int originalLoginSid;

    @SerializedName("phone_bind_switch")
    private final boolean phoneBindSwitch;

    @Nullable
    private String pic;
    private int sid;
    private final boolean sub_cancel_survey_switch;
    private final boolean sub_entrance_switch;
    private final boolean sub_paused_switch;
    private long uid;

    @Nullable
    private String uname;

    @Nullable
    private VipLimitTimePopup vip_limit_time_popup;

    public /* synthetic */ UserInfoDetail(long j, String str, int i2, String str2, int i3, int i4, int i5, int i6, Account account, int i7, String str3, String str4, int i8, boolean z, VipLimitTimePopup vipLimitTimePopup, String str5, boolean z2, String str6, boolean z3, boolean z4, boolean z5, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0L : j, (i9 & 2) != 0 ? null : str, i2, (i9 & 8) != 0 ? null : str2, i3, i4, i5, i6, account, (i9 & 512) != 0 ? 0 : i7, str3, str4, i8, z, (i9 & 16384) != 0 ? null : vipLimitTimePopup, (32768 & i9) != 0 ? null : str5, (65536 & i9) != 0 ? false : z2, str6, (262144 & i9) != 0 ? false : z3, (524288 & i9) != 0 ? false : z4, (i9 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? false : z5);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getAd_mode() {
        return this.ad_mode;
    }

    public final int getAds_free_status() {
        return this.ads_free_status;
    }

    @Nullable
    public final String getBindPhone() {
        return this.bindPhone;
    }

    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    public final String getCoinVisibilityFrequency() {
        return this.coinVisibilityFrequency;
    }

    public final int getCoins() {
        return this.coins;
    }

    @Nullable
    public final String getLoginEmail() {
        return this.loginEmail;
    }

    public final boolean getManageThirdPaySwitch() {
        return this.manageThirdPaySwitch;
    }

    @Nullable
    public final String getOpenid() {
        return this.openid;
    }

    public final int getOriginalLoginSid() {
        return this.originalLoginSid;
    }

    public final boolean getPhoneBindSwitch() {
        return this.phoneBindSwitch;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    public final int getSid() {
        return this.sid;
    }

    public final boolean getSub_cancel_survey_switch() {
        return this.sub_cancel_survey_switch;
    }

    public final boolean getSub_entrance_switch() {
        return this.sub_entrance_switch;
    }

    public final boolean getSub_paused_switch() {
        return this.sub_paused_switch;
    }

    public final long getUid() {
        return this.uid;
    }

    @Nullable
    public final String getUname() {
        return this.uname;
    }

    @Nullable
    public final VipLimitTimePopup getVip_limit_time_popup() {
        return this.vip_limit_time_popup;
    }

    /* JADX INFO: renamed from: is_pay, reason: from getter */
    public final int getIs_pay() {
        return this.is_pay;
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setAd_mode(int i2) {
        this.ad_mode = i2;
    }

    public final void setAds_free_status(int i2) {
        this.ads_free_status = i2;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setCoinVisibilityFrequency(@Nullable String str) {
        this.coinVisibilityFrequency = str;
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setLoginEmail(@Nullable String str) {
        this.loginEmail = str;
    }

    public final void setManageThirdPaySwitch(boolean z) {
        this.manageThirdPaySwitch = z;
    }

    public final void setPic(@Nullable String str) {
        this.pic = str;
    }

    public final void setSid(int i2) {
        this.sid = i2;
    }

    public final void setUid(long j) {
        this.uid = j;
    }

    public final void setUname(@Nullable String str) {
        this.uname = str;
    }

    public final void setVip_limit_time_popup(@Nullable VipLimitTimePopup vipLimitTimePopup) {
        this.vip_limit_time_popup = vipLimitTimePopup;
    }

    public final void set_pay(int i2) {
        this.is_pay = i2;
    }

    public UserInfoDetail(long j, @Nullable String str, int i2, @Nullable String str2, int i3, int i4, int i5, int i6, @Nullable Account account, int i7, @Nullable String str3, @Nullable String str4, int i8, boolean z, @Nullable VipLimitTimePopup vipLimitTimePopup, @Nullable String str5, boolean z2, @Nullable String str6, boolean z3, boolean z4, boolean z5) {
        this.uid = j;
        this.uname = str;
        this.sid = i2;
        this.pic = str2;
        this.coins = i3;
        this.bonus = i4;
        this.is_pay = i5;
        this.ads_free_status = i6;
        this.account = account;
        this.ad_mode = i7;
        this.loginEmail = str3;
        this.openid = str4;
        this.originalLoginSid = i8;
        this.manageThirdPaySwitch = z;
        this.vip_limit_time_popup = vipLimitTimePopup;
        this.coinVisibilityFrequency = str5;
        this.sub_entrance_switch = z2;
        this.bindPhone = str6;
        this.phoneBindSwitch = z3;
        this.sub_cancel_survey_switch = z4;
        this.sub_paused_switch = z5;
    }
}

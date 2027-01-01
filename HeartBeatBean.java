package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/bean/HeartBeatBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "coins", "", "bonus", "ads_free_status", "ad_mode", "tv_guidance_reward_type", "tv_guidance_reward_value", "<init>", "(IIIIII)V", "getCoins", "()I", "setCoins", "(I)V", "getBonus", "setBonus", "getAds_free_status", "setAds_free_status", "getAd_mode", "setAd_mode", "getTv_guidance_reward_type", "getTv_guidance_reward_value", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeartBeatBean extends BaseBean {
    private int ad_mode;
    private int ads_free_status;
    private int bonus;
    private int coins;
    private final int tv_guidance_reward_type;
    private final int tv_guidance_reward_value;

    public HeartBeatBean(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.coins = i2;
        this.bonus = i3;
        this.ads_free_status = i4;
        this.ad_mode = i5;
        this.tv_guidance_reward_type = i6;
        this.tv_guidance_reward_value = i7;
    }

    public final int getAd_mode() {
        return this.ad_mode;
    }

    public final int getAds_free_status() {
        return this.ads_free_status;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getTv_guidance_reward_type() {
        return this.tv_guidance_reward_type;
    }

    public final int getTv_guidance_reward_value() {
        return this.tv_guidance_reward_value;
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

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public /* synthetic */ HeartBeatBean(int i2, int i3, int i4, int i5, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, i4, i5, (i8 & 16) != 0 ? 0 : i6, (i8 & 32) != 0 ? 0 : i7);
    }
}

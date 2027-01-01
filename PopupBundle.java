package com.newleaf.app.android.victor.marketing.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.y02;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u001d\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n\u0018\u00010\tHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jw\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR%\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00064"}, d2 = {"Lcom/newleaf/app/android/victor/marketing/bean/PopupBundle;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "popup_bundle_switch", "", "popup_bundle_interval", "", "config_id", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "", "lotteryFloat", "Lcom/newleaf/app/android/victor/marketing/bean/LotteryFloatingInfo;", "lottery", "Lcom/newleaf/app/android/victor/marketing/bean/LotteryBundle;", "vip_discount", "Lcom/newleaf/app/android/victor/marketing/bean/DiscountBundle;", "retain", "Lcom/newleaf/app/android/victor/marketing/bean/RetainBundle;", "<init>", "(IJLjava/lang/String;Ljava/util/Map;Lcom/newleaf/app/android/victor/marketing/bean/LotteryFloatingInfo;Lcom/newleaf/app/android/victor/marketing/bean/LotteryBundle;Lcom/newleaf/app/android/victor/marketing/bean/DiscountBundle;Lcom/newleaf/app/android/victor/marketing/bean/RetainBundle;)V", "getPopup_bundle_switch", "()I", "getPopup_bundle_interval", "()J", "getConfig_id", "()Ljava/lang/String;", "getPriority", "()Ljava/util/Map;", "getLotteryFloat", "()Lcom/newleaf/app/android/victor/marketing/bean/LotteryFloatingInfo;", "getLottery", "()Lcom/newleaf/app/android/victor/marketing/bean/LotteryBundle;", "getVip_discount", "()Lcom/newleaf/app/android/victor/marketing/bean/DiscountBundle;", "getRetain", "()Lcom/newleaf/app/android/victor/marketing/bean/RetainBundle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PopupBundle extends BaseBean {

    @Nullable
    private final String config_id;

    @Nullable
    private final LotteryBundle lottery;

    @SerializedName("lottery_float")
    @Nullable
    private final LotteryFloatingInfo lotteryFloat;
    private final long popup_bundle_interval;
    private final int popup_bundle_switch;

    @Nullable
    private final Map<String, List<String>> priority;

    @Nullable
    private final RetainBundle retain;

    @Nullable
    private final DiscountBundle vip_discount;

    public /* synthetic */ PopupBundle(int i2, long j, String str, Map map, LotteryFloatingInfo lotteryFloatingInfo, LotteryBundle lotteryBundle, DiscountBundle discountBundle, RetainBundle retainBundle, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : map, (i3 & 16) != 0 ? null : lotteryFloatingInfo, (i3 & 32) != 0 ? null : lotteryBundle, (i3 & 64) != 0 ? null : discountBundle, (i3 & 128) != 0 ? null : retainBundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PopupBundle copy$default(PopupBundle popupBundle, int i2, long j, String str, Map map, LotteryFloatingInfo lotteryFloatingInfo, LotteryBundle lotteryBundle, DiscountBundle discountBundle, RetainBundle retainBundle, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = popupBundle.popup_bundle_switch;
        }
        if ((i3 & 2) != 0) {
            j = popupBundle.popup_bundle_interval;
        }
        if ((i3 & 4) != 0) {
            str = popupBundle.config_id;
        }
        if ((i3 & 8) != 0) {
            map = popupBundle.priority;
        }
        if ((i3 & 16) != 0) {
            lotteryFloatingInfo = popupBundle.lotteryFloat;
        }
        if ((i3 & 32) != 0) {
            lotteryBundle = popupBundle.lottery;
        }
        if ((i3 & 64) != 0) {
            discountBundle = popupBundle.vip_discount;
        }
        if ((i3 & 128) != 0) {
            retainBundle = popupBundle.retain;
        }
        DiscountBundle discountBundle2 = discountBundle;
        RetainBundle retainBundle2 = retainBundle;
        return popupBundle.copy(i2, j, str, map, lotteryFloatingInfo, lotteryBundle, discountBundle2, retainBundle2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPopup_bundle_switch() {
        return this.popup_bundle_switch;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPopup_bundle_interval() {
        return this.popup_bundle_interval;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConfig_id() {
        return this.config_id;
    }

    @Nullable
    public final Map<String, List<String>> component4() {
        return this.priority;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LotteryFloatingInfo getLotteryFloat() {
        return this.lotteryFloat;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LotteryBundle getLottery() {
        return this.lottery;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DiscountBundle getVip_discount() {
        return this.vip_discount;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RetainBundle getRetain() {
        return this.retain;
    }

    @NotNull
    public final PopupBundle copy(int popup_bundle_switch, long popup_bundle_interval, @Nullable String config_id, @Nullable Map<String, ? extends List<String>> priority, @Nullable LotteryFloatingInfo lotteryFloat, @Nullable LotteryBundle lottery, @Nullable DiscountBundle vip_discount, @Nullable RetainBundle retain) {
        return new PopupBundle(popup_bundle_switch, popup_bundle_interval, config_id, priority, lotteryFloat, lottery, vip_discount, retain);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopupBundle)) {
            return false;
        }
        PopupBundle popupBundle = (PopupBundle) other;
        return this.popup_bundle_switch == popupBundle.popup_bundle_switch && this.popup_bundle_interval == popupBundle.popup_bundle_interval && Intrinsics.b(this.config_id, popupBundle.config_id) && Intrinsics.b(this.priority, popupBundle.priority) && Intrinsics.b(this.lotteryFloat, popupBundle.lotteryFloat) && Intrinsics.b(this.lottery, popupBundle.lottery) && Intrinsics.b(this.vip_discount, popupBundle.vip_discount) && Intrinsics.b(this.retain, popupBundle.retain);
    }

    @Nullable
    public final String getConfig_id() {
        return this.config_id;
    }

    @Nullable
    public final LotteryBundle getLottery() {
        return this.lottery;
    }

    @Nullable
    public final LotteryFloatingInfo getLotteryFloat() {
        return this.lotteryFloat;
    }

    public final long getPopup_bundle_interval() {
        return this.popup_bundle_interval;
    }

    public final int getPopup_bundle_switch() {
        return this.popup_bundle_switch;
    }

    @Nullable
    public final Map<String, List<String>> getPriority() {
        return this.priority;
    }

    @Nullable
    public final RetainBundle getRetain() {
        return this.retain;
    }

    @Nullable
    public final DiscountBundle getVip_discount() {
        return this.vip_discount;
    }

    public int hashCode() {
        int iC = y02.c(Integer.hashCode(this.popup_bundle_switch) * 31, 31, this.popup_bundle_interval);
        String str = this.config_id;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, List<String>> map = this.priority;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        LotteryFloatingInfo lotteryFloatingInfo = this.lotteryFloat;
        int iHashCode3 = (iHashCode2 + (lotteryFloatingInfo == null ? 0 : lotteryFloatingInfo.hashCode())) * 31;
        LotteryBundle lotteryBundle = this.lottery;
        int iHashCode4 = (iHashCode3 + (lotteryBundle == null ? 0 : lotteryBundle.hashCode())) * 31;
        DiscountBundle discountBundle = this.vip_discount;
        int iHashCode5 = (iHashCode4 + (discountBundle == null ? 0 : discountBundle.hashCode())) * 31;
        RetainBundle retainBundle = this.retain;
        return iHashCode5 + (retainBundle != null ? retainBundle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PopupBundle(popup_bundle_switch=" + this.popup_bundle_switch + ", popup_bundle_interval=" + this.popup_bundle_interval + ", config_id=" + this.config_id + ", priority=" + this.priority + ", lotteryFloat=" + this.lotteryFloat + ", lottery=" + this.lottery + ", vip_discount=" + this.vip_discount + ", retain=" + this.retain + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PopupBundle(int i2, long j, @Nullable String str, @Nullable Map<String, ? extends List<String>> map, @Nullable LotteryFloatingInfo lotteryFloatingInfo, @Nullable LotteryBundle lotteryBundle, @Nullable DiscountBundle discountBundle, @Nullable RetainBundle retainBundle) {
        this.popup_bundle_switch = i2;
        this.popup_bundle_interval = j;
        this.config_id = str;
        this.priority = map;
        this.lotteryFloat = lotteryFloatingInfo;
        this.lottery = lotteryBundle;
        this.vip_discount = discountBundle;
        this.retain = retainBundle;
    }

    public PopupBundle() {
        this(0, 0L, null, null, null, null, null, null, 255, null);
    }
}

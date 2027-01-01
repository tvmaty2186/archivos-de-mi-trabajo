package com.newleaf.app.android.victor.player.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJ®\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00109J\u0014\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0083\u0004J\n\u0010>\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010?\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b)\u0010\u001aR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b*\u0010\u001a¨\u0006@"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/IAPGiftActiveInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "gid", "", "immediately_coins", "gift_title", "", "tips", "sign_info", "", "Lcom/newleaf/app/android/victor/player/bean/SignInfo;", "product_info", "Lcom/newleaf/app/android/victor/bean/SkuDetail;", "repurchase_info", "Lcom/newleaf/app/android/victor/player/bean/RepurchaseInfo;", "h5_json", "h5_activity_id", "h5_url", "h5_version", "sign_reward", "current_day_no", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/SkuDetail;Lcom/newleaf/app/android/victor/player/bean/RepurchaseInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getGid", "()I", "getImmediately_coins", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGift_title", "()Ljava/lang/String;", "getTips", "getSign_info", "()Ljava/util/List;", "getProduct_info", "()Lcom/newleaf/app/android/victor/bean/SkuDetail;", "getRepurchase_info", "()Lcom/newleaf/app/android/victor/player/bean/RepurchaseInfo;", "getH5_json", "getH5_activity_id", "getH5_url", "getH5_version", "getSign_reward", "getCurrent_day_no", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/SkuDetail;Lcom/newleaf/app/android/victor/player/bean/RepurchaseInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/player/bean/IAPGiftActiveInfo;", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IAPGiftActiveInfo extends BaseBean {

    @Nullable
    private final Integer current_day_no;
    private final int gid;

    @Nullable
    private final String gift_title;

    @Nullable
    private final String h5_activity_id;

    @Nullable
    private final String h5_json;

    @Nullable
    private final String h5_url;

    @Nullable
    private final String h5_version;

    @Nullable
    private final Integer immediately_coins;

    @Nullable
    private final SkuDetail product_info;

    @Nullable
    private final RepurchaseInfo repurchase_info;

    @Nullable
    private final List<SignInfo> sign_info;

    @Nullable
    private final Integer sign_reward;

    @Nullable
    private final String tips;

    public /* synthetic */ IAPGiftActiveInfo(int i2, Integer num, String str, String str2, List list, SkuDetail skuDetail, RepurchaseInfo repurchaseInfo, String str3, String str4, String str5, String str6, Integer num2, Integer num3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : num, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : list, (i3 & 32) != 0 ? null : skuDetail, (i3 & 64) != 0 ? null : repurchaseInfo, (i3 & 128) != 0 ? null : str3, (i3 & 256) != 0 ? null : str4, (i3 & 512) != 0 ? null : str5, (i3 & 1024) != 0 ? null : str6, (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : num2, (i3 & 4096) != 0 ? null : num3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IAPGiftActiveInfo copy$default(IAPGiftActiveInfo iAPGiftActiveInfo, int i2, Integer num, String str, String str2, List list, SkuDetail skuDetail, RepurchaseInfo repurchaseInfo, String str3, String str4, String str5, String str6, Integer num2, Integer num3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = iAPGiftActiveInfo.gid;
        }
        return iAPGiftActiveInfo.copy(i2, (i3 & 2) != 0 ? iAPGiftActiveInfo.immediately_coins : num, (i3 & 4) != 0 ? iAPGiftActiveInfo.gift_title : str, (i3 & 8) != 0 ? iAPGiftActiveInfo.tips : str2, (i3 & 16) != 0 ? iAPGiftActiveInfo.sign_info : list, (i3 & 32) != 0 ? iAPGiftActiveInfo.product_info : skuDetail, (i3 & 64) != 0 ? iAPGiftActiveInfo.repurchase_info : repurchaseInfo, (i3 & 128) != 0 ? iAPGiftActiveInfo.h5_json : str3, (i3 & 256) != 0 ? iAPGiftActiveInfo.h5_activity_id : str4, (i3 & 512) != 0 ? iAPGiftActiveInfo.h5_url : str5, (i3 & 1024) != 0 ? iAPGiftActiveInfo.h5_version : str6, (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? iAPGiftActiveInfo.sign_reward : num2, (i3 & 4096) != 0 ? iAPGiftActiveInfo.current_day_no : num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGid() {
        return this.gid;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getH5_url() {
        return this.h5_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getH5_version() {
        return this.h5_version;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getSign_reward() {
        return this.sign_reward;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getCurrent_day_no() {
        return this.current_day_no;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getImmediately_coins() {
        return this.immediately_coins;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGift_title() {
        return this.gift_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTips() {
        return this.tips;
    }

    @Nullable
    public final List<SignInfo> component5() {
        return this.sign_info;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SkuDetail getProduct_info() {
        return this.product_info;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RepurchaseInfo getRepurchase_info() {
        return this.repurchase_info;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getH5_json() {
        return this.h5_json;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getH5_activity_id() {
        return this.h5_activity_id;
    }

    @NotNull
    public final IAPGiftActiveInfo copy(int gid, @Nullable Integer immediately_coins, @Nullable String gift_title, @Nullable String tips, @Nullable List<SignInfo> sign_info, @Nullable SkuDetail product_info, @Nullable RepurchaseInfo repurchase_info, @Nullable String h5_json, @Nullable String h5_activity_id, @Nullable String h5_url, @Nullable String h5_version, @Nullable Integer sign_reward, @Nullable Integer current_day_no) {
        return new IAPGiftActiveInfo(gid, immediately_coins, gift_title, tips, sign_info, product_info, repurchase_info, h5_json, h5_activity_id, h5_url, h5_version, sign_reward, current_day_no);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IAPGiftActiveInfo)) {
            return false;
        }
        IAPGiftActiveInfo iAPGiftActiveInfo = (IAPGiftActiveInfo) other;
        return this.gid == iAPGiftActiveInfo.gid && Intrinsics.b(this.immediately_coins, iAPGiftActiveInfo.immediately_coins) && Intrinsics.b(this.gift_title, iAPGiftActiveInfo.gift_title) && Intrinsics.b(this.tips, iAPGiftActiveInfo.tips) && Intrinsics.b(this.sign_info, iAPGiftActiveInfo.sign_info) && Intrinsics.b(this.product_info, iAPGiftActiveInfo.product_info) && Intrinsics.b(this.repurchase_info, iAPGiftActiveInfo.repurchase_info) && Intrinsics.b(this.h5_json, iAPGiftActiveInfo.h5_json) && Intrinsics.b(this.h5_activity_id, iAPGiftActiveInfo.h5_activity_id) && Intrinsics.b(this.h5_url, iAPGiftActiveInfo.h5_url) && Intrinsics.b(this.h5_version, iAPGiftActiveInfo.h5_version) && Intrinsics.b(this.sign_reward, iAPGiftActiveInfo.sign_reward) && Intrinsics.b(this.current_day_no, iAPGiftActiveInfo.current_day_no);
    }

    @Nullable
    public final Integer getCurrent_day_no() {
        return this.current_day_no;
    }

    public final int getGid() {
        return this.gid;
    }

    @Nullable
    public final String getGift_title() {
        return this.gift_title;
    }

    @Nullable
    public final String getH5_activity_id() {
        return this.h5_activity_id;
    }

    @Nullable
    public final String getH5_json() {
        return this.h5_json;
    }

    @Nullable
    public final String getH5_url() {
        return this.h5_url;
    }

    @Nullable
    public final String getH5_version() {
        return this.h5_version;
    }

    @Nullable
    public final Integer getImmediately_coins() {
        return this.immediately_coins;
    }

    @Nullable
    public final SkuDetail getProduct_info() {
        return this.product_info;
    }

    @Nullable
    public final RepurchaseInfo getRepurchase_info() {
        return this.repurchase_info;
    }

    @Nullable
    public final List<SignInfo> getSign_info() {
        return this.sign_info;
    }

    @Nullable
    public final Integer getSign_reward() {
        return this.sign_reward;
    }

    @Nullable
    public final String getTips() {
        return this.tips;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.gid) * 31;
        Integer num = this.immediately_coins;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.gift_title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tips;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<SignInfo> list = this.sign_info;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        SkuDetail skuDetail = this.product_info;
        int iHashCode6 = (iHashCode5 + (skuDetail == null ? 0 : skuDetail.hashCode())) * 31;
        RepurchaseInfo repurchaseInfo = this.repurchase_info;
        int iHashCode7 = (iHashCode6 + (repurchaseInfo == null ? 0 : repurchaseInfo.hashCode())) * 31;
        String str3 = this.h5_json;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h5_activity_id;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h5_url;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h5_version;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.sign_reward;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.current_day_no;
        return iHashCode12 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.gid;
        Integer num = this.immediately_coins;
        String str = this.gift_title;
        String str2 = this.tips;
        List<SignInfo> list = this.sign_info;
        SkuDetail skuDetail = this.product_info;
        RepurchaseInfo repurchaseInfo = this.repurchase_info;
        String str3 = this.h5_json;
        String str4 = this.h5_activity_id;
        String str5 = this.h5_url;
        String str6 = this.h5_version;
        Integer num2 = this.sign_reward;
        Integer num3 = this.current_day_no;
        StringBuilder sb = new StringBuilder("IAPGiftActiveInfo(gid=");
        sb.append(i2);
        sb.append(", immediately_coins=");
        sb.append(num);
        sb.append(", gift_title=");
        dv9.x(sb, str, ", tips=", str2, ", sign_info=");
        sb.append(list);
        sb.append(", product_info=");
        sb.append(skuDetail);
        sb.append(", repurchase_info=");
        sb.append(repurchaseInfo);
        sb.append(", h5_json=");
        sb.append(str3);
        sb.append(", h5_activity_id=");
        dv9.x(sb, str4, ", h5_url=", str5, ", h5_version=");
        sb.append(str6);
        sb.append(", sign_reward=");
        sb.append(num2);
        sb.append(", current_day_no=");
        sb.append(num3);
        sb.append(")");
        return sb.toString();
    }

    public IAPGiftActiveInfo(int i2, @Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable List<SignInfo> list, @Nullable SkuDetail skuDetail, @Nullable RepurchaseInfo repurchaseInfo, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num2, @Nullable Integer num3) {
        this.gid = i2;
        this.immediately_coins = num;
        this.gift_title = str;
        this.tips = str2;
        this.sign_info = list;
        this.product_info = skuDetail;
        this.repurchase_info = repurchaseInfo;
        this.h5_json = str3;
        this.h5_activity_id = str4;
        this.h5_url = str5;
        this.h5_version = str6;
        this.sign_reward = num2;
        this.current_day_no = num3;
    }
}

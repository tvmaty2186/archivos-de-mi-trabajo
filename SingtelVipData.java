package com.newleaf.app.android.victor.profile.redeemcode;

import com.applovin.sdk.AppLovinEventParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.k5c;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0084\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0006HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b!\u0010\u0016¨\u00063"}, d2 = {"Lcom/newleaf/app/android/victor/profile/redeemcode/SingtelVipData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "carrier", "", AppLovinEventParameters.PRODUCT_IDENTIFIER, "vip_days", "", "redeem_status", "benefit_status", "activated_at", "valid_end_at", "benefit_not_effective", "", "benefit_start_at", "", "reward_type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Integer;)V", "getCarrier", "()Ljava/lang/String;", "getSku", "getVip_days", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRedeem_status", "getBenefit_status", "getActivated_at", "getValid_end_at", "getBenefit_not_effective", "()Z", "getBenefit_start_at", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getReward_type", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/profile/redeemcode/SingtelVipData;", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SingtelVipData extends BaseBean {

    @Nullable
    private final String activated_at;
    private final boolean benefit_not_effective;

    @Nullable
    private final Long benefit_start_at;

    @Nullable
    private final Integer benefit_status;

    @Nullable
    private final String carrier;

    @Nullable
    private final Integer redeem_status;

    @Nullable
    private final Integer reward_type;

    @Nullable
    private final String sku;

    @Nullable
    private final String valid_end_at;

    @Nullable
    private final Integer vip_days;

    public SingtelVipData(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str3, @Nullable String str4, boolean z, @Nullable Long l, @Nullable Integer num4) {
        this.carrier = str;
        this.sku = str2;
        this.vip_days = num;
        this.redeem_status = num2;
        this.benefit_status = num3;
        this.activated_at = str3;
        this.valid_end_at = str4;
        this.benefit_not_effective = z;
        this.benefit_start_at = l;
        this.reward_type = num4;
    }

    public static /* synthetic */ SingtelVipData copy$default(SingtelVipData singtelVipData, String str, String str2, Integer num, Integer num2, Integer num3, String str3, String str4, boolean z, Long l, Integer num4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = singtelVipData.carrier;
        }
        if ((i2 & 2) != 0) {
            str2 = singtelVipData.sku;
        }
        if ((i2 & 4) != 0) {
            num = singtelVipData.vip_days;
        }
        if ((i2 & 8) != 0) {
            num2 = singtelVipData.redeem_status;
        }
        if ((i2 & 16) != 0) {
            num3 = singtelVipData.benefit_status;
        }
        if ((i2 & 32) != 0) {
            str3 = singtelVipData.activated_at;
        }
        if ((i2 & 64) != 0) {
            str4 = singtelVipData.valid_end_at;
        }
        if ((i2 & 128) != 0) {
            z = singtelVipData.benefit_not_effective;
        }
        if ((i2 & 256) != 0) {
            l = singtelVipData.benefit_start_at;
        }
        if ((i2 & 512) != 0) {
            num4 = singtelVipData.reward_type;
        }
        Long l2 = l;
        Integer num5 = num4;
        String str5 = str4;
        boolean z2 = z;
        Integer num6 = num3;
        String str6 = str3;
        return singtelVipData.copy(str, str2, num, num2, num6, str6, str5, z2, l2, num5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCarrier() {
        return this.carrier;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getReward_type() {
        return this.reward_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getVip_days() {
        return this.vip_days;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getRedeem_status() {
        return this.redeem_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBenefit_status() {
        return this.benefit_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getActivated_at() {
        return this.activated_at;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getValid_end_at() {
        return this.valid_end_at;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getBenefit_not_effective() {
        return this.benefit_not_effective;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getBenefit_start_at() {
        return this.benefit_start_at;
    }

    @NotNull
    public final SingtelVipData copy(@Nullable String carrier, @Nullable String sku, @Nullable Integer vip_days, @Nullable Integer redeem_status, @Nullable Integer benefit_status, @Nullable String activated_at, @Nullable String valid_end_at, boolean benefit_not_effective, @Nullable Long benefit_start_at, @Nullable Integer reward_type) {
        return new SingtelVipData(carrier, sku, vip_days, redeem_status, benefit_status, activated_at, valid_end_at, benefit_not_effective, benefit_start_at, reward_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingtelVipData)) {
            return false;
        }
        SingtelVipData singtelVipData = (SingtelVipData) other;
        return Intrinsics.b(this.carrier, singtelVipData.carrier) && Intrinsics.b(this.sku, singtelVipData.sku) && Intrinsics.b(this.vip_days, singtelVipData.vip_days) && Intrinsics.b(this.redeem_status, singtelVipData.redeem_status) && Intrinsics.b(this.benefit_status, singtelVipData.benefit_status) && Intrinsics.b(this.activated_at, singtelVipData.activated_at) && Intrinsics.b(this.valid_end_at, singtelVipData.valid_end_at) && this.benefit_not_effective == singtelVipData.benefit_not_effective && Intrinsics.b(this.benefit_start_at, singtelVipData.benefit_start_at) && Intrinsics.b(this.reward_type, singtelVipData.reward_type);
    }

    @Nullable
    public final String getActivated_at() {
        return this.activated_at;
    }

    public final boolean getBenefit_not_effective() {
        return this.benefit_not_effective;
    }

    @Nullable
    public final Long getBenefit_start_at() {
        return this.benefit_start_at;
    }

    @Nullable
    public final Integer getBenefit_status() {
        return this.benefit_status;
    }

    @Nullable
    public final String getCarrier() {
        return this.carrier;
    }

    @Nullable
    public final Integer getRedeem_status() {
        return this.redeem_status;
    }

    @Nullable
    public final Integer getReward_type() {
        return this.reward_type;
    }

    @Nullable
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    public final String getValid_end_at() {
        return this.valid_end_at;
    }

    @Nullable
    public final Integer getVip_days() {
        return this.vip_days;
    }

    public int hashCode() {
        String str = this.carrier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sku;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.vip_days;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.redeem_status;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.benefit_status;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.activated_at;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.valid_end_at;
        int iA = qub.a((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.benefit_not_effective);
        Long l = this.benefit_start_at;
        int iHashCode7 = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Integer num4 = this.reward_type;
        return iHashCode7 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.carrier;
        String str2 = this.sku;
        Integer num = this.vip_days;
        Integer num2 = this.redeem_status;
        Integer num3 = this.benefit_status;
        String str3 = this.activated_at;
        String str4 = this.valid_end_at;
        boolean z = this.benefit_not_effective;
        Long l = this.benefit_start_at;
        Integer num4 = this.reward_type;
        StringBuilder sbO = dv9.o("SingtelVipData(carrier=", str, ", sku=", str2, ", vip_days=");
        k5c.u(sbO, num, ", redeem_status=", num2, ", benefit_status=");
        sbO.append(num3);
        sbO.append(", activated_at=");
        sbO.append(str3);
        sbO.append(", valid_end_at=");
        dv9.y(sbO, str4, ", benefit_not_effective=", z, ", benefit_start_at=");
        sbO.append(l);
        sbO.append(", reward_type=");
        sbO.append(num4);
        sbO.append(")");
        return sbO.toString();
    }
}

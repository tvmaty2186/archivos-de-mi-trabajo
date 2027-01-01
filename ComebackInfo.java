package com.newleaf.app.android.victor.dialog.bean;

import com.google.gson.Gson;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.ij6;
import defpackage.qc4;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010+\u001a\u00020\u0000J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003J\t\u00102\u001a\u00020\u0010HÆ\u0003Ja\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0014\u00104\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u000106HÖ\u0083\u0004J\n\u00107\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00069"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/bean/ComebackInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "responseTime", "", "comeback_name", "", "count_down", "", "iap_list", "", "Lcom/newleaf/app/android/victor/bean/SkuDetail;", "sus_config", "Lcom/newleaf/app/android/victor/dialog/bean/SusConfig;", "vip_list", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "prominent_vip", "", "<init>", "(JLjava/lang/String;ILjava/util/List;Lcom/newleaf/app/android/victor/dialog/bean/SusConfig;Ljava/util/List;Z)V", "getResponseTime", "()J", "setResponseTime", "(J)V", "getComeback_name", "()Ljava/lang/String;", "getCount_down", "()I", "setCount_down", "(I)V", "getIap_list", "()Ljava/util/List;", "setIap_list", "(Ljava/util/List;)V", "getSus_config", "()Lcom/newleaf/app/android/victor/dialog/bean/SusConfig;", "setSus_config", "(Lcom/newleaf/app/android/victor/dialog/bean/SusConfig;)V", "getVip_list", "setVip_list", "getProminent_vip", "()Z", "setProminent_vip", "(Z)V", "deepCopy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ComebackInfo extends BaseBean {

    @NotNull
    private final String comeback_name;
    private int count_down;

    @Nullable
    private List<SkuDetail> iap_list;
    private boolean prominent_vip;
    private long responseTime;

    @Nullable
    private SusConfig sus_config;

    @Nullable
    private List<VipSkuDetail> vip_list;

    public /* synthetic */ ComebackInfo(long j, String str, int i2, List list, SusConfig susConfig, List list2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, i2, (i3 & 8) != 0 ? null : list, (i3 & 16) != 0 ? null : susConfig, (i3 & 32) != 0 ? null : list2, (i3 & 64) != 0 ? false : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ComebackInfo copy$default(ComebackInfo comebackInfo, long j, String str, int i2, List list, SusConfig susConfig, List list2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = comebackInfo.responseTime;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            str = comebackInfo.comeback_name;
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            i2 = comebackInfo.count_down;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            list = comebackInfo.iap_list;
        }
        List list3 = list;
        if ((i3 & 16) != 0) {
            susConfig = comebackInfo.sus_config;
        }
        return comebackInfo.copy(j2, str2, i4, list3, susConfig, (i3 & 32) != 0 ? comebackInfo.vip_list : list2, (i3 & 64) != 0 ? comebackInfo.prominent_vip : z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getResponseTime() {
        return this.responseTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComeback_name() {
        return this.comeback_name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount_down() {
        return this.count_down;
    }

    @Nullable
    public final List<SkuDetail> component4() {
        return this.iap_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SusConfig getSus_config() {
        return this.sus_config;
    }

    @Nullable
    public final List<VipSkuDetail> component6() {
        return this.vip_list;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getProminent_vip() {
        return this.prominent_vip;
    }

    @NotNull
    public final ComebackInfo copy(long responseTime, @NotNull String comeback_name, int count_down, @Nullable List<SkuDetail> iap_list, @Nullable SusConfig sus_config, @Nullable List<VipSkuDetail> vip_list, boolean prominent_vip) {
        comeback_name.getClass();
        return new ComebackInfo(responseTime, comeback_name, count_down, iap_list, sus_config, vip_list, prominent_vip);
    }

    @NotNull
    public final ComebackInfo deepCopy() {
        Gson gson = qc4.a;
        Object objFromJson = gson.fromJson(gson.toJson(this), (Class<Object>) ComebackInfo.class);
        objFromJson.getClass();
        return (ComebackInfo) objFromJson;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComebackInfo)) {
            return false;
        }
        ComebackInfo comebackInfo = (ComebackInfo) other;
        return this.responseTime == comebackInfo.responseTime && Intrinsics.b(this.comeback_name, comebackInfo.comeback_name) && this.count_down == comebackInfo.count_down && Intrinsics.b(this.iap_list, comebackInfo.iap_list) && Intrinsics.b(this.sus_config, comebackInfo.sus_config) && Intrinsics.b(this.vip_list, comebackInfo.vip_list) && this.prominent_vip == comebackInfo.prominent_vip;
    }

    @NotNull
    public final String getComeback_name() {
        return this.comeback_name;
    }

    public final int getCount_down() {
        return this.count_down;
    }

    @Nullable
    public final List<SkuDetail> getIap_list() {
        return this.iap_list;
    }

    public final boolean getProminent_vip() {
        return this.prominent_vip;
    }

    public final long getResponseTime() {
        return this.responseTime;
    }

    @Nullable
    public final SusConfig getSus_config() {
        return this.sus_config;
    }

    @Nullable
    public final List<VipSkuDetail> getVip_list() {
        return this.vip_list;
    }

    public int hashCode() {
        int iD = ij6.d(this.count_down, y02.d(Long.hashCode(this.responseTime) * 31, 31, this.comeback_name), 31);
        List<SkuDetail> list = this.iap_list;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        SusConfig susConfig = this.sus_config;
        int iHashCode2 = (iHashCode + (susConfig == null ? 0 : susConfig.hashCode())) * 31;
        List<VipSkuDetail> list2 = this.vip_list;
        return Boolean.hashCode(this.prominent_vip) + ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31);
    }

    public final void setCount_down(int i2) {
        this.count_down = i2;
    }

    public final void setIap_list(@Nullable List<SkuDetail> list) {
        this.iap_list = list;
    }

    public final void setProminent_vip(boolean z) {
        this.prominent_vip = z;
    }

    public final void setResponseTime(long j) {
        this.responseTime = j;
    }

    public final void setSus_config(@Nullable SusConfig susConfig) {
        this.sus_config = susConfig;
    }

    public final void setVip_list(@Nullable List<VipSkuDetail> list) {
        this.vip_list = list;
    }

    @NotNull
    public String toString() {
        return "ComebackInfo(responseTime=" + this.responseTime + ", comeback_name=" + this.comeback_name + ", count_down=" + this.count_down + ", iap_list=" + this.iap_list + ", sus_config=" + this.sus_config + ", vip_list=" + this.vip_list + ", prominent_vip=" + this.prominent_vip + ")";
    }

    public ComebackInfo(long j, @NotNull String str, int i2, @Nullable List<SkuDetail> list, @Nullable SusConfig susConfig, @Nullable List<VipSkuDetail> list2, boolean z) {
        str.getClass();
        this.responseTime = j;
        this.comeback_name = str;
        this.count_down = i2;
        this.iap_list = list;
        this.sus_config = susConfig;
        this.vip_list = list2;
        this.prominent_vip = z;
    }
}

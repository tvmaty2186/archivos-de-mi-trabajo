package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/UnlockModelBeanHd;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "pic", "pad_pic", "benefits_list", "", "Lcom/newleaf/app/android/victor/bean/VipBenefitsList;", "vip_list", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getPic", "setPic", "getPad_pic", "setPad_pic", "getBenefits_list", "()Ljava/util/List;", "setBenefits_list", "(Ljava/util/List;)V", "getVip_list", "setVip_list", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnlockModelBeanHd extends BaseBean {

    @Nullable
    private List<VipBenefitsList> benefits_list;

    @NotNull
    private String pad_pic;

    @NotNull
    private String pic;

    @NotNull
    private String subtitle;

    @NotNull
    private String title;

    @Nullable
    private List<VipSkuDetail> vip_list;

    public /* synthetic */ UnlockModelBeanHd(String str, String str2, String str3, String str4, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : list, (i2 & 32) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnlockModelBeanHd copy$default(UnlockModelBeanHd unlockModelBeanHd, String str, String str2, String str3, String str4, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = unlockModelBeanHd.title;
        }
        if ((i2 & 2) != 0) {
            str2 = unlockModelBeanHd.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = unlockModelBeanHd.pic;
        }
        if ((i2 & 8) != 0) {
            str4 = unlockModelBeanHd.pad_pic;
        }
        if ((i2 & 16) != 0) {
            list = unlockModelBeanHd.benefits_list;
        }
        if ((i2 & 32) != 0) {
            list2 = unlockModelBeanHd.vip_list;
        }
        List list3 = list;
        List list4 = list2;
        return unlockModelBeanHd.copy(str, str2, str3, str4, list3, list4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPad_pic() {
        return this.pad_pic;
    }

    @Nullable
    public final List<VipBenefitsList> component5() {
        return this.benefits_list;
    }

    @Nullable
    public final List<VipSkuDetail> component6() {
        return this.vip_list;
    }

    @NotNull
    public final UnlockModelBeanHd copy(@NotNull String title, @NotNull String subtitle, @NotNull String pic, @NotNull String pad_pic, @Nullable List<VipBenefitsList> benefits_list, @Nullable List<VipSkuDetail> vip_list) {
        title.getClass();
        subtitle.getClass();
        pic.getClass();
        pad_pic.getClass();
        return new UnlockModelBeanHd(title, subtitle, pic, pad_pic, benefits_list, vip_list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnlockModelBeanHd)) {
            return false;
        }
        UnlockModelBeanHd unlockModelBeanHd = (UnlockModelBeanHd) other;
        return Intrinsics.b(this.title, unlockModelBeanHd.title) && Intrinsics.b(this.subtitle, unlockModelBeanHd.subtitle) && Intrinsics.b(this.pic, unlockModelBeanHd.pic) && Intrinsics.b(this.pad_pic, unlockModelBeanHd.pad_pic) && Intrinsics.b(this.benefits_list, unlockModelBeanHd.benefits_list) && Intrinsics.b(this.vip_list, unlockModelBeanHd.vip_list);
    }

    @Nullable
    public final List<VipBenefitsList> getBenefits_list() {
        return this.benefits_list;
    }

    @NotNull
    public final String getPad_pic() {
        return this.pad_pic;
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<VipSkuDetail> getVip_list() {
        return this.vip_list;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(y02.d(this.title.hashCode() * 31, 31, this.subtitle), 31, this.pic), 31, this.pad_pic);
        List<VipBenefitsList> list = this.benefits_list;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        List<VipSkuDetail> list2 = this.vip_list;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setBenefits_list(@Nullable List<VipBenefitsList> list) {
        this.benefits_list = list;
    }

    public final void setPad_pic(@NotNull String str) {
        str.getClass();
        this.pad_pic = str;
    }

    public final void setPic(@NotNull String str) {
        str.getClass();
        this.pic = str;
    }

    public final void setSubtitle(@NotNull String str) {
        str.getClass();
        this.subtitle = str;
    }

    public final void setTitle(@NotNull String str) {
        str.getClass();
        this.title = str;
    }

    public final void setVip_list(@Nullable List<VipSkuDetail> list) {
        this.vip_list = list;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.pic;
        String str4 = this.pad_pic;
        List<VipBenefitsList> list = this.benefits_list;
        List<VipSkuDetail> list2 = this.vip_list;
        StringBuilder sbO = dv9.o("UnlockModelBeanHd(title=", str, ", subtitle=", str2, ", pic=");
        dv9.x(sbO, str3, ", pad_pic=", str4, ", benefits_list=");
        sbO.append(list);
        sbO.append(", vip_list=");
        sbO.append(list2);
        sbO.append(")");
        return sbO.toString();
    }

    public UnlockModelBeanHd(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable List<VipBenefitsList> list, @Nullable List<VipSkuDetail> list2) {
        ij6.w(str, str2, str3, str4);
        this.title = str;
        this.subtitle = str2;
        this.pic = str3;
        this.pad_pic = str4;
        this.benefits_list = list;
        this.vip_list = list2;
    }

    public UnlockModelBeanHd() {
        this(null, null, null, null, null, null, 63, null);
    }
}

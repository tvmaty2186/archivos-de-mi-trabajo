package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/AdUnlockGuidePopBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "image", "", "pop_switch", "", "<init>", "(Ljava/lang/String;Z)V", "getImage", "()Ljava/lang/String;", "getPop_switch", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdUnlockGuidePopBean extends BaseBean {

    @NotNull
    private final String image;
    private final boolean pop_switch;

    public AdUnlockGuidePopBean(@NotNull String str, boolean z) {
        str.getClass();
        this.image = str;
        this.pop_switch = z;
    }

    public static /* synthetic */ AdUnlockGuidePopBean copy$default(AdUnlockGuidePopBean adUnlockGuidePopBean, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adUnlockGuidePopBean.image;
        }
        if ((i2 & 2) != 0) {
            z = adUnlockGuidePopBean.pop_switch;
        }
        return adUnlockGuidePopBean.copy(str, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPop_switch() {
        return this.pop_switch;
    }

    @NotNull
    public final AdUnlockGuidePopBean copy(@NotNull String image, boolean pop_switch) {
        image.getClass();
        return new AdUnlockGuidePopBean(image, pop_switch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdUnlockGuidePopBean)) {
            return false;
        }
        AdUnlockGuidePopBean adUnlockGuidePopBean = (AdUnlockGuidePopBean) other;
        return Intrinsics.b(this.image, adUnlockGuidePopBean.image) && this.pop_switch == adUnlockGuidePopBean.pop_switch;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final boolean getPop_switch() {
        return this.pop_switch;
    }

    public int hashCode() {
        return Boolean.hashCode(this.pop_switch) + (this.image.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "AdUnlockGuidePopBean(image=" + this.image + ", pop_switch=" + this.pop_switch + ")";
    }
}

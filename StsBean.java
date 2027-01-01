package com.newleaf.app.android.victor.upload;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/upload/StsBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "sts", "", "<init>", "(Ljava/lang/String;)V", "getSts", "()Ljava/lang/String;", "setSts", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StsBean extends BaseBean {

    @NotNull
    private String sts;

    public StsBean(@NotNull String str) {
        str.getClass();
        this.sts = str;
    }

    public static /* synthetic */ StsBean copy$default(StsBean stsBean, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stsBean.sts;
        }
        return stsBean.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSts() {
        return this.sts;
    }

    @NotNull
    public final StsBean copy(@NotNull String sts) {
        sts.getClass();
        return new StsBean(sts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StsBean) && Intrinsics.b(this.sts, ((StsBean) other).sts);
    }

    @NotNull
    public final String getSts() {
        return this.sts;
    }

    public int hashCode() {
        return this.sts.hashCode();
    }

    public final void setSts(@NotNull String str) {
        str.getClass();
        this.sts = str;
    }

    @NotNull
    public String toString() {
        return yz0.h("StsBean(sts=", this.sts, ")");
    }
}

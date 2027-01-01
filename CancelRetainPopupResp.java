package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/newleaf/app/android/victor/bean/CancelRetainPopupResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "retainPop", "Lcom/newleaf/app/android/victor/bean/VipDialogBean;", "<init>", "(Lcom/newleaf/app/android/victor/bean/VipDialogBean;)V", "getRetainPop", "()Lcom/newleaf/app/android/victor/bean/VipDialogBean;", "setRetainPop", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CancelRetainPopupResp extends BaseBean {

    @Nullable
    private VipDialogBean retainPop;

    public /* synthetic */ CancelRetainPopupResp(VipDialogBean vipDialogBean, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : vipDialogBean);
    }

    public static /* synthetic */ CancelRetainPopupResp copy$default(CancelRetainPopupResp cancelRetainPopupResp, VipDialogBean vipDialogBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            vipDialogBean = cancelRetainPopupResp.retainPop;
        }
        return cancelRetainPopupResp.copy(vipDialogBean);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VipDialogBean getRetainPop() {
        return this.retainPop;
    }

    @NotNull
    public final CancelRetainPopupResp copy(@Nullable VipDialogBean retainPop) {
        return new CancelRetainPopupResp(retainPop);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CancelRetainPopupResp) && Intrinsics.b(this.retainPop, ((CancelRetainPopupResp) other).retainPop);
    }

    @Nullable
    public final VipDialogBean getRetainPop() {
        return this.retainPop;
    }

    public int hashCode() {
        VipDialogBean vipDialogBean = this.retainPop;
        if (vipDialogBean == null) {
            return 0;
        }
        return vipDialogBean.hashCode();
    }

    public final void setRetainPop(@Nullable VipDialogBean vipDialogBean) {
        this.retainPop = vipDialogBean;
    }

    @NotNull
    public String toString() {
        return "CancelRetainPopupResp(retainPop=" + this.retainPop + ")";
    }

    public CancelRetainPopupResp(@Nullable VipDialogBean vipDialogBean) {
        this.retainPop = vipDialogBean;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CancelRetainPopupResp() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}

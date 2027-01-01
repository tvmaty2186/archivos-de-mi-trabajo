package com.newleaf.app.android.victor.library.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/MyListBooksRemoveResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "success", "", "<init>", "(I)V", "getSuccess", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MyListBooksRemoveResp extends BaseBean {
    private final int success;

    public /* synthetic */ MyListBooksRemoveResp(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2);
    }

    public static /* synthetic */ MyListBooksRemoveResp copy$default(MyListBooksRemoveResp myListBooksRemoveResp, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = myListBooksRemoveResp.success;
        }
        return myListBooksRemoveResp.copy(i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSuccess() {
        return this.success;
    }

    @NotNull
    public final MyListBooksRemoveResp copy(int success) {
        return new MyListBooksRemoveResp(success);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MyListBooksRemoveResp) && this.success == ((MyListBooksRemoveResp) other).success;
    }

    public final int getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return Integer.hashCode(this.success);
    }

    @NotNull
    public String toString() {
        return ij6.k(this.success, "MyListBooksRemoveResp(success=", ")");
    }

    public MyListBooksRemoveResp(int i2) {
        this.success = i2;
    }

    public MyListBooksRemoveResp() {
        this(0, 1, null);
    }
}

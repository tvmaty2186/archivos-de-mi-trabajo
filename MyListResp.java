package com.newleaf.app.android.victor.library.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/MyListResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "offset", "", "list", "", "Lcom/newleaf/app/android/victor/library/bean/LibraryBookBean;", "total", "", "subCfg", "Lcom/newleaf/app/android/victor/library/bean/VipSubCfg;", "<init>", "(Ljava/lang/String;Ljava/util/List;ILcom/newleaf/app/android/victor/library/bean/VipSubCfg;)V", "getOffset", "()Ljava/lang/String;", "getList", "()Ljava/util/List;", "getTotal", "()I", "getSubCfg", "()Lcom/newleaf/app/android/victor/library/bean/VipSubCfg;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MyListResp extends BaseBean {

    @Nullable
    private final List<LibraryBookBean> list;

    @Nullable
    private final String offset;

    @SerializedName("sub_cfg")
    @Nullable
    private final VipSubCfg subCfg;
    private final int total;

    public MyListResp(@Nullable String str, @Nullable List<LibraryBookBean> list, int i2, @Nullable VipSubCfg vipSubCfg) {
        this.offset = str;
        this.list = list;
        this.total = i2;
        this.subCfg = vipSubCfg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyListResp copy$default(MyListResp myListResp, String str, List list, int i2, VipSubCfg vipSubCfg, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = myListResp.offset;
        }
        if ((i3 & 2) != 0) {
            list = myListResp.list;
        }
        if ((i3 & 4) != 0) {
            i2 = myListResp.total;
        }
        if ((i3 & 8) != 0) {
            vipSubCfg = myListResp.subCfg;
        }
        return myListResp.copy(str, list, i2, vipSubCfg);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOffset() {
        return this.offset;
    }

    @Nullable
    public final List<LibraryBookBean> component2() {
        return this.list;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VipSubCfg getSubCfg() {
        return this.subCfg;
    }

    @NotNull
    public final MyListResp copy(@Nullable String offset, @Nullable List<LibraryBookBean> list, int total, @Nullable VipSubCfg subCfg) {
        return new MyListResp(offset, list, total, subCfg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyListResp)) {
            return false;
        }
        MyListResp myListResp = (MyListResp) other;
        return Intrinsics.b(this.offset, myListResp.offset) && Intrinsics.b(this.list, myListResp.list) && this.total == myListResp.total && Intrinsics.b(this.subCfg, myListResp.subCfg);
    }

    @Nullable
    public final List<LibraryBookBean> getList() {
        return this.list;
    }

    @Nullable
    public final String getOffset() {
        return this.offset;
    }

    @Nullable
    public final VipSubCfg getSubCfg() {
        return this.subCfg;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        String str = this.offset;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<LibraryBookBean> list = this.list;
        int iD = ij6.d(this.total, (iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31);
        VipSubCfg vipSubCfg = this.subCfg;
        return iD + (vipSubCfg != null ? vipSubCfg.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MyListResp(offset=" + this.offset + ", list=" + this.list + ", total=" + this.total + ", subCfg=" + this.subCfg + ")";
    }

    public /* synthetic */ MyListResp(String str, List list, int i2, VipSubCfg vipSubCfg, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i3 & 4) != 0 ? 0 : i2, vipSubCfg);
    }
}

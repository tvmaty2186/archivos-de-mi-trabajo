package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/SeeAllResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "show_session_id", "", "offset", "lists", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getShow_session_id", "()Ljava/lang/String;", "setShow_session_id", "(Ljava/lang/String;)V", "getOffset", "setOffset", "getLists", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SeeAllResponse extends BaseBean {

    @Nullable
    private final List<HallBookBean> lists;

    @Nullable
    private String offset;

    @Nullable
    private String show_session_id;

    public /* synthetic */ SeeAllResponse(String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeeAllResponse copy$default(SeeAllResponse seeAllResponse, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = seeAllResponse.show_session_id;
        }
        if ((i2 & 2) != 0) {
            str2 = seeAllResponse.offset;
        }
        if ((i2 & 4) != 0) {
            list = seeAllResponse.lists;
        }
        return seeAllResponse.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOffset() {
        return this.offset;
    }

    @Nullable
    public final List<HallBookBean> component3() {
        return this.lists;
    }

    @NotNull
    public final SeeAllResponse copy(@Nullable String show_session_id, @Nullable String offset, @Nullable List<HallBookBean> lists) {
        return new SeeAllResponse(show_session_id, offset, lists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeeAllResponse)) {
            return false;
        }
        SeeAllResponse seeAllResponse = (SeeAllResponse) other;
        return Intrinsics.b(this.show_session_id, seeAllResponse.show_session_id) && Intrinsics.b(this.offset, seeAllResponse.offset) && Intrinsics.b(this.lists, seeAllResponse.lists);
    }

    @Nullable
    public final List<HallBookBean> getLists() {
        return this.lists;
    }

    @Nullable
    public final String getOffset() {
        return this.offset;
    }

    @Nullable
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    public int hashCode() {
        String str = this.show_session_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offset;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<HallBookBean> list = this.lists;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setOffset(@Nullable String str) {
        this.offset = str;
    }

    public final void setShow_session_id(@Nullable String str) {
        this.show_session_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.show_session_id;
        String str2 = this.offset;
        return dv9.m(dv9.o("SeeAllResponse(show_session_id=", str, ", offset=", str2, ", lists="), this.lists, ")");
    }

    public SeeAllResponse(@Nullable String str, @Nullable String str2, @Nullable List<HallBookBean> list) {
        this.show_session_id = str;
        this.offset = str2;
        this.lists = list;
    }

    public SeeAllResponse() {
        this(null, null, null, 7, null);
    }
}

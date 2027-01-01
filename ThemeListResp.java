package com.newleaf.app.android.victor.upload;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0003J3\u0010\u0010\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0004HÖ\u0081\u0004R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/upload/ThemeListResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tagLists", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "themeLists", "", "<init>", "(Ljava/util/ArrayList;Ljava/util/List;)V", "getTagLists", "()Ljava/util/ArrayList;", "getThemeLists", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ThemeListResp extends BaseBean {

    @NotNull
    private final ArrayList<String> tagLists;

    @NotNull
    private final List<String> themeLists;

    public ThemeListResp(@NotNull ArrayList<String> arrayList, @NotNull List<String> list) {
        arrayList.getClass();
        list.getClass();
        this.tagLists = arrayList;
        this.themeLists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ThemeListResp copy$default(ThemeListResp themeListResp, ArrayList arrayList, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = themeListResp.tagLists;
        }
        if ((i2 & 2) != 0) {
            list = themeListResp.themeLists;
        }
        return themeListResp.copy(arrayList, list);
    }

    @NotNull
    public final ArrayList<String> component1() {
        return this.tagLists;
    }

    @NotNull
    public final List<String> component2() {
        return this.themeLists;
    }

    @NotNull
    public final ThemeListResp copy(@NotNull ArrayList<String> tagLists, @NotNull List<String> themeLists) {
        tagLists.getClass();
        themeLists.getClass();
        return new ThemeListResp(tagLists, themeLists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeListResp)) {
            return false;
        }
        ThemeListResp themeListResp = (ThemeListResp) other;
        return Intrinsics.b(this.tagLists, themeListResp.tagLists) && Intrinsics.b(this.themeLists, themeListResp.themeLists);
    }

    @NotNull
    public final ArrayList<String> getTagLists() {
        return this.tagLists;
    }

    @NotNull
    public final List<String> getThemeLists() {
        return this.themeLists;
    }

    public int hashCode() {
        return this.themeLists.hashCode() + (this.tagLists.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "ThemeListResp(tagLists=" + this.tagLists + ", themeLists=" + this.themeLists + ")";
    }
}

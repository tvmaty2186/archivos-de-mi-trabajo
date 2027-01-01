package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/CatalogPropsResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "items", "", "Lcom/newleaf/app/android/victor/player/bean/CatalogPropItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getBook_id", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CatalogPropsResponse extends BaseBean {

    @NotNull
    private final String book_id;

    @NotNull
    private final List<CatalogPropItem> items;

    public CatalogPropsResponse(String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.INSTANCE : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CatalogPropsResponse copy$default(CatalogPropsResponse catalogPropsResponse, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = catalogPropsResponse.book_id;
        }
        if ((i2 & 2) != 0) {
            list = catalogPropsResponse.items;
        }
        return catalogPropsResponse.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final List<CatalogPropItem> component2() {
        return this.items;
    }

    @NotNull
    public final CatalogPropsResponse copy(@NotNull String book_id, @NotNull List<CatalogPropItem> items) {
        book_id.getClass();
        items.getClass();
        return new CatalogPropsResponse(book_id, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogPropsResponse)) {
            return false;
        }
        CatalogPropsResponse catalogPropsResponse = (CatalogPropsResponse) other;
        return Intrinsics.b(this.book_id, catalogPropsResponse.book_id) && Intrinsics.b(this.items, catalogPropsResponse.items);
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final List<CatalogPropItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        return this.items.hashCode() + (this.book_id.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "CatalogPropsResponse(book_id=" + this.book_id + ", items=" + this.items + ")";
    }

    public CatalogPropsResponse(@NotNull String str, @NotNull List<CatalogPropItem> list) {
        str.getClass();
        list.getClass();
        this.book_id = str;
        this.items = list;
    }

    public CatalogPropsResponse() {
        this(null, null, 3, null);
    }
}

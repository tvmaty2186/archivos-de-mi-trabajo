package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.e11;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001,BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b'\u0010\u000fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b*\u0010\u000f¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/CatalogPropItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "type", Keys.WebAuth.QUERY_SCOPE, "", "book_id", "quantity", "remaining_quantity", "", "remaining_seconds", NotificationCompat.CATEGORY_STATUS, "<init>", "(IILjava/lang/String;IIJI)V", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()J", "component7", "copy", "(IILjava/lang/String;IIJI)Lcom/newleaf/app/android/victor/player/bean/CatalogPropItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getType", "getScope", "Ljava/lang/String;", "getBook_id", "getQuantity", "getRemaining_quantity", "J", "getRemaining_seconds", "getStatus", "Companion", "e11", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CatalogPropItem extends BaseBean {

    @NotNull
    public static final e11 Companion = new e11();
    public static final int SCOPE_ALL_BOOKS = 2;
    public static final int SCOPE_CURRENT_BOOK = 1;
    public static final int STATUS_EXHAUSTED = 4;
    public static final int STATUS_TIMING = 2;
    public static final int TYPE_CHAPTER_PASS = 2;
    public static final int TYPE_TIME_PASS = 1;

    @NotNull
    private final String book_id;
    private final int quantity;
    private final int remaining_quantity;
    private final long remaining_seconds;
    private final int scope;
    private final int status;
    private final int type;

    public /* synthetic */ CatalogPropItem(int i2, int i3, String str, int i4, int i5, long j, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i2, (i7 & 2) != 0 ? 0 : i3, (i7 & 4) != 0 ? "" : str, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? 0L : j, (i7 & 64) != 0 ? 0 : i6);
    }

    public static /* synthetic */ CatalogPropItem copy$default(CatalogPropItem catalogPropItem, int i2, int i3, String str, int i4, int i5, long j, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = catalogPropItem.type;
        }
        if ((i7 & 2) != 0) {
            i3 = catalogPropItem.scope;
        }
        if ((i7 & 4) != 0) {
            str = catalogPropItem.book_id;
        }
        if ((i7 & 8) != 0) {
            i4 = catalogPropItem.quantity;
        }
        if ((i7 & 16) != 0) {
            i5 = catalogPropItem.remaining_quantity;
        }
        if ((i7 & 32) != 0) {
            j = catalogPropItem.remaining_seconds;
        }
        if ((i7 & 64) != 0) {
            i6 = catalogPropItem.status;
        }
        int i8 = i6;
        long j2 = j;
        int i9 = i5;
        String str2 = str;
        return catalogPropItem.copy(i2, i3, str2, i4, i9, j2, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getScope() {
        return this.scope;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRemaining_quantity() {
        return this.remaining_quantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRemaining_seconds() {
        return this.remaining_seconds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final CatalogPropItem copy(int type, int scope, @NotNull String book_id, int quantity, int remaining_quantity, long remaining_seconds, int status) {
        book_id.getClass();
        return new CatalogPropItem(type, scope, book_id, quantity, remaining_quantity, remaining_seconds, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogPropItem)) {
            return false;
        }
        CatalogPropItem catalogPropItem = (CatalogPropItem) other;
        return this.type == catalogPropItem.type && this.scope == catalogPropItem.scope && Intrinsics.b(this.book_id, catalogPropItem.book_id) && this.quantity == catalogPropItem.quantity && this.remaining_quantity == catalogPropItem.remaining_quantity && this.remaining_seconds == catalogPropItem.remaining_seconds && this.status == catalogPropItem.status;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final int getRemaining_quantity() {
        return this.remaining_quantity;
    }

    public final long getRemaining_seconds() {
        return this.remaining_seconds;
    }

    public final int getScope() {
        return this.scope;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return Integer.hashCode(this.status) + y02.c(ij6.d(this.remaining_quantity, ij6.d(this.quantity, y02.d(ij6.d(this.scope, Integer.hashCode(this.type) * 31, 31), 31, this.book_id), 31), 31), 31, this.remaining_seconds);
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.scope;
        String str = this.book_id;
        int i4 = this.quantity;
        int i5 = this.remaining_quantity;
        long j = this.remaining_seconds;
        int i6 = this.status;
        StringBuilder sbM = jl5.m(i2, i3, "CatalogPropItem(type=", ", scope=", ", book_id=");
        yz0.l(i4, str, ", quantity=", ", remaining_quantity=", sbM);
        sbM.append(i5);
        sbM.append(", remaining_seconds=");
        sbM.append(j);
        return v10.i(sbM, ", status=", i6, ")");
    }

    public CatalogPropItem(int i2, int i3, @NotNull String str, int i4, int i5, long j, int i6) {
        str.getClass();
        this.type = i2;
        this.scope = i3;
        this.book_id = str;
        this.quantity = i4;
        this.remaining_quantity = i5;
        this.remaining_seconds = j;
        this.status = i6;
    }

    public CatalogPropItem() {
        this(0, 0, null, 0, 0, 0L, 0, 127, null);
    }
}

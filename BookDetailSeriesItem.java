package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003Jk\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0013\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "sort", "", "name", "type", ModuleConfig.BOOK_INFO, "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "chapter_count", "unlock_count", "is_collect", "read_episode", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;IIII)V", "getBook_id", "()Ljava/lang/String;", "getSort", "()I", "getName", "getType", "getBook_info", "()Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "getChapter_count", "getUnlock_count", "set_collect", "(I)V", "getRead_episode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookDetailSeriesItem extends BaseBean {

    @Nullable
    private final String book_id;

    @Nullable
    private final HallBookBean book_info;
    private final int chapter_count;
    private int is_collect;

    @Nullable
    private final String name;
    private final int read_episode;
    private final int sort;

    @Nullable
    private final String type;
    private final int unlock_count;

    public /* synthetic */ BookDetailSeriesItem(String str, int i2, String str2, String str3, HallBookBean hallBookBean, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? 0 : i2, (i7 & 4) != 0 ? null : str2, (i7 & 8) != 0 ? null : str3, (i7 & 16) != 0 ? null : hallBookBean, (i7 & 32) != 0 ? 0 : i3, (i7 & 64) != 0 ? 0 : i4, (i7 & 128) != 0 ? 0 : i5, (i7 & 256) != 0 ? 0 : i6);
    }

    public static /* synthetic */ BookDetailSeriesItem copy$default(BookDetailSeriesItem bookDetailSeriesItem, String str, int i2, String str2, String str3, HallBookBean hallBookBean, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = bookDetailSeriesItem.book_id;
        }
        if ((i7 & 2) != 0) {
            i2 = bookDetailSeriesItem.sort;
        }
        if ((i7 & 4) != 0) {
            str2 = bookDetailSeriesItem.name;
        }
        if ((i7 & 8) != 0) {
            str3 = bookDetailSeriesItem.type;
        }
        if ((i7 & 16) != 0) {
            hallBookBean = bookDetailSeriesItem.book_info;
        }
        if ((i7 & 32) != 0) {
            i3 = bookDetailSeriesItem.chapter_count;
        }
        if ((i7 & 64) != 0) {
            i4 = bookDetailSeriesItem.unlock_count;
        }
        if ((i7 & 128) != 0) {
            i5 = bookDetailSeriesItem.is_collect;
        }
        if ((i7 & 256) != 0) {
            i6 = bookDetailSeriesItem.read_episode;
        }
        int i8 = i5;
        int i9 = i6;
        int i10 = i3;
        int i11 = i4;
        HallBookBean hallBookBean2 = hallBookBean;
        String str4 = str2;
        return bookDetailSeriesItem.copy(str, i2, str4, str3, hallBookBean2, i10, i11, i8, i9);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSort() {
        return this.sort;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final HallBookBean getBook_info() {
        return this.book_info;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getChapter_count() {
        return this.chapter_count;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUnlock_count() {
        return this.unlock_count;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getIs_collect() {
        return this.is_collect;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getRead_episode() {
        return this.read_episode;
    }

    @NotNull
    public final BookDetailSeriesItem copy(@Nullable String book_id, int sort, @Nullable String name, @Nullable String type, @Nullable HallBookBean book_info, int chapter_count, int unlock_count, int is_collect, int read_episode) {
        return new BookDetailSeriesItem(book_id, sort, name, type, book_info, chapter_count, unlock_count, is_collect, read_episode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookDetailSeriesItem)) {
            return false;
        }
        BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) other;
        return Intrinsics.b(this.book_id, bookDetailSeriesItem.book_id) && this.sort == bookDetailSeriesItem.sort && Intrinsics.b(this.name, bookDetailSeriesItem.name) && Intrinsics.b(this.type, bookDetailSeriesItem.type) && Intrinsics.b(this.book_info, bookDetailSeriesItem.book_info) && this.chapter_count == bookDetailSeriesItem.chapter_count && this.unlock_count == bookDetailSeriesItem.unlock_count && this.is_collect == bookDetailSeriesItem.is_collect && this.read_episode == bookDetailSeriesItem.read_episode;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final HallBookBean getBook_info() {
        return this.book_info;
    }

    public final int getChapter_count() {
        return this.chapter_count;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getRead_episode() {
        return this.read_episode;
    }

    public final int getSort() {
        return this.sort;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final int getUnlock_count() {
        return this.unlock_count;
    }

    public int hashCode() {
        String str = this.book_id;
        int iD = ij6.d(this.sort, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.name;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        HallBookBean hallBookBean = this.book_info;
        return Integer.hashCode(this.read_episode) + ij6.d(this.is_collect, ij6.d(this.unlock_count, ij6.d(this.chapter_count, (iHashCode2 + (hallBookBean != null ? hallBookBean.hashCode() : 0)) * 31, 31), 31), 31);
    }

    public final int is_collect() {
        return this.is_collect;
    }

    public final void set_collect(int i2) {
        this.is_collect = i2;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        int i2 = this.sort;
        String str2 = this.name;
        String str3 = this.type;
        HallBookBean hallBookBean = this.book_info;
        int i3 = this.chapter_count;
        int i4 = this.unlock_count;
        int i5 = this.is_collect;
        int i6 = this.read_episode;
        StringBuilder sbL = v10.l(i2, "BookDetailSeriesItem(book_id=", str, ", sort=", ", name=");
        dv9.x(sbL, str2, ", type=", str3, ", book_info=");
        sbL.append(hallBookBean);
        sbL.append(", chapter_count=");
        sbL.append(i3);
        sbL.append(", unlock_count=");
        dv9.r(i4, i5, ", is_collect=", ", read_episode=", sbL);
        return js1.k(sbL, ")", i6);
    }

    public BookDetailSeriesItem(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3, @Nullable HallBookBean hallBookBean, int i3, int i4, int i5, int i6) {
        this.book_id = str;
        this.sort = i2;
        this.name = str2;
        this.type = str3;
        this.book_info = hallBookBean;
        this.chapter_count = i3;
        this.unlock_count = i4;
        this.is_collect = i5;
        this.read_episode = i6;
    }

    public BookDetailSeriesItem() {
        this(null, 0, null, null, null, 0, 0, 0, 0, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
    }
}

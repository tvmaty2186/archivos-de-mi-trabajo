package com.crazymaple.reelshort.common.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/crazymaple/reelshort/common/bean/BookCatalogsEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookInfo", "Lcom/crazymaple/reelshort/common/bean/BookInfoEntity;", "chaptersInfo", "", "Lcom/crazymaple/reelshort/common/bean/BookCatalog;", "<init>", "(Lcom/crazymaple/reelshort/common/bean/BookInfoEntity;Ljava/util/List;)V", "getBookInfo", "()Lcom/crazymaple/reelshort/common/bean/BookInfoEntity;", "getChaptersInfo", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookCatalogsEntity extends BaseBean {

    @SerializedName(ModuleConfig.BOOK_INFO)
    @Nullable
    private final BookInfoEntity bookInfo;

    @SerializedName("chapters_info")
    @Nullable
    private final List<BookCatalog> chaptersInfo;

    public BookCatalogsEntity(@Nullable BookInfoEntity bookInfoEntity, @Nullable List<BookCatalog> list) {
        this.bookInfo = bookInfoEntity;
        this.chaptersInfo = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookCatalogsEntity copy$default(BookCatalogsEntity bookCatalogsEntity, BookInfoEntity bookInfoEntity, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bookInfoEntity = bookCatalogsEntity.bookInfo;
        }
        if ((i2 & 2) != 0) {
            list = bookCatalogsEntity.chaptersInfo;
        }
        return bookCatalogsEntity.copy(bookInfoEntity, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BookInfoEntity getBookInfo() {
        return this.bookInfo;
    }

    @Nullable
    public final List<BookCatalog> component2() {
        return this.chaptersInfo;
    }

    @NotNull
    public final BookCatalogsEntity copy(@Nullable BookInfoEntity bookInfo, @Nullable List<BookCatalog> chaptersInfo) {
        return new BookCatalogsEntity(bookInfo, chaptersInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookCatalogsEntity)) {
            return false;
        }
        BookCatalogsEntity bookCatalogsEntity = (BookCatalogsEntity) other;
        return Intrinsics.b(this.bookInfo, bookCatalogsEntity.bookInfo) && Intrinsics.b(this.chaptersInfo, bookCatalogsEntity.chaptersInfo);
    }

    @Nullable
    public final BookInfoEntity getBookInfo() {
        return this.bookInfo;
    }

    @Nullable
    public final List<BookCatalog> getChaptersInfo() {
        return this.chaptersInfo;
    }

    public int hashCode() {
        BookInfoEntity bookInfoEntity = this.bookInfo;
        int iHashCode = (bookInfoEntity == null ? 0 : bookInfoEntity.hashCode()) * 31;
        List<BookCatalog> list = this.chaptersInfo;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookCatalogsEntity(bookInfo=" + this.bookInfo + ", chaptersInfo=" + this.chaptersInfo + ")";
    }
}

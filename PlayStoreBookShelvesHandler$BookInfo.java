package com.newleaf.app.android.victor.deeplink;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ2\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!¨\u0006\""}, d2 = {"com/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "book_id", "chapter_id", "", "book_type", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo;", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBook_id", "setBook_id", "(Ljava/lang/String;)V", "getChapter_id", "setChapter_id", "I", "getBook_type", "setBook_type", "(I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayStoreBookShelvesHandler$BookInfo extends BaseBean {

    @Nullable
    private String book_id;
    private int book_type;

    @Nullable
    private String chapter_id;

    public /* synthetic */ PlayStoreBookShelvesHandler$BookInfo(String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2);
    }

    public static /* synthetic */ PlayStoreBookShelvesHandler$BookInfo copy$default(PlayStoreBookShelvesHandler$BookInfo playStoreBookShelvesHandler$BookInfo, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = playStoreBookShelvesHandler$BookInfo.book_id;
        }
        if ((i3 & 2) != 0) {
            str2 = playStoreBookShelvesHandler$BookInfo.chapter_id;
        }
        if ((i3 & 4) != 0) {
            i2 = playStoreBookShelvesHandler$BookInfo.book_type;
        }
        return playStoreBookShelvesHandler$BookInfo.copy(str, str2, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @NotNull
    public final PlayStoreBookShelvesHandler$BookInfo copy(@Nullable String book_id, @Nullable String chapter_id, int book_type) {
        return new PlayStoreBookShelvesHandler$BookInfo(book_id, chapter_id, book_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayStoreBookShelvesHandler$BookInfo)) {
            return false;
        }
        PlayStoreBookShelvesHandler$BookInfo playStoreBookShelvesHandler$BookInfo = (PlayStoreBookShelvesHandler$BookInfo) other;
        return Intrinsics.b(this.book_id, playStoreBookShelvesHandler$BookInfo.book_id) && Intrinsics.b(this.chapter_id, playStoreBookShelvesHandler$BookInfo.chapter_id) && this.book_type == playStoreBookShelvesHandler$BookInfo.book_type;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final String getChapter_id() {
        return this.chapter_id;
    }

    public int hashCode() {
        String str = this.book_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.chapter_id;
        return Integer.hashCode(this.book_type) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final void setBook_id(@Nullable String str) {
        this.book_id = str;
    }

    public final void setBook_type(int i2) {
        this.book_type = i2;
    }

    public final void setChapter_id(@Nullable String str) {
        this.chapter_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.chapter_id;
        return js1.k(dv9.o("BookInfo(book_id=", str, ", chapter_id=", str2, ", book_type="), ")", this.book_type);
    }

    public PlayStoreBookShelvesHandler$BookInfo(@Nullable String str, @Nullable String str2, int i2) {
        this.book_id = str;
        this.chapter_id = str2;
        this.book_type = i2;
    }

    public PlayStoreBookShelvesHandler$BookInfo() {
        this(null, null, 0, 7, null);
    }
}

package com.newleaf.app.android.victor.deeplink;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u0003\u0010\t\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"com/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$Shelves", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "is_on_shelves", "Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo;", ModuleConfig.BOOK_INFO, "<init>", "(ZLcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo;)V", "component1", "()Z", "component2", "()Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo;", "Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$Shelves;", "copy", "(ZLcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo;)Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$Shelves;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "set_on_shelves", "(Z)V", "Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo;", "getBook_info", "setBook_info", "(Lcom/newleaf/app/android/victor/deeplink/PlayStoreBookShelvesHandler$BookInfo;)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayStoreBookShelvesHandler$Shelves extends BaseBean {

    @Nullable
    private PlayStoreBookShelvesHandler$BookInfo book_info;
    private boolean is_on_shelves;

    public /* synthetic */ PlayStoreBookShelvesHandler$Shelves(boolean z, PlayStoreBookShelvesHandler$BookInfo playStoreBookShelvesHandler$BookInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : playStoreBookShelvesHandler$BookInfo);
    }

    public static /* synthetic */ PlayStoreBookShelvesHandler$Shelves copy$default(PlayStoreBookShelvesHandler$Shelves playStoreBookShelvesHandler$Shelves, boolean z, PlayStoreBookShelvesHandler$BookInfo playStoreBookShelvesHandler$BookInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = playStoreBookShelvesHandler$Shelves.is_on_shelves;
        }
        if ((i2 & 2) != 0) {
            playStoreBookShelvesHandler$BookInfo = playStoreBookShelvesHandler$Shelves.book_info;
        }
        return playStoreBookShelvesHandler$Shelves.copy(z, playStoreBookShelvesHandler$BookInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIs_on_shelves() {
        return this.is_on_shelves;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlayStoreBookShelvesHandler$BookInfo getBook_info() {
        return this.book_info;
    }

    @NotNull
    public final PlayStoreBookShelvesHandler$Shelves copy(boolean is_on_shelves, @Nullable PlayStoreBookShelvesHandler$BookInfo book_info) {
        return new PlayStoreBookShelvesHandler$Shelves(is_on_shelves, book_info);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayStoreBookShelvesHandler$Shelves)) {
            return false;
        }
        PlayStoreBookShelvesHandler$Shelves playStoreBookShelvesHandler$Shelves = (PlayStoreBookShelvesHandler$Shelves) other;
        return this.is_on_shelves == playStoreBookShelvesHandler$Shelves.is_on_shelves && Intrinsics.b(this.book_info, playStoreBookShelvesHandler$Shelves.book_info);
    }

    @Nullable
    public final PlayStoreBookShelvesHandler$BookInfo getBook_info() {
        return this.book_info;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.is_on_shelves) * 31;
        PlayStoreBookShelvesHandler$BookInfo playStoreBookShelvesHandler$BookInfo = this.book_info;
        return iHashCode + (playStoreBookShelvesHandler$BookInfo == null ? 0 : playStoreBookShelvesHandler$BookInfo.hashCode());
    }

    public final boolean is_on_shelves() {
        return this.is_on_shelves;
    }

    public final void setBook_info(@Nullable PlayStoreBookShelvesHandler$BookInfo playStoreBookShelvesHandler$BookInfo) {
        this.book_info = playStoreBookShelvesHandler$BookInfo;
    }

    public final void set_on_shelves(boolean z) {
        this.is_on_shelves = z;
    }

    @NotNull
    public String toString() {
        return "Shelves(is_on_shelves=" + this.is_on_shelves + ", book_info=" + this.book_info + ")";
    }

    public PlayStoreBookShelvesHandler$Shelves(boolean z, @Nullable PlayStoreBookShelvesHandler$BookInfo playStoreBookShelvesHandler$BookInfo) {
        this.is_on_shelves = z;
        this.book_info = playStoreBookShelvesHandler$BookInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayStoreBookShelvesHandler$Shelves() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }
}

package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/DrainageBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_desc", "", "book_id", "book_pic", "book_title", "drainage_url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBook_desc", "()Ljava/lang/String;", "setBook_desc", "(Ljava/lang/String;)V", "getBook_id", "setBook_id", "getBook_pic", "setBook_pic", "getBook_title", "setBook_title", "getDrainage_url", "setDrainage_url", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DrainageBook extends BaseBean {

    @NotNull
    private String book_desc;

    @NotNull
    private String book_id;

    @NotNull
    private String book_pic;

    @NotNull
    private String book_title;

    @NotNull
    private String drainage_url;

    public DrainageBook(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        do3.r(str, str2, str3, str4, str5);
        this.book_desc = str;
        this.book_id = str2;
        this.book_pic = str3;
        this.book_title = str4;
        this.drainage_url = str5;
    }

    public static /* synthetic */ DrainageBook copy$default(DrainageBook drainageBook, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = drainageBook.book_desc;
        }
        if ((i2 & 2) != 0) {
            str2 = drainageBook.book_id;
        }
        if ((i2 & 4) != 0) {
            str3 = drainageBook.book_pic;
        }
        if ((i2 & 8) != 0) {
            str4 = drainageBook.book_title;
        }
        if ((i2 & 16) != 0) {
            str5 = drainageBook.drainage_url;
        }
        String str6 = str5;
        String str7 = str3;
        return drainageBook.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_desc() {
        return this.book_desc;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDrainage_url() {
        return this.drainage_url;
    }

    @NotNull
    public final DrainageBook copy(@NotNull String book_desc, @NotNull String book_id, @NotNull String book_pic, @NotNull String book_title, @NotNull String drainage_url) {
        book_desc.getClass();
        book_id.getClass();
        book_pic.getClass();
        book_title.getClass();
        drainage_url.getClass();
        return new DrainageBook(book_desc, book_id, book_pic, book_title, drainage_url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrainageBook)) {
            return false;
        }
        DrainageBook drainageBook = (DrainageBook) other;
        return Intrinsics.b(this.book_desc, drainageBook.book_desc) && Intrinsics.b(this.book_id, drainageBook.book_id) && Intrinsics.b(this.book_pic, drainageBook.book_pic) && Intrinsics.b(this.book_title, drainageBook.book_title) && Intrinsics.b(this.drainage_url, drainageBook.drainage_url);
    }

    @NotNull
    public final String getBook_desc() {
        return this.book_desc;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final String getBook_pic() {
        return this.book_pic;
    }

    @NotNull
    public final String getBook_title() {
        return this.book_title;
    }

    @NotNull
    public final String getDrainage_url() {
        return this.drainage_url;
    }

    public int hashCode() {
        return this.drainage_url.hashCode() + y02.d(y02.d(y02.d(this.book_desc.hashCode() * 31, 31, this.book_id), 31, this.book_pic), 31, this.book_title);
    }

    public final void setBook_desc(@NotNull String str) {
        str.getClass();
        this.book_desc = str;
    }

    public final void setBook_id(@NotNull String str) {
        str.getClass();
        this.book_id = str;
    }

    public final void setBook_pic(@NotNull String str) {
        str.getClass();
        this.book_pic = str;
    }

    public final void setBook_title(@NotNull String str) {
        str.getClass();
        this.book_title = str;
    }

    public final void setDrainage_url(@NotNull String str) {
        str.getClass();
        this.drainage_url = str;
    }

    @NotNull
    public String toString() {
        String str = this.book_desc;
        String str2 = this.book_id;
        String str3 = this.book_pic;
        String str4 = this.book_title;
        String str5 = this.drainage_url;
        StringBuilder sbO = dv9.o("DrainageBook(book_desc=", str, ", book_id=", str2, ", book_pic=");
        dv9.x(sbO, str3, ", book_title=", str4, ", drainage_url=");
        return dv9.l(sbO, str5, ")");
    }
}

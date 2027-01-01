package com.newleaf.app.android.victor.profile.autounlock;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.mr6;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ`\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0013J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010$R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010)\u001a\u0004\b\u0007\u0010\u0013\"\u0004\b*\u0010+R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010$R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010$R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b0\u0010\u0013\"\u0004\b1\u0010+R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010!\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010$R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u001e048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u001e048\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u00108¨\u0006;"}, d2 = {"Lcom/newleaf/app/android/victor/profile/autounlock/AutoUnlockBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "book_id", "book_title", "book_pic", "", "is_auto", "special_desc", "last_chapter_id", "last_chapter_id_index", "report", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/newleaf/app/android/victor/profile/autounlock/AutoUnlockBook;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBook_id", "setBook_id", "(Ljava/lang/String;)V", "getBook_title", "setBook_title", "getBook_pic", "setBook_pic", "I", "set_auto", "(I)V", "getSpecial_desc", "setSpecial_desc", "getLast_chapter_id", "setLast_chapter_id", "getLast_chapter_id_index", "setLast_chapter_id_index", "getReport", "setReport", "Lmr6;", "setAutoUnlockStatus", "Lmr6;", "getSetAutoUnlockStatus", "()Lmr6;", "setAutoUnlockLoading", "getSetAutoUnlockLoading", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoUnlockBook extends BaseBean {

    @NotNull
    private String book_id;

    @NotNull
    private String book_pic;

    @NotNull
    private String book_title;
    private int is_auto;

    @NotNull
    private String last_chapter_id;
    private int last_chapter_id_index;

    @NotNull
    private String report;

    @NotNull
    private final mr6 setAutoUnlockLoading;

    @NotNull
    private final mr6 setAutoUnlockStatus;

    @NotNull
    private String special_desc;

    public /* synthetic */ AutoUnlockBook(String str, String str2, String str3, int i2, String str4, String str5, int i3, String str6, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? "" : str4, (i4 & 32) != 0 ? "" : str5, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? "" : str6);
    }

    public static /* synthetic */ AutoUnlockBook copy$default(AutoUnlockBook autoUnlockBook, String str, String str2, String str3, int i2, String str4, String str5, int i3, String str6, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = autoUnlockBook.book_id;
        }
        if ((i4 & 2) != 0) {
            str2 = autoUnlockBook.book_title;
        }
        if ((i4 & 4) != 0) {
            str3 = autoUnlockBook.book_pic;
        }
        if ((i4 & 8) != 0) {
            i2 = autoUnlockBook.is_auto;
        }
        if ((i4 & 16) != 0) {
            str4 = autoUnlockBook.special_desc;
        }
        if ((i4 & 32) != 0) {
            str5 = autoUnlockBook.last_chapter_id;
        }
        if ((i4 & 64) != 0) {
            i3 = autoUnlockBook.last_chapter_id_index;
        }
        if ((i4 & 128) != 0) {
            str6 = autoUnlockBook.report;
        }
        int i5 = i3;
        String str7 = str6;
        String str8 = str4;
        String str9 = str5;
        return autoUnlockBook.copy(str, str2, str3, i2, str8, str9, i5, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIs_auto() {
        return this.is_auto;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLast_chapter_id() {
        return this.last_chapter_id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getLast_chapter_id_index() {
        return this.last_chapter_id_index;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReport() {
        return this.report;
    }

    @NotNull
    public final AutoUnlockBook copy(@NotNull String book_id, @NotNull String book_title, @NotNull String book_pic, int is_auto, @NotNull String special_desc, @NotNull String last_chapter_id, int last_chapter_id_index, @NotNull String report) {
        do3.r(book_id, book_title, book_pic, special_desc, last_chapter_id);
        report.getClass();
        return new AutoUnlockBook(book_id, book_title, book_pic, is_auto, special_desc, last_chapter_id, last_chapter_id_index, report);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoUnlockBook)) {
            return false;
        }
        AutoUnlockBook autoUnlockBook = (AutoUnlockBook) other;
        return Intrinsics.b(this.book_id, autoUnlockBook.book_id) && Intrinsics.b(this.book_title, autoUnlockBook.book_title) && Intrinsics.b(this.book_pic, autoUnlockBook.book_pic) && this.is_auto == autoUnlockBook.is_auto && Intrinsics.b(this.special_desc, autoUnlockBook.special_desc) && Intrinsics.b(this.last_chapter_id, autoUnlockBook.last_chapter_id) && this.last_chapter_id_index == autoUnlockBook.last_chapter_id_index && Intrinsics.b(this.report, autoUnlockBook.report);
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
    public final String getLast_chapter_id() {
        return this.last_chapter_id;
    }

    public final int getLast_chapter_id_index() {
        return this.last_chapter_id_index;
    }

    @NotNull
    public final String getReport() {
        return this.report;
    }

    @NotNull
    public final mr6 getSetAutoUnlockLoading() {
        return this.setAutoUnlockLoading;
    }

    @NotNull
    public final mr6 getSetAutoUnlockStatus() {
        return this.setAutoUnlockStatus;
    }

    @NotNull
    public final String getSpecial_desc() {
        return this.special_desc;
    }

    public int hashCode() {
        return this.report.hashCode() + ij6.d(this.last_chapter_id_index, y02.d(y02.d(ij6.d(this.is_auto, y02.d(y02.d(this.book_id.hashCode() * 31, 31, this.book_title), 31, this.book_pic), 31), 31, this.special_desc), 31, this.last_chapter_id), 31);
    }

    public final int is_auto() {
        return this.is_auto;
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

    public final void setLast_chapter_id(@NotNull String str) {
        str.getClass();
        this.last_chapter_id = str;
    }

    public final void setLast_chapter_id_index(int i2) {
        this.last_chapter_id_index = i2;
    }

    public final void setReport(@NotNull String str) {
        str.getClass();
        this.report = str;
    }

    public final void setSpecial_desc(@NotNull String str) {
        str.getClass();
        this.special_desc = str;
    }

    public final void set_auto(int i2) {
        this.is_auto = i2;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.book_title;
        String str3 = this.book_pic;
        int i2 = this.is_auto;
        String str4 = this.special_desc;
        String str5 = this.last_chapter_id;
        int i3 = this.last_chapter_id_index;
        String str6 = this.report;
        StringBuilder sbO = dv9.o("AutoUnlockBook(book_id=", str, ", book_title=", str2, ", book_pic=");
        yz0.l(i2, str3, ", is_auto=", ", special_desc=", sbO);
        dv9.x(sbO, str4, ", last_chapter_id=", str5, ", last_chapter_id_index=");
        sbO.append(i3);
        sbO.append(", report=");
        sbO.append(str6);
        sbO.append(")");
        return sbO.toString();
    }

    public AutoUnlockBook(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, @NotNull String str5, int i3, @NotNull String str6) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.book_id = str;
        this.book_title = str2;
        this.book_pic = str3;
        this.is_auto = i2;
        this.special_desc = str4;
        this.last_chapter_id = str5;
        this.last_chapter_id_index = i3;
        this.report = str6;
        this.setAutoUnlockStatus = new mr6(Boolean.TRUE);
        this.setAutoUnlockLoading = new mr6(Boolean.FALSE);
    }

    public AutoUnlockBook() {
        this(null, null, null, 0, null, null, 0, null, 255, null);
    }
}

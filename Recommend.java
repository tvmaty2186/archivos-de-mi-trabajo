package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\tHÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/Recommend;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "t_book_id", "book_pic", "book_title", "book_desc", "book_viewed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBook_id", "()Ljava/lang/String;", "setBook_id", "(Ljava/lang/String;)V", "getT_book_id", "setT_book_id", "getBook_pic", "setBook_pic", "getBook_title", "setBook_title", "getBook_desc", "setBook_desc", "getBook_viewed", "()I", "setBook_viewed", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Recommend extends BaseBean {

    @NotNull
    private String book_desc;

    @NotNull
    private String book_id;

    @NotNull
    private String book_pic;

    @NotNull
    private String book_title;
    private int book_viewed;

    @NotNull
    private String t_book_id;

    public Recommend(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i2) {
        do3.r(str, str2, str3, str4, str5);
        this.book_id = str;
        this.t_book_id = str2;
        this.book_pic = str3;
        this.book_title = str4;
        this.book_desc = str5;
        this.book_viewed = i2;
    }

    public static /* synthetic */ Recommend copy$default(Recommend recommend, String str, String str2, String str3, String str4, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = recommend.book_id;
        }
        if ((i3 & 2) != 0) {
            str2 = recommend.t_book_id;
        }
        if ((i3 & 4) != 0) {
            str3 = recommend.book_pic;
        }
        if ((i3 & 8) != 0) {
            str4 = recommend.book_title;
        }
        if ((i3 & 16) != 0) {
            str5 = recommend.book_desc;
        }
        if ((i3 & 32) != 0) {
            i2 = recommend.book_viewed;
        }
        String str6 = str5;
        int i4 = i2;
        return recommend.copy(str, str2, str3, str4, str6, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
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
    public final String getBook_desc() {
        return this.book_desc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBook_viewed() {
        return this.book_viewed;
    }

    @NotNull
    public final Recommend copy(@NotNull String book_id, @NotNull String t_book_id, @NotNull String book_pic, @NotNull String book_title, @NotNull String book_desc, int book_viewed) {
        book_id.getClass();
        t_book_id.getClass();
        book_pic.getClass();
        book_title.getClass();
        book_desc.getClass();
        return new Recommend(book_id, t_book_id, book_pic, book_title, book_desc, book_viewed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Recommend)) {
            return false;
        }
        Recommend recommend = (Recommend) other;
        return Intrinsics.b(this.book_id, recommend.book_id) && Intrinsics.b(this.t_book_id, recommend.t_book_id) && Intrinsics.b(this.book_pic, recommend.book_pic) && Intrinsics.b(this.book_title, recommend.book_title) && Intrinsics.b(this.book_desc, recommend.book_desc) && this.book_viewed == recommend.book_viewed;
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

    public final int getBook_viewed() {
        return this.book_viewed;
    }

    @NotNull
    public final String getT_book_id() {
        return this.t_book_id;
    }

    public int hashCode() {
        return Integer.hashCode(this.book_viewed) + y02.d(y02.d(y02.d(y02.d(this.book_id.hashCode() * 31, 31, this.t_book_id), 31, this.book_pic), 31, this.book_title), 31, this.book_desc);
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

    public final void setBook_viewed(int i2) {
        this.book_viewed = i2;
    }

    public final void setT_book_id(@NotNull String str) {
        str.getClass();
        this.t_book_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.t_book_id;
        String str3 = this.book_pic;
        String str4 = this.book_title;
        String str5 = this.book_desc;
        int i2 = this.book_viewed;
        StringBuilder sbO = dv9.o("Recommend(book_id=", str, ", t_book_id=", str2, ", book_pic=");
        dv9.x(sbO, str3, ", book_title=", str4, ", book_desc=");
        return qub.e(i2, str5, ", book_viewed=", ")", sbO);
    }
}

package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/AbBookReplace;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "from_book_id", "", "to_book_id", "to_book_title", "to_book_pic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFrom_book_id", "()Ljava/lang/String;", "setFrom_book_id", "(Ljava/lang/String;)V", "getTo_book_id", "setTo_book_id", "getTo_book_title", "setTo_book_title", "getTo_book_pic", "setTo_book_pic", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AbBookReplace extends BaseBean {

    @NotNull
    private String from_book_id;

    @NotNull
    private String to_book_id;

    @NotNull
    private String to_book_pic;

    @NotNull
    private String to_book_title;

    public AbBookReplace(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        ij6.w(str, str2, str3, str4);
        this.from_book_id = str;
        this.to_book_id = str2;
        this.to_book_title = str3;
        this.to_book_pic = str4;
    }

    public static /* synthetic */ AbBookReplace copy$default(AbBookReplace abBookReplace, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = abBookReplace.from_book_id;
        }
        if ((i2 & 2) != 0) {
            str2 = abBookReplace.to_book_id;
        }
        if ((i2 & 4) != 0) {
            str3 = abBookReplace.to_book_title;
        }
        if ((i2 & 8) != 0) {
            str4 = abBookReplace.to_book_pic;
        }
        return abBookReplace.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFrom_book_id() {
        return this.from_book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTo_book_id() {
        return this.to_book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTo_book_title() {
        return this.to_book_title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTo_book_pic() {
        return this.to_book_pic;
    }

    @NotNull
    public final AbBookReplace copy(@NotNull String from_book_id, @NotNull String to_book_id, @NotNull String to_book_title, @NotNull String to_book_pic) {
        from_book_id.getClass();
        to_book_id.getClass();
        to_book_title.getClass();
        to_book_pic.getClass();
        return new AbBookReplace(from_book_id, to_book_id, to_book_title, to_book_pic);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbBookReplace)) {
            return false;
        }
        AbBookReplace abBookReplace = (AbBookReplace) other;
        return Intrinsics.b(this.from_book_id, abBookReplace.from_book_id) && Intrinsics.b(this.to_book_id, abBookReplace.to_book_id) && Intrinsics.b(this.to_book_title, abBookReplace.to_book_title) && Intrinsics.b(this.to_book_pic, abBookReplace.to_book_pic);
    }

    @NotNull
    public final String getFrom_book_id() {
        return this.from_book_id;
    }

    @NotNull
    public final String getTo_book_id() {
        return this.to_book_id;
    }

    @NotNull
    public final String getTo_book_pic() {
        return this.to_book_pic;
    }

    @NotNull
    public final String getTo_book_title() {
        return this.to_book_title;
    }

    public int hashCode() {
        return this.to_book_pic.hashCode() + y02.d(y02.d(this.from_book_id.hashCode() * 31, 31, this.to_book_id), 31, this.to_book_title);
    }

    public final void setFrom_book_id(@NotNull String str) {
        str.getClass();
        this.from_book_id = str;
    }

    public final void setTo_book_id(@NotNull String str) {
        str.getClass();
        this.to_book_id = str;
    }

    public final void setTo_book_pic(@NotNull String str) {
        str.getClass();
        this.to_book_pic = str;
    }

    public final void setTo_book_title(@NotNull String str) {
        str.getClass();
        this.to_book_title = str;
    }

    @NotNull
    public String toString() {
        String str = this.from_book_id;
        String str2 = this.to_book_id;
        return v10.j(dv9.o("AbBookReplace(from_book_id=", str, ", to_book_id=", str2, ", to_book_title="), this.to_book_title, ", to_book_pic=", this.to_book_pic, ")");
    }
}

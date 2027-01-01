package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/PreviousWinsResultPop;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_pic", "", "title", "subtitle", "btn_text", "has_voted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getBook_pic", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getBtn_text", "getHas_voted", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreviousWinsResultPop extends BaseBean {

    @Nullable
    private final String book_pic;

    @Nullable
    private final String btn_text;
    private final boolean has_voted;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    public PreviousWinsResultPop(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z) {
        this.book_pic = str;
        this.title = str2;
        this.subtitle = str3;
        this.btn_text = str4;
        this.has_voted = z;
    }

    public static /* synthetic */ PreviousWinsResultPop copy$default(PreviousWinsResultPop previousWinsResultPop, String str, String str2, String str3, String str4, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = previousWinsResultPop.book_pic;
        }
        if ((i2 & 2) != 0) {
            str2 = previousWinsResultPop.title;
        }
        if ((i2 & 4) != 0) {
            str3 = previousWinsResultPop.subtitle;
        }
        if ((i2 & 8) != 0) {
            str4 = previousWinsResultPop.btn_text;
        }
        if ((i2 & 16) != 0) {
            z = previousWinsResultPop.has_voted;
        }
        boolean z2 = z;
        String str5 = str3;
        return previousWinsResultPop.copy(str, str2, str5, str4, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBtn_text() {
        return this.btn_text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHas_voted() {
        return this.has_voted;
    }

    @NotNull
    public final PreviousWinsResultPop copy(@Nullable String book_pic, @Nullable String title, @Nullable String subtitle, @Nullable String btn_text, boolean has_voted) {
        return new PreviousWinsResultPop(book_pic, title, subtitle, btn_text, has_voted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviousWinsResultPop)) {
            return false;
        }
        PreviousWinsResultPop previousWinsResultPop = (PreviousWinsResultPop) other;
        return Intrinsics.b(this.book_pic, previousWinsResultPop.book_pic) && Intrinsics.b(this.title, previousWinsResultPop.title) && Intrinsics.b(this.subtitle, previousWinsResultPop.subtitle) && Intrinsics.b(this.btn_text, previousWinsResultPop.btn_text) && this.has_voted == previousWinsResultPop.has_voted;
    }

    @Nullable
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final String getBtn_text() {
        return this.btn_text;
    }

    public final boolean getHas_voted() {
        return this.has_voted;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.book_pic;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.btn_text;
        return Boolean.hashCode(this.has_voted) + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.book_pic;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.btn_text;
        boolean z = this.has_voted;
        StringBuilder sbO = dv9.o("PreviousWinsResultPop(book_pic=", str, ", title=", str2, ", subtitle=");
        dv9.x(sbO, str3, ", btn_text=", str4, ", has_voted=");
        return js1.l(sbO, z, ")");
    }
}

package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/BookDetailActorBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "head_pic", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHead_pic", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookDetailActorBean extends BaseBean {

    @NotNull
    private final String head_pic;

    @NotNull
    private final String name;

    public BookDetailActorBean(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.head_pic = str;
        this.name = str2;
    }

    public static /* synthetic */ BookDetailActorBean copy$default(BookDetailActorBean bookDetailActorBean, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bookDetailActorBean.head_pic;
        }
        if ((i2 & 2) != 0) {
            str2 = bookDetailActorBean.name;
        }
        return bookDetailActorBean.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHead_pic() {
        return this.head_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final BookDetailActorBean copy(@NotNull String head_pic, @NotNull String name) {
        head_pic.getClass();
        name.getClass();
        return new BookDetailActorBean(head_pic, name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookDetailActorBean)) {
            return false;
        }
        BookDetailActorBean bookDetailActorBean = (BookDetailActorBean) other;
        return Intrinsics.b(this.head_pic, bookDetailActorBean.head_pic) && Intrinsics.b(this.name, bookDetailActorBean.name);
    }

    @NotNull
    public final String getHead_pic() {
        return this.head_pic;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (this.head_pic.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return jl5.i("BookDetailActorBean(head_pic=", this.head_pic, ", name=", this.name, ")");
    }
}

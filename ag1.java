package defpackage;

import com.crazymaple.reelshort.comic.read.adapter.ComicListAdapter$PayloadType;
import com.crazymaple.reelshort.comic.utils.ComicViewType;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ag1 extends ed0 {
    public final String d;
    public final String e;
    public final BookChapterEntity f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f62h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f63i;

    public ag1(String str, String str2, BookChapterEntity bookChapterEntity, int i2) {
        bookChapterEntity.getClass();
        this.d = str;
        this.e = str2;
        this.f = bookChapterEntity;
        this.g = i2;
    }

    @Override // defpackage.ed0
    public final boolean a(ed0 ed0Var) {
        if (!(ed0Var instanceof ag1)) {
            return false;
        }
        ag1 ag1Var = (ag1) ed0Var;
        if (!this.d.equals(ag1Var.d)) {
            return false;
        }
        ComicViewType comicViewType = ComicViewType.UNKNOWN;
        return Intrinsics.b(ag1Var.e, this.e) && ag1Var.f62h == this.f62h && ag1Var.f63i == this.f63i;
    }

    @Override // defpackage.ed0
    public final boolean b(ed0 ed0Var) {
        return this.d.equals(ed0Var.e()) && ComicViewType.CONTENT == ed0Var.f();
    }

    @Override // defpackage.ed0
    public final Object c(ed0 ed0Var) {
        if (!(ed0Var instanceof ag1)) {
            return null;
        }
        ag1 ag1Var = (ag1) ed0Var;
        if (!this.d.equals(ag1Var.d)) {
            return null;
        }
        if (!Intrinsics.b(this.e, ag1Var.e)) {
            return ComicListAdapter$PayloadType.LOAD_IMAGE_NETWORK;
        }
        if (this.f62h == ag1Var.f62h && this.f63i == ag1Var.f63i) {
            return null;
        }
        return ComicListAdapter$PayloadType.STATUS_CHANGE;
    }

    @Override // defpackage.ed0
    public final String d() {
        return this.f.getChapter_id();
    }

    @Override // defpackage.ed0
    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag1)) {
            return false;
        }
        ag1 ag1Var = (ag1) obj;
        return this.d.equals(ag1Var.d) && Intrinsics.b(this.e, ag1Var.e) && Intrinsics.b(this.f, ag1Var.f) && this.g == ag1Var.g;
    }

    @Override // defpackage.ed0
    public final ComicViewType f() {
        return ComicViewType.CONTENT;
    }

    @Override // defpackage.ed0
    public final String g() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = this.d.hashCode() * 31;
        String str = this.e;
        return Integer.hashCode(this.g) + ((this.f.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("ComicPreImageItem(id=", this.d, ", url=", this.e, ", chapterEntity=");
        sbO.append(this.f);
        sbO.append(", index=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}

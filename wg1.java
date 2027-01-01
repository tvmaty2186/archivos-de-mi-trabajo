package defpackage;

import com.crazymaple.reelshort.comic.utils.ComicViewType;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wg1 extends ed0 {
    public final String d;
    public final String e;
    public final BookChapterEntity f;
    public final ArrayList g;

    public wg1(String str, String str2, BookChapterEntity bookChapterEntity, ArrayList arrayList) {
        bookChapterEntity.getClass();
        this.d = str;
        this.e = str2;
        this.f = bookChapterEntity;
        this.g = arrayList;
    }

    @Override // defpackage.ed0
    public final boolean a(ed0 ed0Var) {
        if (!(ed0Var instanceof ag1)) {
            return false;
        }
        ag1 ag1Var = (ag1) ed0Var;
        return this.d.equals(ag1Var.d) && ComicViewType.UNLOCK_PANEL == ComicViewType.CONTENT && Intrinsics.b(ag1Var.e, this.e);
    }

    @Override // defpackage.ed0
    public final boolean b(ed0 ed0Var) {
        return this.d.equals(ed0Var.e()) && ComicViewType.UNLOCK_PANEL == ed0Var.f();
    }

    @Override // defpackage.ed0
    public final Object c(ed0 ed0Var) {
        return null;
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
        if (!(obj instanceof wg1)) {
            return false;
        }
        wg1 wg1Var = (wg1) obj;
        return this.d.equals(wg1Var.d) && Intrinsics.b(this.e, wg1Var.e) && Intrinsics.b(this.f, wg1Var.f) && this.g.equals(wg1Var.g);
    }

    @Override // defpackage.ed0
    public final ComicViewType f() {
        return ComicViewType.UNLOCK_PANEL;
    }

    @Override // defpackage.ed0
    public final String g() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = this.d.hashCode() * 31;
        String str = this.e;
        return this.g.hashCode() + ij6.d(0, (this.f.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("ComicUnlockPanelItem(id=", this.d, ", url=", this.e, ", chapterEntity=");
        sbO.append(this.f);
        sbO.append(", index=0, picList=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}

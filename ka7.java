package defpackage;

import android.text.SpannableStringBuilder;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.adpter.NovelListAdapter$PayloadType;
import com.crazymaple.reelshort.novel.utils.NovelViewType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ka7 extends tf0 {
    public final String b;
    public SpannableStringBuilder c;
    public final BookChapterEntity d;
    public final long e;

    public ka7(String str, SpannableStringBuilder spannableStringBuilder, BookChapterEntity bookChapterEntity, long j) {
        bookChapterEntity.getClass();
        this.b = str;
        this.c = spannableStringBuilder;
        this.d = bookChapterEntity;
        this.e = j;
    }

    @Override // defpackage.tf0
    public final boolean a(tf0 tf0Var) {
        if (!(tf0Var instanceof ka7)) {
            return false;
        }
        ka7 ka7Var = (ka7) tf0Var;
        if (!this.b.equals(ka7Var.b)) {
            return false;
        }
        NovelViewType novelViewType = NovelViewType.UNKNOWN;
        return Intrinsics.b(ka7Var.c, this.c) && this.e == ka7Var.e;
    }

    @Override // defpackage.tf0
    public final boolean b(tf0 tf0Var) {
        return this.b.equals(tf0Var.e()) && NovelViewType.UNLOCK_PANEL == tf0Var.f();
    }

    @Override // defpackage.tf0
    public final NovelListAdapter$PayloadType c(tf0 tf0Var) {
        if (!(tf0Var instanceof ka7)) {
            return null;
        }
        ka7 ka7Var = (ka7) tf0Var;
        if (!this.b.equals(ka7Var.b)) {
            return null;
        }
        if (!Intrinsics.b(this.c, ka7Var.c)) {
            return NovelListAdapter$PayloadType.UPDATE_CONTENT;
        }
        if (this.e != ka7Var.e) {
            return NovelListAdapter$PayloadType.UPDATE_CONTENT;
        }
        return null;
    }

    @Override // defpackage.tf0
    public final String d() {
        return this.d.getChapter_id();
    }

    @Override // defpackage.tf0
    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka7)) {
            return false;
        }
        ka7 ka7Var = (ka7) obj;
        return this.b.equals(ka7Var.b) && Intrinsics.b(this.c, ka7Var.c) && Intrinsics.b(this.d, ka7Var.d) && this.e == ka7Var.e;
    }

    @Override // defpackage.tf0
    public final NovelViewType f() {
        return NovelViewType.UNLOCK_PANEL;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        SpannableStringBuilder spannableStringBuilder = this.c;
        return Long.hashCode(this.e) + ij6.d(0, (this.d.hashCode() + ((iHashCode + (spannableStringBuilder == null ? 0 : spannableStringBuilder.hashCode())) * 31)) * 31, 31);
    }

    public final String toString() {
        return "NovelUnlockPanelItem(id=" + this.b + ", content=" + ((Object) this.c) + ", chapterEntity=" + this.d + ", index=0, contentId=" + this.e + ")";
    }
}

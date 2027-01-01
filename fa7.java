package defpackage;

import android.text.SpannableStringBuilder;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.adpter.NovelListAdapter$PayloadType;
import com.crazymaple.reelshort.novel.utils.NovelViewType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class fa7 extends tf0 {
    public final String b;
    public final boolean c;
    public SpannableStringBuilder d;
    public final BookChapterEntity e;
    public final int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2751h;

    public fa7(String str, boolean z, SpannableStringBuilder spannableStringBuilder, BookChapterEntity bookChapterEntity, int i2, long j) {
        bookChapterEntity.getClass();
        this.b = str;
        this.c = z;
        this.d = spannableStringBuilder;
        this.e = bookChapterEntity;
        this.f = i2;
        this.g = 0;
        this.f2751h = j;
    }

    @Override // defpackage.tf0
    public final boolean a(tf0 tf0Var) {
        if (!(tf0Var instanceof fa7)) {
            return false;
        }
        fa7 fa7Var = (fa7) tf0Var;
        if (!this.b.equals(fa7Var.b)) {
            return false;
        }
        NovelViewType novelViewType = NovelViewType.UNKNOWN;
        return fa7Var.d.equals(this.d) && this.f2751h == fa7Var.f2751h;
    }

    @Override // defpackage.tf0
    public final boolean b(tf0 tf0Var) {
        return this.b.equals(tf0Var.e()) && NovelViewType.CONTENT == tf0Var.f();
    }

    @Override // defpackage.tf0
    public final NovelListAdapter$PayloadType c(tf0 tf0Var) {
        if (!(tf0Var instanceof fa7)) {
            return null;
        }
        fa7 fa7Var = (fa7) tf0Var;
        if (!this.b.equals(fa7Var.b)) {
            return null;
        }
        if (this.f2751h == fa7Var.f2751h && this.d.equals(fa7Var.d)) {
            return null;
        }
        return NovelListAdapter$PayloadType.UPDATE_CONTENT;
    }

    @Override // defpackage.tf0
    public final String d() {
        return this.e.getChapter_id();
    }

    @Override // defpackage.tf0
    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fa7)) {
            return false;
        }
        fa7 fa7Var = (fa7) obj;
        return this.b.equals(fa7Var.b) && this.c == fa7Var.c && this.d.equals(fa7Var.d) && Intrinsics.b(this.e, fa7Var.e) && this.f == fa7Var.f && this.g == fa7Var.g && this.f2751h == fa7Var.f2751h;
    }

    @Override // defpackage.tf0
    public final NovelViewType f() {
        return NovelViewType.CONTENT;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2751h) + ij6.d(this.g, ij6.d(this.f, (this.e.hashCode() + ((this.d.hashCode() + qub.a(this.b.hashCode() * 31, 31, this.c)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        SpannableStringBuilder spannableStringBuilder = this.d;
        int i2 = this.g;
        StringBuilder sb = new StringBuilder("NovelTextItem(id=");
        sb.append(this.b);
        sb.append(", isFirstPage=");
        sb.append(this.c);
        sb.append(", content=");
        sb.append((Object) spannableStringBuilder);
        sb.append(", chapterEntity=");
        sb.append(this.e);
        sb.append(", index=");
        dv9.r(this.f, i2, ", totalCount=", ", contentId=", sb);
        return jl5.g(this.f2751h, ")", sb);
    }
}

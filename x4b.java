package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.player.view.AiPriorityTagLayout;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.ExpandTextView;
import com.newleaf.app.android.victor.view.RoundImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x4b {
    public final View a;
    public final BookMarkView b;
    public final RoundImageView c;
    public final TextView d;
    public final View e;
    public final TextView f;
    public final TextView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExpandTextView f4546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f4547i;
    public final View j;
    public final ConstraintLayout k;
    public final TextView l;
    public final ImageView m;
    public final RecyclerView n;
    public final AiPriorityTagLayout o;
    public final TextView p;

    public x4b(View view, BookMarkView bookMarkView, RoundImageView roundImageView, TextView textView, View view2, TextView textView2, TextView textView3, ExpandTextView expandTextView, TextView textView4, View view3, ConstraintLayout constraintLayout, TextView textView5, ImageView imageView, RecyclerView recyclerView, AiPriorityTagLayout aiPriorityTagLayout, TextView textView6) {
        this.a = view;
        this.b = bookMarkView;
        this.c = roundImageView;
        this.d = textView;
        this.e = view2;
        this.f = textView2;
        this.g = textView3;
        this.f4546h = expandTextView;
        this.f4547i = textView4;
        this.j = view3;
        this.k = constraintLayout;
        this.l = textView5;
        this.m = imageView;
        this.n = recyclerView;
        this.o = aiPriorityTagLayout;
        this.p = textView6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4b)) {
            return false;
        }
        x4b x4bVar = (x4b) obj;
        return Intrinsics.b(this.a, x4bVar.a) && Intrinsics.b(this.b, x4bVar.b) && Intrinsics.b(this.c, x4bVar.c) && Intrinsics.b(this.d, x4bVar.d) && Intrinsics.b(this.e, x4bVar.e) && Intrinsics.b(this.f, x4bVar.f) && Intrinsics.b(this.g, x4bVar.g) && Intrinsics.b(this.f4546h, x4bVar.f4546h) && Intrinsics.b(this.f4547i, x4bVar.f4547i) && Intrinsics.b(this.j, x4bVar.j) && Intrinsics.b(this.k, x4bVar.k) && Intrinsics.b(this.l, x4bVar.l) && Intrinsics.b(this.m, x4bVar.m) && Intrinsics.b(this.n, x4bVar.n) && Intrinsics.b(this.o, x4bVar.o) && Intrinsics.b(this.p, x4bVar.p);
    }

    public final int hashCode() {
        View view = this.a;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        BookMarkView bookMarkView = this.b;
        int iHashCode2 = (iHashCode + (bookMarkView == null ? 0 : bookMarkView.hashCode())) * 31;
        RoundImageView roundImageView = this.c;
        int iHashCode3 = (iHashCode2 + (roundImageView == null ? 0 : roundImageView.hashCode())) * 31;
        TextView textView = this.d;
        int iHashCode4 = (iHashCode3 + (textView == null ? 0 : textView.hashCode())) * 31;
        View view2 = this.e;
        int iHashCode5 = (iHashCode4 + (view2 == null ? 0 : view2.hashCode())) * 31;
        TextView textView2 = this.f;
        int iHashCode6 = (iHashCode5 + (textView2 == null ? 0 : textView2.hashCode())) * 31;
        TextView textView3 = this.g;
        int iHashCode7 = (iHashCode6 + (textView3 == null ? 0 : textView3.hashCode())) * 31;
        ExpandTextView expandTextView = this.f4546h;
        int iHashCode8 = (iHashCode7 + (expandTextView == null ? 0 : expandTextView.hashCode())) * 31;
        TextView textView4 = this.f4547i;
        int iHashCode9 = (iHashCode8 + (textView4 == null ? 0 : textView4.hashCode())) * 31;
        View view3 = this.j;
        int iHashCode10 = (iHashCode9 + (view3 == null ? 0 : view3.hashCode())) * 31;
        ConstraintLayout constraintLayout = this.k;
        int iHashCode11 = (iHashCode10 + (constraintLayout == null ? 0 : constraintLayout.hashCode())) * 31;
        TextView textView5 = this.l;
        int iHashCode12 = (iHashCode11 + (textView5 == null ? 0 : textView5.hashCode())) * 31;
        ImageView imageView = this.m;
        int iHashCode13 = (iHashCode12 + (imageView == null ? 0 : imageView.hashCode())) * 31;
        RecyclerView recyclerView = this.n;
        int iHashCode14 = (iHashCode13 + (recyclerView == null ? 0 : recyclerView.hashCode())) * 31;
        AiPriorityTagLayout aiPriorityTagLayout = this.o;
        int iHashCode15 = (iHashCode14 + (aiPriorityTagLayout == null ? 0 : aiPriorityTagLayout.hashCode())) * 31;
        TextView textView6 = this.p;
        return iHashCode15 + (textView6 != null ? textView6.hashCode() : 0);
    }

    public final String toString() {
        return "DetailViews(llDetails=" + this.a + ", bookMarkView=" + this.b + ", imgDetailsPoster=" + this.c + ", tvTitle=" + this.d + ", llTag=" + this.e + ", tvTag1=" + this.f + ", tvTag2=" + this.g + ", tvDetaileContent=" + this.f4546h + ", tvWatch=" + this.f4547i + ", viewAdMeasurement=" + this.j + ", llTagContainer=" + this.k + ", tvRecommendReason=" + this.l + ", ivRecommendReason=" + this.m + ", rvPlayList=" + this.n + ", aiTagLayout=" + this.o + ", aiBadge=" + this.p + ")";
    }
}

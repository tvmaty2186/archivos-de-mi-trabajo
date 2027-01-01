package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.OnListChangedCallbackImp;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.view.BookMarkView;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class no8 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f3742i;
    public OnListChangedCallbackImp j;
    public final ObservableArrayList k = new ObservableArrayList();
    public we3 l;

    public no8(Context context) {
        this.f3742i = context;
    }

    public final int a(int i2) {
        ObservableArrayList observableArrayList = this.k;
        if (observableArrayList.size() > 0) {
            return i2 % observableArrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        ObservableArrayList observableArrayList = this.k;
        if (observableArrayList.size() < 3) {
            return observableArrayList.size();
        }
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.q
    public final long getItemId(int i2) {
        return super.getItemId(a(i2));
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        c0Var.getClass();
        RecommendBook recommendBook = (RecommendBook) CollectionsKt.R(a(i2), this.k);
        if (recommendBook == null || !(c0Var instanceof mo8)) {
            return;
        }
        gc5 gc5Var = ((mo8) c0Var).c;
        gc5Var.u(4, recommendBook);
        ConstraintLayout constraintLayout = gc5Var.r;
        gc5Var.s.setScaleType(ImageView.ScaleType.CENTER_CROP);
        int i3 = 7;
        if (z69.c || u8b.o(this.f3742i)) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            int i4 = (z69.i() * 3) / 7;
            if (i4 > goa.e(300.0f)) {
                i4 = goa.e(300.0f);
            }
            layoutParams.width = i4;
            layoutParams.height = (int) (((double) i4) * 1.33d);
            constraintLayout.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            layoutParams2.width = goa.e(247.0f);
            layoutParams2.height = goa.e(330.0f);
            constraintLayout.setLayoutParams(layoutParams2);
        }
        goa.n(new lp0(this, i2, i3), c0Var.itemView);
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        Context context = this.f3742i;
        gc5 gc5Var = (gc5) z02.c(LayoutInflater.from(context), R.layout.item_play_exit_recommend_v3, viewGroup, false);
        if (z69.c || u8b.o(context)) {
            ConstraintLayout constraintLayout = gc5Var.r;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            int i3 = (z69.i() * 3) / 7;
            if (i3 > goa.e(300.0f)) {
                i3 = goa.e(300.0f);
            }
            layoutParams.width = i3;
            layoutParams.height = (int) (((double) i3) * 1.33d);
            constraintLayout.setLayoutParams(layoutParams);
        } else {
            ConstraintLayout constraintLayout2 = gc5Var.r;
            ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
            layoutParams2.width = goa.e(247.0f);
            layoutParams2.height = goa.e(330.0f);
            constraintLayout2.setLayoutParams(layoutParams2);
        }
        BookMarkView bookMarkView = gc5Var.q;
        View view = gc5Var.d;
        ViewGroup.LayoutParams layoutParams3 = bookMarkView.getLayoutParams();
        layoutParams3.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams.topMargin = goa.e(4.0f);
        marginLayoutParams.setMarginStart(goa.e(4.0f));
        view.setLayoutDirection(ji1.x() ? 1 : 0);
        return new mo8(gc5Var, view);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewAttachedToWindow(c0 c0Var) {
        c0Var.getClass();
        super.onViewAttachedToWindow(c0Var);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewDetachedFromWindow(c0 c0Var) {
        c0Var.getClass();
        super.onViewDetachedFromWindow(c0Var);
    }
}

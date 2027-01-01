package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class np0 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f3743i = new ObservableArrayList();
    public ue3 j;

    public static Pair b(Context context, View view) {
        Pair pair;
        if (z69.c || u8b.o(context)) {
            int iMin = Math.min((z69.i() * 3) / 7, goa.e(300.0f));
            pair = new Pair(Integer.valueOf(iMin), Integer.valueOf((int) (((double) iMin) * 1.33d)));
        } else {
            pair = new Pair(Integer.valueOf(goa.e(247.0f)), Integer.valueOf(goa.e(330.0f)));
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        }
        layoutParams.width = ((Number) pair.getFirst()).intValue();
        layoutParams.height = ((Number) pair.getSecond()).intValue();
        view.setLayoutParams(layoutParams);
        return pair;
    }

    public final int a(int i2) {
        ObservableArrayList observableArrayList = this.f3743i;
        if (observableArrayList.isEmpty()) {
            return 0;
        }
        return i2 % observableArrayList.size();
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        ObservableArrayList observableArrayList = this.f3743i;
        if (observableArrayList.size() < 3) {
            return observableArrayList.size();
        }
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        int i3;
        mp0 mp0Var = (mp0) c0Var;
        mp0Var.getClass();
        RecommendBook recommendBook = (RecommendBook) CollectionsKt.R(a(i2), this.f3743i);
        if (recommendBook == null) {
            return;
        }
        ConstraintLayout constraintLayout = mp0Var.e;
        AppCompatTextView appCompatTextView = mp0Var.g;
        AppCompatImageView appCompatImageView = mp0Var.f;
        RoundImageView roundImageView = mp0Var.c;
        Context context = mp0Var.itemView.getContext();
        context.getClass();
        Pair pairB = b(context, constraintLayout);
        int i4 = 0;
        if (recommendBook.getBook_type() == 3 || recommendBook.getBook_type() == 4) {
            goa.s(appCompatImageView);
            appCompatImageView.setImageResource(R.drawable.icon_novel_book_cover);
            roundImageView.setRoundRadius(0.0f);
            jr0.E(roundImageView, goa.e(2.0f), goa.e(5.0f), goa.e(17.0f), goa.e(1.0f));
            mp0Var.a(0, 0);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            String share_text = recommendBook.getShare_text();
            if (share_text == null) {
                share_text = "";
            }
            appCompatTextView.setText(share_text);
            i3 = R.drawable.icon_poster_default_novel_exit_recommond;
        } else {
            goa.i(appCompatImageView);
            roundImageView.setRoundRadius(goa.g(8.0f));
            jr0.E(roundImageView, 0, 0, 0, 0);
            mp0Var.a(goa.e(2.0f), goa.e(5.0f));
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            i3 = R.drawable.icon_poster_default;
        }
        mp0Var.d.h(recommendBook.getBook_mark());
        mp0Var.itemView.setAlpha(0.3f);
        goa.n(new lp0(this, i2, i4), mp0Var.itemView);
        Set set = x94.a;
        x94.g(recommendBook.getBook_pic(), mp0Var.c, Integer.valueOf(i3), null, null, pairB, false, false, false, new ImageProcessOptions((Integer) pairB.getFirst(), null, null, 6, null), 4056);
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_exit_recommend_book, viewGroup, false);
        viewInflate.getClass();
        Context context = viewGroup.getContext();
        context.getClass();
        b(context, viewInflate);
        viewInflate.setLayoutDirection(ji1.x() ? 1 : 0);
        return new mp0(viewInflate);
    }
}

package defpackage;

import android.content.Context;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class po8 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ RecommendView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po8(Context context, RecommendView recommendView) {
        super((AppCompatActivity) context, 0, R.layout.item_recommend_layout);
        this.a = recommendView;
        context.getClass();
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, RecommendBook recommendBook) {
        holder.getClass();
        recommendBook.getClass();
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        kd5 kd5Var = (kd5) dataBinding;
        Set set = x94.a;
        String book_pic = recommendBook.getBook_pic();
        RoundImageView roundImageView = kd5Var.r;
        roundImageView.getClass();
        x94.g(book_pic, roundImageView, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(127.0f)), Integer.valueOf(z69.a(169.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(120.0f)), null, null, 6, null), 4056);
        TextView textView = kd5Var.x;
        textView.getClass();
        lb0.a0(textView, recommendBook.getBook_type(), recommendBook.getRead_count(), recommendBook.getScore());
        kd5Var.w.setText(recommendBook.getBook_title());
        kd5Var.u.setText(recommendBook.getSpecial_desc());
        RelativeLayout relativeLayout = kd5Var.t;
        RecommendView recommendView = this.a;
        goa.n(new qv7(17, recommendView, recommendBook), relativeLayout);
        ProgressBar progressBar = kd5Var.s;
        progressBar.setMax(3000);
        progressBar.setProgress(recommendView.getAnimatedValue());
        ou2.b(kd5Var.q, recommendBook.getBook_mark());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder.Holder holder = (QuickMultiTypeViewHolder.Holder) c0Var;
        RecommendBook recommendBook = (RecommendBook) obj;
        holder.getClass();
        recommendBook.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, recommendBook, list);
            return;
        }
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        ProgressBar progressBar = ((kd5) dataBinding).s;
        progressBar.setMax(3000);
        progressBar.setProgress(this.a.getAnimatedValue());
    }
}

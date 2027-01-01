package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.HallWatchHistoryProgress;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fu2 extends b {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu2(int i2, ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_hall_today_update_book_layout, cVar, false);
        this.c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: b */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        boolean z;
        HallBookShelf hallBookShelf;
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        MultiTypeAdapter adapter = getAdapter();
        ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
        if (ho2Var != null && (hallBookShelf = ho2Var.f2944i) != null) {
            z = hallBookShelf.getShowWatchProgress();
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.tv_current_episode);
        textView.setText(ji1.p(R.string.ep_d, Integer.valueOf(hallBookBean.getReadEpisode())));
        textView.setVisibility(z ? 0 : 8);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.tv_total_episode);
        textView2.setText(" / " + ji1.p(R.string.ep_d, Integer.valueOf(hallBookBean.getChapter_count())));
        textView2.setVisibility(z ? 0 : 8);
        float fC = hallBookBean.getChapter_count() > 0 ? jg8.c(hallBookBean.getReadEpisode() / hallBookBean.getChapter_count(), 0.0f, 1.0f) : 0.0f;
        HallWatchHistoryProgress hallWatchHistoryProgress = (HallWatchHistoryProgress) holder.itemView.findViewById(R.id.play_progress);
        hallWatchHistoryProgress.setVisibility(z ? 0 : 8);
        if (z) {
            hallWatchHistoryProgress.setProgress(fC);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ViewGroup.LayoutParams layoutParams = holderOnCreateViewHolder.itemView.findViewById(R.id.iv_book_poster).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.c;
        }
        return holderOnCreateViewHolder;
    }
}

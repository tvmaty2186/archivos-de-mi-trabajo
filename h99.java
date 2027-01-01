package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h99 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ SeeAllActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h99(SeeAllActivity seeAllActivity) {
        super(seeAllActivity, 4, R.layout.item_hall_grid_type_small_layout);
        this.a = seeAllActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        SeeAllActivity seeAllActivity = this.a;
        if (seeAllActivity.I != ((k95) holder.getDataBinding()).r.getWidth() || seeAllActivity.J != ((k95) holder.getDataBinding()).r.getHeight()) {
            RoundImageView roundImageView = ((k95) holder.getDataBinding()).r;
            roundImageView.getClass();
            u8b.a(roundImageView, Integer.valueOf(seeAllActivity.I), Integer.valueOf(seeAllActivity.J));
        }
        int position = getPosition(holder);
        ((k95) holder.getDataBinding()).t.getClass();
        hallBookBean.getBook_title();
        List<String> theme = hallBookBean.getTheme();
        if (theme == null || theme.isEmpty()) {
            TextView textView = ((k95) holder.getDataBinding()).v;
            textView.getClass();
            textView.setVisibility(8);
        } else {
            ((k95) holder.getDataBinding()).v.setText((CharSequence) CollectionsKt.P(hallBookBean.getTheme()));
            TextView textView2 = ((k95) holder.getDataBinding()).v;
            textView2.getClass();
            textView2.setVisibility(0);
            ((k95) holder.getDataBinding()).v.getClass();
            CharSequence text = ((k95) holder.getDataBinding()).v.getText();
            if (text != null) {
                text.toString();
            }
        }
        TextView textView3 = ((k95) holder.getDataBinding()).u;
        textView3.getClass();
        lb0.a0(textView3, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        goa.n(new vb(seeAllActivity, hallBookBean, position, 16), ((k95) holder.getDataBinding()).d);
        if (position == -1) {
            return;
        }
        ExecutorService executorService = od8.a;
        od8.b(PvPage.SeeAll, 0, null, seeAllActivity, new lh1(position, hallBookBean, seeAllActivity, 14), 22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        RoundImageView roundImageView = ((k95) holderOnCreateViewHolder.getDataBinding()).r;
        roundImageView.getClass();
        SeeAllActivity seeAllActivity = this.a;
        u8b.a(roundImageView, Integer.valueOf(seeAllActivity.I), Integer.valueOf(seeAllActivity.J));
        return holderOnCreateViewHolder;
    }
}

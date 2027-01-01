package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.actor.ActorSeriesFragment;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xb extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ ActorSeriesFragment a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(ActorSeriesFragment actorSeriesFragment, ds5 ds5Var) {
        super(ds5Var, 4, R.layout.item_playing_detail_book);
        this.a = actorSeriesFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        int position = getPosition(holder);
        oc5 oc5Var = (oc5) holder.getDataBinding();
        ActorSeriesFragment actorSeriesFragment = this.a;
        Pair pair = actorSeriesFragment.l;
        pair.getClass();
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        RoundImageView roundImageView = oc5Var.r;
        TextView textView = oc5Var.t;
        if (roundImageView.getWidth() != iIntValue || roundImageView.getHeight() != iIntValue2) {
            roundImageView.getClass();
            u8b.a(roundImageView, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        f6c.A(oc5Var.r, hallBookBean.getBook_pic(), numValueOf, numValueOf, null, actorSeriesFragment.l, hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(iIntValue), 5552);
        List<TagBean> tag_list = hallBookBean.getTag_list();
        if (tag_list == null || tag_list.isEmpty()) {
            textView.getClass();
            textView.setVisibility(8);
        } else {
            textView.getClass();
            ((TagBean) CollectionsKt.P(hallBookBean.getTag_list())).getTagName();
            String tagName = ((TagBean) CollectionsKt.P(hallBookBean.getTag_list())).getTagName();
            if (tagName == null) {
                tagName = "";
            }
            textView.setText(tagName);
            textView.setVisibility(0);
        }
        oc5Var.s.getClass();
        hallBookBean.getBook_title();
        TextView textView2 = oc5Var.u;
        textView2.getClass();
        lb0.a0(textView2, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        View view = oc5Var.d;
        view.getClass();
        jr0.L(new vb(actorSeriesFragment, hallBookBean, position, 0), view);
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        int type = book_mark != null ? book_mark.getType() : 0;
        ExecutorService executorService = od8.a;
        od8.b(PvPage.ActorDetail, actorSeriesFragment.k, null, getMLifecycleOwner(), new wb(position, hallBookBean, type, actorSeriesFragment, 0), 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        Pair pair = this.a.l;
        pair.getClass();
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        RoundImageView roundImageView = ((oc5) holderOnCreateViewHolder.getDataBinding()).r;
        roundImageView.getClass();
        u8b.a(roundImageView, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        return holderOnCreateViewHolder;
    }
}

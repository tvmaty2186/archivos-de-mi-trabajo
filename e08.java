package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e08 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ f08 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e08(f08 f08Var, PlayingDetailFragment playingDetailFragment) {
        super(playingDetailFragment, 4, R.layout.item_playing_detail_book);
        this.a = f08Var;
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
        f08 f08Var = this.a;
        f08.a(f08Var);
        Pair pair = f08Var.c;
        pair.getClass();
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        RoundImageView roundImageView = oc5Var.r;
        TextView textView = oc5Var.t;
        if (iIntValue != roundImageView.getWidth() || iIntValue2 != roundImageView.getHeight()) {
            roundImageView.getClass();
            u8b.a(roundImageView, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        f6c.A(oc5Var.r, hallBookBean.getBook_pic(), numValueOf, numValueOf, null, f08Var.c, hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(iIntValue), 5552);
        List<TagBean> tag_list = hallBookBean.getTag_list();
        if (tag_list == null || tag_list.isEmpty()) {
            textView.getClass();
            textView.setVisibility(8);
        } else {
            textView.getClass();
            ((TagBean) CollectionsKt.P(hallBookBean.getTag_list())).getTagName();
            textView.setText(((TagBean) CollectionsKt.P(hallBookBean.getTag_list())).getTagName());
            textView.setVisibility(0);
        }
        oc5Var.s.getClass();
        hallBookBean.getBook_title();
        TextView textView2 = oc5Var.u;
        textView2.getClass();
        lb0.a0(textView2, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        goa.n(new qb(f08Var, position, hallBookBean, this, 10), oc5Var.d);
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        int type = book_mark != null ? book_mark.getType() : 0;
        k kVar = f08Var.b;
        int i2 = kVar.o;
        int i3 = kVar.p + 1;
        PvPage pvPage = PvPage.BookDetail;
        pvPage.setSceneName(kVar.l());
        ExecutorService executorService = od8.a;
        od8.b(pvPage, 0, null, getMLifecycleOwner(), new vp2(position, hallBookBean, type, i2, i3, f08Var), 22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        f08 f08Var = this.a;
        f08.a(f08Var);
        Pair pair = f08Var.c;
        pair.getClass();
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        RoundImageView roundImageView = ((oc5) holderOnCreateViewHolder.getDataBinding()).r;
        roundImageView.getClass();
        u8b.a(roundImageView, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        return holderOnCreateViewHolder;
    }
}

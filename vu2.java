package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.b;
import com.newleaf.app.android.victor.hall.discover.e;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vu2 extends b {
    public final /* synthetic */ yu2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu2(yu2 yu2Var, ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.item_hall_trailer_type_layout, cVar, false);
        this.c = yu2Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        o95 o95Var = (o95) dataBinding;
        TextView textView = o95Var.v;
        String trailer_bookshelf_color = hallBookBean.getTrailer_bookshelf_color();
        int i2 = 0;
        if (trailer_bookshelf_color == null) {
            trailer_bookshelf_color = "2E2E2E";
        } else if (StringsKt.M(trailer_bookshelf_color, SubSlotAdStatusManager.SPLIT_S, false)) {
            trailer_bookshelf_color = d.u(trailer_bookshelf_color, SubSlotAdStatusManager.SPLIT_S, "", false);
        }
        o95Var.x.setBackground(new cia(new int[]{iw6.O("#00".concat(trailer_bookshelf_color)), iw6.O(SubSlotAdStatusManager.SPLIT_S.concat(trailer_bookshelf_color)), iw6.O(SubSlotAdStatusManager.SPLIT_S.concat(trailer_bookshelf_color))}));
        if (xxa.a.T()) {
            String online_at_timeline_text = hallBookBean.getOnline_at_timeline_text();
            if (online_at_timeline_text == null || online_at_timeline_text.length() == 0) {
                textView.setText(ji1.o(R.string.coming_soon));
            } else {
                textView.setText(online_at_timeline_text);
            }
        } else {
            textView.getClass();
            w34.r(textView);
            if (hallBookBean.getOnline_at() > 0) {
                textView.setText(mq5.i0(hallBookBean.getOnline_at() * 1000, "MMM d"));
            } else {
                textView.setText(ji1.o(R.string.coming_soon));
            }
        }
        int iC = yu2.c(hallBookBean);
        yu2 yu2Var = this.c;
        yu2Var.f(o95Var, iC);
        goa.n(new e(yu2Var, hallBookBean, o95Var, i2), o95Var.r);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        int i2 = o95.z;
        o95 o95Var = (o95) z02.c(layoutInflater, R.layout.item_hall_trailer_type_layout, viewGroup, false);
        o95Var.getClass();
        o95Var.s(getMLifecycleOwner());
        return new QuickMultiTypeViewHolder.Holder(o95Var);
    }
}

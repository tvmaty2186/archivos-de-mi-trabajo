package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nn3 extends QuickMultiTypeViewHolder2 {
    public final Function2 a;
    public final ya b;
    public final Function2 c;

    public nn3(FilterTagBookActivity filterTagBookActivity, Function2 function2, ya yaVar, Function2 function3) {
        super(filterTagBookActivity, 0, R.layout.item_filter_tag_book_v2_layout);
        this.a = function2;
        this.b = yaVar;
        this.c = function3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        w85 w85Var = (w85) holder.getDataBinding();
        TextView textView = w85Var.s;
        ImageView imageView = w85Var.r;
        View view = w85Var.d;
        String book_title = hallBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        w85Var.u.setText(view.getContext().getString(R.string.ep_d, Integer.valueOf(hallBookBean.getChapter_count())));
        TextView textView2 = w85Var.t;
        String special_desc = hallBookBean.getSpecial_desc();
        textView2.setText(special_desc != null ? special_desc : "");
        imageView.setImageResource(hallBookBean.getIs_collect() == 1 ? R.drawable.ic_series_secondary_collect_v2 : R.drawable.ic_series_secondary_collect_empty_v2);
        imageView.setContentDescription(view.getContext().getString(hallBookBean.getIs_collect() == 1 ? R.string.description_un_collect : R.string.description_collect));
        f6c.A(w85Var.q, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, Float.valueOf(8.0f), new Pair(Integer.valueOf(z69.a(96.0f)), Integer.valueOf(z69.a(128.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(96.0f)), 5544);
        goa.n(new we(this, 25, hallBookBean, w85Var), imageView);
        goa.n(new we(this, 26, hallBookBean, holder), view);
        this.c.invoke(hallBookBean, Integer.valueOf(getPosition(holder)));
    }
}

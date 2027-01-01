package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mn3 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ FilterTagBookActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn3(FilterTagBookActivity filterTagBookActivity) {
        super(filterTagBookActivity, 0, R.layout.item_filter_tag_book_layout);
        this.a = filterTagBookActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        int position = getPosition(holder);
        v85 v85Var = (v85) holder.getDataBinding();
        int i2 = FilterTagBookActivity.H;
        RoundImageView roundImageView = v85Var.r;
        ImageView imageView = v85Var.q;
        TextView textView = v85Var.u;
        f6c.A(roundImageView, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(90.0f)), 5624);
        v85Var.s.setText(hallBookBean.getBook_title());
        hallBookBean.getBook_title();
        TextView textView2 = v85Var.t;
        Locale locale = Locale.ENGLISH;
        String strO = ji1.o(R.string.ep_d);
        strO.getClass();
        textView2.setText(String.format(locale, strO, Arrays.copyOf(new Object[]{Integer.valueOf(hallBookBean.getChapter_count())}, 1)));
        CharSequence text = textView2.getText();
        if (text != null) {
            text.toString();
        }
        textView.setText(hallBookBean.getSpecial_desc());
        hallBookBean.getSpecial_desc();
        imageView.getClass();
        lb0.X(imageView, hallBookBean.getIs_collect() == 1);
        FilterTagBookActivity filterTagBookActivity = this.a;
        goa.n(new we(filterTagBookActivity, 24, hallBookBean, v85Var), imageView);
        goa.n(new vb(filterTagBookActivity, hallBookBean, position, 5), v85Var.d);
        filterTagBookActivity.L(hallBookBean, position);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }
}

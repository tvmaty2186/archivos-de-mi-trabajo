package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.a;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class go2 extends a {
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, xd4 xd4Var) {
        holder.getClass();
        xd4Var.getClass();
        b(holder, xd4Var);
        w7b dataBinding = holder.getDataBinding();
        x75 x75Var = dataBinding instanceof x75 ? (x75) dataBinding : null;
        if (x75Var != null) {
            HallBookBean hallBookBean = xd4Var.b;
            f6c.A(x75Var.r, hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(108.0f)), Integer.valueOf(z69.a(144.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(108.0f)), 5560);
            TextView textView = x75Var.t;
            String book_title = hallBookBean.getBook_title();
            if (book_title == null) {
                book_title = "";
            }
            textView.setText(book_title);
            TextView textView2 = x75Var.v;
            String special_desc = hallBookBean.getSpecial_desc();
            textView2.setText(special_desc != null ? special_desc : "");
            TextView textView3 = x75Var.u;
            textView3.getClass();
            lb0.a0(textView3, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
            TextView textView4 = x75Var.w;
            textView4.getClass();
            List<String> theme = hallBookBean.getTheme();
            w34.M(textView4, theme != null ? (String) CollectionsKt.R(0, theme) : null);
            ou2.b(x75Var.q, hallBookBean.getBook_mark());
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = holderOnCreateViewHolder.getDataBinding().d;
        view.getClass();
        u8b.t(view);
        return holderOnCreateViewHolder;
    }
}

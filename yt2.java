package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.d;
import com.newleaf.app.android.victor.view.SimpleStrokeTextView;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yt2 extends QuickMultiTypeViewHolderNoBinding {
    public d a;
    public final /* synthetic */ zt2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt2(zt2 zt2Var, d dVar, ds5 ds5Var) {
        super(ds5Var, R.layout.item_discover_staggered_grid_ranking_child_layout);
        dVar.getClass();
        this.b = zt2Var;
        this.a = dVar;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, HallBookBean hallBookBean) {
        baseRecyclerViewRootViewHolder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, hallBookBean);
        zt2 zt2Var = this.b;
        c cVar = zt2Var.a;
        int i2 = cVar.n;
        String strS = cVar.s();
        ((TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_hot)).setText(zt2Var.b.format(hallBookBean.getScore() < -1 ? 9999999999L : hallBookBean.getScore()));
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_book_name);
        String book_title = hallBookBean.getBook_title();
        Lazy lazy = qy9.a;
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        f6c.A((ImageView) baseRecyclerViewRootViewHolder.view(R.id.img_poster), hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(45.0f)), Integer.valueOf(z69.a(60.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(45.0f)), 5304);
        int position = getPosition(baseRecyclerViewRootViewHolder);
        SimpleStrokeTextView simpleStrokeTextView = (SimpleStrokeTextView) baseRecyclerViewRootViewHolder.view(R.id.tv_ranking);
        simpleStrokeTextView.setText(String.valueOf(position + 1));
        if (position == 0) {
            simpleStrokeTextView.b(new String[]{"#FFEAC1", "#FFB629"});
        } else if (position == 1) {
            simpleStrokeTextView.b(new String[]{"#FFFFFF", "#99ADC4"});
        } else if (position != 2) {
            simpleStrokeTextView.b(new String[]{"#141414", "#B2FFFFFF"});
        } else {
            simpleStrokeTextView.b(new String[]{"#FFFFFF", "#BB8F67"});
        }
        goa.n(new vs2(this, zt2Var, hallBookBean, i2, strS, baseRecyclerViewRootViewHolder), baseRecyclerViewRootViewHolder.itemView);
    }
}

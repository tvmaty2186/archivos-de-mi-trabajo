package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ro8 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ so8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro8(so8 so8Var) {
        super(null, 0, R.layout.item_vip_recommend_book_layout);
        this.a = so8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HallBookBean hallBookBean) {
        holder.getClass();
        hallBookBean.getClass();
        super.onBindViewHolder(holder, hallBookBean);
        int position = getPosition(holder);
        Set set = x94.a;
        String book_pic = hallBookBean.getBook_pic();
        RoundImageView roundImageView = ((gg5) holder.getDataBinding()).r;
        roundImageView.getClass();
        x94.g(book_pic, roundImageView, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(111.0f)), Integer.valueOf(z69.a(148.0f))), false, false, hallBookBean.needLoadImageForARGB8888(), new ImageProcessOptions(Integer.valueOf(goa.e(111.0f)), null, null, 6, null), 3032);
        ((gg5) holder.getDataBinding()).s.setText(hallBookBean.getBook_title());
        ((gg5) holder.getDataBinding()).s.getClass();
        hallBookBean.getBook_title();
        ((gg5) holder.getDataBinding()).q.h(hallBookBean.getBook_mark());
        View view = ((gg5) holder.getDataBinding()).d;
        so8 so8Var = this.a;
        goa.n(new vb(so8Var, position, hallBookBean, 14), view);
        ExecutorService executorService = od8.a;
        od8.b(PvPage.MyVip, 0, null, getMLifecycleOwner(), new lh1(position, hallBookBean, so8Var, 12), 22);
    }
}

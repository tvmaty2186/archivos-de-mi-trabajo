package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.BookDetailActorBean;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hp0 extends QuickMultiTypeViewHolder {
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, BookDetailActorBean bookDetailActorBean) {
        holder.getClass();
        bookDetailActorBean.getClass();
        super.onBindViewHolder(holder, bookDetailActorBean);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        r65 r65Var = (r65) dataBinding;
        Set set = x94.a;
        String head_pic = bookDetailActorBean.getHead_pic();
        RoundImageView roundImageView = r65Var.q;
        roundImageView.getClass();
        x94.m(head_pic, roundImageView, z69.a(6.0f), Integer.valueOf(R.drawable.icon_poster_default_big), null, null, null, new Pair(Integer.valueOf(z69.a(75.0f)), Integer.valueOf(z69.a(100.0f))), false, false, false, null, 15984);
        r65Var.r.setText(bookDetailActorBean.getName());
    }
}

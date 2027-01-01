package defpackage;

import android.widget.ImageView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qm5 extends QuickMultiTypeViewHolder {
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, String str) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_ko_tag_default);
        holder.getClass();
        str.getClass();
        super.onBindViewHolder(holder, str);
        w7b dataBinding = holder.getDataBinding();
        u95 u95Var = dataBinding instanceof u95 ? (u95) dataBinding : null;
        if (u95Var != null) {
            ImageView imageView = u95Var.q;
            if (str.length() == 0) {
                Set set = x94.a;
                imageView.getClass();
                x94.l(numValueOf, imageView, z69.a(2.0f), numValueOf, null, 4080);
            } else {
                Set set2 = x94.a;
                imageView.getClass();
                x94.m(str, imageView, z69.a(2.0f), numValueOf, null, null, null, null, false, false, false, null, 16368);
            }
        }
    }
}

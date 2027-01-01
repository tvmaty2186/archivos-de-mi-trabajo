package defpackage;

import android.view.ViewGroup;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.a;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bo2 extends a {
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, vd4 vd4Var) {
        holder.getClass();
        vd4Var.getClass();
        HallBookBean hallBookBean = vd4Var.b;
        b(holder, vd4Var);
        try {
            Lazy lazy = hf4.a;
            int i2 = 3;
            try {
                int i3 = z69.i() / (z69.a(109.0f) + z69.a(8.0f));
                if (i3 > 4) {
                    i3 = 4;
                }
                if (i3 >= 3) {
                    i2 = i3;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            int i4 = (z69.i() - ((z69.a(16.0f) * 2) + (z69.a(8.0f) * (i2 - 1)))) / i2;
            w7b dataBinding = holder.getDataBinding();
            dataBinding.getClass();
            w75 w75Var = (w75) dataBinding;
            RoundImageView roundImageView = w75Var.r;
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.height = (i4 * 145) / 109;
            roundImageView.setLayoutParams(layoutParams);
            Set set = x94.a;
            String book_pic = hallBookBean.getBook_pic();
            roundImageView.getClass();
            x94.g(book_pic, roundImageView, Integer.valueOf(R.drawable.icon_poster_default), null, null, null, false, true, hallBookBean.needLoadImageForARGB8888(), new ImageProcessOptions(Integer.valueOf(i4), null, null, 6, null), 2552);
            ou2.b(w75Var.q, hallBookBean.getBook_mark());
            w75Var.t.setText(hallBookBean.getBook_title());
            TextView textView = w75Var.u;
            textView.getClass();
            lb0.a0(textView, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

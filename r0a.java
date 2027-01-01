package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.InterestDetail;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r0a extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, InterestDetail interestDetail) {
        holder.getClass();
        interestDetail.getClass();
        TextView textView = ((le5) holder.getDataBinding()).s;
        String name = interestDetail.getName();
        if (name == null) {
            name = "";
        }
        textView.setText(name);
        Set set = x94.a;
        String img = interestDetail.getImg();
        String str = img == null ? "" : img;
        ImageView imageView = ((le5) holder.getDataBinding()).q;
        imageView.getClass();
        x94.g(str, imageView, Integer.valueOf(R.drawable.icon_defualt_benefits), null, null, null, false, false, false, null, 8184);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }
}

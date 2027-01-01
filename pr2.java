package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.discover.widget.DiscoverFlowTagLayout;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pr2 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, DiscoverCategoryInfo discoverCategoryInfo) {
        holder.getClass();
        discoverCategoryInfo.getClass();
        y75 y75Var = (y75) holder.getDataBinding();
        y75Var.u.setText(discoverCategoryInfo.getCategoryName());
        DiscoverFlowTagLayout discoverFlowTagLayout = y75Var.s;
        discoverFlowTagLayout.setTagList(discoverCategoryInfo.getList());
        goa.n(new gr1(9, discoverCategoryInfo, y75Var), y75Var.r);
        discoverFlowTagLayout.post(new qo2(y75Var, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) obj;
        holder.getClass();
        discoverCategoryInfo.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, discoverCategoryInfo, list);
            return;
        }
        DiscoverFlowTagLayout discoverFlowTagLayout = ((y75) holder.getDataBinding()).s;
        discoverFlowTagLayout.getClass();
        try {
            int childCount = discoverFlowTagLayout.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = discoverFlowTagLayout.getChildAt(i2);
                if (childAt instanceof TextView) {
                    DiscoverFlowTagLayout.a((TextView) childAt, i2 == 0);
                }
                i2++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (DiscoverCategoryInfo) obj);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (DiscoverCategoryInfo) obj);
    }
}

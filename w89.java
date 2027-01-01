package defpackage;

import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class w89 extends QuickMultiTypeViewHolder2 {
    public final Function1 a;

    public w89(SearchActivity searchActivity, int i2, a aVar) {
        super(searchActivity, 4, i2);
        this.a = aVar;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        holder.getClass();
        super.onBindViewHolder(holder, obj);
        Function1 function1 = this.a;
        if (function1 != null) {
            goa.n(new qv7(25, function1, obj), holder.itemView);
        }
    }
}

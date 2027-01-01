package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.library.activity.HistoryViewAllActivity;
import com.newleaf.app.android.victor.manager.o;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class hu2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseRecyclerViewRootViewHolder b;

    public /* synthetic */ hu2(lu2 lu2Var, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder) {
        this.a = 0;
        this.b = baseRecyclerViewRootViewHolder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = this.b;
        switch (i2) {
            case 0:
                return lu2.b(baseRecyclerViewRootViewHolder);
            case 1:
                Context context = baseRecyclerViewRootViewHolder.itemView.getContext();
                context.getClass();
                ql4.D(context, "discover", null, null, null, null, null, 0, "discover_banner", null, 1532);
                c cVar = lt8.a;
                Lazy lazy = o.a;
                cVar.j1("appEntry_click", "discover_banner", o.d());
                return Unit.a;
            default:
                int i3 = HistoryViewAllActivity.F;
                Context context2 = baseRecyclerViewRootViewHolder.itemView.getContext();
                context2.getClass();
                ju1.F(context2, "discover");
                return Unit.a;
        }
    }

    public /* synthetic */ hu2(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, int i2) {
        this.a = i2;
        this.b = baseRecyclerViewRootViewHolder;
    }
}

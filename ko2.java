package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ko2 implements Function0 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ BaseRecyclerViewRootViewHolder b;
    public final /* synthetic */ ff4 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ HallBookBean f;
    public final /* synthetic */ String g;

    public /* synthetic */ ko2(fo2 fo2Var, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ff4 ff4Var, int i2, int i3, String str, HallBookBean hallBookBean) {
        this.b = baseRecyclerViewRootViewHolder;
        this.c = ff4Var;
        this.d = i2;
        this.e = i3;
        this.g = str;
        this.f = hallBookBean;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        HallBookBean hallBookBean = this.f;
        ff4 ff4Var = this.c;
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder = this.b;
        switch (i2) {
            case 0:
                Context context = baseRecyclerViewRootViewHolder.itemView.getContext();
                context.getClass();
                int i3 = ff4Var.d + 1;
                int i4 = ff4Var.a + 1;
                int i5 = this.e;
                String strValueOf = String.valueOf(i5);
                int i6 = this.d;
                String strL = ji1.l(strValueOf, "-1", "-1", i3, "-1", false, i6, i4);
                c cVar = lt8.a;
                String book_id = hallBookBean.getBook_id();
                String t_book_id = hallBookBean.getT_book_id();
                boolean z = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                Integer numValueOf = book_mark != null ? Integer.valueOf(book_mark.getType()) : null;
                String report = hallBookBean.getReport();
                int i7 = ff4Var.l;
                String str = this.g;
                c.j(cVar, "discover", book_id, null, "main_scene", i6, 0, t_book_id, null, strL, z, numValueOf, report, null, null, i7, i5, str, 12420);
                a.f(context, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "discover", false, i6, strL, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, ff4Var.l, i5, str, null, null, null, null, false, true, 266582104);
                break;
            default:
                Context context2 = baseRecyclerViewRootViewHolder.itemView.getContext();
                context2.getClass();
                int i8 = ff4Var.d + 1;
                int i9 = ff4Var.a + 1;
                int i10 = this.e;
                String strValueOf2 = String.valueOf(i10);
                int i11 = this.d;
                String strL2 = ji1.l(strValueOf2, "-1", "-1", i8, "-1", false, i11, i9);
                c cVar2 = lt8.a;
                String book_id2 = hallBookBean.getBook_id();
                String t_book_id2 = hallBookBean.getT_book_id();
                boolean z2 = hallBookBean.getBook_type() == 2;
                BookMarkInfo book_mark2 = hallBookBean.getBook_mark();
                Integer numValueOf2 = book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null;
                String report2 = hallBookBean.getReport();
                int i12 = ff4Var.l;
                String str2 = this.g;
                c.j(cVar2, "discover", book_id2, null, "main_scene", i11, 0, t_book_id2, null, strL2, z2, numValueOf2, report2, null, null, i12, i10, str2, 12420);
                a.f(context2, hallBookBean.getBook_id(), hallBookBean.getBook_type(), "", null, "discover", false, i11, strL2, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, ff4Var.l, i10, str2, null, null, null, null, false, true, 266582104);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ko2(wp2 wp2Var, BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ff4 ff4Var, int i2, int i3, HallBookBean hallBookBean, String str) {
        this.b = baseRecyclerViewRootViewHolder;
        this.c = ff4Var;
        this.d = i2;
        this.e = i3;
        this.f = hallBookBean;
        this.g = str;
    }
}

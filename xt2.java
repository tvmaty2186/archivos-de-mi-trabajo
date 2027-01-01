package defpackage;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.d;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.hall.series.c;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xt2 implements Function1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;

    public /* synthetic */ xt2(int i2, String str, int i3, SeriesBookFragment seriesBookFragment, String str2) {
        this.b = i2;
        this.c = str;
        this.d = i3;
        this.e = seriesBookFragment;
        this.f = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Serializable serializable = this.f;
        Object obj2 = this.e;
        int i3 = this.d;
        String str = this.c;
        int i4 = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj2;
                HallBookBean hallBookBean = (HallBookBean) serializable;
                pd8 pd8Var = (pd8) obj;
                int i5 = dVar.a;
                HallBookBean hallBookBean2 = dVar.b;
                pd8Var.a = Integer.valueOf(i5 + 1);
                pd8Var.b = hallBookBean.getBook_id();
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : 0;
                pd8Var.d = Integer.valueOf(dVar.c);
                pd8Var.e = Integer.valueOf(dVar.d + 1);
                pd8Var.g = Integer.valueOf(dVar.l);
                pd8Var.f = Integer.valueOf(i4);
                pd8Var.f3873h = str;
                pd8Var.l = hallBookBean.getReport();
                pd8Var.p = Integer.valueOf(i3 + 1);
                pd8Var.m = y02.i(hallBookBean.getScore(), "1:");
                String title = hallBookBean2.getTitle();
                if (title == null) {
                    title = "";
                }
                pd8Var.f3874i = title;
                int ranking_period = hallBookBean2.getRanking_period();
                if (ranking_period == null) {
                    ranking_period = -1;
                }
                pd8Var.j = ranking_period;
                break;
            default:
                SeriesBookFragment seriesBookFragment = (SeriesBookFragment) obj2;
                String str2 = (String) serializable;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = js1.f(pd8Var2, i4, 1);
                pd8Var2.b = str;
                pd8Var2.c = 0;
                pd8Var2.d = Integer.valueOf(i3);
                pd8Var2.e = Integer.valueOf(((c) seriesBookFragment.l()).l + 1);
                pd8Var2.f = Integer.valueOf(((c) seriesBookFragment.l()).m);
                if (seriesBookFragment.z()) {
                    pd8Var2.f3873h = ((c) seriesBookFragment.l()).n;
                    pd8Var2.t = 1;
                }
                pd8Var2.k = -1;
                pd8Var2.l = str2;
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xt2(d dVar, HallBookBean hallBookBean, int i2, String str, int i3) {
        this.e = dVar;
        this.f = hallBookBean;
        this.b = i2;
        this.c = str;
        this.d = i3;
    }
}

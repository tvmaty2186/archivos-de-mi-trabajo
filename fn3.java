package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.ranking.b;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fn3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ HallBookBean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ FilterRankingBookFragment f;
    public final /* synthetic */ ArrayList g;

    public fn3(int i2, HallBookBean hallBookBean, int i3, int i4, int i5, FilterRankingBookFragment filterRankingBookFragment, ArrayList arrayList) {
        this.a = i2;
        this.b = hallBookBean;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = filterRankingBookFragment;
        this.g = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        pd8 pd8Var = (pd8) obj;
        pd8Var.getClass();
        pd8Var.a = Integer.valueOf(this.a + 1);
        HallBookBean hallBookBean = this.b;
        pd8Var.b = hallBookBean.getBook_id();
        pd8Var.c = Integer.valueOf(this.c);
        pd8Var.d = Integer.valueOf(this.d);
        pd8Var.e = Integer.valueOf(this.e);
        FilterRankingBookFragment filterRankingBookFragment = this.f;
        pd8Var.f = Integer.valueOf(((b) filterRankingBookFragment.l()).q);
        pd8Var.k = Integer.valueOf(((b) filterRankingBookFragment.l()).p);
        pd8Var.f3874i = ((b) filterRankingBookFragment.l()).t;
        pd8Var.j = Integer.valueOf(((b) filterRankingBookFragment.l()).s);
        pd8Var.m = y02.i(hallBookBean.getScore(), "1:");
        pd8Var.l = hallBookBean.getReport();
        pd8Var.q = this.g;
        return Unit.a;
    }
}

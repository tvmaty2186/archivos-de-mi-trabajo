package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class np2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ HallBookBean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ DiscoverFilterRankingBookFragment f3745i;
    public final /* synthetic */ ArrayList j;

    public np2(int i2, HallBookBean hallBookBean, int i3, int i4, int i5, int i6, String str, int i7, DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment, ArrayList arrayList) {
        this.a = i2;
        this.b = hallBookBean;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = str;
        this.f3744h = i7;
        this.f3745i = discoverFilterRankingBookFragment;
        this.j = arrayList;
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
        pd8Var.f = Integer.valueOf(this.f);
        pd8Var.f3873h = this.g;
        pd8Var.g = Integer.valueOf(this.f3744h);
        DiscoverFilterRankingBookFragment discoverFilterRankingBookFragment = this.f3745i;
        pd8Var.f3874i = ((d) discoverFilterRankingBookFragment.l()).y;
        pd8Var.j = Integer.valueOf(((d) discoverFilterRankingBookFragment.l()).x);
        pd8Var.m = y02.i(hallBookBean.getScore(), "1:");
        pd8Var.l = hallBookBean.getReport();
        pd8Var.q = this.j;
        return Unit.a;
    }
}

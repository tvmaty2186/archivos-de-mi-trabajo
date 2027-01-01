package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.d;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.player.bean.Cast;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class iq2 implements Function1 {
    public final /* synthetic */ int a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ iq2(int i2, HallBookBean hallBookBean, int i3, int i4, u08 u08Var, q08 q08Var) {
        this.b = i2;
        this.f = hallBookBean;
        this.c = i3;
        this.e = i4;
        this.d = u08Var;
        this.g = q08Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.g;
        Object obj3 = this.d;
        int i3 = this.e;
        int i4 = this.c;
        Object obj4 = this.f;
        int i5 = this.b;
        switch (i2) {
            case 0:
                gf4 gf4Var = (gf4) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                pd8 pd8Var = (pd8) obj;
                pd8Var.a = Integer.valueOf(gf4Var.a + 1);
                HallBookBean hallBookBean = gf4Var.b;
                pd8Var.b = hallBookBean.getBook_id();
                pd8Var.c = Integer.valueOf(i5);
                pd8Var.d = Integer.valueOf(gf4Var.c);
                pd8Var.e = Integer.valueOf(i4);
                pd8Var.g = Integer.valueOf(gf4Var.l);
                pd8Var.f = Integer.valueOf(i3);
                pd8Var.f3873h = (String) obj3;
                pd8Var.l = hallBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                if (arrayList != null && (!arrayList.isEmpty())) {
                    pd8Var.q = arrayList;
                }
                break;
            case 1:
                d dVar = (d) obj4;
                HallBookBean hallBookBean2 = (HallBookBean) obj2;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = Integer.valueOf(dVar.a + 1);
                pd8Var2.b = hallBookBean2.getBook_id();
                pd8Var2.c = Integer.valueOf(i5);
                pd8Var2.d = Integer.valueOf(dVar.c);
                pd8Var2.e = Integer.valueOf(dVar.d + 1);
                pd8Var2.g = Integer.valueOf(dVar.l);
                pd8Var2.f = Integer.valueOf(i4);
                pd8Var2.f3873h = (String) obj3;
                pd8Var2.l = hallBookBean2.getReport();
                pd8Var2.p = Integer.valueOf(i3 + 1);
                pd8Var2.m = y02.i(hallBookBean2.getScore(), "1:");
                HallBookBean hallBookBean3 = dVar.b;
                String title = hallBookBean3.getTitle();
                pd8Var2.f3874i = title != null ? title : "";
                int ranking_period = hallBookBean3.getRanking_period();
                if (ranking_period == null) {
                    ranking_period = -1;
                }
                pd8Var2.j = ranking_period;
                break;
            default:
                HallBookBean hallBookBean4 = (HallBookBean) obj4;
                q08 q08Var = (q08) obj2;
                pd8 pd8Var3 = (pd8) obj;
                pd8Var3.a = js1.f(pd8Var3, i5, 1);
                pd8Var3.b = hallBookBean4.getBook_id();
                pd8Var3.c = Integer.valueOf(i4);
                pd8Var3.d = Integer.valueOf(i3);
                pd8Var3.e = 1;
                g gVar = ((u08) obj3).b;
                pd8Var3.f = Integer.valueOf(gVar.m);
                pd8Var3.k = Integer.valueOf(gVar.j);
                pd8Var3.l = hallBookBean4.getReport();
                pd8Var3.m = xxa.a.m0() ? y02.i(hallBookBean4.getScore(), "1:") : y02.i(hallBookBean4.getRead_count(), "2:");
                ArrayList arrayList2 = new ArrayList();
                List<TagBean> tag_list = hallBookBean4.getTag_list();
                if (tag_list != null) {
                    Iterator<T> it = tag_list.iterator();
                    while (it.hasNext()) {
                        String tagId = ((TagBean) it.next()).getTagId();
                        if (tagId == null) {
                            tagId = "";
                        }
                        arrayList2.add(tagId);
                    }
                }
                pd8Var3.q = arrayList2;
                Cast cast = q08Var.f3923i;
                if (cast != null) {
                    pd8Var3.r = cast.getActor_id();
                    pd8Var3.s = cast.getActor_name();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ iq2(gf4 gf4Var, int i2, int i3, int i4, String str, ArrayList arrayList) {
        this.f = gf4Var;
        this.b = i2;
        this.c = i3;
        this.e = i4;
        this.d = str;
        this.g = arrayList;
    }

    public /* synthetic */ iq2(d dVar, HallBookBean hallBookBean, int i2, int i3, String str, int i4) {
        this.f = dVar;
        this.g = hallBookBean;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = i4;
    }
}

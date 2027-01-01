package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vp2 implements Function1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vp2(int i2, HallBookBean hallBookBean, int i3, int i4, int i5, f08 f08Var) {
        this.b = i2;
        this.f = hallBookBean;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.g = f08Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.g;
        int i3 = this.e;
        int i4 = this.d;
        int i5 = this.c;
        Object obj3 = this.f;
        int i6 = this.b;
        switch (i2) {
            case 0:
                ff4 ff4Var = (ff4) obj3;
                pd8 pd8Var = (pd8) obj;
                pd8Var.getClass();
                pd8Var.a = Integer.valueOf(ff4Var.a + 1);
                HallBookBean hallBookBean = ff4Var.b;
                pd8Var.b = hallBookBean.getBook_id();
                pd8Var.c = Integer.valueOf(i6);
                pd8Var.d = Integer.valueOf(i5);
                pd8Var.e = Integer.valueOf(i4);
                pd8Var.g = Integer.valueOf(ff4Var.l);
                pd8Var.f = Integer.valueOf(i3);
                pd8Var.f3873h = (String) obj2;
                pd8Var.l = hallBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                break;
            default:
                HallBookBean hallBookBean2 = (HallBookBean) obj3;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = js1.f(pd8Var2, i6, 1);
                pd8Var2.b = hallBookBean2.getBook_id();
                pd8Var2.c = Integer.valueOf(i5);
                pd8Var2.d = Integer.valueOf(i4);
                pd8Var2.e = Integer.valueOf(i3);
                pd8Var2.f = Integer.valueOf(((f08) obj2).b.r);
                pd8Var2.l = hallBookBean2.getReport();
                pd8Var2.m = xxa.a.m0() ? y02.i(hallBookBean2.getScore(), "1:") : y02.i(hallBookBean2.getRead_count(), "2:");
                ArrayList arrayList = new ArrayList();
                List<TagBean> tag_list = hallBookBean2.getTag_list();
                if (tag_list != null) {
                    Iterator<T> it = tag_list.iterator();
                    while (it.hasNext()) {
                        String tagId = ((TagBean) it.next()).getTagId();
                        if (tagId == null) {
                            tagId = "";
                        }
                        arrayList.add(tagId);
                    }
                }
                pd8Var2.q = arrayList;
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ vp2(ff4 ff4Var, int i2, int i3, int i4, int i5, String str) {
        this.f = ff4Var;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.g = str;
    }
}

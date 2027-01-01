package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.discover.viewmodel.e;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yd0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yd0(int i2, HallBookBean hallBookBean, int i3, int i4, SameTagDialog sameTagDialog) {
        this.a = 2;
        this.b = i2;
        this.f = hallBookBean;
        this.c = i3;
        this.d = i4;
        this.e = sameTagDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.e;
        int i3 = this.d;
        int i4 = this.c;
        Object obj3 = this.f;
        int i5 = this.b;
        switch (i2) {
            case 0:
                ke0 ke0Var = (ke0) obj3;
                pd8 pd8Var = (pd8) obj;
                pd8Var.a = Integer.valueOf(ke0Var.a + 1);
                HallBookBean hallBookBean = ke0Var.b;
                pd8Var.b = hallBookBean.getBook_id();
                pd8Var.c = Integer.valueOf(i5);
                pd8Var.d = Integer.valueOf(ke0Var.c);
                pd8Var.e = Integer.valueOf(i4);
                pd8Var.g = Integer.valueOf(ke0Var.l);
                pd8Var.f = Integer.valueOf(i3);
                pd8Var.f3873h = (String) obj2;
                pd8Var.l = hallBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                break;
            case 1:
                e eVar = (e) obj3;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = Integer.valueOf(eVar.a + 1);
                HallBookBean hallBookBean2 = eVar.b;
                pd8Var2.b = hallBookBean2.getBook_id();
                pd8Var2.c = Integer.valueOf(i5);
                pd8Var2.d = Integer.valueOf(eVar.c);
                pd8Var2.e = Integer.valueOf(i4);
                pd8Var2.g = Integer.valueOf(eVar.l);
                pd8Var2.f = Integer.valueOf(i3);
                pd8Var2.f3873h = (String) obj2;
                pd8Var2.l = hallBookBean2.getReport();
                String strA = eVar.a();
                if (strA == null) {
                    strA = "";
                }
                pd8Var2.n = strA;
                String gif_pic = hallBookBean2.getGif_pic();
                pd8Var2.o = gif_pic != null ? gif_pic : "";
                if (eVar.m) {
                    pd8Var2.m = xxa.a.m0() ? y02.i(hallBookBean2.getScore(), "1:") : y02.i(hallBookBean2.getRead_count(), "2:");
                }
                pd8Var2.a(eVar.o);
                break;
            default:
                HallBookBean hallBookBean3 = (HallBookBean) obj3;
                SameTagDialog sameTagDialog = (SameTagDialog) obj2;
                pd8 pd8Var3 = (pd8) obj;
                pd8Var3.a = js1.f(pd8Var3, i5, 1);
                pd8Var3.b = hallBookBean3.getBook_id();
                pd8Var3.c = Integer.valueOf(i4);
                pd8Var3.d = Integer.valueOf(i3);
                pd8Var3.e = 1;
                pd8Var3.f = Integer.valueOf(((h) sameTagDialog.p()).s);
                pd8Var3.k = Integer.valueOf(((h) sameTagDialog.p()).l);
                pd8Var3.m = xxa.a.m0() ? y02.i(hallBookBean3.getScore(), "1:") : y02.i(hallBookBean3.getRead_count(), "2:");
                pd8Var3.l = hallBookBean3.getReport();
                ArrayList arrayList = new ArrayList();
                List<TagBean> tag_list = hallBookBean3.getTag_list();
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
                pd8Var3.q = arrayList;
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ yd0(ke0 ke0Var, int i2, int i3, int i4, String str, int i5) {
        this.a = i5;
        this.f = ke0Var;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = str;
    }
}

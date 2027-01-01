package defpackage;

import com.newleaf.app.android.victor.actor.ActorSeriesFragment;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.hall.tag.a;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.TagRecommendFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wb implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wb(ff4 ff4Var, int i2, int i3, String str) {
        this.a = 1;
        this.d = ff4Var;
        this.b = i2;
        this.c = i3;
        this.e = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Object obj2 = this.e;
        int i3 = this.c;
        Object obj3 = this.d;
        int i4 = this.b;
        switch (i2) {
            case 0:
                HallBookBean hallBookBean = (HallBookBean) obj3;
                pd8 pd8Var = (pd8) obj;
                pd8Var.a = js1.f(pd8Var, i4, 1);
                pd8Var.b = hallBookBean.getBook_id();
                pd8Var.c = Integer.valueOf(i3);
                pd8Var.d = Integer.valueOf(((ActorSeriesFragment) obj2).k);
                pd8Var.e = 1;
                pd8Var.f = -1;
                pd8Var.k = -1;
                pd8Var.l = hallBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                ArrayList arrayList = new ArrayList();
                List<TagBean> tag_list = hallBookBean.getTag_list();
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
                pd8Var.q = arrayList;
                break;
            case 1:
                ff4 ff4Var = (ff4) obj3;
                String str = (String) obj2;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.getClass();
                pd8Var2.a = Integer.valueOf(ff4Var.a + 1);
                HallBookBean hallBookBean2 = ff4Var.b;
                pd8Var2.b = hallBookBean2.getBook_id();
                BookMarkInfo book_mark = hallBookBean2.getBook_mark();
                pd8Var2.c = Integer.valueOf(book_mark != null ? book_mark.getType() : 0);
                pd8Var2.d = Integer.valueOf(i4);
                pd8Var2.e = Integer.valueOf(ff4Var.d + 1);
                pd8Var2.g = Integer.valueOf(ff4Var.l);
                pd8Var2.f = Integer.valueOf(i3);
                pd8Var2.f3873h = str;
                pd8Var2.l = hallBookBean2.getReport();
                pd8Var2.m = xxa.a.m0() ? y02.i(hallBookBean2.getScore(), "1:") : y02.i(hallBookBean2.getRead_count(), "2:");
                break;
            case 2:
                HallBookBean hallBookBean3 = (HallBookBean) obj3;
                FilterTagBookActivity filterTagBookActivity = (FilterTagBookActivity) obj2;
                pd8 pd8Var3 = (pd8) obj;
                int i5 = FilterTagBookActivity.H;
                pd8Var3.a = js1.f(pd8Var3, i4, 1);
                pd8Var3.b = hallBookBean3.getBook_id();
                pd8Var3.d = Integer.valueOf(i3);
                pd8Var3.g = Integer.valueOf(((a) filterTagBookActivity.D()).p);
                pd8Var3.f = Integer.valueOf(((a) filterTagBookActivity.D()).o);
                pd8Var3.f3873h = ((a) filterTagBookActivity.D()).q;
                if (((a) filterTagBookActivity.D()).l != -1) {
                    pd8Var3.e = Integer.valueOf(((a) filterTagBookActivity.D()).l + 1);
                }
                pd8Var3.f = Integer.valueOf(((a) filterTagBookActivity.D()).o);
                pd8Var3.k = Integer.valueOf(((a) filterTagBookActivity.D()).m);
                pd8Var3.l = hallBookBean3.getReport();
                break;
            default:
                HallBookBean hallBookBean4 = (HallBookBean) obj3;
                pd8 pd8Var4 = (pd8) obj;
                pd8Var4.a = js1.f(pd8Var4, i4, 1);
                pd8Var4.b = hallBookBean4.getBook_id();
                pd8Var4.c = Integer.valueOf(i3);
                pd8Var4.d = Integer.valueOf(((TagRecommendFragment) obj2).l);
                pd8Var4.e = 1;
                pd8Var4.f = -1;
                pd8Var4.k = -1;
                pd8Var4.l = hallBookBean4.getReport();
                ArrayList arrayList2 = new ArrayList();
                List<TagBean> tag_list2 = hallBookBean4.getTag_list();
                if (tag_list2 != null) {
                    Iterator<T> it2 = tag_list2.iterator();
                    while (it2.hasNext()) {
                        String tagId2 = ((TagBean) it2.next()).getTagId();
                        if (tagId2 == null) {
                            tagId2 = "";
                        }
                        arrayList2.add(tagId2);
                    }
                }
                pd8Var4.q = arrayList2;
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wb(int i2, HallBookBean hallBookBean, int i3, Object obj, int i4) {
        this.a = i4;
        this.b = i2;
        this.d = hallBookBean;
        this.c = i3;
        this.e = obj;
    }
}

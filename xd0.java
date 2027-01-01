package defpackage;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.viewmodel.h;
import com.newleaf.app.android.victor.hall.discover.viewmodel.i;
import com.newleaf.app.android.victor.hall.discover.viewmodel.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xd0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ HallBookBean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xd0(ke0 ke0Var, String str, HallBookBean hallBookBean, int i2, int i3, String str2) {
        this.a = 0;
        this.f = ke0Var;
        this.e = str;
        this.c = hallBookBean;
        this.b = i2;
        this.d = i3;
        this.g = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BookMarkInfo book_mark;
        int i2 = this.a;
        String str = this.e;
        Object obj2 = this.g;
        int i3 = this.d;
        Object obj3 = this.f;
        HallBookBean hallBookBean = this.c;
        int i4 = this.b;
        switch (i2) {
            case 0:
                ke0 ke0Var = (ke0) obj3;
                String str2 = (String) obj2;
                pd8 pd8Var = (pd8) obj;
                pd8Var.a = Integer.valueOf(ke0Var.a + 1);
                pd8Var.b = str;
                pd8Var.c = (hallBookBean == null || (book_mark = hallBookBean.getBook_mark()) == null) ? 0 : Integer.valueOf(book_mark.getType());
                pd8Var.d = Integer.valueOf(ke0Var.c);
                pd8Var.e = Integer.valueOf(i4);
                pd8Var.g = Integer.valueOf(ke0Var.l);
                pd8Var.f = Integer.valueOf(i3);
                pd8Var.f3873h = str2;
                pd8Var.l = hallBookBean != null ? hallBookBean.getReport() : null;
                String book_pic = hallBookBean != null ? hallBookBean.getBook_pic() : null;
                pd8Var.n = book_pic != null ? book_pic : "";
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean != null ? hallBookBean.getScore() : 0L, "1:") : y02.i(hallBookBean != null ? hallBookBean.getRead_count() : 0L, "2:");
                pd8Var.t = 1;
                break;
            case 1:
                ho2 ho2Var = (ho2) obj3;
                ev2 ev2Var = (ev2) obj2;
                pd8 pd8Var2 = (pd8) obj;
                pd8Var2.a = Integer.valueOf(i4 + 1);
                pd8Var2.b = hallBookBean.getBook_id();
                BookMarkInfo book_mark2 = hallBookBean.getBook_mark();
                pd8Var2.c = book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : 0;
                pd8Var2.d = ho2Var != null ? Integer.valueOf(ho2Var.a()) : null;
                pd8Var2.e = ho2Var != null ? Integer.valueOf(ho2Var.j + 1) : 0;
                pd8Var2.f = Integer.valueOf(i3);
                pd8Var2.g = ev2Var.b.q();
                pd8Var2.f3873h = str;
                pd8Var2.l = hallBookBean.getReport();
                pd8Var2.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                break;
            case 2:
                h hVar = (h) obj3;
                String str3 = (String) obj2;
                pd8 pd8Var3 = (pd8) obj;
                pd8Var3.a = Integer.valueOf(hVar.a + 1);
                pd8Var3.b = str;
                BookMarkInfo book_mark3 = hallBookBean.getBook_mark();
                pd8Var3.c = book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : 0;
                pd8Var3.d = Integer.valueOf(hVar.c);
                pd8Var3.e = Integer.valueOf(hVar.d + 1);
                pd8Var3.g = Integer.valueOf(hVar.l);
                pd8Var3.f = Integer.valueOf(i4);
                pd8Var3.f3873h = str3;
                pd8Var3.l = hallBookBean.getReport();
                String book_pic2 = hallBookBean.getBook_pic();
                pd8Var3.n = book_pic2 != null ? book_pic2 : "";
                pd8Var3.m = y02.i(hallBookBean.getScore(), "1:");
                pd8Var3.p = Integer.valueOf(i3 + 1);
                pd8Var3.t = 1;
                pd8Var3.f3874i = hVar.c();
                pd8Var3.j = Integer.valueOf(hVar.b.getSortType());
                break;
            case 3:
                i iVar = (i) obj3;
                String str4 = (String) obj2;
                pd8 pd8Var4 = (pd8) obj;
                int i5 = iVar.a;
                HallBookBean hallBookBean2 = iVar.b;
                pd8Var4.a = Integer.valueOf(i5 + 1);
                pd8Var4.b = str;
                BookMarkInfo book_mark4 = hallBookBean.getBook_mark();
                pd8Var4.c = book_mark4 != null ? Integer.valueOf(book_mark4.getType()) : 0;
                pd8Var4.d = 50022;
                pd8Var4.e = Integer.valueOf(iVar.d + 1);
                pd8Var4.g = Integer.valueOf(iVar.l);
                pd8Var4.f = Integer.valueOf(i4);
                pd8Var4.f3873h = str4;
                pd8Var4.l = hallBookBean.getReport();
                String book_pic3 = hallBookBean.getBook_pic();
                if (book_pic3 == null) {
                    book_pic3 = "";
                }
                pd8Var4.n = book_pic3;
                pd8Var4.m = y02.i(hallBookBean.getScore(), "1:");
                pd8Var4.p = Integer.valueOf(i3 + 1);
                pd8Var4.t = 1;
                SeriesCombineInfo playList = hallBookBean2.getPlayList();
                String title = playList != null ? playList.getTitle() : null;
                pd8Var4.f3874i = title != null ? title : "";
                pd8Var4.j = Integer.valueOf(hallBookBean2.getSortType());
                break;
            case 4:
                j jVar = (j) obj3;
                String str5 = (String) obj2;
                pd8 pd8Var5 = (pd8) obj;
                int i6 = jVar.a;
                HallBookBean hallBookBean3 = jVar.b;
                pd8Var5.a = Integer.valueOf(i6 + 1);
                pd8Var5.b = str;
                BookMarkInfo book_mark5 = hallBookBean.getBook_mark();
                pd8Var5.c = book_mark5 != null ? Integer.valueOf(book_mark5.getType()) : 0;
                pd8Var5.d = Integer.valueOf(jVar.c);
                pd8Var5.e = Integer.valueOf(jVar.d + 1);
                pd8Var5.g = Integer.valueOf(jVar.l);
                pd8Var5.f = Integer.valueOf(i4);
                pd8Var5.f3873h = str5;
                pd8Var5.l = hallBookBean.getReport();
                String book_pic4 = hallBookBean.getBook_pic();
                if (book_pic4 == null) {
                    book_pic4 = "";
                }
                pd8Var5.n = book_pic4;
                pd8Var5.m = y02.i(hallBookBean.getScore(), "1:");
                pd8Var5.p = Integer.valueOf(i3 + 1);
                pd8Var5.t = 1;
                SeriesCombineInfo playList2 = hallBookBean3.getPlayList();
                String title2 = playList2 != null ? playList2.getTitle() : null;
                pd8Var5.f3874i = title2 != null ? title2 : "";
                pd8Var5.j = Integer.valueOf(hallBookBean3.getSortType());
                break;
            default:
                pd9 pd9Var = (pd9) obj3;
                Integer num = (Integer) obj2;
                pd8 pd8Var6 = (pd8) obj;
                pd8Var6.a = js1.f(pd8Var6, i4, 1);
                pd8Var6.b = hallBookBean.getBook_id();
                BookMarkInfo book_mark6 = hallBookBean.getBook_mark();
                pd8Var6.c = book_mark6 != null ? Integer.valueOf(book_mark6.getType()) : 0;
                pd8Var6.d = Integer.valueOf(pd9Var.b);
                pd8Var6.e = Integer.valueOf(pd9Var.f3875h + 1);
                pd8Var6.f = Integer.valueOf(i3);
                pd8Var6.g = num;
                pd8Var6.f3873h = str;
                pd8Var6.l = hallBookBean.getReport();
                pd8Var6.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xd0(int i2, HallBookBean hallBookBean, Object obj, int i3, Object obj2, String str, int i4) {
        this.a = i4;
        this.b = i2;
        this.c = hallBookBean;
        this.f = obj;
        this.d = i3;
        this.g = obj2;
        this.e = str;
    }

    public /* synthetic */ xd0(cg4 cg4Var, String str, HallBookBean hallBookBean, int i2, String str2, int i3, int i4) {
        this.a = i4;
        this.f = cg4Var;
        this.e = str;
        this.c = hallBookBean;
        this.b = i2;
        this.g = str2;
        this.d = i3;
    }
}

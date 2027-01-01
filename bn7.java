package defpackage;

import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bn7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ dn7 b;

    public /* synthetic */ bn7(dn7 dn7Var, int i2) {
        this.a = i2;
        this.b = dn7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        int i3 = 0;
        ArrayList arrayList = null;
        dn7 dn7Var = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList2 = dn7Var.j.d;
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    arrayList = new ArrayList(dd1.o(arrayList2, 10));
                    int size = arrayList2.size();
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        en7 en7Var = (en7) obj;
                        arrayList.add(new cn7(en7Var.a, en7Var.b));
                    }
                }
                return arrayList;
            case 1:
                Function0 function0 = dn7Var.m;
                if (function0 != null) {
                    function0.invoke();
                }
                ReportBean reportBean = dn7Var.f2632h;
                if (reportBean != null) {
                    String sceneName = reportBean.getSceneName();
                    String pageName = reportBean.getPageName();
                    String orderSrc = reportBean.getOrderSrc();
                    String bookId = reportBean.getBookId();
                    String chapterId = reportBean.getChapterId();
                    Integer chapterOrderId = reportBean.getChapterOrderId();
                    String tBookId = reportBean.getTBookId();
                    String clipId = reportBean.getClipId();
                    String clickClipId = reportBean.getClickClipId();
                    String playTraceId = reportBean.getPlayTraceId();
                    yu0 yu0Var = dn7Var.f2633i;
                    bxb.L("close_retain_exit", sceneName, pageName, orderSrc, bookId, chapterId, chapterOrderId, tBookId, clipId, clickClipId, playTraceId, yu0Var != null ? yu0Var.a : 0, yu0Var != null ? (ShowPayMethodBean) yu0Var.c : null, yu0Var != null ? (List) yu0Var.d : null, yu0Var != null ? Integer.valueOf(yu0Var.b) : null, Integer.valueOf(dn7Var.j.a.ordinal() + 1));
                }
                dn7Var.dismiss();
                return Unit.a;
            default:
                gn7 gn7Var = dn7Var.j;
                Function1 function1 = dn7Var.l;
                if (function1 != null) {
                    HashMap map = new HashMap();
                    map.put("is_pay_method_choose_retain", 1);
                    map.put("pay_method_choose_retain_ui_type", Integer.valueOf(gn7Var.a.ordinal() + 1));
                    function1.invoke(map);
                }
                ReportBean reportBean2 = dn7Var.f2632h;
                if (reportBean2 != null) {
                    String sceneName2 = reportBean2.getSceneName();
                    String pageName2 = reportBean2.getPageName();
                    String orderSrc2 = reportBean2.getOrderSrc();
                    String bookId2 = reportBean2.getBookId();
                    String chapterId2 = reportBean2.getChapterId();
                    Integer chapterOrderId2 = reportBean2.getChapterOrderId();
                    String tBookId2 = reportBean2.getTBookId();
                    String clipId2 = reportBean2.getClipId();
                    String clickClipId2 = reportBean2.getClickClipId();
                    String playTraceId2 = reportBean2.getPlayTraceId();
                    yu0 yu0Var2 = dn7Var.f2633i;
                    bxb.L("close_retain_continue", sceneName2, pageName2, orderSrc2, bookId2, chapterId2, chapterOrderId2, tBookId2, clipId2, clickClipId2, playTraceId2, yu0Var2 != null ? yu0Var2.a : 0, yu0Var2 != null ? (ShowPayMethodBean) yu0Var2.c : null, yu0Var2 != null ? (List) yu0Var2.d : null, yu0Var2 != null ? Integer.valueOf(yu0Var2.b) : null, Integer.valueOf(gn7Var.a.ordinal() + 1));
                }
                dn7Var.dismiss();
                return Unit.a;
        }
    }
}

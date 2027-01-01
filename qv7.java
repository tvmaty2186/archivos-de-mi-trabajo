package defpackage;

import androidx.fragment.app.w;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.dialog.b;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.library.bean.VoteNextSeasonBean;
import com.newleaf.app.android.victor.player.newunlock.SkuListViewStyle3;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qv7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qv7(SeriesBookFragment seriesBookFragment, VoteNextSeasonBean voteNextSeasonBean, fe5 fe5Var) {
        this.a = 27;
        this.b = seriesBookFragment;
        this.c = voteNextSeasonBean;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x013f  */
    /* JADX WARN: Code duplicated, block: B:25:0x018a  */
    private final Object a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Integer num;
        int iValueOf;
        SearchActivity searchActivity = (SearchActivity) this.b;
        f89 f89Var = (f89) this.c;
        int i2 = SearchActivity.J;
        if (((SearchViewModel) searchActivity.D()).l.getValue() == SearchViewModel.PageType.DEFAULT) {
            arrayList4 = ((SearchViewModel) searchActivity.D()).r;
            arrayList3 = ((SearchViewModel) searchActivity.D()).q;
            arrayList = null;
            linkedHashMap = null;
            arrayList2 = null;
        } else {
            arrayList = ((SearchViewModel) searchActivity.D()).s;
            arrayList2 = ((SearchViewModel) searchActivity.D()).u;
            linkedHashMap = ((SearchViewModel) searchActivity.D()).t;
            arrayList3 = null;
            arrayList4 = null;
        }
        SearchViewModel searchViewModel = (SearchViewModel) searchActivity.D();
        SearchViewModel.SearchAction searchAction = SearchViewModel.SearchAction.STORY_CLICK;
        Object value = ((SearchViewModel) searchActivity.D()).l.getValue();
        value.getClass();
        SearchViewModel.PageType pageType = (SearchViewModel.PageType) value;
        String str = (String) ((SearchViewModel) searchActivity.D()).f2323i.getValue();
        SearchViewModel.WordSource wordSourceL = SearchViewModel.l((SearchViewModel.PageType) ((SearchViewModel) searchActivity.D()).l.getValue());
        HallBookBean hallBookBean = f89Var.c;
        int i3 = f89Var.a;
        SearchViewModel.r(searchViewModel, searchAction, null, pageType, str, wordSourceL, arrayList3, arrayList4, arrayList, linkedHashMap, arrayList2, null, null, hallBookBean.getBook_id(), Integer.valueOf(i3), hallBookBean.getHitFields(), null, null, ((SearchViewModel) searchActivity.D()).y, 101378);
        String strJ = ji1.j(1, f89Var.b, i3);
        c cVar = lt8.a;
        String book_id = hallBookBean.getBook_id();
        String str2 = searchActivity.D;
        int i4 = f89Var.b;
        String t_book_id = hallBookBean.getT_book_id();
        boolean z = hallBookBean.getBook_type() == 2;
        if (!f89Var.e) {
            BookMarkInfo book_mark = hallBookBean.getBook_mark();
            if (book_mark != null) {
                iValueOf = Integer.valueOf(book_mark.getType());
            } else {
                num = null;
            }
            c.j(cVar, "search", book_id, str2, null, i4, 0, t_book_id, null, strJ, z, num, null, null, null, 0, 0, null, 129192);
            if (hallBookBean.is_preview() == 1 || hallBookBean.getHave_trailer()) {
                ((ja) searchActivity.C()).q.clearFocus();
                a.f(searchActivity, hallBookBean.getBook_id(), hallBookBean.getBook_type(), null, null, "search", false, f89Var.b, strJ, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417372);
                if (((SearchViewModel) searchActivity.D()).x) {
                    ((SearchViewModel) searchActivity.D()).x = false;
                }
                ((SearchViewModel) searchActivity.D()).s();
            } else {
                w supportFragmentManager = searchActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                b.a(searchActivity, supportFragmentManager, searchActivity.getLifecycle(), "search", hallBookBean.getBook_id(), f89Var.b, strJ, hallBookBean.getReport(), null, null, 768);
            }
            return Unit.a;
        }
        iValueOf = 0;
        num = iValueOf;
        c.j(cVar, "search", book_id, str2, null, i4, 0, t_book_id, null, strJ, z, num, null, null, null, 0, 0, null, 129192);
        if (hallBookBean.is_preview() == 1) {
            ((ja) searchActivity.C()).q.clearFocus();
            a.f(searchActivity, hallBookBean.getBook_id(), hallBookBean.getBook_type(), null, null, "search", false, f89Var.b, strJ, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417372);
            if (((SearchViewModel) searchActivity.D()).x) {
                ((SearchViewModel) searchActivity.D()).x = false;
            }
            ((SearchViewModel) searchActivity.D()).s();
        } else {
            ((ja) searchActivity.C()).q.clearFocus();
            a.f(searchActivity, hallBookBean.getBook_id(), hallBookBean.getBook_type(), null, null, "search", false, f89Var.b, strJ, hallBookBean.getStart_play(), null, null, hallBookBean.getReport(), false, 0, 0, null, null, null, null, null, false, true, 268417372);
            if (((SearchViewModel) searchActivity.D()).x) {
                ((SearchViewModel) searchActivity.D()).x = false;
            }
            ((SearchViewModel) searchActivity.D()).s();
        }
        return Unit.a;
    }

    private final Object b() {
        SkuListViewStyle3 skuListViewStyle3 = (SkuListViewStyle3) this.b;
        SkuDetail skuDetail = (SkuDetail) this.c;
        Function1 function1 = skuListViewStyle3.c;
        if (function1 != null) {
            function1.invoke(skuDetail);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:295:0x0792  */
    /* JADX WARN: Code duplicated, block: B:297:0x0796  */
    /* JADX WARN: Code duplicated, block: B:299:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:301:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:303:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:304:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:306:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:307:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:309:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:312:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:437:0x07d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:0x07d8 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0521, code lost:
    
        r3 = new kotlin.Pair("", r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r17v2, types: [com.newleaf.app.android.victor.bean.StartPlay] */
    /* JADX WARN: Type inference failed for: r24v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r24v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.lang.Long, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v54, types: [com.newleaf.app.android.victor.notification.PushManager$ReportType] */
    /* JADX WARN: Type inference failed for: r3v21, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [long] */
    /*  JADX ERROR: NullPointerException in pass: ProcessVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getUseList()" because "ssaVar" is null
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            Method dump skipped, instruction units count: 2880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv7.invoke():java.lang.Object");
    }

    public /* synthetic */ qv7(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}

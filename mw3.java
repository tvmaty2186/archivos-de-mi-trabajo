package defpackage;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mw3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ HallBookBean c;

    public /* synthetic */ mw3(HallBookBean hallBookBean, int i2) {
        this.a = 1;
        this.b = i2;
        this.c = hallBookBean;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String book_id;
        String chapter_id;
        String t_book_id;
        String report;
        String book_share_url;
        int i2 = this.a;
        String str = "";
        int i3 = this.b;
        HallBookBean hallBookBean = this.c;
        switch (i2) {
            case 0:
                ShareReportParams shareReportParams = (ShareReportParams) obj;
                shareReportParams.getClass();
                shareReportParams.setSceneName("main_play_scene");
                shareReportParams.setPageName("for_you");
                if (hallBookBean == null || (book_id = hallBookBean.getBook_id()) == null) {
                    book_id = "";
                }
                shareReportParams.setBookId(book_id);
                if (hallBookBean == null || (chapter_id = hallBookBean.getChapter_id()) == null) {
                    chapter_id = "";
                }
                shareReportParams.setChapterId(chapter_id);
                shareReportParams.setChapOrder(hallBookBean != null ? hallBookBean.getSerial_number() : -1);
                if (hallBookBean == null || (t_book_id = hallBookBean.getT_book_id()) == null) {
                    t_book_id = "";
                }
                shareReportParams.setTBookId(t_book_id);
                shareReportParams.setTraceId(ji1.j(1, 10001, i3 + 1));
                shareReportParams.setUserScene("for_you_main");
                if (hallBookBean == null || (report = hallBookBean.getReport()) == null) {
                    report = "";
                }
                shareReportParams.setReportInfo(report);
                if (hallBookBean != null && (book_share_url = hallBookBean.getBook_share_url()) != null) {
                    str = book_share_url;
                }
                shareReportParams.setShareUrl(str);
                break;
            case 1:
                pd8 pd8Var = (pd8) obj;
                pd8Var.a = js1.f(pd8Var, i3, 1);
                pd8Var.b = hallBookBean.getBook_id();
                pd8Var.d = 10006;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                pd8Var.c = Integer.valueOf(book_mark != null ? book_mark.getType() : 0);
                pd8Var.l = hallBookBean.getReport();
                break;
            default:
                ShareReportParams shareReportParams2 = (ShareReportParams) obj;
                shareReportParams2.getClass();
                shareReportParams2.setSceneName("main_scene");
                shareReportParams2.setPageName("for_you");
                String book_id2 = hallBookBean.getBook_id();
                if (book_id2 == null) {
                    book_id2 = "";
                }
                shareReportParams2.setBookId(book_id2);
                String chapter_id2 = hallBookBean.getChapter_id();
                if (chapter_id2 == null) {
                    chapter_id2 = "";
                }
                shareReportParams2.setChapterId(chapter_id2);
                shareReportParams2.setChapOrder(hallBookBean.getSerial_number());
                String t_book_id2 = hallBookBean.getT_book_id();
                if (t_book_id2 == null) {
                    t_book_id2 = "";
                }
                shareReportParams2.setTBookId(t_book_id2);
                shareReportParams2.setTraceId(ji1.j(1, 10009, i3 + 1));
                shareReportParams2.setUserScene("for_you_new");
                String report2 = hallBookBean.getReport();
                if (report2 == null) {
                    report2 = "";
                }
                shareReportParams2.setReportInfo(report2);
                String book_share_url2 = hallBookBean.getBook_share_url();
                shareReportParams2.setShareUrl(book_share_url2 != null ? book_share_url2 : "");
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mw3(HallBookBean hallBookBean, int i2, int i3) {
        this.a = i3;
        this.c = hallBookBean;
        this.b = i2;
    }
}

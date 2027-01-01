package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.player.statistics.StatisticsBean;
import com.newleaf.app.android.victor.player.statistics.e;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.BookCoverView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j27 implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ j27(e eVar, kt7 kt7Var, ft7 ft7Var, ss7 ss7Var, boolean z) {
        this.c = eVar;
        this.d = kt7Var;
        this.e = ft7Var;
        this.f = ss7Var;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        kt7 kt7Var;
        int i2 = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (i2) {
            case 0:
                NewHistoryViewAllFragment newHistoryViewAllFragment = (NewHistoryViewAllFragment) obj4;
                LibraryBookBean libraryBookBean = (LibraryBookBean) obj3;
                jb5 jb5Var = (jb5) obj2;
                String str = (String) obj;
                if (z) {
                    BookCoverView bookCoverView = jb5Var.q;
                    bookCoverView.getClass();
                    libraryBookBean.setCheck(!libraryBookBean.isCheck());
                    if (libraryBookBean.isCheck()) {
                        ((a) newHistoryViewAllFragment.l()).f2117i.add(libraryBookBean);
                    } else {
                        ((a) newHistoryViewAllFragment.l()).f2117i.remove(libraryBookBean);
                    }
                    bookCoverView.x(true, libraryBookBean.isCheck());
                    ((a) newHistoryViewAllFragment.l()).o = ((a) newHistoryViewAllFragment.l()).n > 0 && ((a) newHistoryViewAllFragment.l()).f2117i.size() == ((a) newHistoryViewAllFragment.l()).n;
                    newHistoryViewAllFragment.y();
                } else if (!ji1.t()) {
                    c cVar = lt8.a;
                    String book_id = libraryBookBean.getBook_id();
                    String str2 = newHistoryViewAllFragment.f2108h;
                    int i3 = ((a) newHistoryViewAllFragment.l()).s;
                    String t_book_id = libraryBookBean.getT_book_id();
                    boolean z2 = libraryBookBean.getBook_type() == 2;
                    BookMarkInfo book_mark = libraryBookBean.getBook_mark();
                    c.j(cVar, "library_play_history", book_id, str2, null, i3, 0, t_book_id, null, str, z2, book_mark != null ? Integer.valueOf(book_mark.getType()) : null, null, null, null, 0, 0, null, 129192);
                    Context context = newHistoryViewAllFragment.getContext();
                    if (context != null) {
                        com.newleaf.app.android.victor.common.a.f(context, libraryBookBean.getBook_id(), libraryBookBean.getBook_type(), libraryBookBean.getRead_chapter_id(), libraryBookBean.getStartPlayPosition(), "library_play_history", false, ((a) newHistoryViewAllFragment.l()).s, str, libraryBookBean.getStart_play(), null, null, libraryBookBean.getReport(), false, 0, 0, null, null, null, null, null, libraryBookBean.getStartPlayPosition() != null, false, 402635088);
                    }
                    libraryBookBean.setStartPlayPosition(null);
                }
                break;
            default:
                e eVar = (e) obj4;
                kt7 kt7Var2 = (kt7) obj3;
                ft7 ft7Var = (ft7) obj2;
                ss7 ss7Var = (ss7) obj;
                kt7 kt7Var3 = eVar.o;
                if (kt7Var3 == kt7Var2 || (kt7Var2.d && kt7Var3 == null)) {
                    StatisticsBean statisticsBean = ft7Var.a;
                    boolean z3 = z || !kt7Var2.c.equals(ss7Var);
                    if (z3) {
                        String str3 = eVar.p;
                        long j = eVar.I + 1;
                        eVar.I = j;
                        kt7Var = new kt7(str3, j, ss7Var);
                        eVar.l.add(kt7Var);
                    } else {
                        kt7Var = kt7Var2;
                    }
                    kt7Var.f = ((long) statisticsBean.getTotalSeconds()) * 1000;
                    bt7 bt7Var = kt7Var.e;
                    long jMax = Math.max(bt7Var.b, ((long) statisticsBean.getPlaySeconds()) * 1000);
                    bt7Var.b = jMax;
                    bt7Var.c = Math.max(bt7Var.c, jMax);
                    kt7Var.f3526h = statisticsBean.getFinished();
                    kt7Var.f3527i = statisticsBean.getJumpUrl();
                    long j2 = ft7Var.b;
                    long countDown = statisticsBean.getCountDown();
                    if (countDown < 0) {
                        countDown = 0;
                    }
                    kt7Var.g = (countDown * 1000) + j2;
                    eVar.o = kt7Var;
                    if (statisticsBean.getCountDown() <= 0) {
                        kt7Var.j = true;
                        kt7Var.k = true;
                        eVar.S = true;
                    }
                    if (z3) {
                        eVar.l();
                        zy5 zy5Var = zy5.a;
                        long j3 = kt7Var2.b;
                        long j4 = kt7Var.b;
                        String str4 = ss7Var.a;
                        int i4 = ss7Var.b;
                        long jB = e.B(kt7Var);
                        long j5 = kt7Var.f;
                        StringBuilder sbR = ij6.r(j3, "[task] 建立新周期 oldCycle=", ", newCycle=");
                        qub.w(sbR, j4, ", task=", str4);
                        sbR.append(", index=");
                        sbR.append(i4);
                        sbR.append(", totalMs=");
                        sbR.append(jB);
                        zy5Var.f("PlayStatistics", k5c.i(j5, ", targetMs=", sbR));
                        eVar.k.c = null;
                        eVar.F = false;
                    }
                    eVar.p();
                    eVar.w();
                    eVar.q(SystemClock.elapsedRealtime());
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ j27(boolean z, NewHistoryViewAllFragment newHistoryViewAllFragment, LibraryBookBean libraryBookBean, jb5 jb5Var, String str) {
        this.b = z;
        this.c = newHistoryViewAllFragment;
        this.d = libraryBookBean;
        this.e = jb5Var;
        this.f = str;
    }
}

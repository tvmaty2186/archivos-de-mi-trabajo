package defpackage;

import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vo4 extends jl3 {
    public final /* synthetic */ wo4 b;

    public vo4(wo4 wo4Var) {
        this.b = wo4Var;
    }

    @Override // defpackage.qy2
    public final void b(pz2 pz2Var) {
        String absolutePath;
        pz2Var.getClass();
        File fileI = pz2Var.i();
        if (fileI != null && (absolutePath = fileI.getAbsolutePath()) != null) {
            ex0.c(absolutePath);
        }
        this.b.c = null;
        File fileI2 = pz2Var.i();
        rv.r("IMAPreRollManger", "cancel download " + (fileI2 != null ? fileI2.getAbsolutePath() : null));
    }

    @Override // defpackage.qy2
    public final void m(pz2 pz2Var) {
        String t_book_id;
        String chapter_id;
        String book_id;
        pz2Var.getClass();
        File fileI = pz2Var.i();
        rv.r("IMAPreRollManger", "completed: " + (fileI != null ? fileI.getAbsolutePath() : null));
        wo4 wo4Var = this.b;
        wo4Var.a = true;
        jo4 jo4Var = wo4Var.q;
        File fileI2 = pz2Var.i();
        jo4Var.s = fileI2 != null ? fileI2.getAbsolutePath() : null;
        c cVar = lt8.a;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - wo4Var.l);
        BaseEpisodeEntity baseEpisodeEntity = wo4Var.m;
        String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
        BaseEpisodeEntity baseEpisodeEntity2 = wo4Var.m;
        String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        BaseEpisodeEntity baseEpisodeEntity3 = wo4Var.m;
        int serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
        BaseEpisodeEntity baseEpisodeEntity4 = wo4Var.m;
        c.n1(cVar, "preload", null, 20005, null, null, null, str, str2, Integer.valueOf(serial_number), (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, null, Integer.valueOf(iCurrentTimeMillis), "ima", null, 0, wo4Var.n, null, null, null, null, null, null, null, null, null, null, 67052602);
        wo4Var.c = null;
    }

    @Override // defpackage.qy2
    public final void o(pz2 pz2Var, Exception exc) {
        String t_book_id;
        String chapter_id;
        String book_id;
        String absolutePath;
        pz2Var.getClass();
        exc.getClass();
        File fileI = pz2Var.i();
        if (fileI != null && (absolutePath = fileI.getAbsolutePath()) != null) {
            ex0.c(absolutePath);
        }
        wo4 wo4Var = this.b;
        wo4Var.c = null;
        rv.r("IMAPreRollManger", "down error: " + exc.getMessage());
        c cVar = lt8.a;
        String message = exc.getMessage();
        BaseEpisodeEntity baseEpisodeEntity = wo4Var.m;
        String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
        BaseEpisodeEntity baseEpisodeEntity2 = wo4Var.m;
        String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        BaseEpisodeEntity baseEpisodeEntity3 = wo4Var.m;
        int serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
        BaseEpisodeEntity baseEpisodeEntity4 = wo4Var.m;
        c.n1(cVar, "fail", null, 20005, null, null, null, str, str2, Integer.valueOf(serial_number), (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, message, null, "ima", null, 0, wo4Var.n, null, null, null, null, null, null, null, null, null, null, 67053626);
    }

    @Override // defpackage.qy2
    public final void r(pz2 pz2Var) {
        pz2Var.getClass();
    }
}

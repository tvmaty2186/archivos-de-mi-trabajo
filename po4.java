package defpackage;

import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class po4 implements AdErrorEvent.AdErrorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ to4 b;

    public /* synthetic */ po4(to4 to4Var, int i2) {
        this.a = i2;
        this.b = to4Var;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public final void onAdError(AdErrorEvent adErrorEvent) {
        int serial_number;
        String t_book_id;
        String chapter_id;
        String book_id;
        String t_book_id2;
        String chapter_id2;
        String book_id2;
        int i2 = this.a;
        to4 to4Var = this.b;
        switch (i2) {
            case 0:
                adErrorEvent.getClass();
                adErrorEvent.getError().getMessage();
                to4Var.l = false;
                c cVar = lt8.a;
                int i3 = to4Var.d;
                BaseEpisodeEntity baseEpisodeEntity = to4Var.m;
                String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
                BaseEpisodeEntity baseEpisodeEntity2 = to4Var.m;
                String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                BaseEpisodeEntity baseEpisodeEntity3 = to4Var.m;
                serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
                BaseEpisodeEntity baseEpisodeEntity4 = to4Var.m;
                c.n1(cVar, "fail", null, Integer.valueOf(i3), null, null, null, str, str2, Integer.valueOf(serial_number), (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, adErrorEvent.getError().getMessage(), null, "ima", null, to4Var.b.x0(), to4Var.n, null, null, null, null, null, null, null, null, null, null, 67053626);
                to4Var.e();
                break;
            default:
                adErrorEvent.getClass();
                adErrorEvent.getError().getMessage();
                to4Var.e();
                c cVar2 = lt8.a;
                int i4 = to4Var.d;
                String message = adErrorEvent.getError().getMessage();
                BaseEpisodeEntity baseEpisodeEntity5 = to4Var.m;
                String str3 = (baseEpisodeEntity5 == null || (book_id2 = baseEpisodeEntity5.getBook_id()) == null) ? "" : book_id2;
                BaseEpisodeEntity baseEpisodeEntity6 = to4Var.m;
                String str4 = (baseEpisodeEntity6 == null || (chapter_id2 = baseEpisodeEntity6.getChapter_id()) == null) ? "" : chapter_id2;
                BaseEpisodeEntity baseEpisodeEntity7 = to4Var.m;
                serial_number = baseEpisodeEntity7 != null ? baseEpisodeEntity7.getSerial_number() : 0;
                BaseEpisodeEntity baseEpisodeEntity8 = to4Var.m;
                c.n1(cVar2, "fail", null, Integer.valueOf(i4), null, null, null, str3, str4, Integer.valueOf(serial_number), (baseEpisodeEntity8 == null || (t_book_id2 = baseEpisodeEntity8.getT_book_id()) == null) ? "" : t_book_id2, message, null, "ima", null, to4Var.b.x0(), to4Var.n, null, null, null, null, null, null, null, null, null, null, 67053626);
                break;
        }
    }
}

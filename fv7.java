package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fv7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ fv7(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String chapter_id;
        String book_id;
        String t_book_id;
        String chapter_id2;
        String book_id2;
        int i2 = this.a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj).intValue();
                aVar.k = null;
                break;
            case 1:
                ((Boolean) obj).getClass();
                rp4.c(aVar.d, false, null, false, 7);
                break;
            case 2:
                ((Integer) obj).intValue();
                aVar.k = null;
                break;
            case 3:
                ((Integer) obj).intValue();
                aVar.k = null;
                break;
            case 4:
                String str = (String) obj;
                str.getClass();
                h hVar = aVar.b;
                PlayerContainerView2 playerContainerView2 = aVar.d;
                if (!str.equals(hVar.Z0)) {
                    playerContainerView2.getR().p();
                    rv.S("PlayView", "[Subtitle] set subTitle ".concat(str));
                    tp4 r = playerContainerView2.getR();
                    if (r != null) {
                        r.setExtSubtitleUrl(str);
                    }
                    c cVar = lt8.a;
                    EpisodeEntity episodeEntity = hVar.F;
                    String str2 = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
                    EpisodeEntity episodeEntity2 = hVar.F;
                    String str3 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                    EpisodeEntity episodeEntity3 = hVar.F;
                    cVar.I0(episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0, "click", str2, str3, hVar.Z0, str);
                }
                break;
            case 5:
                Float f = (Float) obj;
                float fFloatValue = f.floatValue();
                aVar.d.getR().p();
                if (aVar.b.d1 && fFloatValue > 1.0f) {
                    rea.c(ji1.o(R.string.playback_issue));
                } else if (fFloatValue != aVar.b.Y0) {
                    tp4.b(aVar.d.getR(), f, null, 2);
                    aVar.b.Y0 = fFloatValue;
                }
                c cVar2 = lt8.a;
                EpisodeEntity episodeEntity4 = aVar.b.F;
                String str4 = (episodeEntity4 == null || (book_id2 = episodeEntity4.getBook_id()) == null) ? "" : book_id2;
                EpisodeEntity episodeEntity5 = aVar.b.F;
                String str5 = (episodeEntity5 == null || (chapter_id2 = episodeEntity5.getChapter_id()) == null) ? "" : chapter_id2;
                EpisodeEntity episodeEntity6 = aVar.b.F;
                int serial_number = episodeEntity6 != null ? episodeEntity6.getSerial_number() : 0;
                EpisodeEntity episodeEntity7 = aVar.b.F;
                cVar2.G0(serial_number, "panel_click", "chap_play_scene", "player", str4, str5, (episodeEntity7 == null || (t_book_id = episodeEntity7.getT_book_id()) == null) ? "" : t_book_id, String.valueOf(fFloatValue));
                break;
            case 6:
                ((Integer) obj).getClass();
                aVar.k = null;
                break;
            default:
                ((Integer) obj).intValue();
                aVar.k = null;
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import android.media.MediaPlayer;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.splash.SplashScreenManage$SplashAdAction;
import com.vungle.ads.internal.ui.view.d;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ko4 implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ko4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        String t_book_id;
        String chapter_id;
        String book_id;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                no4 no4Var = (no4) obj;
                no4Var.x = true;
                AdMediaInfo adMediaInfo = no4Var.r;
                if (adMediaInfo != null) {
                    ArrayList arrayList = no4Var.m;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        ((VideoAdPlayer.VideoAdPlayerCallback) obj2).onEnded(adMediaInfo);
                    }
                }
                int i4 = no4Var instanceof jo4 ? 20005 : 20004;
                c cVar = lt8.a;
                Integer numValueOf = Integer.valueOf(i4);
                String strValueOf = String.valueOf(no4Var.w);
                BaseEpisodeEntity baseEpisodeEntity = no4Var.B;
                String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
                BaseEpisodeEntity baseEpisodeEntity2 = no4Var.B;
                String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                BaseEpisodeEntity baseEpisodeEntity3 = no4Var.B;
                Integer numValueOf2 = Integer.valueOf(baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0);
                BaseEpisodeEntity baseEpisodeEntity4 = no4Var.B;
                c.n1(cVar, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, 0, numValueOf, strValueOf, "", "", str, str2, numValueOf2, (baseEpisodeEntity4 == null || (t_book_id = baseEpisodeEntity4.getT_book_id()) == null) ? "" : t_book_id, null, null, "ima", null, no4Var.x0(), no4Var.C, null, null, null, null, null, null, null, null, null, null, 67054592);
                break;
            case 1:
                ((f76) obj).f2744i = true;
                break;
            case 2:
                ((t97) obj).invoke(SplashScreenManage$SplashAdAction.COMPLETE);
                break;
            default:
                d.b((d) obj, mediaPlayer);
                break;
        }
    }
}

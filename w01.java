package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.dialog.CatalogDialog2;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import com.newleaf.app.android.victor.util.SharedPUtil$SerialBookFollowGuideScene;
import com.newleaf.app.android.victor.util.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class w01 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CatalogDialog2 b;

    public /* synthetic */ w01(CatalogDialog2 catalogDialog2, int i2) {
        this.a = i2;
        this.b = catalogDialog2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PlayletEntity playletEntity;
        i14 i14Var;
        LinearLayout linearLayout;
        EpisodeEntity episodeEntity;
        int i2 = this.a;
        CatalogDialog2 catalogDialog2 = this.b;
        switch (i2) {
            case 0:
                EpisodeCatalogFragment episodeCatalogFragmentZ = catalogDialog2.z();
                if (episodeCatalogFragmentZ != null && episodeCatalogFragmentZ.isAdded() && episodeCatalogFragmentZ.getView() != null && (playletEntity = episodeCatalogFragmentZ.h().E) != null && xxa.a.i0() && playletEntity.getSerial_status() == 1) {
                    SharedPUtil$SerialBookFollowGuideScene sharedPUtil$SerialBookFollowGuideScene = SharedPUtil$SerialBookFollowGuideScene.CATALOG;
                    g gVar = g.a;
                    if (!g.U(sharedPUtil$SerialBookFollowGuideScene) && (i14Var = episodeCatalogFragmentZ.b) != null && (linearLayout = i14Var.q) != null) {
                        gf7.a(linearLayout, new t01(2, linearLayout, episodeCatalogFragmentZ, linearLayout, sharedPUtil$SerialBookFollowGuideScene, false));
                    }
                }
                break;
            case 1:
                catalogDialog2.dismissAllowingStateLoss();
                break;
            case 2:
                catalogDialog2.dismissAllowingStateLoss();
                break;
            case 3:
                PlayletEntity playletEntity2 = catalogDialog2.A().E;
                if (playletEntity2 != null) {
                    PlayletEntity playletEntity3 = new PlayletEntity(playletEntity2.getBook_id(), 0, null, null, 14, null);
                    playletEntity3.setBook_title(playletEntity2.getBook_title());
                    playletEntity3.setBook_pic(playletEntity2.getBook_pic());
                    EpisodeEntity episodeEntity2 = catalogDialog2.A().F;
                    if (episodeEntity2 != null) {
                        episodeEntity = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
                        episodeEntity.setBook_id(episodeEntity2.getBook_id());
                        String chapter_id = episodeEntity2.getChapter_id();
                        if (chapter_id == null) {
                            chapter_id = "";
                        }
                        episodeEntity.setChapter_id(chapter_id);
                        episodeEntity.setSerial_number(episodeEntity2.getSerial_number());
                        episodeEntity.setVideo_type(episodeEntity2.getVideo_type());
                        episodeEntity.set_lock(episodeEntity2.getIs_lock());
                    } else {
                        episodeEntity = null;
                    }
                    playletEntity3.setCurEpisodeEntity(episodeEntity);
                    int i3 = PlayingDetailActivity.G;
                    Context contextRequireContext = catalogDialog2.requireContext();
                    contextRequireContext.getClass();
                    u57.j(contextRequireContext, "player", "title", catalogDialog2.A().x1, playletEntity3, null, 32);
                }
                break;
            default:
                catalogDialog2.dismissAllowingStateLoss();
                break;
        }
        return Unit.a;
    }
}

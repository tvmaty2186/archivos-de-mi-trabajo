package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle$State;
import com.applovin.impl.j5;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayerPlaylistInfo;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.c1;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mb implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mb(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        String playlistId;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                pb pbVar = (pb) obj;
                if (pbVar.g && !pbVar.f3869h) {
                    pbVar.b();
                }
                return true;
            case 1:
                k5b k5bVar = (k5b) obj;
                dz7 dz7Var = k5bVar.l;
                h hVar = k5bVar.n;
                if (hVar != null) {
                    LinkedHashSet linkedHashSet = hVar.n;
                    PlayerPlaylistInfo playerPlaylistInfo = (PlayerPlaylistInfo) hVar.g.getValue();
                    if (playerPlaylistInfo != null && (playlistId = playerPlaylistInfo.getPlaylistId()) != null) {
                        if (StringsKt.V(playlistId)) {
                            playlistId = null;
                        }
                        if (playlistId != null && !linkedHashSet.contains(playlistId)) {
                            Context context = k5bVar.a;
                            EpisodePlayerActivity episodePlayerActivity = context instanceof EpisodePlayerActivity ? (EpisodePlayerActivity) context : null;
                            if (episodePlayerActivity != null && episodePlayerActivity.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                                EpisodeEntity episodeEntity = k5bVar.m;
                                String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
                                EpisodeEntity episodeEntity2 = hVar.F;
                                if (Intrinsics.b(chapter_id, episodeEntity2 != null ? episodeEntity2.getChapter_id() : null) && dz7Var.G.isShown() && dz7Var.G.getGlobalVisibleRect(new Rect())) {
                                    linkedHashSet.add(playlistId);
                                    c cVar = lt8.a;
                                    EpisodeEntity episodeEntity3 = k5bVar.m;
                                    String book_id = episodeEntity3 != null ? episodeEntity3.getBook_id() : null;
                                    String str = book_id == null ? "" : book_id;
                                    EpisodeEntity episodeEntity4 = k5bVar.m;
                                    String chapter_id2 = episodeEntity4 != null ? episodeEntity4.getChapter_id() : null;
                                    String str2 = chapter_id2 == null ? "" : chapter_id2;
                                    EpisodeEntity episodeEntity5 = k5bVar.m;
                                    cVar.p1("chap_play_scene", "player", "player_watch_list", str, episodeEntity5 != null ? episodeEntity5.getSerial_number() : 0, hVar.I, str2, hVar.F1);
                                }
                            }
                        }
                    }
                }
                k5bVar.L("show");
                return true;
            case 2:
                return c1.a((c1) obj);
            default:
                return ((j5) obj).b();
        }
    }
}

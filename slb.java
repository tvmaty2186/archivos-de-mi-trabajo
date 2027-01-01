package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class slb {
    public h a;
    public f b;
    public a c;

    public final String a() {
        String book_id;
        String book_id2;
        String book_id3;
        h hVar = this.a;
        if (hVar != null) {
            EpisodeEntity episodeEntityK = hVar.K();
            return (episodeEntityK == null || (book_id3 = episodeEntityK.getBook_id()) == null) ? "" : book_id3;
        }
        a aVar = this.c;
        if (aVar != null) {
            InteractClipEntity interactClipEntity = aVar.t;
            return (interactClipEntity == null || (book_id2 = interactClipEntity.getBook_id()) == null) ? "" : book_id2;
        }
        f fVar = this.b;
        if (fVar == null) {
            return "";
        }
        HallBookBean hallBookBean = (HallBookBean) CollectionsKt.R(fVar.t, fVar.f2054i);
        return (hallBookBean == null || (book_id = hallBookBean.getBook_id()) == null) ? "" : book_id;
    }

    public final String b() {
        String chapter_id;
        String chapter_id2;
        String chapter_id3;
        h hVar = this.a;
        if (hVar != null) {
            EpisodeEntity episodeEntityK = hVar.K();
            return (episodeEntityK == null || (chapter_id3 = episodeEntityK.getChapter_id()) == null) ? "" : chapter_id3;
        }
        a aVar = this.c;
        if (aVar != null) {
            InteractClipEntity interactClipEntity = aVar.t;
            return (interactClipEntity == null || (chapter_id2 = interactClipEntity.getChapter_id()) == null) ? "" : chapter_id2;
        }
        f fVar = this.b;
        if (fVar == null) {
            return "";
        }
        HallBookBean hallBookBean = (HallBookBean) CollectionsKt.R(fVar.t, fVar.f2054i);
        return (hallBookBean == null || (chapter_id = hallBookBean.getChapter_id()) == null) ? "" : chapter_id;
    }

    public final long c() {
        h hVar = this.a;
        if (hVar != null) {
            EpisodeEntity episodeEntityK = hVar.K();
            if (episodeEntityK != null) {
                return episodeEntityK.getDuration();
            }
            return 0L;
        }
        a aVar = this.c;
        if (aVar != null) {
            InteractClipEntity interactClipEntity = aVar.t;
            if (interactClipEntity != null) {
                return interactClipEntity.getDuration();
            }
            return 0L;
        }
        f fVar = this.b;
        if (fVar == null) {
            return 0L;
        }
        HallBookBean hallBookBean = (HallBookBean) CollectionsKt.R(fVar.t, fVar.f2054i);
        if (hallBookBean != null) {
            return hallBookBean.getDuration();
        }
        return 0L;
    }
}

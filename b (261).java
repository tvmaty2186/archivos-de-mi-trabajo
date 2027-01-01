package com.newleaf.app.android.victor.marketing;

import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.h;
import defpackage.cy7;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static cy7 a(h hVar, EpisodeEntity episodeEntity) {
        hVar.getClass();
        PlayletEntity playletEntity = hVar.E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        if (book_id == null) {
            book_id = "";
        }
        PlayletEntity playletEntity2 = hVar.E;
        String t_book_id = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
        if (t_book_id == null) {
            t_book_id = "";
        }
        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        String str = chapter_id != null ? chapter_id : "";
        int serial_number = episodeEntity != null ? episodeEntity.getSerial_number() : 0;
        String str2 = hVar.R0;
        String str3 = hVar.x1;
        PlayletEntity playletEntity3 = hVar.E;
        Integer book_source = playletEntity3 != null ? playletEntity3.getBook_source() : null;
        CopyOnWriteArrayList copyOnWriteArrayList = hVar.t;
        PlayletEntity playletEntity4 = hVar.E;
        return new cy7(book_id, t_book_id, str, serial_number, str2, str3, book_source, com.newleaf.app.android.victor.lottery.a.a(copyOnWriteArrayList, playletEntity4 != null ? Integer.valueOf(playletEntity4.getChapter_count()) : null), new PlayerInfo$Companion$fromPlayerViewModel$1(hVar));
    }
}

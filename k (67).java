package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.hall.foryou.adapter.BaseForYouVideoListAdapter$NotifyType;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import defpackage.e5b;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k {
    public e5b a;

    public final void a(BaseEpisodeEntity baseEpisodeEntity, int i2, String str) {
        boolean z = baseEpisodeEntity.getIs_like() == 0;
        if (z) {
            baseEpisodeEntity.set_like(1);
            baseEpisodeEntity.setLike_count(baseEpisodeEntity.getLike_count() + 1);
        } else {
            baseEpisodeEntity.set_like(0);
            baseEpisodeEntity.setLike_count(baseEpisodeEntity.getLike_count() - 1);
        }
        this.a.notifyItemChanged(i2, BaseForYouVideoListAdapter$NotifyType.LIKE_ANIMATION);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, z ? "api/video/chapter/like" : "api/video/chapter/unlike", new VideoAdapterHelper$clickLike$1(z, baseEpisodeEntity, this, i2, null), new VideoAdapterHelper$clickLike$2(z, baseEpisodeEntity, str, null));
    }
}

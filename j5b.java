package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j5b extends AnimatorListenerAdapter {
    public final /* synthetic */ k5b a;
    public final /* synthetic */ h b;
    public final /* synthetic */ EpisodeEntity c;

    public j5b(k5b k5bVar, h hVar, EpisodeEntity episodeEntity) {
        this.a = k5bVar;
        this.b = hVar;
        this.c = episodeEntity;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        k5b k5bVar = this.a;
        k5bVar.s = null;
        k5bVar.t = null;
        EpisodeEntity episodeEntity = k5bVar.m;
        if (episodeEntity == null) {
            episodeEntity = this.c;
        }
        k5bVar.w(this.b, episodeEntity);
    }
}

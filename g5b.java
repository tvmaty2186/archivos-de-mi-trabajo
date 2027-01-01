package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g5b implements Function1 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ k5b c;
    public final /* synthetic */ l d;
    public final /* synthetic */ EpisodeEntity e;

    public /* synthetic */ g5b(k5b k5bVar, boolean z, l lVar, EpisodeEntity episodeEntity) {
        this.c = k5bVar;
        this.b = z;
        this.d = lVar;
        this.e = episodeEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        EpisodeEntity episodeEntity = this.e;
        l lVar = this.d;
        k5b k5bVar = this.c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                dz7 dz7Var = k5bVar.l;
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(dz7Var.d.getContext(), R.anim.baner_text_anim_click_out);
                animationLoadAnimation.setDuration(120L);
                animationLoadAnimation.setAnimationListener(new hr1(new g5b(z, k5bVar, lVar, episodeEntity), 2));
                if (z) {
                    dz7Var.r.r.startAnimation(animationLoadAnimation);
                } else {
                    dz7Var.r.t.startAnimation(animationLoadAnimation);
                }
                break;
            default:
                if (z) {
                    k5bVar.z(lVar.k);
                } else {
                    k5bVar.E(episodeEntity);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ g5b(boolean z, k5b k5bVar, l lVar, EpisodeEntity episodeEntity) {
        this.b = z;
        this.c = k5bVar;
        this.d = lVar;
        this.e = episodeEntity;
    }
}

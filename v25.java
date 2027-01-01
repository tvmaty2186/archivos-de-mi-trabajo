package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v25 implements Function1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ y25 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ b35 d;
    public final /* synthetic */ BaseEpisodeEntity e;

    public /* synthetic */ v25(y25 y25Var, boolean z, b35 b35Var, BaseEpisodeEntity baseEpisodeEntity) {
        this.b = y25Var;
        this.c = z;
        this.d = b35Var;
        this.e = baseEpisodeEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        BaseEpisodeEntity baseEpisodeEntity = this.e;
        b35 b35Var = this.d;
        boolean z = this.c;
        y25 y25Var = this.b;
        switch (i2) {
            case 0:
                if (z) {
                    y25Var.b(b35Var.k);
                } else {
                    y25Var.d(baseEpisodeEntity);
                }
                break;
            default:
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(y25Var.c.d.getContext(), R.anim.baner_text_anim_click_out);
                animationLoadAnimation.setDuration(120L);
                animationLoadAnimation.setAnimationListener(new hr1(new v25(z, y25Var, b35Var, baseEpisodeEntity), 2));
                dz7 dz7Var = y25Var.c;
                if (z) {
                    dz7Var.r.r.startAnimation(animationLoadAnimation);
                } else {
                    dz7Var.r.t.startAnimation(animationLoadAnimation);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ v25(boolean z, y25 y25Var, b35 b35Var, BaseEpisodeEntity baseEpisodeEntity) {
        this.c = z;
        this.b = y25Var;
        this.d = b35Var;
        this.e = baseEpisodeEntity;
    }
}

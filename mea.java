package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.react.modules.toast.ToastModule;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class mea implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mea(WebActivity webActivity, int i2, int i3, String str) {
        this.a = 2;
        this.d = webActivity;
        this.b = i2;
        this.c = i3;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.e;
        int i3 = this.c;
        int i4 = this.b;
        Object obj2 = this.d;
        switch (i2) {
            case 0:
                ToastModule.showWithGravity$lambda$1((ToastModule) obj2, (String) obj, i4, i3);
                break;
            case 1:
                k5b k5bVar = (k5b) obj2;
                h hVar = (h) obj;
                EpisodeEntity episodeEntity = k5bVar.m;
                dz7 dz7Var = k5bVar.l;
                if (episodeEntity != null) {
                    if ((hVar.g.getValue() == null || !xxa.a.h0()) && !k5bVar.u) {
                        ConstraintLayout constraintLayout = dz7Var.A;
                        constraintLayout.getClass();
                        if (constraintLayout.getVisibility() == 0 && i4 > i3 && i3 > 0) {
                            ConstraintLayout constraintLayout2 = dz7Var.I;
                            constraintLayout2.getClass();
                            constraintLayout2.setVisibility(8);
                            k5bVar.O(i3, true);
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i4);
                            valueAnimatorOfInt.setDuration(300L);
                            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfInt.addUpdateListener(new lg(k5bVar, 26));
                            valueAnimatorOfInt.addListener(new j5b(k5bVar, hVar, episodeEntity));
                            valueAnimatorOfInt.start();
                            k5bVar.t = valueAnimatorOfInt;
                        }
                    }
                    k5bVar.s = null;
                    k5bVar.w(hVar, episodeEntity);
                } else {
                    k5bVar.x();
                }
                break;
            default:
                WebActivity webActivity = (WebActivity) obj2;
                ((xw5) webActivity.J.getValue()).dismiss();
                a.h(i4, os6.a.d(), i3);
                webActivity.N("javascript:nativeCallback('" + ((String) obj) + "')");
                break;
        }
    }

    public /* synthetic */ mea(int i2, Object obj, Object obj2, int i3, int i4) {
        this.a = i4;
        this.d = obj;
        this.e = obj2;
        this.b = i2;
        this.c = i3;
    }
}

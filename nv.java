package defpackage;

import android.view.View;
import android.view.animation.Animation;
import com.newleaf.app.android.victor.appchannel.AppDescImageDetailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nv implements Animation.AnimationListener {
    public final /* synthetic */ AppDescImageDetailView a;
    public final /* synthetic */ View b;

    public nv(AppDescImageDetailView appDescImageDetailView, View view) {
        this.a = appDescImageDetailView;
        this.b = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        View view = this.b;
        AppDescImageDetailView appDescImageDetailView = this.a;
        appDescImageDetailView.post(new ae(12, view, appDescImageDetailView));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
    }
}

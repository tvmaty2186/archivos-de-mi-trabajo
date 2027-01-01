package com.newleaf.app.android.victor.view.floatview;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WatchTaskRetractGuideView b;

    public /* synthetic */ g(WatchTaskRetractGuideView watchTaskRetractGuideView, int i2) {
        this.a = i2;
        this.b = watchTaskRetractGuideView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        WatchTaskRetractGuideView watchTaskRetractGuideView = this.b;
        switch (i2) {
            case 0:
                if (watchTaskRetractGuideView.c != WatchTaskRetractGuideView.GuideVisualState.HIDDEN && watchTaskRetractGuideView.getVisibility() == 0) {
                    watchTaskRetractGuideView.setTranslationY(watchTaskRetractGuideView.e());
                    if (!WatchTaskRetractGuideView.c()) {
                        watchTaskRetractGuideView.setTranslationY(0.0f);
                    } else {
                        watchTaskRetractGuideView.animate().translationY(0.0f).setDuration(300L).setInterpolator(WatchTaskRetractGuideView.f).start();
                    }
                    break;
                }
                break;
            default:
                if (watchTaskRetractGuideView.c == WatchTaskRetractGuideView.GuideVisualState.HIDDEN) {
                    watchTaskRetractGuideView.setVisibility(4);
                }
                break;
        }
    }
}

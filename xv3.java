package defpackage;

import com.newleaf.app.android.victor.hall.foryou.view.ForYouGuideView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xv3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForYouGuideView b;

    public /* synthetic */ xv3(ForYouGuideView forYouGuideView, int i2) {
        this.a = i2;
        this.b = forYouGuideView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ForYouGuideView forYouGuideView = this.b;
        switch (i2) {
            case 0:
                int i3 = ForYouGuideView.w;
                forYouGuideView.t();
                break;
            case 1:
                int i4 = ForYouGuideView.w;
                forYouGuideView.s();
                break;
            default:
                ForYouGuideView.r(forYouGuideView);
                break;
        }
    }
}

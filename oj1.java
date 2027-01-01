package defpackage;

import com.newleaf.app.android.victor.player.view.CompletePlayRewardView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class oj1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CompletePlayRewardView b;

    public /* synthetic */ oj1(CompletePlayRewardView completePlayRewardView, int i2) {
        this.a = i2;
        this.b = completePlayRewardView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        CompletePlayRewardView completePlayRewardView = this.b;
        switch (i2) {
            case 0:
                CompletePlayRewardView.q(completePlayRewardView);
                break;
            case 1:
                CompletePlayRewardView.r(completePlayRewardView);
                break;
            default:
                CompletePlayRewardView.t(completePlayRewardView);
                break;
        }
    }
}

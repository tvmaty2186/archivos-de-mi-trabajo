package defpackage;

import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k25 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractPlayerOptionsView b;

    public /* synthetic */ k25(InteractPlayerOptionsView interactPlayerOptionsView, int i2) {
        this.a = i2;
        this.b = interactPlayerOptionsView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        InteractPlayerOptionsView interactPlayerOptionsView = this.b;
        switch (i2) {
            case 0:
                int i3 = InteractPlayerOptionsView.D;
                interactPlayerOptionsView.z();
                break;
            case 1:
                int i4 = InteractPlayerOptionsView.D;
                interactPlayerOptionsView.x();
                break;
            case 2:
                int i5 = InteractPlayerOptionsView.D;
                interactPlayerOptionsView.x();
                break;
            case 3:
                InteractPlayerOptionsView.s(interactPlayerOptionsView);
                break;
            default:
                InteractPlayerOptionsView.q(interactPlayerOptionsView);
                break;
        }
    }
}

package defpackage;

import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nv7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerFragment b;

    public /* synthetic */ nv7(PlayerContainerFragment playerContainerFragment, int i2) {
        this.a = i2;
        this.b = playerContainerFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        PlayerContainerFragment playerContainerFragment = this.b;
        switch (i2) {
            case 0:
                ((r25) playerContainerFragment.k()).v.getClass();
                break;
            default:
                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                break;
        }
    }
}

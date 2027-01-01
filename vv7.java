package defpackage;

import com.newleaf.app.android.victor.player.view.PlayerContainerView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vv7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vv7(PlayerContainerView2 playerContainerView2, int i2, int i3) {
        this.a = i3;
        this.b = playerContainerView2;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        int i3 = this.c;
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i2) {
            case 0:
                playerContainerView2.l = i3;
                playerContainerView2.C0(i3);
                break;
            default:
                int i4 = PlayerContainerView2.m0;
                playerContainerView2.b0(i3);
                break;
        }
    }
}

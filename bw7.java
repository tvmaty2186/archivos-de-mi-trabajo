package defpackage;

import android.view.MotionEvent;
import android.view.View;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bw7 implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;

    public /* synthetic */ bw7(PlayerContainerView2 playerContainerView2, int i2) {
        this.a = i2;
        this.b = playerContainerView2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2 = this.a;
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i2) {
            case 0:
                int i3 = PlayerContainerView2.m0;
                view.getClass();
                motionEvent.getClass();
                playerContainerView2.performClick();
                break;
            default:
                int i4 = PlayerContainerView2.m0;
                view.getClass();
                motionEvent.getClass();
                playerContainerView2.performClick();
                break;
        }
        return true;
    }
}

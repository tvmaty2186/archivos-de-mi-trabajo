package defpackage;

import android.view.View;
import com.bumptech.glide.load.engine.GlideException;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lw7 implements iv8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;

    public /* synthetic */ lw7(PlayerContainerView2 playerContainerView2, int i2) {
        this.a = i2;
        this.b = playerContainerView2;
    }

    @Override // defpackage.iv8
    public final boolean c(Object obj, Object obj2) {
        int i2 = this.a;
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i2) {
            case 0:
                playerContainerView2.getActionHandler().removeMessages(1023);
                if (playerContainerView2.getMBinding().v.getVisibility() == 0) {
                    return true;
                }
                View recommendBookLayout = playerContainerView2.getRecommendBookLayout();
                recommendBookLayout.getClass();
                recommendBookLayout.setVisibility(0);
                return false;
            default:
                playerContainerView2.getMViewModel().H0 = true;
                View remindLayout = playerContainerView2.getRemindLayout();
                remindLayout.getClass();
                PlayerContainerView2.E(playerContainerView2, remindLayout);
                playerContainerView2.getActionHandler().removeMessages(1024);
                return false;
        }
    }

    @Override // defpackage.iv8
    public final boolean h(GlideException glideException, Object obj) {
        switch (this.a) {
        }
        return true;
    }
}

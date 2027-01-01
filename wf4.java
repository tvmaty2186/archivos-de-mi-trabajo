package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.GlideException;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardView;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wf4 implements iv8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wf4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.iv8
    public final boolean c(Object obj, Object obj2) throws IOException {
        int i2 = this.a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((sk) obj3).invoke((Drawable) obj);
                return true;
            case 1:
                ((nd4) obj3).invoke((Drawable) obj);
                return true;
            case 2:
                return false;
            case 3:
                RewardVideoCardView rewardVideoCardView = (RewardVideoCardView) obj3;
                rewardVideoCardView.u = true;
                View view = rewardVideoCardView.getMBinding().E;
                view.getClass();
                view.setVisibility(8);
                return false;
            default:
                ((pe) obj3).invoke();
                return false;
        }
    }

    @Override // defpackage.iv8
    public final boolean h(GlideException glideException, Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
            case 1:
                return true;
            case 2:
                if (Boolean.FALSE.equals(Boolean.TRUE)) {
                    goa.i((ImageView) obj2);
                }
                return false;
            case 3:
                RewardVideoCardView rewardVideoCardView = (RewardVideoCardView) obj2;
                rewardVideoCardView.u = false;
                View view = rewardVideoCardView.getMBinding().E;
                view.getClass();
                view.setVisibility(0);
                return false;
            default:
                return false;
        }
    }
}

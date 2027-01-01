package defpackage;

import android.os.SystemClock;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rh0 implements jc7 {
    public long a = SystemClock.elapsedRealtime();
    public final /* synthetic */ BaseVideoCardView b;
    public final /* synthetic */ j72 c;

    public rh0(BaseVideoCardView baseVideoCardView, j72 j72Var) {
        this.b = baseVideoCardView;
        this.c = j72Var;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        bt1 bt1Var;
        ((Number) obj).intValue();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.a < 1000) {
            return;
        }
        this.a = jElapsedRealtime;
        BaseVideoCardView baseVideoCardView = this.b;
        baseVideoCardView.setCountdownValue(baseVideoCardView.getCountdownValue() - 1);
        int countdownValue = baseVideoCardView.getCountdownValue();
        j72 j72Var = this.c;
        if (countdownValue > 0) {
            ((ImageView) j72Var.b).setImageResource(R.drawable.icon_native_ad_lock);
            ((AppCompatTextView) j72Var.c).setText(baseVideoCardView.e(baseVideoCardView.getCountdownValue()));
            return;
        }
        ab6 ab6Var = ct1.a;
        if (ab6Var.B().containsKey(1000)) {
            bt1Var = (bt1) js1.g(1000, ab6Var.B());
        } else {
            bt1Var = new bt1(1000);
            ab6Var.B().put(1000, bt1Var);
        }
        bt1Var.d(this);
        baseVideoCardView.a = null;
        baseVideoCardView.b(j72Var);
    }
}

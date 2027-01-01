package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.backup.AdBackupBean;
import com.newleaf.app.android.victor.ad.backup.AdBackupPlayActivity;
import com.newleaf.app.android.victor.ad.g;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import razerdp.basepopup.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ec implements jc7 {
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;

    public ec(w7b w7bVar, int i2, ReferenceQueue referenceQueue) {
        this.a = 4;
        this.c = null;
        this.b = new omb(w7bVar, i2, this, referenceQueue);
    }

    public void a(ds5 ds5Var) {
        WeakReference weakReference = (WeakReference) this.c;
        ds5 ds5Var2 = weakReference == null ? null : (ds5) weakReference.get();
        vv5 vv5Var = (vv5) ((omb) this.b).c;
        if (vv5Var != null) {
            if (ds5Var2 != null) {
                vv5Var.removeObserver(this);
            }
            if (ds5Var != null) {
                vv5Var.observe(ds5Var, this);
            }
        }
        if (ds5Var != null) {
            this.c = new WeakReference(ds5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        bt1 bt1Var;
        bt1 bt1Var2;
        int i2 = this.a;
        int i3 = 1;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Number) obj).intValue();
                AdBackupBean adBackupBean = (AdBackupBean) this.c;
                AdBackupPlayActivity adBackupPlayActivity = (AdBackupPlayActivity) obj2;
                int i4 = AdBackupPlayActivity.J;
                if (((fc) adBackupPlayActivity.D()).j <= 3 && !((fc) adBackupPlayActivity.D()).k) {
                    adBackupPlayActivity.M("ad_reward");
                    Lazy lazy = g.u;
                    sg sgVar = n39.o().t;
                    if (sgVar != null) {
                        sgVar.onUserEarnedReward(adBackupBean);
                    }
                    ((fc) adBackupPlayActivity.D()).k = true;
                    if (adBackupBean.getType() != 2) {
                        LinearLayout linearLayout = ((i6) adBackupPlayActivity.C()).t;
                        linearLayout.getClass();
                        linearLayout.setVisibility(0);
                    }
                }
                if (((fc) adBackupPlayActivity.D()).j <= 0) {
                    ((i6) adBackupPlayActivity.C()).A.setText(ji1.o(R.string.skip));
                    ((i6) adBackupPlayActivity.C()).A.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.icon_close_16, 0);
                    ab6 ab6Var = ct1.a;
                    if (ab6Var.B().containsKey(1000)) {
                        bt1Var = (bt1) js1.g(1000, ab6Var.B());
                    } else {
                        bt1Var = new bt1(1000);
                        ab6Var.B().put(1000, bt1Var);
                    }
                    bt1Var.d(this);
                    adBackupPlayActivity.H = null;
                    AppCompatTextView appCompatTextView = ((i6) adBackupPlayActivity.C()).A;
                    appCompatTextView.getClass();
                    jr0.L(new bc(adBackupPlayActivity, adBackupBean, i3), appCompatTextView);
                } else {
                    ((i6) adBackupPlayActivity.C()).A.setText(((fc) adBackupPlayActivity.D()).j + "s");
                }
                ((fc) adBackupPlayActivity.D()).j--;
                break;
            case 1:
                ((b) this.c).l((View) obj2);
                break;
            case 2:
                if (((AtomicBoolean) ((cp3) this.c).b).compareAndSet(true, false)) {
                    ((jc7) obj2).onChanged(obj);
                }
                break;
            case 3:
                ((Number) obj).intValue();
                long j = ((bua) obj2).b;
                long jElapsedRealtime = (j - SystemClock.elapsedRealtime()) / 1000;
                if (jElapsedRealtime < 0) {
                    jElapsedRealtime = 0;
                }
                long jElapsedRealtime2 = (j - SystemClock.elapsedRealtime()) / 1000;
                if (jElapsedRealtime2 < 0) {
                    jElapsedRealtime2 = 0;
                }
                if (jElapsedRealtime2 <= 0) {
                    ab6 ab6Var2 = ct1.a;
                    if (ab6Var2.B().containsKey(1000)) {
                        bt1Var2 = (bt1) js1.g(1000, ab6Var2.B());
                    } else {
                        bt1Var2 = new bt1(1000);
                        ab6Var2.B().put(1000, bt1Var2);
                    }
                    bt1Var2.d(this);
                }
                ((AppCompatTextView) this.c).setText(mq5.f(jElapsedRealtime));
                break;
            default:
                omb ombVar = (omb) obj2;
                w7b w7bVar = (w7b) ombVar.get();
                if (w7bVar == null) {
                    ombVar.a();
                }
                if (w7bVar != null) {
                    int i5 = ombVar.b;
                    Object obj3 = ombVar.c;
                    if (!w7bVar.l && w7bVar.o(i5, 0, obj3)) {
                        w7bVar.q();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ec(Object obj, int i2, Object obj2, boolean z) {
        this.a = i2;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ec(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}

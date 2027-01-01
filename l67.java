package defpackage;

import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.common.d;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouHomeFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l67 extends o04 {
    @Override // defpackage.o04
    public final void a(w wVar, Fragment fragment) {
        Handler mainHandler;
        fragment.getClass();
        if (((fragment instanceof DiscoverFirstChannelFragment) || (fragment instanceof ForYouHomeFragment)) && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
            boolean z = d.a;
            mainHandler.removeCallbacks((Runnable) d.f1927i.getValue());
        }
    }

    @Override // defpackage.o04
    public final void b(w wVar, Fragment fragment) {
        Handler mainHandler;
        fragment.getClass();
        if (((fragment instanceof DiscoverFirstChannelFragment) || (fragment instanceof ForYouHomeFragment)) && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
            boolean z = d.a;
            mainHandler.postDelayed((Runnable) d.f1927i.getValue(), 100L);
        }
    }
}

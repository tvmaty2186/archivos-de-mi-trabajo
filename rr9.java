package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.SplashFragment;
import com.newleaf.app.android.victor.SplashFragment$onResumedMainFragmentAndCheckPermission$lambda$0$0$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.deeplink.b;
import com.newleaf.app.android.victor.notification.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rr9 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SplashFragment b;

    public /* synthetic */ rr9(SplashFragment splashFragment, int i2) {
        this.a = i2;
        this.b = splashFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        int i2 = this.a;
        SplashFragment splashFragment = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                    a.d();
                }
                h hVar = h.a;
                h.b("check notification permission granted = " + zBooleanValue);
                b bVar = b.I;
                int i3 = 1;
                bVar.A = true;
                bVar.y = SystemClock.elapsedRealtime();
                try {
                    splashFragment.m(new rr9(splashFragment, i3));
                    activity = splashFragment.getActivity();
                    if (activity != null) {
                        iw6.N(activity);
                    }
                } catch (Exception unused) {
                    activity = splashFragment.getActivity();
                    if (activity != null) {
                    }
                } catch (Throwable th) {
                    FragmentActivity activity2 = splashFragment.getActivity();
                    if (activity2 != null) {
                        iw6.N(activity2);
                    }
                    throw th;
                }
                return Unit.a;
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    h hVar2 = h.a;
                    h.d("hall");
                    try {
                        ki1.C(androidx.lifecycle.b.a(splashFragment), null, null, new SplashFragment$onResumedMainFragmentAndCheckPermission$lambda$0$0$0$$inlined$withOnResumed$1(splashFragment, null, splashFragment), 3);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                } else {
                    Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                    if (mainHandler != null) {
                        mainHandler.postDelayed(new gi5(splashFragment, 24), 250L);
                    }
                }
                return Unit.a;
            default:
                Function2 function2 = (Function2) obj;
                function2.getClass();
                splashFragment.n(new pr9(function2, 0));
                return Unit.a;
        }
    }
}

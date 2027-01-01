package defpackage;

import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.io.IOException;
import java.util.LinkedHashSet;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cr1 implements iy0, Function1 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ cr1(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit;
        switch (this.a) {
            case 0:
                try {
                    ((fy0) this.b).cancel();
                    break;
                } catch (Throwable unused) {
                }
                return Unit.a;
            case 1:
                MainFragment mainFragment = (MainFragment) this.b;
                zy5 zy5Var = zy5.a;
                zy5.a.f("reelshort", "discover web check in dialog gone");
                try {
                    wmb wmbVar = mainFragment.A;
                    if (wmbVar != null && wmbVar.isShowing()) {
                        wmb wmbVar2 = mainFragment.A;
                        if (wmbVar2 != null) {
                            wmbVar2.dismiss();
                        }
                        mainFragment.A = null;
                    }
                    FragmentContainerView fragmentContainerView = ((k8) mainFragment.k()).t;
                    fragmentContainerView.getClass();
                    fragmentContainerView.setVisibility(8);
                    ((k8) mainFragment.k()).t.removeAllViews();
                    WebFragment2 webFragment2 = mainFragment.B;
                    if (webFragment2 != null) {
                        w childFragmentManager = ((WebFragment2) this.c).getChildFragmentManager();
                        childFragmentManager.getClass();
                        a aVar = new a(childFragmentManager);
                        aVar.k(webFragment2);
                        aVar.f(false);
                        mainFragment.B = null;
                    }
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            default:
                wt8 wt8Var = (wt8) this.b;
                Object obj2 = wt8Var.b;
                zz0 zz0Var = (zz0) this.c;
                synchronized (obj2) {
                    ((LinkedHashSet) wt8Var.c).remove(zz0Var);
                    unit = Unit.a;
                }
                return unit;
        }
    }

    @Override // defpackage.iy0
    public void onFailure(fy0 fy0Var, IOException iOException) {
        if (fy0Var.getCanceled()) {
            return;
        }
        zz0 zz0Var = (zz0) this.c;
        px8 px8Var = Result.Companion;
        zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(iOException)));
    }

    @Override // defpackage.iy0
    public void onResponse(fy0 fy0Var, fx8 fx8Var) {
        ((zz0) this.c).resumeWith(Result.m806constructorimpl(fx8Var));
    }
}

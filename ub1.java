package defpackage;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.crazymaple.apm.ApmScene;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.bean.PopScene;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.MainFragment$showRewardGuideDialog$1$1$1$4$2$invoke$lambda$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ub1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ub1(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FragmentActivity activity;
        switch (this.a) {
            case 0:
                return b.h(new Pair("owner", (String) this.b), new Pair(RequestParameters.SUBRESOURCE_LIFECYCLE, (String) this.c), new Pair("scene", ((ApmScene) this.d).name()));
            case 1:
                MainFragment mainFragment = (MainFragment) this.b;
                LinkedHashSet linkedHashSet = MainFragment.L;
                mainFragment.getClass();
                c cVar = lt8.a;
                c.i0(cVar, "complete_load", "check_in_popup", "main_scene", cVar.a, null, 48);
                zy5 zy5Var = zy5.a;
                zy5.a.f("reelshort", "discover web check in dialog render finish,scene==>" + ((PopData) this.c).getCondition());
                if (((PopData) this.c).getCondition() == PopScene.DISCOVER.getCondition()) {
                    FragmentContainerView fragmentContainerView = ((k8) ((MainFragment) this.b).k()).t;
                    fragmentContainerView.getClass();
                    if (fragmentContainerView.getVisibility() != 0) {
                        MainFragment mainFragment2 = (MainFragment) this.b;
                        if (mainFragment2.A == null && !mainFragment2.D && (activity = ((WebFragment2) this.d).getActivity()) != null) {
                            MainFragment mainFragment3 = (MainFragment) this.b;
                            HashMap map = nk2.a;
                            com.newleaf.app.android.victor.common.b bVarA = nk2.a(TabType.HOME);
                            wmb wmbVar = new wmb(activity);
                            mainFragment3.A = wmbVar;
                            bVarA.a(wmbVar);
                        }
                    }
                }
                return Unit.a;
            default:
                MainFragment mainFragment4 = (MainFragment) this.c;
                try {
                    ki1.C(androidx.lifecycle.b.a(mainFragment4), null, null, new MainFragment$showRewardGuideDialog$1$1$1$4$2$invoke$lambda$0$$inlined$withOnResumed$1(mainFragment4, null, mainFragment4, (Ref$IntRef) this.d), 3);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
        }
    }
}

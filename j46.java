package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.google.android.material.tabs.b;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j46 extends vd7 {
    public final /* synthetic */ MainFragment d;
    public final /* synthetic */ FragmentActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j46(MainFragment mainFragment, FragmentActivity fragmentActivity) {
        super(true);
        this.d = mainFragment;
        this.e = fragmentActivity;
    }

    @Override // defpackage.vd7
    public final void b() {
        MainFragment mainFragment = this.d;
        ArrayList arrayList = mainFragment.g;
        h46 h46Var = (h46) CollectionsKt.R(mainFragment.f1991h, arrayList);
        int i2 = 0;
        if ((h46Var != null ? h46Var.a : null) == TabType.HOME) {
            boolean z = ew.a;
            if (!ew.a) {
                ew.a = true;
                rea.g(R.string.app_exit_tips);
                Unit unit = Unit.a;
                ew.b.sendEmptyMessageDelayed(0, 3000L);
                lt8.a.c1("main_scene", (3 & 2) != 0 ? "earn_rewards" : "discover", "PressAgainToExitReelshort###exit_app");
                return;
            }
            LinkedHashMap linkedHashMapN = v10.n("_action", "exit_click", "_page_name", "discover");
            linkedHashMapN.put("_scene_name", "main_scene");
            linkedHashMapN.put("exit_type", "1");
            lt8.a.v0("m_custom_event", "exit_app_click", linkedHashMapN);
            Unit unit2 = Unit.a;
            this.e.finish();
            return;
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            if (((h46) obj).a == TabType.HOME) {
                break;
            } else {
                i2++;
            }
        }
        b bVarH = ((k8) mainFragment.k()).x.h(i2);
        if (bVarH != null) {
            bVarH.b();
        }
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.foryou.view.PreferenceSavedTipView;
import com.newleaf.app.android.victor.profile.preference.PreferencesActivity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e46 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainFragment b;
    public final /* synthetic */ Context c;

    public /* synthetic */ e46(MainFragment mainFragment, Context context, int i2) {
        this.a = i2;
        this.b = mainFragment;
        this.c = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FrameLayout frameLayout;
        int i2 = this.a;
        Context context = this.c;
        MainFragment mainFragment = this.b;
        switch (i2) {
            case 0:
                h46 h46Var = (h46) CollectionsKt.R(mainFragment.f1991h, mainFragment.g);
                TabType tabType = h46Var != null ? h46Var.a : null;
                int i3 = tabType == null ? -1 : i46.$EnumSwitchMapping$0[tabType.ordinal()];
                String str = "discover";
                if (i3 != 1) {
                    if (i3 == 2) {
                        str = "for_you";
                    } else if (i3 == 3) {
                        str = "library_main";
                    } else if (i3 == 4) {
                        str = "earn_rewards";
                    } else if (i3 == 5) {
                        str = "profile_main";
                    }
                }
                String str2 = str;
                u57.l("main_scene", str2, "click", null, null, null, null, 0, 248);
                int i4 = EarnRewardsActivity.H;
                mf9.m(context, str2, null, 28);
                break;
            default:
                LinkedHashSet linkedHashSet = MainFragment.L;
                View view = mainFragment.getView();
                if (view != null && (frameLayout = (FrameLayout) view.findViewById(R.id.fl_container)) != null) {
                    int i5 = PreferenceSavedTipView.B;
                    PreferenceSavedTipView preferenceSavedTipView = (PreferenceSavedTipView) frameLayout.findViewById(R.id.preference_saved_tip_view);
                    if (preferenceSavedTipView != null) {
                        preferenceSavedTipView.r();
                    }
                }
                int i6 = PreferencesActivity.H;
                String strH = mainFragment.H();
                Intent intent = new Intent(context, (Class<?>) PreferencesActivity.class);
                intent.putExtra("_pre_page_name", strH);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                break;
        }
        return Unit.a;
    }
}

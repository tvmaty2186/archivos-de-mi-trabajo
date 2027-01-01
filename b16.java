package defpackage;

import android.app.Activity;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b16 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ b16(Activity activity, int i2) {
        this.a = i2;
        this.b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Activity activity = this.b;
        switch (i2) {
            case 0:
                if (!(activity instanceof MainActivity)) {
                    return "player";
                }
                MainFragment mainFragment = ((MainActivity) activity).A;
                return (mainFragment != null ? mainFragment.F() : null) == TabType.LIBRARY ? "library_main" : "discover";
            default:
                int i3 = NewPlayerPanelView.z;
                rea.h(activity, R.string.pay_cancel);
                return Unit.a;
        }
    }
}

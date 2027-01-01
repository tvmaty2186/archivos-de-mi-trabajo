package defpackage;

import androidx.appcompat.widget.AppCompatTextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.profile.preference.DiscoverPreferenceDialog;
import com.newleaf.app.android.victor.profile.preference.PreferenceTagInfo;
import com.newleaf.app.android.victor.profile.preference.a;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class er2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverPreferenceDialog b;

    public /* synthetic */ er2(DiscoverPreferenceDialog discoverPreferenceDialog, int i2) {
        this.a = i2;
        this.b = discoverPreferenceDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        DiscoverPreferenceDialog discoverPreferenceDialog = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                AppCompatTextView appCompatTextView = ((xj2) discoverPreferenceDialog.o()).s;
                bool.getClass();
                appCompatTextView.setEnabled(bool.booleanValue());
                break;
            case 1:
                Lazy lazy = discoverPreferenceDialog.j;
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = uIStatus == null ? -1 : fr2.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i3 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i3 != 2) {
                    ((xw5) lazy.getValue()).dismiss();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                    rea.g(R.string.network_exception_des);
                }
                break;
            case 2:
                discoverPreferenceDialog.dismissAllowingStateLoss();
                LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_PREFERENCE_SAVED_TIP).post(Boolean.TRUE);
                break;
            case 3:
                r58 r58Var = (r58) obj;
                r58Var.getClass();
                AppCompatTextView appCompatTextView2 = ((xj2) discoverPreferenceDialog.o()).s;
                jr2 jr2Var = (jr2) discoverPreferenceDialog.p();
                PreferenceTagInfo preferenceTagInfo = r58Var.c;
                preferenceTagInfo.setSelected(true ^ preferenceTagInfo.isSelected());
                boolean zC = a.c(jr2Var.g);
                jr2Var.j.setValue(Boolean.valueOf(zC));
                appCompatTextView2.setEnabled(zC);
                break;
            default:
                ((v69) obj).getClass();
                try {
                    discoverPreferenceDialog.z();
                    discoverPreferenceDialog.y();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
        return Unit.a;
    }
}

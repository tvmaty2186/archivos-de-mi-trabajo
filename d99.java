package defpackage;

import android.os.Handler;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d99 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SeeAllActivity b;

    public /* synthetic */ d99(SeeAllActivity seeAllActivity, int i2) {
        this.a = i2;
        this.b = seeAllActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        SeeAllActivity seeAllActivity = this.b;
        switch (i2) {
            case 0:
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = SeeAllActivity.M;
                int i4 = uIStatus == null ? -1 : g99.$EnumSwitchMapping$0[uIStatus.ordinal()];
                int i5 = 1;
                if (i4 == 1) {
                    seeAllActivity.L = true;
                    ((ka) seeAllActivity.C()).s.A(true);
                } else if (i4 != 2) {
                    Unit unit = Unit.a;
                } else {
                    seeAllActivity.L = false;
                    ((ka) seeAllActivity.C()).s.A(false);
                }
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler != null) {
                    mainHandler.postDelayed(new e99(seeAllActivity, i5), 200L);
                }
                break;
            default:
                int i6 = SeeAllActivity.M;
                ((v69) obj).getClass();
                int i7 = (z69.c || u8b.n(seeAllActivity)) ? 4 : 3;
                if (seeAllActivity.H != i7) {
                    seeAllActivity.H = i7;
                    try {
                        seeAllActivity.L();
                        v layoutManager = ((ka) seeAllActivity.C()).r.getLayoutManager();
                        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                        if (gridLayoutManager != null) {
                            gridLayoutManager.I(seeAllActivity.H);
                        }
                        q adapter = ((ka) seeAllActivity.C()).r.getAdapter();
                        if (adapter != null) {
                            adapter.notifyDataSetChanged();
                        }
                        ((ka) seeAllActivity.C()).r.requestLayout();
                        ((ka) seeAllActivity.C()).r.invalidate();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                break;
        }
        return Unit.a;
    }
}

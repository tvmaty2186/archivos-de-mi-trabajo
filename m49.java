package defpackage;

import android.os.Handler;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m49 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SameTagDialog b;

    public /* synthetic */ m49(SameTagDialog sameTagDialog, int i2) {
        this.a = i2;
        this.b = sameTagDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GridLayoutManager gridLayoutManager;
        int i2 = this.a;
        SameTagDialog sameTagDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                int iL = sameTagDialog.l();
                Integer numValueOf = Integer.valueOf(iL);
                if (iL <= 0) {
                    numValueOf = null;
                }
                sameTagDialog.j = numValueOf != null ? numValueOf.intValue() : z69.i();
                sameTagDialog.A();
                if (sameTagDialog.z() && (gridLayoutManager = sameTagDialog.k) != null) {
                    gridLayoutManager.I(z69.c ? 4 : 3);
                    q adapter = ((tl2) sameTagDialog.o()).s.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
                break;
            default:
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = uIStatus == null ? -1 : o49.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i3 == 1) {
                    sameTagDialog.l = true;
                    ((tl2) sameTagDialog.o()).t.A(true);
                } else if (i3 != 2) {
                    Unit unit = Unit.a;
                } else {
                    sameTagDialog.l = false;
                    ((tl2) sameTagDialog.o()).t.A(false);
                }
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler != null) {
                    mainHandler.postDelayed(new l49(sameTagDialog, 2), 200L);
                }
                break;
        }
        return Unit.a;
    }
}

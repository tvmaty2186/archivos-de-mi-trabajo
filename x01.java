package defpackage;

import android.app.Dialog;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.player.dialog.CatalogDialog2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x01 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CatalogDialog2 b;

    public /* synthetic */ x01(CatalogDialog2 catalogDialog2, int i2) {
        this.a = i2;
        this.b = catalogDialog2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view;
        int i2 = this.a;
        CatalogDialog2 catalogDialog2 = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                try {
                    FragmentActivity activity = catalogDialog2.getActivity();
                    if (activity != null) {
                        boolean zN = u8b.n(activity);
                        w7b w7bVarC = z02.c(activity.getLayoutInflater(), R.layout.player_catalog_layout2, null, false);
                        catalogDialog2.c = w7bVarC;
                        yu7 yu7Var = (yu7) w7bVarC;
                        if (yu7Var != null) {
                            yu7Var.s(catalogDialog2.getViewLifecycleOwner());
                        }
                        yu7 yu7Var2 = (yu7) catalogDialog2.c;
                        if (yu7Var2 != null && (view = yu7Var2.d) != null) {
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, zN ? -1 : -2);
                            layoutParams.gravity = 81;
                            Dialog dialog = catalogDialog2.getDialog();
                            if (dialog != null) {
                                dialog.setContentView(view, layoutParams);
                            }
                        }
                        catalogDialog2.C();
                        yu7 yu7Var3 = (yu7) catalogDialog2.c;
                        BaseBottomDialog.t(catalogDialog2, yu7Var3 != null ? yu7Var3.d : null, 4);
                        break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                catalogDialog2.v = iIntValue;
                catalogDialog2.A().h0 = iIntValue;
                break;
        }
        return Unit.a;
    }
}

package defpackage;

import android.app.Dialog;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r05 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractCatalogDialog b;

    public /* synthetic */ r05(InteractCatalogDialog interactCatalogDialog, int i2) {
        this.a = i2;
        this.b = interactCatalogDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view;
        int i2 = this.a;
        InteractCatalogDialog interactCatalogDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                try {
                    FragmentActivity activity = interactCatalogDialog.getActivity();
                    if (activity != null) {
                        boolean zN = u8b.n(activity);
                        w7b w7bVarC = z02.c(activity.getLayoutInflater(), R.layout.player_catalog_layout2, null, false);
                        interactCatalogDialog.c = w7bVarC;
                        yu7 yu7Var = (yu7) w7bVarC;
                        if (yu7Var != null) {
                            yu7Var.s(interactCatalogDialog.getViewLifecycleOwner());
                        }
                        yu7 yu7Var2 = (yu7) interactCatalogDialog.c;
                        if (yu7Var2 != null && (view = yu7Var2.d) != null) {
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, zN ? -1 : -2);
                            layoutParams.gravity = 81;
                            Dialog dialog = interactCatalogDialog.getDialog();
                            if (dialog != null) {
                                dialog.setContentView(view, layoutParams);
                            }
                        }
                        if (!zN) {
                            interactCatalogDialog.w();
                        }
                        interactCatalogDialog.z();
                        yu7 yu7Var3 = (yu7) interactCatalogDialog.c;
                        BaseBottomDialog.t(interactCatalogDialog, yu7Var3 != null ? yu7Var3.d : null, 4);
                        break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                Integer num = (Integer) obj;
                interactCatalogDialog.t = num.intValue();
                kv7 kv7Var = interactCatalogDialog.u;
                if (kv7Var != null) {
                    kv7Var.invoke(num);
                }
                break;
        }
        return Unit.a;
    }
}

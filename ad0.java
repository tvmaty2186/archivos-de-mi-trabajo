package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.applovin.impl.i0;
import com.applovin.impl.x2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.tiktok.appevents.TTAppEventLogger;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ad0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ad0(Object obj, Object obj2, boolean z, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                BaseBottomDialog baseBottomDialog = (BaseBottomDialog) obj;
                Object parent = ((View) obj2).getParent();
                BottomSheetBehavior bottomSheetBehaviorD = null;
                View viewFindViewById = parent instanceof View ? (View) parent : null;
                if (viewFindViewById == null) {
                    Dialog dialog = baseBottomDialog.getDialog();
                    viewFindViewById = dialog != null ? dialog.findViewById(R.id.design_bottom_sheet) : null;
                    if (viewFindViewById == null) {
                    }
                }
                try {
                    bottomSheetBehaviorD = BottomSheetBehavior.D(viewFindViewById);
                    break;
                } catch (Exception unused) {
                }
                baseBottomDialog.b = bottomSheetBehaviorD;
                baseBottomDialog.o();
                FragmentActivity activity = baseBottomDialog.getActivity();
                if (activity == null || !u8b.n(activity)) {
                    if (z) {
                        baseBottomDialog.m(true);
                    }
                    baseBottomDialog.u();
                }
                BottomSheetBehavior bottomSheetBehavior = baseBottomDialog.b;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.N(3);
                }
                break;
            case 1:
                p78.a((Context) obj2, z, (TaskCompletionSource) obj);
                break;
            case 2:
                ((TTAppEventLogger) obj2).lambda$trackPurchase$3((List) obj, z);
                break;
            case 3:
                ((i0) obj2).a(z, (Runnable) obj);
                break;
            case 4:
                x2.a(z, (MaxAdRevenueListener) obj2, (MaxAd) obj);
                break;
            default:
                x2.a(z, (MaxAdRequestListener) obj2, (String) obj);
                break;
        }
    }

    public /* synthetic */ ad0(Object obj, boolean z, Object obj2, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ ad0(boolean z, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }
}

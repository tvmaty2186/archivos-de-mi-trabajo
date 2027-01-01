package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.vungle.ads.internal.protos.Sdk;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheet;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetParam;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class jg implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ jg(Object obj, Activity activity, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = activity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        Activity activity = this.c;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AdjoeBottomSheet.a((AdjoeBottomSheetParam) obj, activity, dialogInterface);
                break;
            case 1:
                Integer num = (Integer) obj;
                RedeemCodeActivity redeemCodeActivity = (RedeemCodeActivity) activity;
                int i3 = RedeemCodeActivity.H;
                if (num != null && num.intValue() == -10000) {
                    ((u9) redeemCodeActivity.C()).r.setText("");
                }
                break;
            default:
                StoreOldFragment storeOldFragment = (StoreOldFragment) obj;
                FragmentActivity fragmentActivity = (FragmentActivity) activity;
                if (TextUtils.equals(((zx9) storeOldFragment.l()).o, "interact") && storeOldFragment.g == 102) {
                    storeOldFragment.w(true);
                    fragmentActivity.setResult(103);
                    fragmentActivity.finish();
                } else {
                    ds5 viewLifecycleOwner = storeOldFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    xl0.b(new xl0(viewLifecycleOwner), fragmentActivity, "store_scene_", 0, false, Boolean.valueOf((Intrinsics.b(((zx9) storeOldFragment.l()).o, "novel") || Intrinsics.b(((zx9) storeOldFragment.l()).o, "comic")) ? false : true), new ee1(14, storeOldFragment, fragmentActivity), Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                }
                break;
        }
    }
}

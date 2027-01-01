package defpackage;

import android.content.DialogInterface;
import com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class t0a implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SubscribeVipDialog b;

    public /* synthetic */ t0a(SubscribeVipDialog subscribeVipDialog, int i2) {
        this.a = i2;
        this.b = subscribeVipDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i2 = this.a;
        SubscribeVipDialog subscribeVipDialog = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = subscribeVipDialog.k;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                Function0 function1 = subscribeVipDialog.k;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
    }
}

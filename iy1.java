package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import com.newleaf.app.android.victor.share.ui.CustomShareDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class iy1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CustomShareDialog b;

    public /* synthetic */ iy1(CustomShareDialog customShareDialog, int i2) {
        this.a = i2;
        this.b = customShareDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        CustomShareDialog customShareDialog = this.b;
        switch (i2) {
            case 0:
                customShareDialog.dismissAllowingStateLoss();
                return Unit.a;
            default:
                Context context = customShareDialog.getContext();
                Object systemService = context != null ? context.getSystemService("clipboard") : null;
                if (systemService instanceof ClipboardManager) {
                    return (ClipboardManager) systemService;
                }
                return null;
        }
    }
}

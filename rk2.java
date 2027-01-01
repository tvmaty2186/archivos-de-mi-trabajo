package defpackage;

import android.content.DialogInterface;
import com.facebook.react.bridge.Callback;
import com.facebook.react.modules.dialog.DialogModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rk2 implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {
    public final Callback a;
    public boolean b;
    public final /* synthetic */ DialogModule c;

    public rk2(DialogModule dialogModule, Callback callback) {
        this.c = dialogModule;
        this.a = callback;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        dialogInterface.getClass();
        if (this.b || !this.c.getReactApplicationContext().hasActiveReactInstance()) {
            return;
        }
        this.a.invoke(DialogModule.ACTION_BUTTON_CLICKED, Integer.valueOf(i2));
        this.b = true;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.b || !this.c.getReactApplicationContext().hasActiveReactInstance()) {
            return;
        }
        this.a.invoke(DialogModule.ACTION_DISMISSED);
        this.b = true;
    }
}

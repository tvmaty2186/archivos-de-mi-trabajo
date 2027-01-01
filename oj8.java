package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.modal.ReactModalHostView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class oj8 implements DialogInterface.OnKeyListener {
    public final /* synthetic */ qv7 a;
    public final /* synthetic */ ReactModalHostView b;

    public oj8(qv7 qv7Var, ReactModalHostView reactModalHostView) {
        this.a = qv7Var;
        this.b = reactModalHostView;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        dialogInterface.getClass();
        keyEvent.getClass();
        if (keyEvent.getAction() != 1) {
            return false;
        }
        if (i2 == 4 || i2 == 111) {
            this.a.invoke();
            return true;
        }
        Context context = this.b.getContext();
        context.getClass();
        Activity currentActivity = ((ReactContext) context).getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.onKeyUp(i2, keyEvent);
        }
        return false;
    }
}

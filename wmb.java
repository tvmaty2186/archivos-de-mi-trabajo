package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wmb extends xe0 {
    public final Lazy l;

    public wmb(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.l = a.b(new rlb(this, 1));
    }

    @Override // defpackage.qk2
    public final String b() {
        return null;
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (isShowing()) {
            super.dismiss();
            LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_CHECK_IN_DIALOG_SHOW, Boolean.TYPE).post(Boolean.FALSE);
        }
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            window.clearFlags(2);
            window.addFlags(32);
        }
        Window window2 = getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = -1;
        }
        Lazy lazy = this.l;
        ((jn2) lazy.getValue()).q.setFocusable(false);
        ((jn2) lazy.getValue()).q.setFocusableInTouchMode(false);
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        if (isShowing()) {
            return;
        }
        super.show();
        LiveEventBus.get(EventBusConfigKt.EVENT_DISCOVER_WEB_CHECK_IN_DIALOG_SHOW, Boolean.TYPE).post(Boolean.TRUE);
    }
}

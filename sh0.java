package defpackage;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sh0 implements View.OnFocusChangeListener {
    public View.OnFocusChangeListener a;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        EventDispatcher eventDispatcherS;
        View.OnFocusChangeListener onFocusChangeListener = this.a;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
        int iX = jr0.x(view.getContext());
        if (iX == -1 || !(view.getContext() instanceof qba) || (eventDispatcherS = jr0.s((qba) view.getContext(), view.getId())) == null) {
            return;
        }
        if (z) {
            eventDispatcherS.d(new h13(iX, view.getId(), 2));
        } else {
            eventDispatcherS.d(new no0(iX, view.getId()));
        }
    }
}

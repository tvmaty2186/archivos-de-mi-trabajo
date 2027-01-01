package defpackage;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.vungle.ads.internal.ui.view.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nb implements ViewTreeObserver.OnScrollChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nb(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        PopupWindow popupWindow;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                pb pbVar = (pb) obj;
                if (pbVar.b.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED)) {
                    pbVar.f3869h = true;
                    pbVar.c();
                }
                break;
            case 1:
                Class cls = AndroidComposeView.o0;
                ((AndroidComposeView) obj).u();
                break;
            case 2:
                ((ForYouChannelFragment) obj).x();
                break;
            case 3:
                yea yeaVar = (yea) obj;
                if (!st1.a.contains(yea.class)) {
                    try {
                        if (yeaVar.b.get() != null && (popupWindow = yeaVar.e) != null && popupWindow.isShowing()) {
                            boolean zIsAboveAnchor = popupWindow.isAboveAnchor();
                            xea xeaVar = yeaVar.d;
                            if (zIsAboveAnchor) {
                                if (xeaVar != null) {
                                    xeaVar.a.setVisibility(4);
                                    xeaVar.b.setVisibility(0);
                                }
                            } else if (xeaVar != null) {
                                xeaVar.a.setVisibility(0);
                                xeaVar.b.setVisibility(4);
                            }
                        }
                    } catch (Throwable th) {
                        st1.a(yea.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                d.b((d) obj);
                break;
        }
    }
}

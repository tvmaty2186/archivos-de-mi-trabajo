package defpackage;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.virtual.viewexperimental.ReactVirtualViewExperimentalManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hib extends ve {
    @Override // defpackage.ve, defpackage.iab
    public final void n(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.b;
        str.getClass();
        switch (str) {
            case "renderState":
                ((ReactVirtualViewExperimentalManager) baseViewManager).setRenderState(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "initialHidden":
                ((ReactVirtualViewExperimentalManager) baseViewManager).setInitialHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "removeClippedSubviews":
                ((ReactVirtualViewExperimentalManager) baseViewManager).setRemoveClippedSubviews(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.n(view, str, obj);
                break;
        }
    }
}

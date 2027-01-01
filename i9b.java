package defpackage;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i9b {
    public static Integer a(View view) {
        return (Integer) ViewGroupManager.zIndexHash.get(view);
    }
}

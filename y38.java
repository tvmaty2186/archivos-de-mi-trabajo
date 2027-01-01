package defpackage;

import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.WindowManager;
import razerdp.basepopup.a;
import razerdp.basepopup.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class y38 extends ContextWrapper {
    public a a;
    public c b;

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!TextUtils.equals(str, "window")) {
            return super.getSystemService(str);
        }
        c cVar = this.b;
        if (cVar != null) {
            return cVar;
        }
        WindowManager windowManager = (WindowManager) super.getSystemService(str);
        a aVar = this.a;
        c cVar2 = new c();
        cVar2.a = windowManager;
        cVar2.c = aVar;
        this.b = cVar2;
        return cVar2;
    }
}

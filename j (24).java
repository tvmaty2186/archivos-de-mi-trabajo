package androidx.fragment.app;

import android.view.View;
import defpackage.do3;
import defpackage.gz3;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends gz3 {
    public final /* synthetic */ Fragment a;

    public j(Fragment fragment) {
        this.a = fragment;
    }

    @Override // defpackage.gz3
    public final View b(int i2) {
        Fragment fragment = this.a;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i2);
        }
        j2b.h(do3.h("Fragment ", fragment, " does not have a view"));
        return null;
    }

    @Override // defpackage.gz3
    public final boolean c() {
        return this.a.mView != null;
    }
}

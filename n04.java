package defpackage;

import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n04 implements h14 {
    public final /* synthetic */ Fragment a;

    public n04(Fragment fragment) {
        this.a = fragment;
    }

    @Override // defpackage.h14
    public final void a(Fragment fragment) {
        this.a.onAttachFragment(fragment);
    }
}

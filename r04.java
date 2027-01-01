package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r04 implements q04 {
    public final int a;
    public final int b;
    public final /* synthetic */ w c;

    public r04(w wVar, int i2, int i3) {
        this.c = wVar;
        this.a = i2;
        this.b = i3;
    }

    @Override // defpackage.q04
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        w wVar = this.c;
        Fragment fragment = wVar.z;
        int i2 = this.a;
        if (fragment == null || i2 >= 0 || !fragment.getChildFragmentManager().R(-1, 0)) {
            return wVar.S(i2, arrayList, arrayList2, this.b);
        }
        return false;
    }
}

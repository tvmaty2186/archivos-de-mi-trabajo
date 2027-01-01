package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t7a implements yr5 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());

    @Override // defpackage.yr5
    public final void onDestroy() {
        ArrayList arrayListG = hya.G(this.a);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((q7a) obj).onDestroy();
        }
    }

    @Override // defpackage.yr5
    public final void onStart() {
        ArrayList arrayListG = hya.G(this.a);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((q7a) obj).onStart();
        }
    }

    @Override // defpackage.yr5
    public final void onStop() {
        ArrayList arrayListG = hya.G(this.a);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((q7a) obj).onStop();
        }
    }
}

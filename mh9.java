package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mh9 extends sh9 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ Matrix d;

    public mh9(ArrayList arrayList, Matrix matrix) {
        this.c = arrayList;
        this.d = matrix;
    }

    @Override // defpackage.sh9
    public final void a(Matrix matrix, wg9 wg9Var, int i2, Canvas canvas) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((sh9) obj).a(this.d, wg9Var, i2, canvas);
        }
    }
}

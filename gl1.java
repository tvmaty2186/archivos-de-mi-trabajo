package defpackage;

import androidx.compose.runtime.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gl1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gl1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public final void a() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((d) obj).z--;
                break;
            default:
                ((lp9) obj).j--;
                break;
        }
    }

    public final void b() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((d) obj).z++;
                break;
            default:
                ((lp9) obj).j++;
                break;
        }
    }
}

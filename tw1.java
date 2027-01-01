package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tw1 extends uw1 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ tw1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.uw1
    public final int a(int i2, LayoutDirection layoutDirection, vq7 vq7Var) {
        int i3 = this.a;
        Object obj = this.b;
        layoutDirection.getClass();
        switch (i3) {
            case 0:
                return ((sj0) obj).a(i2, layoutDirection);
            default:
                return m96.c((1.0f + ((tj0) obj).a) * (i2 / 2.0f));
        }
    }
}

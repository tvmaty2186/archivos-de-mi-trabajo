package defpackage;

import androidx.compose.ui.graphics.colorspace.b;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class on1 extends mna {
    public final b k;
    public final b l;
    public final float[] m;

    public on1(b bVar, b bVar2) {
        float[] fArrO;
        super(bVar, 16, bVar2, (Object) null);
        this.k = bVar;
        this.l = bVar2;
        float[] fArr = c94.f418h;
        float[] fArr2 = (float[]) ab6.c.b;
        xrb xrbVar = bVar.d;
        float[] fArr3 = bVar.f134i;
        xrb xrbVar2 = bVar2.d;
        float[] fArr4 = bVar2.j;
        if (mq5.p(xrbVar, xrbVar2)) {
            fArrO = mq5.O(fArr4, fArr3);
        } else {
            float[] fArrA = xrbVar.a();
            float[] fArrA2 = xrbVar2.a();
            xrb xrbVar3 = c94.e;
            fArrO = mq5.O(mq5.p(xrbVar2, xrbVar3) ? fArr4 : mq5.L(mq5.O(mq5.o(fArr2, fArrA2, Arrays.copyOf(fArr, 3)), bVar2.f134i)), mq5.p(xrbVar, xrbVar3) ? fArr3 : mq5.O(mq5.o(fArr2, fArrA, Arrays.copyOf(fArr, 3)), fArr3));
        }
        this.m = fArrO;
    }

    @Override // defpackage.mna
    public final void S(float[] fArr) {
        b bVar = this.k;
        fArr[0] = (float) ((Number) bVar.n.invoke(Double.valueOf(fArr[0]))).doubleValue();
        Function1 function1 = bVar.n;
        fArr[1] = (float) ((Number) function1.invoke(Double.valueOf(fArr[1]))).doubleValue();
        fArr[2] = (float) ((Number) function1.invoke(Double.valueOf(fArr[2]))).doubleValue();
        mq5.P(this.m, fArr);
        Function1 function2 = this.l.l;
        fArr[0] = (float) ((Number) function2.invoke(Double.valueOf(fArr[0]))).doubleValue();
        fArr[1] = (float) ((Number) function2.invoke(Double.valueOf(fArr[1]))).doubleValue();
        fArr[2] = (float) ((Number) function2.invoke(Double.valueOf(fArr[2]))).doubleValue();
    }
}

package defpackage;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class txb extends tz0 {
    public final e2c c;
    public final Bitmap d;
    public final Function2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public txb(e2c e2cVar, Bitmap bitmap, Function2 function2) {
        super(0);
        e2cVar.getClass();
        this.c = e2cVar;
        this.d = bitmap;
        this.e = function2;
    }

    @Override // defpackage.tz0
    public final void c() {
        Boolean boolB;
        long jCurrentTimeMillis = System.currentTimeMillis();
        e2c e2cVar = this.c;
        e2cVar.getClass();
        Bitmap bitmap = this.d;
        bitmap.getClass();
        try {
            boolB = e2cVar.b(bitmap);
        } catch (Throwable unused) {
            boolB = null;
        }
        Function2 function2 = this.e;
        if (boolB != null) {
            function2.invoke(this, new ms0(boolB.booleanValue(), e2cVar.a, System.currentTimeMillis() - jCurrentTimeMillis));
        } else {
            function2.invoke(this, null);
        }
    }
}

package defpackage;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class av0 implements iw8 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ av0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.iw8
    public final fw8 a(Object obj, int i2, int i3, ih7 ih7Var) {
        int i4 = this.a;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                wz2 wz2Var = (wz2) obj2;
                return wz2Var.a(new i93((ByteBuffer) obj, wz2Var.d, wz2Var.c, false, 8), i2, i3, ih7Var, wz2.j);
            case 1:
                wz2 wz2Var2 = (wz2) obj2;
                return wz2Var2.a(new i93((ParcelFileDescriptor) obj, wz2Var2.d, wz2Var2.c), i2, i3, ih7Var, wz2.j);
            default:
                return nn0.b((mn0) obj2, ((au9) obj).b());
        }
    }

    @Override // defpackage.iw8
    public final boolean b(Object obj, ih7 ih7Var) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
            default:
                return true;
        }
    }
}

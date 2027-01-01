package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vu0 implements ql6 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ vu0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ql6
    public final pl6 a(Object obj, int i2, int i3, ih7 ih7Var) {
        int i4 = this.a;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new pl6(new tb7(bArr), new ag6(1, bArr, (uu0) obj2));
            case 1:
                return new pl6(new tb7(obj), new ag6(obj.toString(), (gc1) obj2));
            case 2:
                File file = (File) obj;
                return new pl6(new tb7(file), new vl3(0, file, (wl3) obj2));
            default:
                r94 r94Var = (r94) obj;
                return new pl6(r94Var, new od7((ey0) obj2, r94Var));
        }
    }

    @Override // defpackage.ql6
    public final boolean b(Object obj) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            case 2:
                return true;
            default:
                return true;
        }
    }
}

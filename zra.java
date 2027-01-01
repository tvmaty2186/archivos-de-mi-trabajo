package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zra implements ql6 {
    public static final zra b = new zra(0);
    public final /* synthetic */ int a;

    public /* synthetic */ zra(int i2) {
        this.a = i2;
    }

    @Override // defpackage.ql6
    public final pl6 a(Object obj, int i2, int i3, ih7 ih7Var) {
        switch (this.a) {
            case 0:
                return new pl6(new tb7(obj), new cv0(obj, 1));
            case 1:
                File file = (File) obj;
                return new pl6(new tb7(file), new cv0(file, 0));
            default:
                return null;
        }
    }

    @Override // defpackage.ql6
    public final boolean b(Object obj) {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }
}

package defpackage;

import android.os.Bundle;
import java.io.File;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class my0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public my0(int i2, int i3, pz2 pz2Var, Map map) {
        this.a = 0;
        this.d = pz2Var;
        this.b = i2;
        this.c = i3;
        this.e = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((pz2) this.d).o.i(this.b, this.c, (pz2) this.d, (Map) this.e);
                break;
            case 1:
                ed0 ed0Var = (ed0) ((c6) this.d).b;
                ed0Var.a = ((File) this.e).getPath();
                ed0Var.b = this.b;
                ed0Var.c = this.c;
                break;
            case 2:
                ed0 ed0Var2 = (ed0) ((c6) this.d).b;
                ed0Var2.a = (String) this.e;
                ed0Var2.b = this.b;
                ed0Var2.c = this.c;
                break;
            case 3:
                t01 t01Var = (t01) this.d;
                ed0 ed0Var3 = (ed0) t01Var.b;
                File file = (File) this.e;
                ed0Var3.a = file.getPath();
                int i2 = this.b;
                ed0Var3.b = i2;
                int i3 = this.c;
                ed0Var3.c = i3;
                og1 og1Var = (og1) t01Var.d;
                String path = file.getPath();
                path.getClass();
                og1Var.invoke(path, Integer.valueOf(i2), Integer.valueOf(i3));
                break;
            case 4:
                t01 t01Var2 = (t01) this.d;
                ed0 ed0Var4 = (ed0) t01Var2.b;
                String str = (String) this.e;
                ed0Var4.a = str;
                int i4 = this.b;
                ed0Var4.b = i4;
                int i5 = this.c;
                ed0Var4.c = i5;
                ((og1) t01Var2.d).invoke(str, Integer.valueOf(i4), Integer.valueOf(i5));
                break;
            default:
                ((uy1) this.e).b.onActivityResized(this.b, this.c, (Bundle) this.d);
                break;
        }
    }

    public /* synthetic */ my0(Runnable runnable, Object obj, int i2, int i3, int i4) {
        this.a = i4;
        this.d = runnable;
        this.e = obj;
        this.b = i2;
        this.c = i3;
    }

    public my0(uy1 uy1Var, int i2, int i3, Bundle bundle) {
        this.a = 5;
        this.e = uy1Var;
        this.b = i2;
        this.c = i3;
        this.d = bundle;
    }
}

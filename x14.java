package defpackage;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x14 {
    public ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4535i;
    public int j;
    public CharSequence k;
    public int l;
    public CharSequence m;
    public ArrayList n;
    public ArrayList o;
    public boolean p;
    public ArrayList q;

    public final void b(w14 w14Var) {
        this.a.add(w14Var);
        w14Var.d = this.b;
        w14Var.e = this.c;
        w14Var.f = this.d;
        w14Var.g = this.e;
    }

    public abstract void c(int i2, Fragment fragment, String str, int i3);

    public final void d(int i2, Fragment fragment, String str) {
        if (i2 != 0) {
            c(i2, fragment, str, 2);
        } else {
            zg0.p("Must use non-zero containerViewId");
        }
    }
}

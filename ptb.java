package defpackage;

import android.os.Build;
import android.view.View;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.snapshots.a;
import androidx.compose.runtime.snapshots.c;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ptb {
    public static final WeakHashMap v = new WeakHashMap();
    public final um a = p.a(4, "captionBar");
    public final um b;
    public final um c;
    public final um d;
    public final um e;
    public final um f;
    public final um g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final um f3910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final um f3911i;
    public final mza j;
    public final xra k;
    public final xra l;
    public final xra m;
    public final mza n;
    public final mza o;
    public final mza p;
    public final mza q;
    public final mza r;
    public final boolean s;
    public int t;
    public final zy4 u;

    public ptb(View view) {
        um umVarA = p.a(128, "displayCutout");
        this.b = umVarA;
        um umVarA2 = p.a(8, "ime");
        this.c = umVarA2;
        um umVarA3 = p.a(32, "mandatorySystemGestures");
        this.d = umVarA3;
        this.e = p.a(2, "navigationBars");
        this.f = p.a(1, "statusBars");
        um umVarA4 = p.a(7, "systemBars");
        this.g = umVarA4;
        um umVarA5 = p.a(16, "systemGestures");
        this.f3910h = umVarA5;
        um umVarA6 = p.a(64, "tappableElement");
        this.f3911i = umVarA6;
        mza mzaVar = new mza(new az4(0, 0, 0, 0), "waterfall");
        this.j = mzaVar;
        xra xraVar = new xra(new xra(umVarA4, umVarA2), umVarA);
        this.k = xraVar;
        xra xraVar2 = new xra(new xra(new xra(umVarA6, umVarA3), umVarA5), mzaVar);
        this.l = xraVar2;
        this.m = new xra(xraVar, xraVar2);
        this.n = p.b(4, "captionBarIgnoringVisibility");
        this.o = p.b(2, "navigationBarsIgnoringVisibility");
        this.p = p.b(1, "statusBarsIgnoringVisibility");
        this.q = p.b(7, "systemBarsIgnoringVisibility");
        this.r = p.b(64, "tappableElementIgnoringVisibility");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.s = bool != null ? bool.booleanValue() : true;
        this.u = new zy4(this);
    }

    public final void a(ktb ktbVar, int i2) {
        boolean z;
        ktbVar.getClass();
        this.a.f(ktbVar, i2);
        this.c.f(ktbVar, i2);
        this.b.f(ktbVar, i2);
        this.e.f(ktbVar, i2);
        this.f.f(ktbVar, i2);
        this.g.f(ktbVar, i2);
        this.f3910h.f(ktbVar, i2);
        this.f3911i.f(ktbVar, i2);
        this.d.f(ktbVar, i2);
        if (i2 == 0) {
            mza mzaVar = this.n;
            wy4 wy4VarG = ktbVar.a.g(4);
            wy4VarG.getClass();
            az4 az4VarT0 = hya.t0(wy4VarG);
            mzaVar.getClass();
            mzaVar.b.setValue(az4VarT0);
            mza mzaVar2 = this.o;
            wy4 wy4VarG2 = ktbVar.a.g(2);
            wy4VarG2.getClass();
            az4 az4VarT1 = hya.t0(wy4VarG2);
            mzaVar2.getClass();
            mzaVar2.b.setValue(az4VarT1);
            mza mzaVar3 = this.p;
            wy4 wy4VarG3 = ktbVar.a.g(1);
            wy4VarG3.getClass();
            az4 az4VarT2 = hya.t0(wy4VarG3);
            mzaVar3.getClass();
            mzaVar3.b.setValue(az4VarT2);
            mza mzaVar4 = this.q;
            wy4 wy4VarG4 = ktbVar.a.g(7);
            wy4VarG4.getClass();
            az4 az4VarT3 = hya.t0(wy4VarG4);
            mzaVar4.getClass();
            mzaVar4.b.setValue(az4VarT3);
            mza mzaVar5 = this.r;
            wy4 wy4VarG5 = ktbVar.a.g(64);
            wy4VarG5.getClass();
            az4 az4VarT4 = hya.t0(wy4VarG5);
            mzaVar5.getClass();
            mzaVar5.b.setValue(az4VarT4);
            sw2 sw2VarE = ktbVar.a.e();
            if (sw2VarE != null) {
                wy4 wy4VarC = Build.VERSION.SDK_INT >= 30 ? wy4.c(rw2.b(sw2VarE.a)) : wy4.e;
                mza mzaVar6 = this.j;
                az4 az4VarT5 = hya.t0(wy4VarC);
                mzaVar6.getClass();
                mzaVar6.b.setValue(az4VarT5);
            }
        }
        synchronized (c.c) {
            ur6 ur6Var = ((a) c.j.get()).f4580h;
            z = ur6Var != null && ur6Var.c();
        }
        if (z) {
            c.a();
        }
    }
}

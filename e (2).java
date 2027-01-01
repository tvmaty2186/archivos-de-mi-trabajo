package coil.compose;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.abc;
import defpackage.b46;
import defpackage.c05;
import defpackage.ck6;
import defpackage.h00;
import defpackage.h03;
import defpackage.i00;
import defpackage.in7;
import defpackage.j00;
import defpackage.j2a;
import defpackage.k00;
import defpackage.ki1;
import defpackage.kn0;
import defpackage.l00;
import defpackage.ma2;
import defpackage.mm9;
import defpackage.od1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.sd1;
import defpackage.sr8;
import defpackage.tt4;
import defpackage.uq1;
import defpackage.vs4;
import defpackage.vt4;
import defpackage.w34;
import defpackage.wl;
import defpackage.wp1;
import defpackage.xp1;
import defpackage.zt4;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends androidx.compose.ui.graphics.painter.a implements sr8 {
    public static final Function1 v = new Function1<l00, l00>() { // from class: coil.compose.AsyncImagePainter$Companion$DefaultTransform$1
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final l00 invoke(@NotNull l00 l00Var) {
            return l00Var;
        }
    };
    public uq1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f471h = abc.d(new mm9(mm9.b));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f472i;
    public final ParcelableSnapshotMutableState j;
    public final ParcelableSnapshotMutableState k;
    public l00 l;
    public androidx.compose.ui.graphics.painter.a m;
    public Function1 n;
    public Function1 o;
    public xp1 p;
    public int q;
    public boolean r;
    public final ParcelableSnapshotMutableState s;
    public final ParcelableSnapshotMutableState t;
    public final ParcelableSnapshotMutableState u;

    public e(vt4 vt4Var, vs4 vs4Var) {
        ck6 ck6Var = ck6.e;
        this.f472i = androidx.compose.runtime.e.f(null, ck6Var);
        this.j = androidx.compose.runtime.e.f(Float.valueOf(1.0f), ck6Var);
        this.k = androidx.compose.runtime.e.f(null, ck6Var);
        h00 h00Var = h00.a;
        this.l = h00Var;
        this.n = v;
        this.p = wp1.b;
        this.q = 1;
        this.s = androidx.compose.runtime.e.f(h00Var, ck6Var);
        this.t = androidx.compose.runtime.e.f(vt4Var, ck6Var);
        this.u = androidx.compose.runtime.e.f(vs4Var, ck6Var);
    }

    @Override // defpackage.sr8
    public final void a() {
        if (this.g != null) {
            return;
        }
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(j2aVarB, b46.a.e));
        this.g = uq1VarB;
        Object obj = this.m;
        sr8 sr8Var = obj instanceof sr8 ? (sr8) obj : null;
        if (sr8Var != null) {
            sr8Var.a();
        }
        if (!this.r) {
            ki1.C(uq1VarB, null, null, new AsyncImagePainter$onRemembered$1(this, null), 3);
            return;
        }
        tt4 tt4VarA = vt4.a((vt4) this.t.getValue());
        tt4VarA.b = ((coil.b) ((vs4) this.u.getValue())).b;
        tt4VarA.q = null;
        tt4VarA.a().z.getClass();
        ma2 ma2Var = defpackage.g.a;
        k(new j00(null));
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean b(float f) {
        this.j.setValue(Float.valueOf(f));
        return true;
    }

    @Override // defpackage.sr8
    public final void c() {
        uq1 uq1Var = this.g;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.g = null;
        Object obj = this.m;
        sr8 sr8Var = obj instanceof sr8 ? (sr8) obj : null;
        if (sr8Var != null) {
            sr8Var.c();
        }
    }

    @Override // defpackage.sr8
    public final void d() {
        uq1 uq1Var = this.g;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.g = null;
        Object obj = this.m;
        sr8 sr8Var = obj instanceof sr8 ? (sr8) obj : null;
        if (sr8Var != null) {
            sr8Var.d();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final boolean e(od1 od1Var) {
        this.k.setValue(od1Var);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final long h() {
        androidx.compose.ui.graphics.painter.a aVar = (androidx.compose.ui.graphics.painter.a) this.f472i.getValue();
        return aVar != null ? aVar.h() : mm9.c;
    }

    @Override // androidx.compose.ui.graphics.painter.a
    public final void i(h03 h03Var) {
        mm9 mm9Var = new mm9(h03Var.c());
        f0 f0Var = this.f471h;
        f0Var.getClass();
        f0Var.k(null, mm9Var);
        androidx.compose.ui.graphics.painter.a aVar = (androidx.compose.ui.graphics.painter.a) this.f472i.getValue();
        if (aVar != null) {
            aVar.g(h03Var, h03Var.c(), ((Number) this.j.getValue()).floatValue(), (od1) this.k.getValue());
        }
    }

    public final androidx.compose.ui.graphics.painter.a j(Drawable drawable) {
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable instanceof ColorDrawable ? new sd1(in7.b(((ColorDrawable) drawable).getColor())) : new com.google.accompanist.drawablepainter.a(drawable.mutate());
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        bitmap.getClass();
        wl wlVar = new wl(bitmap);
        int i2 = this.q;
        kn0 kn0Var = new kn0(wlVar, c05.b, w34.a(bitmap.getWidth(), bitmap.getHeight()));
        kn0Var.j = i2;
        return kn0Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public final void k(l00 l00Var) {
        zt4 zt4Var;
        Function1 function1;
        Object objA;
        sr8 sr8Var;
        sr8 sr8Var2;
        l00 l00Var2 = this.l;
        l00 l00Var3 = (l00) this.n.invoke(l00Var);
        this.l = l00Var3;
        this.s.setValue(l00Var3);
        if (!(l00Var3 instanceof k00)) {
            if (l00Var3 instanceof i00) {
                zt4Var = ((i00) l00Var3).b;
            }
            androidx.compose.ui.graphics.painter.a aVarA = l00Var3.a();
            this.m = aVarA;
            this.f472i.setValue(aVarA);
            if (this.g != null && l00Var2.a() != l00Var3.a()) {
                objA = l00Var2.a();
                if (objA instanceof sr8) {
                    sr8Var = (sr8) objA;
                } else {
                    sr8Var = null;
                }
                if (sr8Var != null) {
                    sr8Var.d();
                }
                Object objA2 = l00Var3.a();
                sr8Var2 = objA2 instanceof sr8 ? (sr8) objA2 : null;
                if (sr8Var2 != null) {
                    sr8Var2.a();
                }
            }
            function1 = this.o;
            if (function1 != null) {
                function1.invoke(l00Var3);
            }
        }
        zt4Var = ((k00) l00Var3).b;
        zt4Var.a().g.getClass();
        androidx.compose.ui.graphics.painter.a aVarA2 = l00Var3.a();
        this.m = aVarA2;
        this.f472i.setValue(aVarA2);
        if (this.g != null) {
            objA = l00Var2.a();
            if (objA instanceof sr8) {
                sr8Var = (sr8) objA;
            } else {
                sr8Var = null;
            }
            if (sr8Var != null) {
                sr8Var.d();
            }
            Object objA3 = l00Var3.a();
            if (objA3 instanceof sr8) {
            }
            if (sr8Var2 != null) {
                sr8Var2.a();
            }
        }
        function1 = this.o;
        if (function1 != null) {
            function1.invoke(l00Var3);
        }
    }
}

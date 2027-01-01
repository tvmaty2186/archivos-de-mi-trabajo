package defpackage;

import androidx.compose.animation.core.e;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lja implements av9 {
    public final ah6 a;
    public final ParcelableSnapshotMutableState b;
    public final ParcelableSnapshotMutableState c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public final ParcelableSnapshotMutableState f;
    public final ParcelableSnapshotMutableState g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f3568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public lo f3569i;
    public final zs9 j;
    public final /* synthetic */ e k;

    public lja(e eVar, Object obj, lo loVar, ah6 ah6Var, String str) {
        loVar.getClass();
        ah6Var.getClass();
        str.getClass();
        this.k = eVar;
        this.a = ah6Var;
        ck6 ck6Var = ck6.e;
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateF = androidx.compose.runtime.e.f(obj, ck6Var);
        this.b = parcelableSnapshotMutableStateF;
        Object objInvoke = null;
        this.c = androidx.compose.runtime.e.f(d12.R(7, null), ck6Var);
        this.d = androidx.compose.runtime.e.f(new s7a(b(), ah6Var, obj, parcelableSnapshotMutableStateF.getValue(), loVar), ck6Var);
        this.e = androidx.compose.runtime.e.f(Boolean.TRUE, ck6Var);
        this.f = androidx.compose.runtime.e.f(0L, ck6Var);
        this.g = androidx.compose.runtime.e.f(Boolean.FALSE, ck6Var);
        this.f3568h = androidx.compose.runtime.e.f(obj, ck6Var);
        this.f3569i = loVar;
        Float f = (Float) pib.b.get(ah6Var);
        if (f != null) {
            float fFloatValue = f.floatValue();
            lo loVar2 = (lo) ((Function1) ah6Var.b).invoke(obj);
            int iB = loVar2.b();
            for (int i2 = 0; i2 < iB; i2++) {
                loVar2.e(fFloatValue, i2);
            }
            objInvoke = ((Function1) this.a.c).invoke(loVar2);
        }
        this.j = d12.R(3, objInvoke);
    }

    public static void c(lja ljaVar, Object obj, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            obj = ljaVar.f3568h.getValue();
        }
        Object obj2 = obj;
        if ((i2 & 2) != 0) {
            z = false;
        }
        bo3 bo3VarB = (!z || (ljaVar.b() instanceof zs9)) ? ljaVar.b() : ljaVar.j;
        ljaVar.d.setValue(new s7a(bo3VarB, ljaVar.a, obj2, ljaVar.b.getValue(), ljaVar.f3569i));
        e eVar = ljaVar.k;
        eVar.g.setValue(Boolean.TRUE);
        if (!eVar.d()) {
            return;
        }
        ListIterator listIterator = eVar.f109h.listIterator();
        long jMax = 0;
        while (true) {
            jj4 jj4Var = (jj4) listIterator;
            if (!jj4Var.hasNext()) {
                eVar.g.setValue(Boolean.FALSE);
                return;
            }
            lja ljaVar2 = (lja) jj4Var.next();
            jMax = Math.max(jMax, ljaVar2.a().f4098h);
            ljaVar2.f3568h.setValue(ljaVar2.a().b(0L));
            ljaVar2.f3569i = ljaVar2.a().c(0L);
        }
    }

    public final s7a a() {
        return (s7a) this.d.getValue();
    }

    public final bo3 b() {
        return (bo3) this.c.getValue();
    }

    public final void d(Object obj, Object obj2, bo3 bo3Var) {
        bo3Var.getClass();
        this.b.setValue(obj2);
        this.c.setValue(bo3Var);
        if (Intrinsics.b(a().c, obj) && Intrinsics.b(a().d, obj2)) {
            return;
        }
        c(this, obj, false, 2);
    }

    public final void e(Object obj, bo3 bo3Var) {
        bo3Var.getClass();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.b;
        boolean zB = Intrinsics.b(parcelableSnapshotMutableState.getValue(), obj);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.g;
        if (!zB || ((Boolean) parcelableSnapshotMutableState2.getValue()).booleanValue()) {
            parcelableSnapshotMutableState.setValue(obj);
            this.c.setValue(bo3Var);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = this.e;
            c(this, null, !((Boolean) parcelableSnapshotMutableState3.getValue()).booleanValue(), 1);
            Boolean bool = Boolean.FALSE;
            parcelableSnapshotMutableState3.setValue(bool);
            this.f.setValue(Long.valueOf(((Number) this.k.e.getValue()).longValue()));
            parcelableSnapshotMutableState2.setValue(bool);
        }
    }

    @Override // defpackage.av9
    public final Object getValue() {
        return this.f3568h.getValue();
    }
}

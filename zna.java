package defpackage;

import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseBooleanArray;
import android.view.View;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.NativeKind;
import com.facebook.react.views.view.ReactViewManager;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zna {
    public final Object a;
    public final ec3 b;
    public final ReactApplicationContext c;
    public final vg9 d;
    public final mab e;
    public final zoa f;
    public final nx6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f4749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4750i;
    public volatile boolean j;

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public zna(ReactApplicationContext reactApplicationContext, mab mabVar, ec3 ec3Var, int i2) {
        zoa zoaVar = new zoa(reactApplicationContext, new mx6(mabVar), i2);
        this.a = new Object();
        vg9 vg9Var = new vg9();
        this.d = vg9Var;
        this.f4749h = new int[4];
        this.f4750i = 0L;
        this.j = true;
        this.c = reactApplicationContext;
        this.e = mabVar;
        this.f = zoaVar;
        this.g = new nx6(zoaVar, vg9Var);
        this.b = ec3Var;
    }

    public final void a(yk8 yk8Var, float f, float f2, ArrayList arrayList) {
        zk8 zk8Var = (zk8) yk8Var;
        boolean z = zk8Var.f;
        e eVar = zk8Var.u;
        boolean z2 = true;
        if (z || zk8Var.p() || (eVar != null && YogaNative.jni_YGNodeIsDirtyJNI(eVar.f))) {
            if (zk8Var.p()) {
                float f3 = eVar.f();
                float fG = eVar.g();
                float f4 = f + f3;
                int iRound = Math.round(f4);
                float f5 = f2 + fG;
                int iRound2 = Math.round(f5);
                int iRound3 = Math.round(eVar.e() + f4);
                int iRound4 = Math.round(eVar.b() + f5);
                int iRound5 = Math.round(f3);
                int iRound6 = Math.round(fG);
                int i2 = iRound3 - iRound;
                int i3 = iRound4 - iRound2;
                if ((iRound5 != zk8Var.n || iRound6 != zk8Var.o || i2 != zk8Var.p || i3 != zk8Var.q) && zk8Var.e) {
                    int i4 = zk8Var.a;
                    vg9 vg9Var = this.d;
                    vg9Var.c.w();
                    if (!vg9Var.b.get(i4)) {
                        arrayList.add(zk8Var);
                    }
                }
            }
            ArrayList arrayListD = zk8Var.d();
            if (arrayListD != null) {
                int size = arrayListD.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayListD.get(i5);
                    i5++;
                    a((yk8) obj, eVar.f() + f, eVar.g() + f2, arrayList);
                }
            }
            boolean z3 = zk8Var.f;
            zoa zoaVar = this.f;
            if (z3) {
                zk8Var.s(zoaVar);
            }
            boolean zP = zk8Var.p();
            nx6 nx6Var = this.g;
            if (zP) {
                float f6 = eVar.f();
                float fG2 = eVar.g();
                float f7 = f + f6;
                int iRound7 = Math.round(f7);
                float f8 = f2 + fG2;
                int iRound8 = Math.round(f8);
                int iRound9 = Math.round(eVar.e() + f7);
                int iRound10 = Math.round(eVar.b() + f8);
                int iRound11 = Math.round(f6);
                int iRound12 = Math.round(fG2);
                int i6 = iRound9 - iRound7;
                int i7 = iRound10 - iRound8;
                if (iRound11 == zk8Var.n && iRound12 == zk8Var.o && i6 == zk8Var.p && i7 == zk8Var.q) {
                    z2 = false;
                }
                zk8Var.n = iRound11;
                zk8Var.o = iRound12;
                zk8Var.p = i6;
                zk8Var.q = i7;
                if (z2) {
                    if (nx6Var != null) {
                        nx6Var.d(zk8Var);
                    } else {
                        zoaVar.f4751h.add(new woa(zoaVar, zk8Var.f4744h.a, zk8Var.a, iRound11, iRound12, i6, i7, eVar.a()));
                    }
                }
            }
            zk8Var.f = false;
            if (zk8Var.p() && eVar != null) {
                eVar.j();
            }
            nx6Var.c.clear();
        }
    }

    public final void b(yk8 yk8Var) {
        zk8 zk8Var = (zk8) yk8Var;
        String str = zk8Var.b;
        yzb.f(str);
        NativeModule nativeModuleA = this.e.a(str);
        if (!(nativeModuleA instanceof rq4)) {
            String str2 = zk8Var.b;
            yzb.f(str2);
            throw new IllegalViewOperationException("Trying to use view " + str2 + " as a parent, but its Manager doesn't extends ViewGroupManager");
        }
        if (((rq4) nativeModuleA).needsCustomLayoutForChildren()) {
            String str3 = zk8Var.b;
            yzb.f(str3);
            throw new IllegalViewOperationException("Trying to measure a view using measureLayout/measureLayoutRelativeToParent relative to an ancestor that requires custom layout for it's children (" + str3 + "). Use measure instead.");
        }
    }

    public final void c(yk8 yk8Var) {
        new ArrayList().add("rootTag: " + String.valueOf(((zk8) yk8Var).a));
        Trace.beginSection(rv.r0("cssRoot.calculateLayout"));
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            int iIntValue = ((zk8) yk8Var).v.intValue();
            int iIntValue2 = ((zk8) yk8Var).w.intValue();
            float size = Float.NaN;
            float size2 = View.MeasureSpec.getMode(iIntValue) == 0 ? Float.NaN : View.MeasureSpec.getSize(iIntValue);
            if (View.MeasureSpec.getMode(iIntValue2) != 0) {
                size = View.MeasureSpec.getSize(iIntValue2);
            }
            ((zk8) yk8Var).h(size2, size);
        } finally {
            Trace.endSection();
            this.f4750i = SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }

    public final boolean d(int i2, String str) {
        if (this.d.a(i2) != null) {
            return true;
        }
        xi3.o("ReactNative", k5c.h(i2, "Unable to execute operation ", str, " on view with tag: ", ", since the view does not exist"));
        return false;
    }

    public final void e(int i2) {
        new ArrayList().add("batchId: " + String.valueOf(i2));
        Trace.beginSection(rv.r0("UIImplementation.dispatchViewUpdates"));
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            k();
            this.g.c.clear();
            this.f.a(i2, jUptimeMillis, this.f4750i);
        } finally {
            Trace.endSection();
        }
    }

    public final void f() {
        zoa zoaVar = this.f;
        if (zoaVar.f4751h.isEmpty() && zoaVar.g.isEmpty()) {
            e(-1);
        }
    }

    public final void g(yk8 yk8Var, bl8 bl8Var) {
        zk8 zk8Var = (zk8) yk8Var;
        if (zk8Var instanceof s34) {
            return;
        }
        qba qbaVar = zk8Var.d;
        yzb.f(qbaVar);
        nx6 nx6Var = this.g;
        nx6Var.getClass();
        String str = zk8Var.b;
        yzb.f(str);
        zk8Var.z(str.equals(ReactViewManager.REACT_CLASS) && nx6.f(bl8Var));
        if (zk8Var.l() != NativeKind.NONE) {
            zoa zoaVar = nx6Var.a;
            int i2 = zk8Var.a;
            String str2 = zk8Var.b;
            yzb.f(str2);
            zoaVar.b(qbaVar, i2, str2, bl8Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    public final void h(int i2, int i3, int[] iArr) {
        int iRound;
        int iRound2;
        vg9 vg9Var = this.d;
        yk8 yk8VarA = vg9Var.a(i2);
        yk8 yk8VarA2 = vg9Var.a(i3);
        if (yk8VarA == null || yk8VarA2 == null) {
            StringBuilder sb = new StringBuilder("Tag ");
            if (yk8VarA != null) {
                i2 = i3;
            }
            throw new IllegalViewOperationException(js1.k(sb, " does not exist", i2));
        }
        if (yk8VarA != yk8VarA2) {
            for (zk8 zk8Var = ((zk8) yk8VarA).f4744h; zk8Var != yk8VarA2; zk8Var = zk8Var.f4744h) {
                if (zk8Var == null) {
                    throw new IllegalViewOperationException(jl5.e(i3, i2, "Tag ", " is not an ancestor of tag "));
                }
            }
        }
        if (yk8VarA != yk8VarA2) {
            zk8 zk8Var2 = (zk8) yk8VarA;
            if (zk8Var2 instanceof s34) {
                iRound = 0;
                iRound2 = 0;
            } else {
                e eVar = zk8Var2.u;
                iRound2 = Math.round(eVar.f());
                iRound = Math.round(eVar.g());
                for (zk8 zk8Var3 = zk8Var2.f4744h; zk8Var3 != yk8VarA2; zk8Var3 = zk8Var3.f4744h) {
                    yzb.f(zk8Var3);
                    e eVar2 = zk8Var3.u;
                    b(zk8Var3);
                    iRound2 += Math.round(eVar2.f());
                    iRound += Math.round(eVar2.g());
                }
                b(yk8VarA2);
            }
        } else {
            iRound = 0;
            iRound2 = 0;
        }
        iArr[0] = iRound2;
        iArr[1] = iRound;
        zk8 zk8Var4 = (zk8) yk8VarA;
        iArr[2] = zk8Var4.p;
        iArr[3] = zk8Var4.q;
    }

    public final void i(yk8 yk8Var) {
        e eVar;
        zk8 zk8Var = (zk8) yk8Var;
        if (zk8Var.f || zk8Var.p() || ((eVar = zk8Var.u) != null && YogaNative.jni_YGNodeIsDirtyJNI(eVar.f))) {
            for (int i2 = 0; i2 < zk8Var.k(); i2++) {
                i(zk8Var.j(i2));
            }
            zk8Var.e(this.g);
        }
    }

    public final void j(yk8 yk8Var) {
        ArrayList arrayList;
        int i2 = nx6.d;
        zk8 zk8Var = (zk8) yk8Var;
        ArrayList arrayList2 = zk8Var.m;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            while (true) {
                size--;
                arrayList = zk8Var.m;
                if (size < 0) {
                    break;
                } else {
                    ((zk8) arrayList.get(size)).l = null;
                }
            }
            arrayList.clear();
        }
        int i3 = zk8Var.a;
        vg9 vg9Var = this.d;
        vg9Var.c.w();
        if (vg9Var.b.get(i3)) {
            throw new IllegalViewOperationException(ij6.k(i3, "Trying to remove root node ", " without using removeRootNode!"));
        }
        vg9Var.a.remove(i3);
        zk8 zk8Var2 = (zk8) yk8Var;
        for (int iK = zk8Var2.k() - 1; iK >= 0; iK--) {
            j(zk8Var2.j(iK));
        }
        e eVar = zk8Var2.u;
        if (zk8Var2.k() == 0) {
            return;
        }
        int iO = 0;
        for (int iK2 = zk8Var2.k() - 1; iK2 >= 0; iK2--) {
            if (eVar != null && !zk8Var2.q()) {
                eVar.k(iK2);
            }
            zk8 zk8VarJ = zk8Var2.j(iK2);
            zk8VarJ.f4744h = null;
            iO += zk8VarJ.o();
            e eVar2 = zk8VarJ.u;
            if (eVar2 != null) {
                eVar2.l();
            }
        }
        ArrayList arrayList3 = zk8Var2.g;
        yzb.f(arrayList3);
        arrayList3.clear();
        zk8Var2.r();
        zk8Var2.k -= iO;
        zk8Var2.E(-iO);
    }

    public final void k() {
        String str;
        String str2;
        zna znaVar = this;
        String str3 = "";
        String str4 = ": ";
        vg9 vg9Var = znaVar.d;
        Trace.beginSection(rv.r0("UIImplementation.updateViewHierarchy"));
        int i2 = 0;
        while (true) {
            try {
                fo4 fo4Var = vg9Var.c;
                SparseBooleanArray sparseBooleanArray = vg9Var.b;
                fo4Var.w();
                if (i2 >= sparseBooleanArray.size()) {
                    Trace.endSection();
                    return;
                }
                vg9Var.c.w();
                yk8 yk8VarA = vg9Var.a(sparseBooleanArray.keyAt(i2));
                if (((zk8) yk8VarA).v == null || ((zk8) yk8VarA).w == null) {
                    str = str3;
                    str2 = str4;
                } else {
                    new ArrayList().add("rootTag" + str4 + String.valueOf(((zk8) yk8VarA).a));
                    StringBuilder sb = new StringBuilder();
                    sb.append("UIImplementation.notifyOnBeforeLayoutRecursive");
                    sb.append(str3);
                    Trace.beginSection(rv.r0(sb.toString()));
                    try {
                        znaVar.i(yk8VarA);
                        Trace.endSection();
                        znaVar.c(yk8VarA);
                        new ArrayList().add("rootTag" + str4 + String.valueOf(((zk8) yk8VarA).a));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("UIImplementation.applyUpdatesRecursive");
                        sb2.append(str3);
                        Trace.beginSection(rv.r0(sb2.toString()));
                        try {
                            ArrayList arrayList = new ArrayList();
                            znaVar.a(yk8VarA, 0.0f, 0.0f, arrayList);
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                yk8 yk8Var = (yk8) obj;
                                ec3 ec3Var = znaVar.b;
                                int i4 = ((zk8) yk8Var).a;
                                int i5 = ((zk8) yk8Var).n;
                                int i6 = ((zk8) yk8Var).o;
                                int i7 = ((zk8) yk8Var).p;
                                int i8 = ((zk8) yk8Var).q;
                                le7 le7Var = (le7) le7.l.e();
                                if (le7Var == null) {
                                    le7Var = new le7();
                                }
                                le7 le7Var2 = le7Var;
                                String str5 = str3;
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                String str6 = str4;
                                le7Var2.b = -1;
                                le7Var2.c = i4;
                                le7Var2.d = jUptimeMillis;
                                le7Var2.a = true;
                                le7Var2.f3559h = i5;
                                le7Var2.f3560i = i6;
                                le7Var2.j = i7;
                                le7Var2.k = i8;
                                ec3Var.d(le7Var2);
                                znaVar = this;
                                str3 = str5;
                                str4 = str6;
                            }
                            str = str3;
                            str2 = str4;
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                i2++;
                znaVar = this;
                str3 = str;
                str4 = str2;
            } catch (Throwable th3) {
                Trace.endSection();
                throw th3;
            }
        }
    }
}

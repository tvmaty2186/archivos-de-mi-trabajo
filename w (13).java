package androidx.fragment.app;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import defpackage.aa;
import defpackage.ap1;
import defpackage.bw1;
import defpackage.c81;
import defpackage.ce7;
import defpackage.cf7;
import defpackage.do3;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.ebb;
import defpackage.ek1;
import defpackage.f04;
import defpackage.fbb;
import defpackage.ga;
import defpackage.gha;
import defpackage.gz3;
import defpackage.h14;
import defpackage.ha;
import defpackage.ho3;
import defpackage.i04;
import defpackage.j04;
import defpackage.j2b;
import defpackage.jh6;
import defpackage.jl5;
import defpackage.k04;
import defpackage.l04;
import defpackage.l14;
import defpackage.m04;
import defpackage.n04;
import defpackage.n59;
import defpackage.o04;
import defpackage.p04;
import defpackage.pe7;
import defpackage.pq;
import defpackage.py5;
import defpackage.q04;
import defpackage.q59;
import defpackage.qe7;
import defpackage.qr5;
import defpackage.rv5;
import defpackage.ty5;
import defpackage.u14;
import defpackage.w14;
import defpackage.wq8;
import defpackage.xj6;
import defpackage.yz0;
import defpackage.zd7;
import defpackage.zg0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public ga C;
    public ga D;
    public ga E;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public x O;
    public boolean b;
    public ArrayList e;
    public androidx.activity.b g;
    public final j04 q;
    public final j04 r;
    public final j04 s;
    public final j04 t;
    public f04 w;
    public gz3 x;
    public Fragment y;
    public Fragment z;
    public final ArrayList a = new ArrayList();
    public final z c = new z();
    public ArrayList d = new ArrayList();
    public final s f = new s(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f238h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f239i = new u(this);
    public final AtomicInteger j = new AtomicInteger();
    public final Map k = do3.o();
    public final Map l = do3.o();
    public final Map m = do3.o();
    public final ArrayList n = new ArrayList();
    public final py5 o = new py5(this);
    public final CopyOnWriteArrayList p = new CopyOnWriteArrayList();
    public final k04 u = new k04(this);
    public int v = -1;
    public final l04 A = new l04(this);
    public final xj6 B = new xj6(21);
    public ArrayDeque F = new ArrayDeque();
    public final rv5 P = new rv5(this, 4);

    /* JADX WARN: Type inference failed for: r0v13, types: [j04] */
    /* JADX WARN: Type inference failed for: r0v14, types: [j04] */
    /* JADX WARN: Type inference failed for: r0v15, types: [j04] */
    /* JADX WARN: Type inference failed for: r0v16, types: [j04] */
    public w() {
        final int i2 = 0;
        this.q = new ap1(this) { // from class: j04
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            @Override // defpackage.ap1
            public final void accept(Object obj) {
                int i3 = i2;
                w wVar = this.b;
                switch (i3) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (wVar.L()) {
                            wVar.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wVar.L() && num.intValue() == 80) {
                            wVar.m(false);
                            break;
                        }
                        break;
                    case 2:
                        lq6 lq6Var = (lq6) obj;
                        if (wVar.L()) {
                            wVar.n(lq6Var.a, false);
                        }
                        break;
                    default:
                        aq7 aq7Var = (aq7) obj;
                        if (wVar.L()) {
                            wVar.s(aq7Var.a, false);
                        }
                        break;
                }
            }
        };
        final int i3 = 1;
        this.r = new ap1(this) { // from class: j04
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            @Override // defpackage.ap1
            public final void accept(Object obj) {
                int i4 = i3;
                w wVar = this.b;
                switch (i4) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (wVar.L()) {
                            wVar.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wVar.L() && num.intValue() == 80) {
                            wVar.m(false);
                            break;
                        }
                        break;
                    case 2:
                        lq6 lq6Var = (lq6) obj;
                        if (wVar.L()) {
                            wVar.n(lq6Var.a, false);
                        }
                        break;
                    default:
                        aq7 aq7Var = (aq7) obj;
                        if (wVar.L()) {
                            wVar.s(aq7Var.a, false);
                        }
                        break;
                }
            }
        };
        final int i4 = 2;
        this.s = new ap1(this) { // from class: j04
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            @Override // defpackage.ap1
            public final void accept(Object obj) {
                int i5 = i4;
                w wVar = this.b;
                switch (i5) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (wVar.L()) {
                            wVar.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wVar.L() && num.intValue() == 80) {
                            wVar.m(false);
                            break;
                        }
                        break;
                    case 2:
                        lq6 lq6Var = (lq6) obj;
                        if (wVar.L()) {
                            wVar.n(lq6Var.a, false);
                        }
                        break;
                    default:
                        aq7 aq7Var = (aq7) obj;
                        if (wVar.L()) {
                            wVar.s(aq7Var.a, false);
                        }
                        break;
                }
            }
        };
        final int i5 = 3;
        this.t = new ap1(this) { // from class: j04
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            @Override // defpackage.ap1
            public final void accept(Object obj) {
                int i6 = i5;
                w wVar = this.b;
                switch (i6) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (wVar.L()) {
                            wVar.i(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (wVar.L() && num.intValue() == 80) {
                            wVar.m(false);
                            break;
                        }
                        break;
                    case 2:
                        lq6 lq6Var = (lq6) obj;
                        if (wVar.L()) {
                            wVar.n(lq6Var.a, false);
                        }
                        break;
                    default:
                        aq7 aq7Var = (aq7) obj;
                        if (wVar.L()) {
                            wVar.s(aq7Var.a, false);
                        }
                        break;
                }
            }
        };
    }

    public static HashSet F(a aVar) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < aVar.a.size(); i2++) {
            Fragment fragment = ((w14) aVar.a.get(i2)).b;
            if (fragment != null && aVar.g) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public static boolean J(int i2) {
        return Log.isLoggable("FragmentManager", i2);
    }

    public static boolean K(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        ArrayList arrayListE = fragment.mChildFragmentManager.c.e();
        int size = arrayListE.size();
        boolean zK = false;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListE.get(i2);
            i2++;
            Fragment fragment2 = (Fragment) obj;
            if (fragment2 != null) {
                zK = K(fragment2);
            }
            if (zK) {
                return true;
            }
        }
        return false;
    }

    public static boolean M(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        w wVar = fragment.mFragmentManager;
        return fragment.equals(wVar.z) && M(wVar.y);
    }

    public final void A(a aVar, boolean z) {
        if (z && (this.w == null || this.J)) {
            return;
        }
        y(z);
        aVar.a(this.L, this.M);
        this.b = true;
        try {
            W(this.L, this.M);
            d();
            i0();
            boolean z2 = this.K;
            z zVar = this.c;
            if (z2) {
                this.K = false;
                ArrayList arrayListD = zVar.d();
                int size = arrayListD.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListD.get(i2);
                    i2++;
                    y yVar = (y) obj;
                    Fragment fragment = yVar.c;
                    if (fragment.mDeferStart) {
                        if (this.b) {
                            this.K = true;
                        } else {
                            fragment.mDeferStart = false;
                            yVar.i();
                        }
                    }
                }
            }
            zVar.b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0221 A[PHI: r15
      0x0221: PHI (r15v14 int) = (r15v13 int), (r15v16 int) binds: [B:100:0x020e, B:104:0x0218] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0173  */
    /* JADX WARN: Code duplicated, block: B:66:0x0179  */
    public final void B(int i2, ArrayList arrayList, ArrayList arrayList2, int i3) {
        int i4;
        boolean z;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8 = i2;
        boolean z3 = ((a) arrayList.get(i8)).p;
        ArrayList arrayList3 = this.N;
        if (arrayList3 == null) {
            this.N = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.N;
        z zVar = this.c;
        arrayList4.addAll(zVar.f());
        Fragment fragment = this.z;
        int i9 = i8;
        boolean z4 = false;
        while (true) {
            int i10 = 1;
            if (i9 >= i3) {
                break;
            }
            a aVar = (a) arrayList.get(i9);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i9)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (zBooleanValue) {
                z = z3;
                i5 = i9;
                z2 = z4;
                int i11 = 1;
                ArrayList arrayList6 = aVar.a;
                int size = arrayList6.size() - 1;
                while (size >= 0) {
                    w14 w14Var = (w14) arrayList6.get(size);
                    int i12 = w14Var.a;
                    if (i12 == i11) {
                        arrayList5.remove(w14Var.b);
                    } else if (i12 != 3) {
                        switch (i12) {
                            case 6:
                                arrayList5.add(w14Var.b);
                                break;
                            case 7:
                                arrayList5.remove(w14Var.b);
                                break;
                            case 8:
                                fragment = null;
                                break;
                            case 9:
                                fragment = w14Var.b;
                                break;
                            case 10:
                                w14Var.f4432i = w14Var.f4431h;
                                break;
                        }
                    } else {
                        arrayList5.add(w14Var.b);
                    }
                    size--;
                    i11 = 1;
                }
            } else {
                ArrayList arrayList7 = aVar.a;
                int i13 = 0;
                while (i13 < arrayList7.size()) {
                    w14 w14Var2 = (w14) arrayList7.get(i13);
                    boolean z5 = z3;
                    int i14 = w14Var2.a;
                    if (i14 != i10) {
                        if (i14 != 2) {
                            if (i14 == 3 || i14 == 6) {
                                i9 = i9;
                                arrayList5.remove(w14Var2.b);
                                Fragment fragment2 = w14Var2.b;
                                if (fragment2 == fragment) {
                                    arrayList7.add(i13, new w14(fragment2, 9));
                                    i13++;
                                    fragment = null;
                                }
                                i6 = 1;
                            } else if (i14 == 7) {
                                i6 = 1;
                            } else if (i14 != 8) {
                                i9 = i9;
                            } else {
                                i9 = i9;
                                arrayList7.add(i13, new w14(fragment, 9, 0));
                                w14Var2.c = true;
                                i13++;
                                fragment = w14Var2.b;
                            }
                            i6 = 1;
                        } else {
                            i9 = i9;
                            Fragment fragment3 = w14Var2.b;
                            int i15 = fragment3.mContainerId;
                            int size2 = arrayList5.size() - 1;
                            boolean z6 = false;
                            while (size2 >= 0) {
                                boolean z7 = z4;
                                Fragment fragment4 = (Fragment) arrayList5.get(size2);
                                int i16 = size2;
                                if (fragment4.mContainerId != i15) {
                                    i15 = i15;
                                } else if (fragment4 == fragment3) {
                                    i15 = i15;
                                    z6 = true;
                                } else {
                                    if (fragment4 == fragment) {
                                        i7 = 0;
                                        arrayList7.add(i13, new w14(fragment4, 9, 0));
                                        i13++;
                                        fragment = null;
                                    } else {
                                        i7 = 0;
                                    }
                                    w14 w14Var3 = new w14(fragment4, 3, i7);
                                    w14Var3.d = w14Var2.d;
                                    w14Var3.f = w14Var2.f;
                                    w14Var3.e = w14Var2.e;
                                    w14Var3.g = w14Var2.g;
                                    arrayList7.add(i13, w14Var3);
                                    arrayList5.remove(fragment4);
                                    i13++;
                                    fragment = fragment;
                                }
                                size2 = i16 - 1;
                                i15 = i15;
                                z4 = z7;
                            }
                            z4 = z4;
                            i6 = 1;
                            if (z6) {
                                arrayList7.remove(i13);
                                i13--;
                            } else {
                                w14Var2.a = 1;
                                w14Var2.c = true;
                                arrayList5.add(fragment3);
                            }
                        }
                        i13 += i6;
                        i10 = i6;
                        z3 = z5;
                        i9 = i9;
                        z4 = z4;
                    } else {
                        i6 = i10;
                    }
                    z4 = z4;
                    arrayList5.add(w14Var2.b);
                    i13 += i6;
                    i10 = i6;
                    z3 = z5;
                    i9 = i9;
                    z4 = z4;
                }
                z = z3;
                i5 = i9;
                z2 = z4;
            }
            z4 = z2 || aVar.g;
            i9 = i5 + 1;
            z3 = z;
        }
        boolean z8 = z3;
        boolean z9 = z4;
        this.N.clear();
        if (!z8 && this.v >= 1) {
            for (int i17 = i8; i17 < i3; i17++) {
                ArrayList arrayList8 = ((a) arrayList.get(i17)).a;
                int size3 = arrayList8.size();
                int i18 = 0;
                while (i18 < size3) {
                    Object obj = arrayList8.get(i18);
                    i18++;
                    Fragment fragment5 = ((w14) obj).b;
                    if (fragment5 != null && fragment5.mFragmentManager != null) {
                        zVar.g(g(fragment5));
                    }
                }
            }
        }
        int i19 = i8;
        while (i19 < i3) {
            a aVar2 = (a) arrayList.get(i19);
            if (((Boolean) arrayList2.get(i19)).booleanValue()) {
                aVar2.e(-1);
                w wVar = aVar2.r;
                ArrayList arrayList9 = aVar2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    w14 w14Var4 = (w14) arrayList9.get(size4);
                    Fragment fragment6 = w14Var4.b;
                    if (fragment6 != null) {
                        fragment6.mBeingSaved = false;
                        fragment6.setPopDirection(z10);
                        int i20 = aVar2.f;
                        int i21 = 8194;
                        int i22 = 4097;
                        if (i20 != 4097) {
                            if (i20 != 8194) {
                                i21 = 4100;
                                if (i20 != 8197) {
                                    i22 = 4099;
                                    if (i20 != 4099) {
                                        i21 = i20 != 4100 ? 0 : 8197;
                                    } else {
                                        i21 = i22;
                                    }
                                }
                            } else {
                                i21 = i22;
                            }
                        }
                        fragment6.setNextTransition(i21);
                        fragment6.setSharedElementNames(aVar2.o, aVar2.n);
                    }
                    switch (w14Var4.a) {
                        case 1:
                            fragment6.setAnimations(w14Var4.d, w14Var4.e, w14Var4.f, w14Var4.g);
                            z10 = true;
                            wVar.b0(fragment6, true);
                            wVar.V(fragment6);
                            break;
                        case 2:
                        default:
                            ho3.f(w14Var4.a, "Unknown cmd: ");
                            return;
                        case 3:
                            fragment6.setAnimations(w14Var4.d, w14Var4.e, w14Var4.f, w14Var4.g);
                            wVar.a(fragment6);
                            z10 = true;
                            break;
                        case 4:
                            fragment6.setAnimations(w14Var4.d, w14Var4.e, w14Var4.f, w14Var4.g);
                            wVar.getClass();
                            if (J(2)) {
                                Objects.toString(fragment6);
                            }
                            if (fragment6.mHidden) {
                                fragment6.mHidden = false;
                                fragment6.mHiddenChanged = !fragment6.mHiddenChanged;
                            }
                            z10 = true;
                            break;
                        case 5:
                            fragment6.setAnimations(w14Var4.d, w14Var4.e, w14Var4.f, w14Var4.g);
                            wVar.b0(fragment6, true);
                            if (J(2)) {
                                Objects.toString(fragment6);
                            }
                            if (!fragment6.mHidden) {
                                fragment6.mHidden = true;
                                fragment6.mHiddenChanged = !fragment6.mHiddenChanged;
                                wVar.f0(fragment6);
                            }
                            z10 = true;
                            break;
                        case 6:
                            fragment6.setAnimations(w14Var4.d, w14Var4.e, w14Var4.f, w14Var4.g);
                            wVar.c(fragment6);
                            z10 = true;
                            break;
                        case 7:
                            fragment6.setAnimations(w14Var4.d, w14Var4.e, w14Var4.f, w14Var4.g);
                            wVar.b0(fragment6, true);
                            wVar.h(fragment6);
                            z10 = true;
                            break;
                        case 8:
                            wVar.e0(null);
                            z10 = true;
                            break;
                        case 9:
                            wVar.e0(fragment6);
                            z10 = true;
                            break;
                        case 10:
                            wVar.d0(fragment6, w14Var4.f4431h);
                            z10 = true;
                            break;
                    }
                }
            } else {
                aVar2.e(1);
                w wVar2 = aVar2.r;
                ArrayList arrayList10 = aVar2.a;
                int size5 = arrayList10.size();
                int i23 = 0;
                while (i23 < size5) {
                    w14 w14Var5 = (w14) arrayList10.get(i23);
                    Fragment fragment7 = w14Var5.b;
                    if (fragment7 != null) {
                        fragment7.mBeingSaved = false;
                        fragment7.setPopDirection(false);
                        fragment7.setNextTransition(aVar2.f);
                        fragment7.setSharedElementNames(aVar2.n, aVar2.o);
                    }
                    switch (w14Var5.a) {
                        case 1:
                            i4 = i19;
                            fragment7.setAnimations(w14Var5.d, w14Var5.e, w14Var5.f, w14Var5.g);
                            wVar2.b0(fragment7, false);
                            wVar2.a(fragment7);
                            i23++;
                            i19 = i4;
                            break;
                        case 2:
                        default:
                            ho3.f(w14Var5.a, "Unknown cmd: ");
                            return;
                        case 3:
                            i4 = i19;
                            fragment7.setAnimations(w14Var5.d, w14Var5.e, w14Var5.f, w14Var5.g);
                            wVar2.V(fragment7);
                            i23++;
                            i19 = i4;
                            break;
                        case 4:
                            i4 = i19;
                            fragment7.setAnimations(w14Var5.d, w14Var5.e, w14Var5.f, w14Var5.g);
                            wVar2.getClass();
                            if (J(2)) {
                                Objects.toString(fragment7);
                            }
                            if (!fragment7.mHidden) {
                                fragment7.mHidden = true;
                                fragment7.mHiddenChanged = !fragment7.mHiddenChanged;
                                wVar2.f0(fragment7);
                            }
                            i23++;
                            i19 = i4;
                            break;
                        case 5:
                            i4 = i19;
                            fragment7.setAnimations(w14Var5.d, w14Var5.e, w14Var5.f, w14Var5.g);
                            wVar2.b0(fragment7, false);
                            if (J(2)) {
                                Objects.toString(fragment7);
                            }
                            if (fragment7.mHidden) {
                                fragment7.mHidden = false;
                                fragment7.mHiddenChanged = !fragment7.mHiddenChanged;
                            }
                            i23++;
                            i19 = i4;
                            break;
                        case 6:
                            i4 = i19;
                            fragment7.setAnimations(w14Var5.d, w14Var5.e, w14Var5.f, w14Var5.g);
                            wVar2.h(fragment7);
                            i23++;
                            i19 = i4;
                            break;
                        case 7:
                            i4 = i19;
                            fragment7.setAnimations(w14Var5.d, w14Var5.e, w14Var5.f, w14Var5.g);
                            wVar2.b0(fragment7, false);
                            wVar2.c(fragment7);
                            i23++;
                            i19 = i4;
                            break;
                        case 8:
                            wVar2.e0(fragment7);
                            i4 = i19;
                            i23++;
                            i19 = i4;
                            break;
                        case 9:
                            wVar2.e0(null);
                            i4 = i19;
                            i23++;
                            i19 = i4;
                            break;
                        case 10:
                            wVar2.d0(fragment7, w14Var5.f4432i);
                            i4 = i19;
                            i23++;
                            i19 = i4;
                            break;
                    }
                }
            }
            i19++;
        }
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i3 - 1)).booleanValue();
        ArrayList arrayList11 = this.n;
        if (z9 && !arrayList11.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size6 = arrayList.size();
            int i24 = 0;
            while (i24 < size6) {
                Object obj2 = arrayList.get(i24);
                i24++;
                linkedHashSet.addAll(F((a) obj2));
            }
            if (this.f238h == null) {
                int size7 = arrayList11.size();
                int i25 = 0;
                while (i25 < size7) {
                    Object obj3 = arrayList11.get(i25);
                    i25++;
                    yz0.o(obj3);
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        throw null;
                    }
                }
                int size8 = arrayList11.size();
                int i26 = 0;
                while (i26 < size8) {
                    Object obj4 = arrayList11.get(i26);
                    i26++;
                    yz0.o(obj4);
                    Iterator it2 = linkedHashSet.iterator();
                    if (it2.hasNext()) {
                        throw null;
                    }
                }
            }
        }
        for (int i27 = i8; i27 < i3; i27++) {
            a aVar3 = (a) arrayList.get(i27);
            if (zBooleanValue2) {
                for (int size9 = aVar3.a.size() - 1; size9 >= 0; size9--) {
                    Fragment fragment8 = ((w14) aVar3.a.get(size9)).b;
                    if (fragment8 != null) {
                        g(fragment8).i();
                    }
                }
            } else {
                ArrayList arrayList12 = aVar3.a;
                int size10 = arrayList12.size();
                int i28 = 0;
                while (i28 < size10) {
                    Object obj5 = arrayList12.get(i28);
                    i28++;
                    Fragment fragment9 = ((w14) obj5).b;
                    if (fragment9 != null) {
                        g(fragment9).i();
                    }
                }
            }
        }
        O(this.v, true);
        for (h hVar : f(arrayList, i8, i3)) {
            hVar.d = zBooleanValue2;
            hVar.k();
            hVar.e();
        }
        while (i8 < i3) {
            a aVar4 = (a) arrayList.get(i8);
            if (((Boolean) arrayList2.get(i8)).booleanValue() && aVar4.t >= 0) {
                aVar4.t = -1;
            }
            if (aVar4.q != null) {
                for (int i29 = 0; i29 < aVar4.q.size(); i29++) {
                    ((Runnable) aVar4.q.get(i29)).run();
                }
                aVar4.q = null;
            }
            i8++;
        }
        if (!z9 || arrayList11.size() <= 0) {
            return;
        }
        yz0.o(arrayList11.get(0));
        throw null;
    }

    public final Fragment C(int i2) {
        z zVar = this.c;
        ArrayList arrayList = zVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i2) {
                return fragment;
            }
        }
        for (y yVar : zVar.b.values()) {
            if (yVar != null) {
                Fragment fragment2 = yVar.c;
                if (fragment2.mFragmentId == i2) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment D(String str) {
        z zVar = this.c;
        ArrayList arrayList = zVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) arrayList.get(size);
            if (fragment != null && str.equals(fragment.mTag)) {
                return fragment;
            }
        }
        for (y yVar : zVar.b.values()) {
            if (yVar != null) {
                Fragment fragment2 = yVar.c;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void E() {
        for (h hVar : e()) {
            if (hVar.e) {
                hVar.e = false;
                hVar.e();
            }
        }
    }

    public final ViewGroup G(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.x.c()) {
            return null;
        }
        View viewB = this.x.b(fragment.mContainerId);
        if (viewB instanceof ViewGroup) {
            return (ViewGroup) viewB;
        }
        return null;
    }

    public final q H() {
        Fragment fragment = this.y;
        return fragment != null ? fragment.mFragmentManager.H() : this.A;
    }

    public final xj6 I() {
        Fragment fragment = this.y;
        return fragment != null ? fragment.mFragmentManager.I() : this.B;
    }

    public final boolean L() {
        Fragment fragment = this.y;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.y.getParentFragmentManager().L();
    }

    public final boolean N() {
        return this.H || this.I;
    }

    public final void O(int i2, boolean z) {
        f04 f04Var;
        if (this.w == null && i2 != -1) {
            j2b.h("No activity");
            return;
        }
        if (z || i2 != this.v) {
            this.v = i2;
            z zVar = this.c;
            HashMap map = zVar.b;
            ArrayList arrayList = zVar.a;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                y yVar = (y) map.get(((Fragment) obj).mWho);
                if (yVar != null) {
                    yVar.i();
                }
            }
            for (y yVar2 : map.values()) {
                if (yVar2 != null) {
                    yVar2.i();
                    Fragment fragment = yVar2.c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !zVar.c.containsKey(fragment.mWho)) {
                            zVar.i(yVar2.l(), fragment.mWho);
                        }
                        zVar.h(yVar2);
                    }
                }
            }
            ArrayList arrayListD = zVar.d();
            int size2 = arrayListD.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayListD.get(i4);
                i4++;
                y yVar3 = (y) obj2;
                Fragment fragment2 = yVar3.c;
                if (fragment2.mDeferStart) {
                    if (this.b) {
                        this.K = true;
                    } else {
                        fragment2.mDeferStart = false;
                        yVar3.i();
                    }
                }
            }
            if (this.G && (f04Var = this.w) != null && this.v == 7) {
                ((p) f04Var).e.invalidateMenu();
                this.G = false;
            }
        }
    }

    public final void P() {
        if (this.w == null) {
            return;
        }
        this.H = false;
        this.I = false;
        this.O.g = false;
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final boolean Q() {
        return R(-1, 0);
    }

    public final boolean R(int i2, int i3) {
        z(false);
        y(true);
        Fragment fragment = this.z;
        if (fragment != null && i2 < 0 && fragment.getChildFragmentManager().Q()) {
            return true;
        }
        boolean zS = S(i2, this.L, this.M, i3);
        if (zS) {
            this.b = true;
            try {
                W(this.L, this.M);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        i0();
        boolean z = this.K;
        z zVar = this.c;
        if (z) {
            this.K = false;
            ArrayList arrayListD = zVar.d();
            int size = arrayListD.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListD.get(i4);
                i4++;
                y yVar = (y) obj;
                Fragment fragment2 = yVar.c;
                if (fragment2.mDeferStart) {
                    if (this.b) {
                        this.K = true;
                    } else {
                        fragment2.mDeferStart = false;
                        yVar.i();
                    }
                }
            }
        }
        zVar.b.values().removeAll(Collections.singleton(null));
        return zS;
    }

    public final boolean S(int i2, ArrayList arrayList, ArrayList arrayList2, int i3) {
        boolean z = (i3 & 1) != 0;
        int size = -1;
        if (!this.d.isEmpty()) {
            if (i2 < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    a aVar = (a) this.d.get(size2);
                    if (i2 >= 0 && i2 == aVar.t) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        a aVar2 = (a) this.d.get(size - 1);
                        if (i2 < 0 || i2 != aVar2.t) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((a) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void T(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            g0(new IllegalStateException(do3.h("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void U(o04 o04Var, boolean z) {
        py5 py5Var = this.o;
        py5Var.getClass();
        o04Var.getClass();
        ((CopyOnWriteArrayList) py5Var.c).add(new i04(o04Var, z));
    }

    public final void V(Fragment fragment) {
        if (J(2)) {
            Objects.toString(fragment);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        z zVar = this.c;
        synchronized (zVar.a) {
            zVar.a.remove(fragment);
        }
        fragment.mAdded = false;
        if (K(fragment)) {
            this.G = true;
        }
        fragment.mRemoving = true;
        f0(fragment);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            j2b.h("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!((a) arrayList.get(i2)).p) {
                if (i3 != i2) {
                    B(i3, arrayList, arrayList2, i2);
                }
                i3 = i2 + 1;
                if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                    while (i3 < size && ((Boolean) arrayList2.get(i3)).booleanValue() && !((a) arrayList.get(i3)).p) {
                        i3++;
                    }
                }
                B(i2, arrayList, arrayList2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            B(i3, arrayList, arrayList2, size);
        }
    }

    public final void X(Bundle bundle) {
        py5 py5Var;
        y yVar;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.w.b.getClassLoader());
                this.l.put(str.substring(7), bundle4);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.w.b.getClassLoader());
                map.put(str2.substring(9), bundle3);
            }
        }
        z zVar = this.c;
        HashMap map2 = zVar.c;
        HashMap map3 = zVar.b;
        map2.clear();
        map2.putAll(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        map3.clear();
        ArrayList arrayList = fragmentManagerState.a;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            py5Var = this.o;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            Bundle bundleI = zVar.i(null, (String) obj);
            if (bundleI != null) {
                Fragment fragment = (Fragment) this.O.b.get(((FragmentState) bundleI.getParcelable("state")).b);
                if (fragment != null) {
                    if (J(2)) {
                        fragment.toString();
                    }
                    yVar = new y(py5Var, zVar, fragment, bundleI);
                    bundle2 = bundleI;
                } else {
                    yVar = new y(this.o, this.c, this.w.b.getClassLoader(), H(), bundleI);
                    bundle2 = bundleI;
                }
                Fragment fragment2 = yVar.c;
                fragment2.mSavedFragmentState = bundle2;
                fragment2.mFragmentManager = this;
                if (J(2)) {
                    fragment2.toString();
                }
                yVar.j(this.w.b.getClassLoader());
                zVar.g(yVar);
                yVar.e = this.v;
            }
        }
        x xVar = this.O;
        xVar.getClass();
        ArrayList arrayList2 = new ArrayList(xVar.b.values());
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            Fragment fragment3 = (Fragment) obj2;
            if (map3.get(fragment3.mWho) == null) {
                if (J(2)) {
                    fragment3.toString();
                    Objects.toString(fragmentManagerState.a);
                }
                this.O.g(fragment3);
                fragment3.mFragmentManager = this;
                y yVar2 = new y(py5Var, zVar, fragment3);
                yVar2.e = 1;
                yVar2.i();
                fragment3.mRemoving = true;
                yVar2.i();
            }
        }
        ArrayList arrayList3 = fragmentManagerState.b;
        zVar.a.clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                String str3 = (String) obj3;
                Fragment fragmentB = zVar.b(str3);
                if (fragmentB == null) {
                    j2b.h(yz0.h("No instantiated fragment for (", str3, ")"));
                    return;
                } else {
                    if (J(2)) {
                        fragmentB.toString();
                    }
                    zVar.a(fragmentB);
                }
            }
        }
        if (fragmentManagerState.c != null) {
            this.d = new ArrayList(fragmentManagerState.c.length);
            int i5 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.c;
                if (i5 >= backStackRecordStateArr.length) {
                    break;
                }
                a aVarInstantiate = backStackRecordStateArr[i5].instantiate(this);
                if (J(2)) {
                    int i6 = aVarInstantiate.t;
                    aVarInstantiate.toString();
                    PrintWriter printWriter = new PrintWriter(new ty5());
                    aVarInstantiate.i("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(aVarInstantiate);
                i5++;
            }
        } else {
            this.d = new ArrayList();
        }
        this.j.set(fragmentManagerState.d);
        String str4 = fragmentManagerState.e;
        if (str4 != null) {
            Fragment fragmentB2 = zVar.b(str4);
            this.z = fragmentB2;
            r(fragmentB2);
        }
        ArrayList arrayList4 = fragmentManagerState.f;
        if (arrayList4 != null) {
            for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                this.k.put((String) arrayList4.get(i7), (BackStackState) fragmentManagerState.g.get(i7));
            }
        }
        this.F = new ArrayDeque(fragmentManagerState.f229h);
    }

    public final Bundle Y() {
        int i2;
        BackStackRecordState[] backStackRecordStateArr;
        ArrayList arrayList;
        Bundle bundle = new Bundle();
        E();
        w();
        z(true);
        this.H = true;
        this.O.g = true;
        z zVar = this.c;
        zVar.getClass();
        HashMap map = zVar.b;
        ArrayList arrayList2 = new ArrayList(map.size());
        for (y yVar : map.values()) {
            if (yVar != null) {
                Fragment fragment = yVar.c;
                zVar.i(yVar.l(), fragment.mWho);
                arrayList2.add(fragment.mWho);
                if (J(2)) {
                    fragment.toString();
                    Objects.toString(fragment.mSavedFragmentState);
                }
            }
        }
        HashMap map2 = this.c.c;
        if (!map2.isEmpty()) {
            z zVar2 = this.c;
            synchronized (zVar2.a) {
                try {
                    backStackRecordStateArr = null;
                    if (zVar2.a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(zVar2.a.size());
                        ArrayList arrayList3 = zVar2.a;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList3.get(i3);
                            i3++;
                            Fragment fragment2 = (Fragment) obj;
                            arrayList.add(fragment2.mWho);
                            if (J(2)) {
                                fragment2.toString();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                backStackRecordStateArr = new BackStackRecordState[size2];
                for (i2 = 0; i2 < size2; i2++) {
                    backStackRecordStateArr[i2] = new BackStackRecordState((a) this.d.get(i2));
                    if (J(2)) {
                        Objects.toString(this.d.get(i2));
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.a = arrayList2;
            fragmentManagerState.b = arrayList;
            fragmentManagerState.c = backStackRecordStateArr;
            fragmentManagerState.d = this.j.get();
            Fragment fragment3 = this.z;
            if (fragment3 != null) {
                fragmentManagerState.e = fragment3.mWho;
            }
            fragmentManagerState.f.addAll(this.k.keySet());
            fragmentManagerState.g.addAll(this.k.values());
            fragmentManagerState.f229h = new ArrayList(this.F);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.l.keySet()) {
                bundle.putBundle(jl5.h("result_", str), (Bundle) this.l.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(jl5.h("fragment_", str2), (Bundle) map2.get(str2));
            }
        }
        return bundle;
    }

    public final Fragment.SavedState Z(Fragment fragment) {
        y yVar = (y) this.c.b.get(fragment.mWho);
        if (yVar != null) {
            Fragment fragment2 = yVar.c;
            if (fragment2.equals(fragment)) {
                if (fragment2.mState > -1) {
                    return new Fragment.SavedState(yVar.l());
                }
                return null;
            }
        }
        g0(new IllegalStateException(do3.h("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    public final y a(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            u14.d(fragment, str);
        }
        if (J(2)) {
            fragment.toString();
        }
        y yVarG = g(fragment);
        fragment.mFragmentManager = this;
        z zVar = this.c;
        zVar.g(yVarG);
        if (!fragment.mDetached) {
            zVar.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (K(fragment)) {
                this.G = true;
            }
        }
        return yVarG;
    }

    public final void a0() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.w.c.removeCallbacks(this.P);
                    this.w.c.post(this.P);
                    i0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(f04 f04Var, gz3 gz3Var, Fragment fragment) {
        ds5 ds5Var;
        if (this.w != null) {
            j2b.h("Already attached");
            return;
        }
        this.w = f04Var;
        this.x = gz3Var;
        this.y = fragment;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (fragment != null) {
            copyOnWriteArrayList.add(new n04(fragment));
        } else if (f04Var instanceof h14) {
            copyOnWriteArrayList.add((h14) f04Var);
        }
        if (this.y != null) {
            i0();
        }
        if (f04Var instanceof zd7) {
            zd7 zd7Var = (zd7) f04Var;
            androidx.activity.b onBackPressedDispatcher = zd7Var.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            if (fragment != null) {
                ds5Var = zd7Var;
                ds5Var = fragment;
            }
            ds5Var = zd7Var;
            onBackPressedDispatcher.a(ds5Var, this.f239i);
        }
        int i2 = 0;
        if (fragment != null) {
            x xVar = fragment.mFragmentManager.O;
            HashMap map = xVar.c;
            x xVar2 = (x) map.get(fragment.mWho);
            if (xVar2 == null) {
                xVar2 = new x(xVar.e);
                map.put(fragment.mWho, xVar2);
            }
            this.O = xVar2;
        } else if (f04Var instanceof fbb) {
            ebb viewModelStore = ((fbb) f04Var).getViewModelStore();
            viewModelStore.getClass();
            bw1 bw1Var = bw1.b;
            bw1Var.getClass();
            pq pqVar = new pq(viewModelStore, x.f240h, bw1Var);
            c81 c81VarA = wq8.a(x.class);
            String qualifiedName = c81VarA.getQualifiedName();
            if (qualifiedName == null) {
                zg0.p("Local and anonymous classes can not be ViewModels");
                return;
            }
            this.O = (x) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        } else {
            this.O = new x(false);
        }
        this.O.g = N();
        this.c.d = this.O;
        Object obj = this.w;
        int i3 = 1;
        if ((obj instanceof q59) && fragment == null) {
            n59 savedStateRegistry = ((q59) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new ek1(this, i3));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                X(bundleA);
            }
        }
        Object obj2 = this.w;
        if (obj2 instanceof ha) {
            androidx.activity.result.a activityResultRegistry = ((ha) obj2).getActivityResultRegistry();
            String strConcat = "FragmentManager:".concat(fragment != null ? dv9.l(new StringBuilder(), fragment.mWho, ":") : "");
            int i4 = 2;
            this.C = activityResultRegistry.c(strConcat.concat("StartActivityForResult"), new aa(i4), new t(this, i3));
            this.D = activityResultRegistry.c(strConcat.concat("StartIntentSenderForResult"), new aa(3), new t(this, i4));
            this.E = activityResultRegistry.c(strConcat.concat("RequestPermissions"), new aa(i2), new t(this, i2));
        }
        Object obj3 = this.w;
        if (obj3 instanceof ce7) {
            ((ce7) obj3).addOnConfigurationChangedListener(this.q);
        }
        Object obj4 = this.w;
        if (obj4 instanceof cf7) {
            ((cf7) obj4).addOnTrimMemoryListener(this.r);
        }
        Object obj5 = this.w;
        if (obj5 instanceof pe7) {
            ((pe7) obj5).addOnMultiWindowModeChangedListener(this.s);
        }
        Object obj6 = this.w;
        if (obj6 instanceof qe7) {
            ((qe7) obj6).addOnPictureInPictureModeChangedListener(this.t);
        }
        Object obj7 = this.w;
        if ((obj7 instanceof jh6) && fragment == null) {
            ((jh6) obj7).addMenuProvider(this.u);
        }
    }

    public final void b0(Fragment fragment, boolean z) {
        ViewGroup viewGroupG = G(fragment);
        if (viewGroupG == null || !(viewGroupG instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupG).setDrawDisappearingViewsLast(!z);
    }

    public final void c(Fragment fragment) {
        if (J(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.c.a(fragment);
            if (J(2)) {
                fragment.toString();
            }
            if (K(fragment)) {
                this.G = true;
            }
        }
    }

    public final void c0(CommonActivity commonActivity, l14 l14Var) {
        qr5 lifecycle = commonActivity.getLifecycle();
        if (lifecycle.b() == Lifecycle$State.DESTROYED) {
            return;
        }
        m04 m04Var = new m04(this, l14Var, lifecycle);
        p04 p04Var = (p04) this.m.put("choose_uid_dialog_request", new p04(lifecycle, l14Var, m04Var));
        if (p04Var != null) {
            p04Var.b();
        }
        if (J(2)) {
            lifecycle.toString();
            Objects.toString(l14Var);
        }
        lifecycle.a(m04Var);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(Fragment fragment, Lifecycle$State lifecycle$State) {
        if (fragment.equals(this.c.b(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = lifecycle$State;
        } else {
            gha.n("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final HashSet e() {
        h hVar;
        HashSet hashSet = new HashSet();
        ArrayList arrayListD = this.c.d();
        int size = arrayListD.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListD.get(i2);
            i2++;
            ViewGroup viewGroup = ((y) obj).c.mContainer;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof h) {
                    hVar = (h) tag;
                } else {
                    hVar = new h(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, hVar);
                }
                hashSet.add(hVar);
            }
        }
        return hashSet;
    }

    public final void e0(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.c.b(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                gha.n("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        Fragment fragment2 = this.z;
        this.z = fragment;
        r(fragment2);
        r(this.z);
    }

    public final HashSet f(ArrayList arrayList, int i2, int i3) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i2 < i3) {
            ArrayList arrayList2 = ((a) arrayList.get(i2)).a;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                Fragment fragment = ((w14) obj).b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(h.j(viewGroup, this));
                }
            }
            i2++;
        }
        return hashSet;
    }

    public final void f0(Fragment fragment) {
        ViewGroup viewGroupG = G(fragment);
        if (viewGroupG != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (viewGroupG.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupG.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) viewGroupG.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    public final y g(Fragment fragment) {
        String str = fragment.mWho;
        z zVar = this.c;
        y yVar = (y) zVar.b.get(str);
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y(this.o, zVar, fragment);
        yVar2.j(this.w.b.getClassLoader());
        yVar2.e = this.v;
        return yVar2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ty5());
        f04 f04Var = this.w;
        if (f04Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            ((p) f04Var).e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void h(Fragment fragment) {
        if (J(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (J(2)) {
                fragment.toString();
            }
            z zVar = this.c;
            synchronized (zVar.a) {
                zVar.a.remove(fragment);
            }
            fragment.mAdded = false;
            if (K(fragment)) {
                this.G = true;
            }
            f0(fragment);
        }
    }

    public final void h0(o04 o04Var) {
        py5 py5Var = this.o;
        py5Var.getClass();
        o04Var.getClass();
        synchronized (((CopyOnWriteArrayList) py5Var.c)) {
            try {
                int size = ((CopyOnWriteArrayList) py5Var.c).size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (((i04) ((CopyOnWriteArrayList) py5Var.c).get(i2)).a == o04Var) {
                        ((CopyOnWriteArrayList) py5Var.c).remove(i2);
                        break;
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && (this.w instanceof ce7)) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z) {
                    fragment.mChildFragmentManager.i(true, configuration);
                }
            }
        }
    }

    public final void i0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.f239i.f(true);
                    if (J(3)) {
                        toString();
                    }
                } else {
                    boolean z = this.d.size() + (this.f238h != null ? 1 : 0) > 0 && M(this.y);
                    if (J(3)) {
                        toString();
                    }
                    this.f239i.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j(MenuItem menuItem) {
        if (this.v < 1) {
            return false;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                Fragment fragment2 = (Fragment) this.e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void l() {
        boolean zIsChangingConfigurations = true;
        this.J = true;
        z(true);
        w();
        f04 f04Var = this.w;
        boolean z = f04Var instanceof fbb;
        z zVar = this.c;
        if (z) {
            zIsChangingConfigurations = zVar.d.f;
        } else {
            FragmentActivity fragmentActivity = f04Var.b;
            if (fragmentActivity != null) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.k.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((BackStackState) it.next()).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    zVar.d.f((String) obj, false);
                }
            }
        }
        u(-1);
        Object obj2 = this.w;
        if (obj2 instanceof cf7) {
            ((cf7) obj2).removeOnTrimMemoryListener(this.r);
        }
        Object obj3 = this.w;
        if (obj3 instanceof ce7) {
            ((ce7) obj3).removeOnConfigurationChangedListener(this.q);
        }
        Object obj4 = this.w;
        if (obj4 instanceof pe7) {
            ((pe7) obj4).removeOnMultiWindowModeChangedListener(this.s);
        }
        Object obj5 = this.w;
        if (obj5 instanceof qe7) {
            ((qe7) obj5).removeOnPictureInPictureModeChangedListener(this.t);
        }
        Object obj6 = this.w;
        if ((obj6 instanceof jh6) && this.y == null) {
            ((jh6) obj6).removeMenuProvider(this.u);
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            this.f239i.e();
            this.g = null;
        }
        ga gaVar = this.C;
        if (gaVar != null) {
            gaVar.c();
            this.D.c();
            this.E.c();
        }
    }

    public final void m(boolean z) {
        if (z && (this.w instanceof cf7)) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z) {
                    fragment.mChildFragmentManager.m(true);
                }
            }
        }
    }

    public final void n(boolean z, boolean z2) {
        if (z2 && (this.w instanceof pe7)) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.n(z, true);
                }
            }
        }
    }

    public final void o() {
        ArrayList arrayListE = this.c.e();
        int size = arrayListE.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListE.get(i2);
            i2++;
            Fragment fragment = (Fragment) obj;
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.o();
            }
        }
    }

    public final boolean p(MenuItem menuItem) {
        if (this.v < 1) {
            return false;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void q(Menu menu) {
        if (this.v < 1) {
            return;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void r(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.c.b(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void s(boolean z, boolean z2) {
        if (z2 && (this.w instanceof qe7)) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.s(z, true);
                }
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean z = false;
        if (this.v < 1) {
            return false;
        }
        for (Fragment fragment : this.c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.y;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            f04 f04Var = this.w;
            if (f04Var != null) {
                sb.append(f04Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i2) {
        try {
            this.b = true;
            for (y yVar : this.c.b.values()) {
                if (yVar != null) {
                    yVar.e = i2;
                }
            }
            O(i2, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((h) it.next()).i();
            }
            this.b = false;
            z(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strI = do3.i(str, "    ");
        z zVar = this.c;
        ArrayList arrayList = zVar.a;
        String strI2 = do3.i(str, "    ");
        HashMap map = zVar.b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (y yVar : map.values()) {
                printWriter.print(str);
                if (yVar != null) {
                    Fragment fragment = yVar.c;
                    printWriter.println(fragment);
                    fragment.dump(strI2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size2; i2++) {
                Fragment fragment2 = (Fragment) arrayList.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size; i3++) {
                Fragment fragment3 = (Fragment) this.e.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size3; i4++) {
                a aVar = (a) this.d.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.i(strI, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.j.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i5 = 0; i5 < size4; i5++) {
                        Object obj = (q04) this.a.get(i5);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i5);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((h) it.next()).i();
        }
    }

    public final void x(q04 q04Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    j2b.h("FragmentManager has been destroyed");
                    return;
                } else {
                    j2b.h("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (N()) {
                j2b.h("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.w == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(q04Var);
                    a0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z) {
        if (this.b) {
            j2b.h("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                j2b.h("FragmentManager has been destroyed");
                return;
            } else {
                j2b.h("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.c.getLooper()) {
            j2b.h("Must be called from main thread of fragment host");
            return;
        }
        if (!z && N()) {
            j2b.h("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }

    public final boolean z(boolean z) {
        boolean zA;
        ArrayList arrayList;
        y(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.L;
            ArrayList arrayList3 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i2 = 0;
                        zA = false;
                        while (true) {
                            arrayList = this.a;
                            if (i2 >= size) {
                                break;
                            }
                            zA |= ((q04) arrayList.get(i2)).a(arrayList2, arrayList3);
                            i2++;
                            throw th;
                        }
                        arrayList.clear();
                        this.w.c.removeCallbacks(this.P);
                    } catch (Throwable th) {
                        this.a.clear();
                        this.w.c.removeCallbacks(this.P);
                        throw th;
                    }
                }
            }
            if (!zA) {
                break;
            }
            this.b = true;
            try {
                W(this.L, this.M);
                d();
                z2 = true;
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        i0();
        if (this.K) {
            this.K = false;
            ArrayList arrayListD = this.c.d();
            int size2 = arrayListD.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayListD.get(i3);
                i3++;
                y yVar = (y) obj;
                Fragment fragment = yVar.c;
                if (fragment.mDeferStart) {
                    if (this.b) {
                        this.K = true;
                    } else {
                        fragment.mDeferStart = false;
                        yVar.i();
                    }
                }
            }
        }
        this.c.b.values().removeAll(Collections.singleton(null));
        return z2;
    }
}

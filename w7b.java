package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle$State;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class w7b extends uf0 implements a6b {
    public static final boolean m = true;
    public static final t57 n = new t57(17);
    public static final ReferenceQueue o = new ReferenceQueue();
    public static final u7b p = new u7b(0);
    public final cfa a;
    public boolean b;
    public final omb[] c;
    public final View d;
    public boolean e;
    public final Choreographer f;
    public final xn g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f4465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w7b f4466i;
    public ds5 j;
    public v7b k;
    public boolean l;

    public w7b(View view, int i2, Object obj) {
        if (obj != null) {
            zg0.p("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
            throw null;
        }
        this.a = new cfa(this, 3);
        this.b = false;
        this.c = new omb[i2];
        this.d = view;
        if (Looper.myLooper() == null) {
            j2b.h("DataBinding must be created in view's UI Thread");
            throw null;
        }
        if (m) {
            this.f = Choreographer.getInstance();
            this.g = new xn(this, 2);
        } else {
            this.g = null;
            this.f4465h = new Handler(Looper.myLooper());
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    public static void l(View view, Object[] objArr, rl7 rl7Var, SparseIntArray sparseIntArray, boolean z) {
        int iCharAt;
        boolean z2;
        String str;
        int i2;
        int i3;
        String str2;
        int id;
        int i4;
        int i5;
        int length;
        if ((view != null ? (w7b) view.getTag(R.id.dataBinding) : null) != null) {
            return;
        }
        Object tag = view.getTag();
        String str3 = tag instanceof String ? (String) tag : null;
        String str4 = TtmlNode.TAG_LAYOUT;
        int i6 = 1;
        if (z && str3 != null && str3.startsWith(TtmlNode.TAG_LAYOUT)) {
            int iLastIndexOf = str3.lastIndexOf(95);
            if (iLastIndexOf > 0 && (length = str3.length()) != (i5 = iLastIndexOf + 1)) {
                int i7 = i5;
                while (true) {
                    if (i7 >= length) {
                        int length2 = str3.length();
                        iCharAt = 0;
                        while (i5 < length2) {
                            iCharAt = (iCharAt * 10) + (str3.charAt(i5) - '0');
                            i5++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                        if (rl7Var == null) {
                            iCharAt = -1;
                        }
                        z2 = true;
                    } else if (Character.isDigit(str3.charAt(i7))) {
                        i7++;
                    }
                }
            }
            iCharAt = -1;
            z2 = false;
        } else if (str3 == null || !str3.startsWith("binding_")) {
            iCharAt = -1;
            z2 = false;
        } else {
            int length3 = str3.length();
            iCharAt = 0;
            for (int i8 = 8; i8 < length3; i8++) {
                iCharAt = (iCharAt * 10) + (str3.charAt(i8) - '0');
            }
            if (objArr[iCharAt] == null) {
                objArr[iCharAt] = view;
            }
            if (rl7Var == null) {
                iCharAt = -1;
            }
            z2 = true;
        }
        if (!z2 && (id = view.getId()) > 0 && sparseIntArray != null && (i4 = sparseIntArray.get(id, -1)) >= 0 && objArr[i4] == null) {
            objArr[i4] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i9 = 0;
            int i10 = 0;
            while (i9 < childCount) {
                View childAt = viewGroup.getChildAt(i9);
                if (iCharAt < 0 || !(childAt.getTag() instanceof String)) {
                    str = str4;
                    i2 = i6;
                    i3 = 0;
                } else {
                    String str5 = (String) childAt.getTag();
                    if (str5.endsWith("_0") && str5.startsWith(str4) && str5.indexOf(47) > 0) {
                        CharSequence charSequenceSubSequence = str5.subSequence(str5.indexOf(47) + i6, str5.length() - 2);
                        String[] strArr = ((String[][]) rl7Var.b)[iCharAt];
                        int length4 = strArr.length;
                        int i11 = i10;
                        while (true) {
                            if (i11 >= length4) {
                                i11 = -1;
                                break;
                            } else if (TextUtils.equals(charSequenceSubSequence, strArr[i11])) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                        if (i11 >= 0) {
                            i10 = i11 + 1;
                            int i12 = ((int[][]) rl7Var.c)[iCharAt][i11];
                            int i13 = ((int[][]) rl7Var.d)[iCharAt][i11];
                            String str6 = (String) viewGroup.getChildAt(i9).getTag();
                            String strD = jl5.d(i6, 0, str6);
                            int length5 = strD.length();
                            i2 = i6;
                            int childCount2 = viewGroup.getChildCount();
                            int i14 = i9;
                            int i15 = i9 + 1;
                            while (true) {
                                if (i15 >= childCount2) {
                                    str = str4;
                                    break;
                                }
                                View childAt2 = viewGroup.getChildAt(i15);
                                int i16 = i15;
                                String str7 = childAt2.getTag() instanceof String ? (String) childAt2.getTag() : null;
                                if (str7 != null && str7.startsWith(strD)) {
                                    str = str4;
                                    str2 = str6;
                                    if (str7.length() == str2.length() && str7.charAt(str7.length() - 1) == '0') {
                                        break;
                                    }
                                    int length6 = str7.length();
                                    if (length6 != length5) {
                                        int i17 = length5;
                                        while (true) {
                                            if (i17 >= length6) {
                                                i14 = i16;
                                                break;
                                            } else if (!Character.isDigit(str7.charAt(i17))) {
                                                break;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                } else {
                                    str = str4;
                                    str2 = str6;
                                }
                                i15 = i16 + 1;
                                str4 = str;
                                str6 = str2;
                            }
                            if (i14 == i9) {
                                objArr[i12] = z02.a.b(i13, childAt);
                            } else {
                                int i18 = i14 - i9;
                                int i19 = i18 + 1;
                                View[] viewArr = new View[i19];
                                for (int i20 = 0; i20 < i19; i20++) {
                                    viewArr[i20] = viewGroup.getChildAt(i9 + i20);
                                }
                                objArr[i12] = z02.a.c(viewArr, i13);
                                i9 += i18;
                            }
                            i3 = i2;
                        } else {
                            str = str4;
                            i2 = i6;
                            i3 = 0;
                        }
                    } else {
                        str = str4;
                        i2 = i6;
                        i3 = 0;
                    }
                }
                if (i3 == 0) {
                    l(childAt, objArr, rl7Var, sparseIntArray, false);
                }
                i9++;
                childCount = childCount;
                i6 = i2;
                str4 = str;
            }
        }
    }

    public static Object[] m(View view, int i2, rl7 rl7Var, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        l(view, objArr, rl7Var, sparseIntArray, true);
        return objArr;
    }

    public static Object[] n(View[] viewArr, int i2, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        for (View view : viewArr) {
            l(view, objArr, null, sparseIntArray, true);
        }
        return objArr;
    }

    public static int r(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public abstract void d();

    public final void g() {
        if (this.e) {
            q();
        } else if (j()) {
            this.e = true;
            d();
            this.e = false;
        }
    }

    public final void h() {
        w7b w7bVar = this.f4466i;
        if (w7bVar == null) {
            g();
        } else {
            w7bVar.h();
        }
    }

    public abstract boolean j();

    public abstract void k();

    public abstract boolean o(int i2, int i3, Object obj);

    public final void p(int i2, mr6 mr6Var, t57 t57Var) {
        if (mr6Var == null) {
            return;
        }
        omb[] ombVarArr = this.c;
        omb ombVar = ombVarArr[i2];
        if (ombVar == null) {
            t57Var.getClass();
            ombVar = (omb) new ec(this, i2, o).b;
            ombVarArr[i2] = ombVar;
            ds5 ds5Var = this.j;
            if (ds5Var != null) {
                ombVar.a.a(ds5Var);
            }
        }
        ombVar.a();
        ombVar.c = mr6Var;
        ec ecVar = ombVar.a;
        ecVar.getClass();
        mr6 mr6Var2 = mr6Var;
        WeakReference weakReference = (WeakReference) ecVar.c;
        ds5 ds5Var2 = weakReference == null ? null : (ds5) weakReference.get();
        if (ds5Var2 != null) {
            mr6Var2.observe(ds5Var2, ecVar);
        }
    }

    public final void q() {
        w7b w7bVar = this.f4466i;
        if (w7bVar != null) {
            w7bVar.q();
            return;
        }
        ds5 ds5Var = this.j;
        if (ds5Var == null || ds5Var.getLifecycle().b().isAtLeast(Lifecycle$State.STARTED)) {
            synchronized (this) {
                try {
                    if (this.b) {
                        return;
                    }
                    this.b = true;
                    if (m) {
                        this.f.postFrameCallback(this.g);
                    } else {
                        this.f4465h.post(this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void s(ds5 ds5Var) {
        ds5 ds5Var2 = this.j;
        if (ds5Var2 == ds5Var) {
            return;
        }
        if (ds5Var2 != null) {
            ds5Var2.getLifecycle().c(this.k);
        }
        this.j = ds5Var;
        if (ds5Var != null) {
            if (this.k == null) {
                this.k = new v7b(this);
            }
            ds5Var.getLifecycle().a(this.k);
        }
        for (omb ombVar : this.c) {
            if (ombVar != null) {
                ombVar.a.a(ds5Var);
            }
        }
    }

    public final void t(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(R.id.dataBinding, this);
        }
    }

    public abstract boolean u(int i2, Object obj);

    public final void v(int i2, mr6 mr6Var) {
        this.l = true;
        try {
            t57 t57Var = n;
            omb[] ombVarArr = this.c;
            if (mr6Var == null) {
                omb ombVar = ombVarArr[i2];
                if (ombVar != null) {
                    ombVar.a();
                }
            } else {
                omb ombVar2 = ombVarArr[i2];
                if (ombVar2 == null) {
                    p(i2, mr6Var, t57Var);
                } else if (ombVar2.c != mr6Var) {
                    if (ombVar2 != null) {
                        ombVar2.a();
                    }
                    p(i2, mr6Var, t57Var);
                }
            }
        } finally {
            this.l = false;
        }
    }
}

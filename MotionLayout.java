package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.MotionEffect;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.gms.ads.AdError;
import com.newleaf.app.android.victor.R;
import defpackage.a53;
import defpackage.ab6;
import defpackage.ao1;
import defpackage.at9;
import defpackage.az6;
import defpackage.beb;
import defpackage.bxb;
import defpackage.co1;
import defpackage.dv9;
import defpackage.en6;
import defpackage.fcb;
import defpackage.fn6;
import defpackage.gi5;
import defpackage.gn6;
import defpackage.iw9;
import defpackage.js1;
import defpackage.kl5;
import defpackage.kn6;
import defpackage.lh0;
import defpackage.lo1;
import defpackage.m10;
import defpackage.m94;
import defpackage.mn6;
import defpackage.mo1;
import defpackage.mv9;
import defpackage.nn6;
import defpackage.nv9;
import defpackage.on6;
import defpackage.oya;
import defpackage.pn6;
import defpackage.qn6;
import defpackage.rx;
import defpackage.seb;
import defpackage.sw9;
import defpackage.teb;
import defpackage.tl5;
import defpackage.un6;
import defpackage.vn6;
import defpackage.we8;
import defpackage.x72;
import defpackage.xg2;
import defpackage.yn1;
import defpackage.yz0;
import defpackage.zn1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MotionLayout extends ConstraintLayout implements az6 {
    public static boolean H0;
    public int A;
    public TransitionState A0;
    public boolean B;
    public final on6 B0;
    public final HashMap C;
    public boolean C0;
    public long D;
    public final RectF D0;
    public float E;
    public View E0;
    public float F;
    public Matrix F0;
    public float G;
    public final ArrayList G0;
    public long H;
    public float I;
    public boolean J;
    public boolean K;
    public pn6 L;
    public int M;
    public nn6 N;
    public boolean O;
    public final sw9 P;
    public final mn6 Q;
    public xg2 R;
    public int S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public long a0;
    public float b0;
    public boolean c0;
    public ArrayList d0;
    public ArrayList e0;
    public ArrayList f0;
    public CopyOnWriteArrayList g0;
    public int h0;
    public long i0;
    public float j0;
    public int k0;
    public float l0;
    public boolean m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public c s;
    public int s0;
    public kn6 t;
    public float t0;
    public Interpolator u;
    public final m94 u0;
    public float v;
    public boolean v0;
    public int w;
    public b w0;
    public int x;
    public iw9 x0;
    public int y;
    public final Rect y0;
    public int z;
    public boolean z0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class TransitionState {
        public static final TransitionState FINISHED;
        public static final TransitionState MOVING;
        public static final TransitionState SETUP;
        public static final TransitionState UNDEFINED;
        public static final /* synthetic */ TransitionState[] a;

        static {
            TransitionState transitionState = new TransitionState("UNDEFINED", 0);
            UNDEFINED = transitionState;
            TransitionState transitionState2 = new TransitionState("SETUP", 1);
            SETUP = transitionState2;
            TransitionState transitionState3 = new TransitionState("MOVING", 2);
            MOVING = transitionState3;
            TransitionState transitionState4 = new TransitionState("FINISHED", 3);
            FINISHED = transitionState4;
            a = new TransitionState[]{transitionState, transitionState2, transitionState3, transitionState4};
        }

        public static TransitionState valueOf(String str) {
            return (TransitionState) Enum.valueOf(TransitionState.class, str);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) a.clone();
        }
    }

    public MotionLayout(Context context) {
        super(context);
        this.u = null;
        this.v = 0.0f;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.z = 0;
        this.A = 0;
        this.B = true;
        this.C = new HashMap();
        this.D = 0L;
        this.E = 1.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.I = 0.0f;
        this.K = false;
        this.M = 0;
        this.O = false;
        this.P = new sw9();
        this.Q = new mn6(this);
        this.U = false;
        this.c0 = false;
        this.d0 = null;
        this.e0 = null;
        this.f0 = null;
        this.g0 = null;
        this.h0 = 0;
        this.i0 = -1L;
        this.j0 = 0.0f;
        this.k0 = 0;
        this.l0 = 0.0f;
        this.m0 = false;
        this.u0 = new m94(1);
        this.v0 = false;
        this.x0 = null;
        new HashMap();
        this.y0 = new Rect();
        this.z0 = false;
        this.A0 = TransitionState.UNDEFINED;
        this.B0 = new on6(this);
        this.C0 = false;
        this.D0 = new RectF();
        this.E0 = null;
        this.F0 = null;
        this.G0 = new ArrayList();
        z(null);
    }

    public static Rect q(MotionLayout motionLayout, lo1 lo1Var) {
        Rect rect = motionLayout.y0;
        rect.top = lo1Var.w();
        rect.left = lo1Var.v();
        rect.right = lo1Var.u() + rect.left;
        rect.bottom = lo1Var.o() + rect.top;
        return rect;
    }

    public final void A() {
        vn6 vn6Var;
        d dVar;
        View viewFindViewById;
        c cVar = this.s;
        if (cVar == null) {
            return;
        }
        if (cVar.a(this.x, this)) {
            requestLayout();
            return;
        }
        int i2 = this.x;
        if (i2 != -1) {
            c cVar2 = this.s;
            ArrayList arrayList = cVar2.f;
            ArrayList arrayList2 = cVar2.d;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                vn6 vn6Var2 = (vn6) obj;
                if (vn6Var2.m.size() > 0) {
                    ArrayList arrayList3 = vn6Var2.m;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((un6) obj2).b(this);
                    }
                }
            }
            int size3 = arrayList.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList.get(i5);
                i5++;
                vn6 vn6Var3 = (vn6) obj3;
                if (vn6Var3.m.size() > 0) {
                    ArrayList arrayList4 = vn6Var3.m;
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        ((un6) obj4).b(this);
                    }
                }
            }
            int size5 = arrayList2.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList2.get(i7);
                i7++;
                vn6 vn6Var4 = (vn6) obj5;
                if (vn6Var4.m.size() > 0) {
                    ArrayList arrayList5 = vn6Var4.m;
                    int size6 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj6 = arrayList5.get(i8);
                        i8++;
                        ((un6) obj6).a(this, i2, vn6Var4);
                    }
                }
            }
            int size7 = arrayList.size();
            int i9 = 0;
            while (i9 < size7) {
                Object obj7 = arrayList.get(i9);
                i9++;
                vn6 vn6Var5 = (vn6) obj7;
                if (vn6Var5.m.size() > 0) {
                    ArrayList arrayList6 = vn6Var5.m;
                    int size8 = arrayList6.size();
                    int i10 = 0;
                    while (i10 < size8) {
                        Object obj8 = arrayList6.get(i10);
                        i10++;
                        ((un6) obj8).a(this, i2, vn6Var5);
                    }
                }
            }
        }
        if (!this.s.o() || (vn6Var = this.s.c) == null || (dVar = vn6Var.l) == null) {
            return;
        }
        MotionLayout motionLayout = dVar.r;
        int i11 = dVar.d;
        if (i11 != -1) {
            viewFindViewById = motionLayout.findViewById(i11);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + bxb.B(dVar.d, motionLayout.getContext()));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new lh0(2));
            nestedScrollView.setOnScrollChangeListener(new oya(17));
        }
    }

    public final void B() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.L == null && ((copyOnWriteArrayList = this.g0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        ArrayList arrayList = this.G0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            pn6 pn6Var = this.L;
            if (pn6Var != null) {
                pn6Var.a(num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.g0;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((pn6) it.next()).a(num.intValue());
                }
            }
        }
        arrayList.clear();
    }

    public final void C() {
        this.B0.f();
        invalidate();
    }

    public final void D(float f, float f2) {
        if (!super.isAttachedToWindow()) {
            if (this.w0 == null) {
                this.w0 = new b(this);
            }
            b bVar = this.w0;
            bVar.a = f;
            bVar.b = f2;
            return;
        }
        setProgress(f);
        setState(TransitionState.MOVING);
        this.v = f2;
        if (f2 != 0.0f) {
            r(f2 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f == 0.0f || f == 1.0f) {
                return;
            }
            r(f > 0.5f ? 1.0f : 0.0f);
        }
    }

    public final void E(int i2) {
        setState(TransitionState.SETUP);
        this.x = i2;
        this.w = -1;
        this.y = -1;
        ao1 ao1Var = this.k;
        if (ao1Var == null) {
            c cVar = this.s;
            if (cVar != null) {
                cVar.b(i2).b(this);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) ao1Var.c;
        SparseArray sparseArray = (SparseArray) ao1Var.d;
        int i3 = ao1Var.a;
        int i4 = 0;
        if (i3 != i2) {
            ao1Var.a = i2;
            yn1 yn1Var = (yn1) sparseArray.get(i2);
            ArrayList arrayList = yn1Var.b;
            while (true) {
                if (i4 >= arrayList.size()) {
                    i4 = -1;
                    break;
                } else if (((zn1) arrayList.get(i4)).a(-1.0f, -1.0f)) {
                    break;
                } else {
                    i4++;
                }
            }
            ArrayList arrayList2 = yn1Var.b;
            androidx.constraintlayout.widget.d dVar = i4 == -1 ? yn1Var.d : ((zn1) arrayList2.get(i4)).f;
            if (i4 != -1) {
                int i5 = ((zn1) arrayList2.get(i4)).e;
            }
            if (dVar == null) {
                return;
            }
            ao1Var.b = i4;
            dVar.b(constraintLayout);
            return;
        }
        yn1 yn1Var2 = i2 == -1 ? (yn1) sparseArray.valueAt(0) : (yn1) sparseArray.get(i3);
        int i6 = ao1Var.b;
        if (i6 == -1 || !((zn1) yn1Var2.b.get(i6)).a(-1.0f, -1.0f)) {
            ArrayList arrayList3 = yn1Var2.b;
            while (true) {
                if (i4 >= arrayList3.size()) {
                    i4 = -1;
                    break;
                } else if (((zn1) arrayList3.get(i4)).a(-1.0f, -1.0f)) {
                    break;
                } else {
                    i4++;
                }
            }
            ArrayList arrayList4 = yn1Var2.b;
            if (ao1Var.b == i4) {
                return;
            }
            androidx.constraintlayout.widget.d dVar2 = i4 == -1 ? null : ((zn1) arrayList4.get(i4)).f;
            if (i4 != -1) {
                int i7 = ((zn1) arrayList4.get(i4)).e;
            }
            if (dVar2 == null) {
                return;
            }
            ao1Var.b = i4;
            dVar2.b(constraintLayout);
        }
    }

    public final void F(int i2, int i3) {
        if (!super.isAttachedToWindow()) {
            if (this.w0 == null) {
                this.w0 = new b(this);
            }
            b bVar = this.w0;
            bVar.c = i2;
            bVar.d = i3;
            return;
        }
        c cVar = this.s;
        if (cVar != null) {
            this.w = i2;
            this.y = i3;
            cVar.n(i2, i3);
            this.B0.e(this.s.b(i2), this.s.b(i3));
            C();
            this.G = 0.0f;
            r(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x010c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:0x0120  */
    /* JADX WARN: Code duplicated, block: B:83:0x012a  */
    /* JADX WARN: Code duplicated, block: B:86:0x012f  */
    public final void G(int i2, float f, float f2) {
        float f3;
        c cVar;
        vn6 vn6Var;
        int i3;
        float f4;
        sw9 sw9Var;
        float f5;
        float f6;
        float f7;
        float f8;
        int i4;
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        d dVar5;
        vn6 vn6Var2;
        d dVar6;
        d dVar7;
        vn6 vn6Var3;
        float f9;
        d dVar8;
        if (this.s == null || this.G == f) {
            return;
        }
        this.O = true;
        this.D = getNanoTime();
        float fC = this.s.c() / 1000.0f;
        this.E = fC;
        this.I = f;
        this.K = true;
        sw9 sw9Var2 = this.P;
        float f10 = 0.0f;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            if (i2 != 1 || i2 == 7) {
                f3 = 0.0f;
            } else {
                f3 = (i2 == 2 || i2 == 6) ? 1.0f : f;
            }
            cVar = this.s;
            vn6Var = cVar.c;
            if (vn6Var != null || (dVar7 = vn6Var.l) == null) {
                i3 = 0;
            } else {
                i3 = dVar7.D;
            }
            f4 = this.G;
            sw9Var = this.P;
            if (i3 == 0) {
                float fG = cVar.g();
                vn6Var2 = this.s.c;
                if (vn6Var2 != null && (dVar6 = vn6Var2.l) != null) {
                    f10 = dVar6.s;
                }
                sw9Var.b(f4, f3, f2, fC, fG, f10);
            } else {
                if (vn6Var != null || (dVar5 = vn6Var.l) == null) {
                    f5 = 0.0f;
                } else {
                    f5 = dVar5.z;
                }
                if (vn6Var != null || (dVar4 = vn6Var.l) == null) {
                    f6 = 0.0f;
                } else {
                    f6 = dVar4.A;
                }
                if (vn6Var != null || (dVar3 = vn6Var.l) == null) {
                    f7 = 0.0f;
                } else {
                    f7 = dVar3.y;
                }
                if (vn6Var != null || (dVar2 = vn6Var.l) == null) {
                    f8 = 0.0f;
                } else {
                    f8 = dVar2.B;
                }
                if (vn6Var != null || (dVar = vn6Var.l) == null) {
                    i4 = 0;
                } else {
                    i4 = dVar.C;
                }
                if (sw9Var.b == null) {
                    at9 at9Var = new at9();
                    at9Var.a = 0.5d;
                    at9Var.f293i = 0;
                    sw9Var.b = at9Var;
                }
                at9 at9Var2 = sw9Var.b;
                sw9Var.c = at9Var2;
                at9Var2.c = f3;
                at9Var2.a = f7;
                at9Var2.e = f4;
                at9Var2.b = f6;
                at9Var2.g = f5;
                at9Var2.f292h = f8;
                at9Var2.f293i = i4;
                at9Var2.d = 0.0f;
            }
            int i5 = this.x;
            this.I = f3;
            this.x = i5;
            this.t = sw9Var2;
        } else {
            mn6 mn6Var = this.Q;
            if (i2 == 4) {
                float f11 = this.G;
                float fG2 = this.s.g();
                mn6Var.a = f2;
                mn6Var.b = f11;
                mn6Var.c = fG2;
                this.t = mn6Var;
            } else if (i2 == 5) {
                float f12 = this.G;
                float fG3 = this.s.g();
                if (f2 > 0.0f) {
                    float f13 = f2 / fG3;
                    if (((f2 * f13) - (((fG3 * f13) * f13) / 2.0f)) + f12 > 1.0f) {
                        float f14 = this.G;
                        float fG4 = this.s.g();
                        mn6Var.a = f2;
                        mn6Var.b = f14;
                        mn6Var.c = fG4;
                        this.t = mn6Var;
                    } else {
                        float f15 = this.G;
                        float f16 = this.E;
                        float fG5 = this.s.g();
                        vn6Var3 = this.s.c;
                        if (vn6Var3 != null || (dVar8 = vn6Var3.l) == null) {
                            f9 = 0.0f;
                        } else {
                            f9 = dVar8.s;
                        }
                        this.P.b(f15, f, f2, f16, fG5, f9);
                        this.v = 0.0f;
                        int i6 = this.x;
                        this.I = f;
                        this.x = i6;
                        this.t = sw9Var2;
                    }
                } else {
                    float f17 = (-f2) / fG3;
                    if ((((fG3 * f17) * f17) / 2.0f) + (f2 * f17) + f12 < 0.0f) {
                        float f18 = this.G;
                        float fG6 = this.s.g();
                        mn6Var.a = f2;
                        mn6Var.b = f18;
                        mn6Var.c = fG6;
                        this.t = mn6Var;
                    } else {
                        float f19 = this.G;
                        float f110 = this.E;
                        float fG7 = this.s.g();
                        vn6Var3 = this.s.c;
                        if (vn6Var3 != null) {
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                        }
                        this.P.b(f19, f, f2, f110, fG7, f9);
                        this.v = 0.0f;
                        int i7 = this.x;
                        this.I = f;
                        this.x = i7;
                        this.t = sw9Var2;
                    }
                }
            } else if (i2 == 6 || i2 == 7) {
                if (i2 != 1) {
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                }
                cVar = this.s;
                vn6Var = cVar.c;
                if (vn6Var != null) {
                    i3 = 0;
                } else {
                    i3 = 0;
                }
                f4 = this.G;
                sw9Var = this.P;
                if (i3 == 0) {
                    float fG8 = cVar.g();
                    vn6Var2 = this.s.c;
                    if (vn6Var2 != null) {
                        f10 = dVar6.s;
                    }
                    sw9Var.b(f4, f3, f2, fC, fG8, f10);
                } else {
                    if (vn6Var != null) {
                        f5 = 0.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    if (vn6Var != null) {
                        f6 = 0.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    if (vn6Var != null) {
                        f7 = 0.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    if (vn6Var != null) {
                        f8 = 0.0f;
                    } else {
                        f8 = 0.0f;
                    }
                    if (vn6Var != null) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                    }
                    if (sw9Var.b == null) {
                        at9 at9Var3 = new at9();
                        at9Var3.a = 0.5d;
                        at9Var3.f293i = 0;
                        sw9Var.b = at9Var3;
                    }
                    at9 at9Var4 = sw9Var.b;
                    sw9Var.c = at9Var4;
                    at9Var4.c = f3;
                    at9Var4.a = f7;
                    at9Var4.e = f4;
                    at9Var4.b = f6;
                    at9Var4.g = f5;
                    at9Var4.f292h = f8;
                    at9Var4.f293i = i4;
                    at9Var4.d = 0.0f;
                }
                int i8 = this.x;
                this.I = f3;
                this.x = i8;
                this.t = sw9Var2;
            }
        }
        this.J = false;
        this.D = getNanoTime();
        invalidate();
    }

    public final void H() {
        r(1.0f);
        this.x0 = null;
    }

    public final void I(int i2) {
        m10 m10Var;
        Object obj;
        if (!super.isAttachedToWindow()) {
            if (this.w0 == null) {
                this.w0 = new b(this);
            }
            this.w0.d = i2;
            return;
        }
        c cVar = this.s;
        if (cVar != null && (m10Var = cVar.b) != null) {
            int i3 = this.x;
            mv9 mv9Var = (mv9) ((SparseArray) m10Var.c).get(i2);
            if (mv9Var != null) {
                ArrayList arrayList = mv9Var.b;
                int i4 = mv9Var.c;
                if (i4 != i3) {
                    int size = arrayList.size();
                    int i5 = 0;
                    do {
                        if (i5 >= size) {
                            i3 = i4;
                            break;
                        } else {
                            obj = arrayList.get(i5);
                            i5++;
                        }
                    } while (i3 != ((nv9) obj).e);
                }
            } else {
                i3 = i2;
            }
            if (i3 != -1) {
                i2 = i3;
            }
        }
        int i6 = this.x;
        if (i6 == i2) {
            return;
        }
        if (this.w == i2) {
            r(0.0f);
            return;
        }
        if (this.y == i2) {
            r(1.0f);
            return;
        }
        this.y = i2;
        if (i6 != -1) {
            F(i6, i2);
            r(1.0f);
            this.G = 0.0f;
            H();
            return;
        }
        this.O = false;
        this.I = 1.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.H = getNanoTime();
        this.D = getNanoTime();
        this.J = false;
        this.t = null;
        this.E = this.s.c() / 1000.0f;
        this.w = -1;
        this.s.n(-1, this.y);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        HashMap map = this.C;
        map.clear();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            map.put(childAt, new gn6(childAt));
            sparseArray.put(childAt.getId(), (gn6) map.get(childAt));
        }
        this.K = true;
        androidx.constraintlayout.widget.d dVarB = this.s.b(i2);
        on6 on6Var = this.B0;
        on6Var.e(null, dVarB);
        C();
        on6Var.a();
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            gn6 gn6Var = (gn6) map.get(childAt2);
            if (gn6Var != null) {
                qn6 qn6Var = gn6Var.f;
                qn6Var.c = 0.0f;
                qn6Var.d = 0.0f;
                qn6Var.e(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                en6 en6Var = gn6Var.f2871h;
                en6Var.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                en6Var.c = childAt2.getVisibility();
                en6Var.a = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                en6Var.d = childAt2.getElevation();
                en6Var.e = childAt2.getRotation();
                en6Var.f = childAt2.getRotationX();
                en6Var.g = childAt2.getRotationY();
                en6Var.f2699h = childAt2.getScaleX();
                en6Var.f2700i = childAt2.getScaleY();
                en6Var.j = childAt2.getPivotX();
                en6Var.k = childAt2.getPivotY();
                en6Var.l = childAt2.getTranslationX();
                en6Var.m = childAt2.getTranslationY();
                en6Var.n = childAt2.getTranslationZ();
            }
        }
        int width = getWidth();
        int height = getHeight();
        if (this.f0 != null) {
            for (int i9 = 0; i9 < childCount; i9++) {
                gn6 gn6Var2 = (gn6) map.get(getChildAt(i9));
                if (gn6Var2 != null) {
                    this.s.f(gn6Var2);
                }
            }
            ArrayList arrayList2 = this.f0;
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                ((MotionHelper) obj2).s(this, map);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                gn6 gn6Var3 = (gn6) map.get(getChildAt(i11));
                if (gn6Var3 != null) {
                    gn6Var3.h(width, height, getNanoTime());
                }
            }
        } else {
            for (int i12 = 0; i12 < childCount; i12++) {
                gn6 gn6Var4 = (gn6) map.get(getChildAt(i12));
                if (gn6Var4 != null) {
                    this.s.f(gn6Var4);
                    gn6Var4.h(width, height, getNanoTime());
                }
            }
        }
        vn6 vn6Var = this.s.c;
        float f = vn6Var != null ? vn6Var.f4399i : 0.0f;
        if (f != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i13 = 0; i13 < childCount; i13++) {
                qn6 qn6Var2 = ((gn6) map.get(getChildAt(i13))).g;
                float f2 = qn6Var2.f + qn6Var2.e;
                fMin = Math.min(fMin, f2);
                fMax = Math.max(fMax, f2);
            }
            for (int i14 = 0; i14 < childCount; i14++) {
                gn6 gn6Var5 = (gn6) map.get(getChildAt(i14));
                qn6 qn6Var3 = gn6Var5.g;
                float f3 = qn6Var3.e;
                float f4 = qn6Var3.f;
                gn6Var5.n = 1.0f / (1.0f - f);
                gn6Var5.m = f - ((((f3 + f4) - fMin) * f) / (fMax - fMin));
            }
        }
        this.F = 0.0f;
        this.G = 0.0f;
        this.K = true;
        invalidate();
    }

    public final void J(int i2, androidx.constraintlayout.widget.d dVar) {
        c cVar = this.s;
        if (cVar != null) {
            cVar.g.put(i2, dVar);
        }
        this.B0.e(this.s.b(this.w), this.s.b(this.y));
        C();
        if (this.x == i2) {
            dVar.b(this);
        }
    }

    @Override // defpackage.zy6
    public final void a(int i2, View view) {
        d dVar;
        c cVar = this.s;
        if (cVar != null) {
            float f = this.b0;
            if (f == 0.0f) {
                return;
            }
            float f2 = this.V / f;
            float f3 = this.W / f;
            vn6 vn6Var = cVar.c;
            if (vn6Var == null || (dVar = vn6Var.l) == null) {
                return;
            }
            float[] fArr = dVar.n;
            dVar.m = false;
            MotionLayout motionLayout = dVar.r;
            float progress = motionLayout.getProgress();
            dVar.r.w(dVar.d, progress, dVar.f182h, dVar.g, fArr);
            float f4 = dVar.k;
            float f5 = f4 != 0.0f ? (f2 * f4) / fArr[0] : (f3 * dVar.l) / fArr[1];
            if (!Float.isNaN(f5)) {
                progress += f5 / 3.0f;
            }
            if (progress != 0.0f) {
                boolean z = progress != 1.0f;
                int i3 = dVar.c;
                if ((i3 != 3) && z) {
                    motionLayout.G(i3, ((double) progress) >= 0.5d ? 1.0f : 0.0f, f5);
                }
            }
        }
    }

    @Override // defpackage.zy6
    public final void b(View view, View view2, int i2, int i3) {
        this.a0 = getNanoTime();
        this.b0 = 0.0f;
        this.V = 0.0f;
        this.W = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i2;
        qn6 qn6Var;
        ArrayList arrayList;
        int i3;
        Paint paint;
        Paint paint2;
        int i4;
        gn6 gn6Var;
        Paint paint3;
        int i5;
        float fMin;
        double d;
        Paint paint4;
        x72 x72Var;
        ArrayList arrayList2 = this.f0;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList2.get(i6);
                i6++;
                ((MotionHelper) obj).getClass();
            }
        }
        t(false);
        c cVar = this.s;
        if (cVar != null && (x72Var = cVar.q) != null) {
            ArrayList arrayList3 = (ArrayList) x72Var.f;
            ArrayList arrayList4 = (ArrayList) x72Var.e;
            if (arrayList4 != null) {
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    ((seb) obj2).a();
                }
                ((ArrayList) x72Var.e).removeAll(arrayList3);
                arrayList3.clear();
                if (((ArrayList) x72Var.e).isEmpty()) {
                    x72Var.e = null;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (this.s == null) {
            return;
        }
        if ((this.M & 1) == 1 && !isInEditMode()) {
            this.h0++;
            long nanoTime = getNanoTime();
            long j = this.i0;
            if (j != -1) {
                long j2 = nanoTime - j;
                if (j2 > 200000000) {
                    this.j0 = ((int) ((this.h0 / (j2 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.h0 = 0;
                    this.i0 = nanoTime;
                }
            } else {
                this.i0 = nanoTime;
            }
            Paint paint5 = new Paint();
            paint5.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(this.j0);
            sb.append(" fps ");
            int i8 = this.w;
            StringBuilder sbN = js1.n(dv9.l(sb, i8 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i8), " -> "));
            int i9 = this.y;
            sbN.append(i9 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i9));
            sbN.append(" (progress: ");
            sbN.append(progress);
            sbN.append(" ) state=");
            int i10 = this.x;
            sbN.append(i10 == -1 ? AdError.UNDEFINED_DOMAIN : i10 != -1 ? getContext().getResources().getResourceEntryName(i10) : "UNDEFINED");
            String string = sbN.toString();
            paint5.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint5);
            paint5.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint5);
        }
        if (this.M > 1) {
            if (this.N == null) {
                this.N = new nn6(this);
            }
            nn6 nn6Var = this.N;
            int iC = this.s.c();
            int i11 = this.M;
            Paint paint6 = nn6Var.g;
            Paint paint7 = nn6Var.f;
            Paint paint8 = nn6Var.f3737i;
            int i12 = nn6Var.m;
            Paint paint9 = nn6Var.e;
            MotionLayout motionLayout = nn6Var.n;
            i2 = 0;
            HashMap map = this.C;
            if (map != null && map.size() != 0) {
                canvas.save();
                if (!motionLayout.isInEditMode() && (i11 & 1) == 2) {
                    String str = motionLayout.getContext().getResources().getResourceName(motionLayout.y) + ":" + motionLayout.getProgress();
                    canvas.drawText(str, 10.0f, motionLayout.getHeight() - 30, nn6Var.f3736h);
                    canvas.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint9);
                }
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    gn6 gn6Var2 = (gn6) it.next();
                    qn6 qn6Var2 = gn6Var2.f;
                    ArrayList arrayList5 = gn6Var2.u;
                    int iMax = qn6Var2.b;
                    int size3 = arrayList5.size();
                    it = it;
                    for (int i13 = 0; i13 < size3; i13++) {
                        iMax = Math.max(iMax, ((qn6) arrayList5.get(i13)).b);
                    }
                    int iMax2 = Math.max(iMax, gn6Var2.g.b);
                    if (i11 > 0 && iMax2 == 0) {
                        iMax2 = 1;
                    }
                    if (iMax2 != 0) {
                        float[] fArr = nn6Var.c;
                        int[] iArr = nn6Var.b;
                        if (fArr != null) {
                            double[] dArrX = gn6Var2.j[0].x();
                            if (iArr != null) {
                                int i14 = 0;
                                int i15 = 0;
                                for (int size4 = arrayList5.size(); i14 < size4; size4 = size4) {
                                    Object obj3 = arrayList5.get(i14);
                                    i14++;
                                    iArr[i15] = ((qn6) obj3).o;
                                    i15++;
                                }
                            }
                            int i16 = 0;
                            int i17 = 0;
                            while (i16 < dArrX.length) {
                                double[] dArr = dArrX;
                                gn6Var2.j[0].s(dArrX[i16], gn6Var2.p);
                                gn6Var2.f.d(dArr[i16], gn6Var2.o, gn6Var2.p, fArr, i17);
                                i17 += 2;
                                i16++;
                                qn6Var2 = qn6Var2;
                                arrayList5 = arrayList5;
                                dArrX = dArr;
                            }
                            qn6Var = qn6Var2;
                            arrayList = arrayList5;
                            i3 = i17 / 2;
                        } else {
                            qn6Var = qn6Var2;
                            arrayList = arrayList5;
                            i11 = i11;
                            i3 = 0;
                        }
                        nn6Var.k = i3;
                        if (iMax2 >= 1) {
                            int i18 = iC / 16;
                            float[] fArr2 = nn6Var.a;
                            if (fArr2 == null || fArr2.length != i18 * 2) {
                                nn6Var.a = new float[i18 * 2];
                                nn6Var.d = new Path();
                            }
                            float f = i12;
                            canvas.translate(f, f);
                            paint9.setColor(1996488704);
                            paint8.setColor(1996488704);
                            paint7.setColor(1996488704);
                            paint6.setColor(1996488704);
                            float[] fArr3 = nn6Var.a;
                            float f2 = 1.0f / (i18 - 1);
                            HashMap map2 = gn6Var2.y;
                            float f3 = 1.0f;
                            beb bebVar = map2 == null ? null : (beb) map2.get("translationX");
                            HashMap map3 = gn6Var2.y;
                            beb bebVar2 = map3 == null ? null : (beb) map3.get("translationY");
                            qn6 qn6Var3 = qn6Var;
                            HashMap map4 = gn6Var2.z;
                            fcb fcbVar = map4 == null ? null : (fcb) map4.get("translationX");
                            HashMap map5 = gn6Var2.z;
                            fcb fcbVar2 = map5 == null ? null : (fcb) map5.get("translationY");
                            int i19 = 0;
                            while (true) {
                                float f4 = Float.NaN;
                                float f5 = 0.0f;
                                if (i19 >= i18) {
                                    break;
                                }
                                int i20 = i18;
                                float f6 = i19 * f2;
                                float f7 = gn6Var2.n;
                                if (f7 != f3) {
                                    float f8 = gn6Var2.m;
                                    fMin = f6 < f8 ? 0.0f : f6;
                                    paint3 = paint8;
                                    i5 = i12;
                                    if (fMin > f8 && fMin < 1.0d) {
                                        fMin = Math.min((fMin - f8) * f7, f3);
                                    }
                                } else {
                                    paint3 = paint8;
                                    i5 = i12;
                                    fMin = f6;
                                }
                                double d2 = fMin;
                                qn6 qn6Var4 = qn6Var3;
                                a53 a53Var = qn6Var4.a;
                                int size5 = arrayList.size();
                                int i21 = i19;
                                int i22 = 0;
                                a53 a53Var2 = a53Var;
                                while (i22 < size5) {
                                    int i23 = size5;
                                    ArrayList arrayList6 = arrayList;
                                    Object obj4 = arrayList6.get(i22);
                                    int i24 = i22 + 1;
                                    qn6 qn6Var5 = (qn6) obj4;
                                    a53 a53Var3 = qn6Var5.a;
                                    if (a53Var3 != null) {
                                        float f9 = qn6Var5.c;
                                        if (f9 < fMin) {
                                            f5 = f9;
                                            a53Var2 = a53Var3;
                                        } else if (Float.isNaN(f4)) {
                                            f4 = qn6Var5.c;
                                        }
                                    }
                                    size5 = i23;
                                    i22 = i24;
                                    arrayList = arrayList6;
                                }
                                ArrayList arrayList7 = arrayList;
                                if (a53Var2 != null) {
                                    if (Float.isNaN(f4)) {
                                        f4 = 1.0f;
                                    }
                                    float f10 = f4 - f5;
                                    d = (((float) a53Var2.d((fMin - f5) / f10)) * f10) + f5;
                                } else {
                                    d = d2;
                                }
                                gn6Var2.j[0].s(d, gn6Var2.p);
                                rx rxVar = gn6Var2.k;
                                if (rxVar != null) {
                                    double[] dArr2 = gn6Var2.p;
                                    paint4 = paint6;
                                    if (dArr2.length > 0) {
                                        rxVar.s(d, dArr2);
                                    }
                                } else {
                                    paint4 = paint6;
                                }
                                int i25 = i21 * 2;
                                gn6Var2.f.d(d, gn6Var2.o, gn6Var2.p, fArr3, i25);
                                if (fcbVar != null) {
                                    fArr3[i25] = fcbVar.a(fMin) + fArr3[i25];
                                } else if (bebVar != null) {
                                    fArr3[i25] = bebVar.a(fMin) + fArr3[i25];
                                }
                                if (fcbVar2 != null) {
                                    int i26 = i25 + 1;
                                    fArr3[i26] = fcbVar2.a(fMin) + fArr3[i26];
                                } else if (bebVar2 != null) {
                                    int i27 = i25 + 1;
                                    fArr3[i27] = bebVar2.a(fMin) + fArr3[i27];
                                }
                                i19 = i21 + 1;
                                qn6Var3 = qn6Var4;
                                i18 = i20;
                                paint8 = paint3;
                                i12 = i5;
                                arrayList = arrayList7;
                                paint6 = paint4;
                                f3 = 1.0f;
                            }
                            qn6 qn6Var6 = qn6Var3;
                            nn6Var.a(canvas, iMax2, nn6Var.k, gn6Var2);
                            paint9.setColor(-21965);
                            paint7.setColor(-2067046);
                            Paint paint10 = paint8;
                            paint10.setColor(-2067046);
                            paint = paint6;
                            paint.setColor(-13391360);
                            int i28 = i12;
                            float f11 = -i28;
                            canvas.translate(f11, f11);
                            nn6Var.a(canvas, iMax2, nn6Var.k, gn6Var2);
                            char c = 5;
                            if (iMax2 == 5) {
                                float[] fArr4 = nn6Var.j;
                                nn6Var.d.reset();
                                int i29 = 0;
                                while (i29 <= 50) {
                                    char c2 = c;
                                    int i30 = i29;
                                    gn6Var2.j[0].s(gn6Var2.b(null, i29 / 50.0f), gn6Var2.p);
                                    int[] iArr2 = gn6Var2.o;
                                    double[] dArr3 = gn6Var2.p;
                                    qn6 qn6Var7 = qn6Var6;
                                    float fSin = qn6Var7.e;
                                    float fCos = qn6Var7.f;
                                    float f12 = qn6Var7.g;
                                    float f13 = qn6Var7.f3979h;
                                    int i31 = i28;
                                    float[] fArr5 = fArr4;
                                    int i32 = 0;
                                    while (true) {
                                        gn6Var = gn6Var2;
                                        if (i32 >= iArr2.length) {
                                            break;
                                        }
                                        Paint paint11 = paint10;
                                        float f14 = (float) dArr3[i32];
                                        int i33 = iArr2[i32];
                                        if (i33 == 1) {
                                            fSin = f14;
                                        } else if (i33 == 2) {
                                            fCos = f14;
                                        } else if (i33 == 3) {
                                            f12 = f14;
                                        } else if (i33 == 4) {
                                            f13 = f14;
                                        }
                                        i32++;
                                        gn6Var2 = gn6Var;
                                        paint10 = paint11;
                                    }
                                    Paint paint12 = paint10;
                                    if (qn6Var7.m != null) {
                                        double d3 = fSin;
                                        double d4 = fCos;
                                        fSin = (float) (((Math.sin(d4) * d3) + 0.0d) - ((double) (f12 / 2.0f)));
                                        fCos = (float) ((0.0d - (Math.cos(d4) * d3)) - ((double) (f13 / 2.0f)));
                                    }
                                    float f15 = f12 + fSin;
                                    float f16 = f13 + fCos;
                                    Float.isNaN(Float.NaN);
                                    Float.isNaN(Float.NaN);
                                    float f17 = fSin + 0.0f;
                                    float f18 = fCos + 0.0f;
                                    float f19 = f15 + 0.0f;
                                    float f20 = f16 + 0.0f;
                                    fArr5[0] = f17;
                                    fArr5[1] = f18;
                                    fArr5[2] = f19;
                                    fArr5[3] = f18;
                                    fArr5[4] = f19;
                                    fArr5[c2] = f20;
                                    fArr5[6] = f17;
                                    fArr5[7] = f20;
                                    nn6Var.d.moveTo(f17, f18);
                                    nn6Var.d.lineTo(fArr5[2], fArr5[3]);
                                    nn6Var.d.lineTo(fArr5[4], fArr5[c2]);
                                    nn6Var.d.lineTo(fArr5[6], fArr5[7]);
                                    nn6Var.d.close();
                                    i29 = i30 + 1;
                                    qn6Var6 = qn6Var7;
                                    c = c2;
                                    fArr4 = fArr5;
                                    gn6Var2 = gn6Var;
                                    paint10 = paint12;
                                    i28 = i31;
                                }
                                i4 = i28;
                                paint2 = paint10;
                                paint9.setColor(1140850688);
                                canvas.translate(2.0f, 2.0f);
                                canvas.drawPath(nn6Var.d, paint9);
                                canvas.translate(-2.0f, -2.0f);
                                paint9.setColor(-65536);
                                canvas.drawPath(nn6Var.d, paint9);
                            } else {
                                i4 = i28;
                                paint2 = paint10;
                            }
                            paint6 = paint;
                            iC = iC;
                            i11 = i11;
                            paint8 = paint2;
                            i12 = i4;
                        } else {
                            paint = paint6;
                            paint2 = paint8;
                            i4 = i12;
                        }
                        paint6 = paint;
                        iC = iC;
                        i11 = i11;
                        paint8 = paint2;
                        i12 = i4;
                    }
                }
                canvas.restore();
            }
        } else {
            i2 = 0;
        }
        ArrayList arrayList8 = this.f0;
        if (arrayList8 != null) {
            int size6 = arrayList8.size();
            int i34 = i2;
            while (i34 < size6) {
                Object obj5 = arrayList8.get(i34);
                i34++;
                ((MotionHelper) obj5).getClass();
            }
        }
    }

    public int[] getConstraintSetIds() {
        c cVar = this.s;
        if (cVar == null) {
            return null;
        }
        SparseArray sparseArray = cVar.g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = sparseArray.keyAt(i2);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.x;
    }

    public ArrayList<vn6> getDefinedTransitions() {
        c cVar = this.s;
        if (cVar == null) {
            return null;
        }
        return cVar.d;
    }

    public xg2 getDesignTool() {
        if (this.R == null) {
            this.R = new xg2();
        }
        return this.R;
    }

    public int getEndState() {
        return this.y;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.G;
    }

    public c getScene() {
        return this.s;
    }

    public int getStartState() {
        return this.w;
    }

    public float getTargetPosition() {
        return this.I;
    }

    public Bundle getTransitionState() {
        if (this.w0 == null) {
            this.w0 = new b(this);
        }
        b bVar = this.w0;
        MotionLayout motionLayout = bVar.e;
        bVar.d = motionLayout.y;
        bVar.c = motionLayout.w;
        bVar.b = motionLayout.getVelocity();
        bVar.a = motionLayout.getProgress();
        b bVar2 = this.w0;
        bVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", bVar2.a);
        bundle.putFloat("motion.velocity", bVar2.b);
        bundle.putInt("motion.StartState", bVar2.c);
        bundle.putInt("motion.EndState", bVar2.d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        c cVar = this.s;
        if (cVar != null) {
            this.E = cVar.c() / 1000.0f;
        }
        return (long) (this.E * 1000.0f);
    }

    public float getVelocity() {
        return this.v;
    }

    @Override // defpackage.zy6
    public final void h(View view, int i2, int i3, int[] iArr, int i4) {
        vn6 vn6Var;
        boolean z;
        float f;
        d dVar;
        float f2;
        d dVar2;
        d dVar3;
        d dVar4;
        int i5;
        c cVar = this.s;
        if (cVar == null || (vn6Var = cVar.c) == null || (z = vn6Var.o)) {
            return;
        }
        int i6 = -1;
        if (z || (dVar4 = vn6Var.l) == null || (i5 = dVar4.e) == -1 || view.getId() == i5) {
            vn6 vn6Var2 = cVar.c;
            if ((vn6Var2 == null || (dVar3 = vn6Var2.l) == null) ? false : dVar3.u) {
                d dVar5 = vn6Var.l;
                if (dVar5 != null && (dVar5.w & 4) != 0) {
                    i6 = i3;
                }
                float f3 = this.F;
                if ((f3 == 1.0f || f3 == 0.0f) && view.canScrollVertically(i6)) {
                    return;
                }
            }
            d dVar6 = vn6Var.l;
            if (dVar6 == null || (dVar6.w & 1) == 0) {
                f = 0.0f;
            } else {
                float f4 = i2;
                float f5 = i3;
                vn6 vn6Var3 = cVar.c;
                if (vn6Var3 == null || (dVar2 = vn6Var3.l) == null) {
                    f = 0.0f;
                    f2 = 0.0f;
                } else {
                    float[] fArr = dVar2.n;
                    f = 0.0f;
                    dVar2.r.w(dVar2.d, dVar2.r.getProgress(), dVar2.f182h, dVar2.g, fArr);
                    float f6 = dVar2.k;
                    if (f6 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f2 = (f4 * f6) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f2 = (f5 * dVar2.l) / fArr[1];
                    }
                }
                float f7 = this.G;
                if ((f7 <= f && f2 < f) || (f7 >= 1.0f && f2 > f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new gi5((ViewGroup) view, 6));
                    return;
                }
            }
            float f8 = this.F;
            long nanoTime = getNanoTime();
            float f9 = i2;
            this.V = f9;
            float f10 = i3;
            this.W = f10;
            this.b0 = (float) ((nanoTime - this.a0) * 1.0E-9d);
            this.a0 = nanoTime;
            vn6 vn6Var4 = cVar.c;
            if (vn6Var4 != null && (dVar = vn6Var4.l) != null) {
                float[] fArr2 = dVar.n;
                MotionLayout motionLayout = dVar.r;
                float progress = motionLayout.getProgress();
                if (!dVar.m) {
                    dVar.m = true;
                    motionLayout.setProgress(progress);
                }
                dVar.r.w(dVar.d, progress, dVar.f182h, dVar.g, fArr2);
                if (Math.abs((dVar.l * fArr2[1]) + (dVar.k * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f11 = dVar.k;
                float fMax = Math.max(Math.min(progress + (f11 != f ? (f9 * f11) / fArr2[0] : (f10 * dVar.l) / fArr2[1]), 1.0f), f);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f8 != this.F) {
                iArr[0] = i2;
                iArr[1] = i3;
            }
            t(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.U = true;
        }
    }

    @Override // defpackage.az6
    public final void i(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (this.U || i2 != 0 || i3 != 0) {
            iArr[0] = iArr[0] + i4;
            iArr[1] = iArr[1] + i5;
        }
        this.U = false;
    }

    @Override // defpackage.zy6
    public final boolean j(View view, View view2, int i2, int i3) {
        vn6 vn6Var;
        d dVar;
        c cVar = this.s;
        return (cVar == null || (vn6Var = cVar.c) == null || (dVar = vn6Var.l) == null || (dVar.w & 2) != 0) ? false : true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void m(int i2) {
        this.k = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        vn6 vn6Var;
        int i2;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        c cVar = this.s;
        if (cVar != null && (i2 = this.x) != -1) {
            androidx.constraintlayout.widget.d dVarB = cVar.b(i2);
            c cVar2 = this.s;
            SparseArray sparseArray = cVar2.g;
            int i3 = 0;
            loop0: for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                SparseIntArray sparseIntArray = cVar2.f181i;
                int i5 = sparseIntArray.get(iKeyAt);
                int size = sparseIntArray.size();
                while (true) {
                    if (i5 > 0) {
                        if (i5 != iKeyAt) {
                            int i6 = size - 1;
                            if (size >= 0) {
                                i5 = sparseIntArray.get(i5);
                                size = i6;
                            }
                        }
                        Log.e("MotionScene", "Cannot be derived from yourself");
                        break loop0;
                    }
                    cVar2.m(iKeyAt, this);
                }
            }
            ArrayList arrayList = this.f0;
            if (arrayList != null) {
                int size2 = arrayList.size();
                while (i3 < size2) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((MotionHelper) obj).getClass();
                }
            }
            if (dVarB != null) {
                dVarB.b(this);
            }
            this.w = this.x;
        }
        A();
        b bVar = this.w0;
        if (bVar != null) {
            if (this.z0) {
                post(new gi5(this, 7));
                return;
            } else {
                bVar.a();
                return;
            }
        }
        c cVar3 = this.s;
        if (cVar3 == null || (vn6Var = cVar3.c) == null || vn6Var.n != 4) {
            return;
        }
        H();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:112:0x02db  */
    /* JADX WARN: Code duplicated, block: B:114:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:116:0x030a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0313  */
    /* JADX WARN: Code duplicated, block: B:122:0x0318  */
    /* JADX WARN: Code duplicated, block: B:124:0x031c  */
    /* JADX WARN: Code duplicated, block: B:125:0x031e  */
    /* JADX WARN: Code duplicated, block: B:128:0x032e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0332  */
    /* JADX WARN: Code duplicated, block: B:136:0x0359  */
    /* JADX WARN: Code duplicated, block: B:142:0x037e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0382  */
    /* JADX WARN: Code duplicated, block: B:148:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e0 A[LOOP:7: B:152:0x03de->B:153:0x03e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x0409  */
    /* JADX WARN: Code duplicated, block: B:161:0x0449  */
    /* JADX WARN: Code duplicated, block: B:206:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0118  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0142  */
    /* JADX WARN: Code duplicated, block: B:77:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:83:0x0211  */
    /* JADX WARN: Code duplicated, block: B:84:0x0213  */
    /* JADX WARN: Code duplicated, block: B:87:0x0265  */
    /* JADX WARN: Code duplicated, block: B:90:0x028f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0292 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0294  */
    /* JADX WARN: Code duplicated, block: B:95:0x0297  */
    /* JADX WARN: Code duplicated, block: B:97:0x029a  */
    /* JADX WARN: Code duplicated, block: B:99:0x029d  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        d dVar;
        int i2;
        RectF rectFB;
        ArrayList arrayList;
        float f;
        float f2;
        Rect rect;
        int i3;
        int i4;
        Iterator it;
        View view;
        Iterator it2;
        float f3;
        float f4;
        Rect rect2;
        int i5;
        int i6;
        teb tebVar;
        View[] viewArr;
        tl5 tl5Var;
        androidx.constraintlayout.widget.c cVar;
        int i7;
        HashMap map;
        androidx.constraintlayout.widget.c cVarL;
        vn6 vn6Var;
        int i8;
        int id;
        ArrayList arrayList2;
        tl5 tl5Var2;
        int size;
        int i9;
        co1 co1Var;
        androidx.constraintlayout.widget.c cVar2;
        int[] constraintSetIds;
        int i10;
        int i11;
        c cVar3;
        androidx.constraintlayout.widget.d dVarB;
        androidx.constraintlayout.widget.c cVarL2;
        co1 co1Var2;
        View view2;
        gn6 gn6Var;
        float alpha;
        float alpha2;
        ArrayList arrayList3;
        Context context;
        int i12;
        char c;
        Interpolator interpolatorLoadInterpolator;
        c cVar4 = this.s;
        if (cVar4 == null || !this.B) {
            return false;
        }
        x72 x72Var = cVar4.q;
        if (x72Var != null) {
            ArrayList arrayList4 = (ArrayList) x72Var.c;
            MotionLayout motionLayout = (MotionLayout) x72Var.b;
            int currentState = motionLayout.getCurrentState();
            if (currentState == -1) {
                z = false;
            } else {
                if (((HashSet) x72Var.d) == null) {
                    x72Var.d = new HashSet();
                    int size2 = arrayList4.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        Object obj = arrayList4.get(i13);
                        i13++;
                        teb tebVar2 = (teb) obj;
                        int childCount = motionLayout.getChildCount();
                        for (int i14 = 0; i14 < childCount; i14++) {
                            View childAt = motionLayout.getChildAt(i14);
                            if (tebVar2.a(childAt)) {
                                childAt.getId();
                                ((HashSet) x72Var.d).add(childAt);
                            }
                        }
                    }
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Rect rect3 = new Rect();
                int action = motionEvent.getAction();
                ArrayList arrayList5 = (ArrayList) x72Var.e;
                int i15 = 2;
                int i16 = 1;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    z = false;
                } else {
                    ArrayList arrayList6 = (ArrayList) x72Var.e;
                    int size3 = arrayList6.size();
                    int i17 = 0;
                    z = false;
                    while (i17 < size3) {
                        Object obj2 = arrayList6.get(i17);
                        int i18 = i17 + 1;
                        seb sebVar = (seb) obj2;
                        Rect rect4 = sebVar.l;
                        if (action != i16) {
                            if (action == i15) {
                                sebVar.c.b.getHitRect(rect4);
                                if (!rect4.contains((int) x, (int) y) && !sebVar.f4124h) {
                                    sebVar.b();
                                }
                            }
                        } else if (!sebVar.f4124h) {
                            sebVar.b();
                        }
                        i17 = i18;
                        i15 = 2;
                        i16 = 1;
                    }
                }
                if (action == 0 || action == 1) {
                    c cVar5 = motionLayout.s;
                    androidx.constraintlayout.widget.d dVarB2 = cVar5 == null ? null : cVar5.b(currentState);
                    int size4 = arrayList4.size();
                    int i19 = z ? 1 : 0;
                    while (i19 < size4) {
                        int i20 = i19 + 1;
                        teb tebVar3 = (teb) arrayList4.get(i19);
                        int i21 = tebVar3.b;
                        if (i21 != 1) {
                            if (i21 != 2) {
                                if (i21 == 3 && action == 0) {
                                }
                                arrayList = arrayList4;
                                f = x;
                                f2 = y;
                                rect = rect3;
                                i3 = action;
                                i4 = size4;
                            } else if (action != 1) {
                                arrayList = arrayList4;
                                f = x;
                                f2 = y;
                                rect = rect3;
                                i3 = action;
                                i4 = size4;
                            }
                            it = ((HashSet) x72Var.d).iterator();
                            while (it.hasNext()) {
                                view = (View) it.next();
                                if (!tebVar3.a(view)) {
                                    view.getHitRect(rect3);
                                    ArrayList arrayList7 = arrayList4;
                                    if (rect3.contains((int) x, (int) y)) {
                                        viewArr = new View[]{view};
                                        tl5Var = tebVar3.f;
                                        cVar = tebVar3.g;
                                        it2 = it;
                                        if (tebVar3.c) {
                                            i7 = tebVar3.e;
                                            f3 = x;
                                            if (i7 == 2) {
                                                view2 = viewArr[z ? 1 : 0];
                                                float f5 = y;
                                                gn6Var = new gn6(view2);
                                                qn6 qn6Var = gn6Var.f;
                                                qn6Var.c = 0.0f;
                                                qn6Var.d = 0.0f;
                                                gn6Var.G = true;
                                                f4 = f5;
                                                x72 x72Var2 = x72Var;
                                                qn6Var.e(view2.getX(), view2.getY(), view2.getWidth(), view2.getHeight());
                                                gn6Var.g.e(view2.getX(), view2.getY(), view2.getWidth(), view2.getHeight());
                                                en6 en6Var = gn6Var.f2871h;
                                                en6Var.getClass();
                                                view2.getX();
                                                view2.getY();
                                                view2.getWidth();
                                                view2.getHeight();
                                                en6Var.c = view2.getVisibility();
                                                if (view2.getVisibility() != 0) {
                                                    alpha = 0.0f;
                                                } else {
                                                    alpha = view2.getAlpha();
                                                }
                                                en6Var.a = alpha;
                                                en6Var.d = view2.getElevation();
                                                en6Var.e = view2.getRotation();
                                                en6Var.f = view2.getRotationX();
                                                en6Var.g = view2.getRotationY();
                                                en6Var.f2699h = view2.getScaleX();
                                                en6Var.f2700i = view2.getScaleY();
                                                en6Var.j = view2.getPivotX();
                                                en6Var.k = view2.getPivotY();
                                                en6Var.l = view2.getTranslationX();
                                                en6Var.m = view2.getTranslationY();
                                                en6Var.n = view2.getTranslationZ();
                                                en6 en6Var2 = gn6Var.f2872i;
                                                en6Var2.getClass();
                                                view2.getX();
                                                view2.getY();
                                                view2.getWidth();
                                                view2.getHeight();
                                                en6Var2.c = view2.getVisibility();
                                                if (view2.getVisibility() != 0) {
                                                    alpha2 = 0.0f;
                                                } else {
                                                    alpha2 = view2.getAlpha();
                                                }
                                                en6Var2.a = alpha2;
                                                en6Var2.d = view2.getElevation();
                                                en6Var2.e = view2.getRotation();
                                                en6Var2.f = view2.getRotationX();
                                                en6Var2.g = view2.getRotationY();
                                                en6Var2.f2699h = view2.getScaleX();
                                                en6Var2.f2700i = view2.getScaleY();
                                                en6Var2.j = view2.getPivotX();
                                                en6Var2.k = view2.getPivotY();
                                                en6Var2.l = view2.getTranslationX();
                                                en6Var2.m = view2.getTranslationY();
                                                en6Var2.n = view2.getTranslationZ();
                                                arrayList3 = (ArrayList) tl5Var.a.get(-1);
                                                if (arrayList3 != null) {
                                                    gn6Var.w.addAll(arrayList3);
                                                }
                                                gn6Var.h(motionLayout.getWidth(), motionLayout.getHeight(), System.nanoTime());
                                                Rect rect5 = rect3;
                                                int i22 = tebVar3.f4191h;
                                                int i23 = action;
                                                int i24 = tebVar3.f4192i;
                                                int i25 = size4;
                                                int i26 = tebVar3.b;
                                                context = motionLayout.getContext();
                                                i12 = tebVar3.l;
                                                rect2 = rect5;
                                                if (i12 != -2) {
                                                    c = 2;
                                                    interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, tebVar3.n);
                                                } else if (i12 != -1) {
                                                    if (i12 != 0) {
                                                        interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                                                    } else if (i12 != 1) {
                                                        interpolatorLoadInterpolator = new AccelerateInterpolator();
                                                    } else if (i12 != 2) {
                                                        interpolatorLoadInterpolator = new DecelerateInterpolator();
                                                    } else if (i12 != 4) {
                                                        interpolatorLoadInterpolator = new BounceInterpolator();
                                                    } else if (i12 != 5) {
                                                        interpolatorLoadInterpolator = new OvershootInterpolator();
                                                    } else if (i12 != 6) {
                                                        c = 2;
                                                        interpolatorLoadInterpolator = null;
                                                    } else {
                                                        interpolatorLoadInterpolator = new AnticipateInterpolator();
                                                    }
                                                    c = 2;
                                                } else {
                                                    c = 2;
                                                    interpolatorLoadInterpolator = new fn6(a53.f(tebVar3.m), 2);
                                                }
                                                i6 = i25;
                                                x72Var = x72Var2;
                                                i5 = i23;
                                                new seb(x72Var, gn6Var, i22, i24, i26, interpolatorLoadInterpolator, tebVar3.p, tebVar3.q);
                                                tebVar = tebVar3;
                                            } else {
                                                f4 = y;
                                                rect2 = rect3;
                                                i5 = action;
                                                i6 = size4;
                                                tebVar = tebVar3;
                                                if (i7 == 1) {
                                                    constraintSetIds = motionLayout.getConstraintSetIds();
                                                    for (i10 = z ? 1 : 0; i10 < constraintSetIds.length; i10++) {
                                                        i11 = constraintSetIds[i10];
                                                        if (i11 != currentState) {
                                                            cVar3 = motionLayout.s;
                                                            if (cVar3 == null) {
                                                                dVarB = null;
                                                            } else {
                                                                dVarB = cVar3.b(i11);
                                                            }
                                                            cVarL2 = dVarB.l(viewArr[z ? 1 : 0].getId());
                                                            if (cVar == null) {
                                                                co1Var2 = cVar.f201h;
                                                                if (co1Var2 != null) {
                                                                    co1Var2.e(cVarL2);
                                                                }
                                                                cVarL2.g.putAll(cVar.g);
                                                            }
                                                        }
                                                    }
                                                }
                                                androidx.constraintlayout.widget.d dVar2 = new androidx.constraintlayout.widget.d();
                                                map = dVar2.f;
                                                map.clear();
                                                for (Integer num : dVarB2.f.keySet()) {
                                                    cVar2 = (androidx.constraintlayout.widget.c) dVarB2.f.get(num);
                                                    if (cVar2 == null) {
                                                        map.put(num, cVar2.clone());
                                                    }
                                                }
                                                cVarL = dVar2.l(viewArr[z ? 1 : 0].getId());
                                                if (cVar != null) {
                                                    co1Var = cVar.f201h;
                                                    if (co1Var != null) {
                                                        co1Var.e(cVarL);
                                                    }
                                                    cVarL.g.putAll(cVar.g);
                                                }
                                                motionLayout.J(currentState, dVar2);
                                                motionLayout.J(R.id.view_transition, dVarB2);
                                                motionLayout.E(R.id.view_transition);
                                                vn6Var = new vn6(motionLayout.s, currentState);
                                                View view3 = viewArr[z ? 1 : 0];
                                                i8 = tebVar.f4191h;
                                                if (i8 != -1) {
                                                    vn6Var.f4398h = Math.max(i8, 8);
                                                }
                                                vn6Var.p = tebVar.d;
                                                int i27 = tebVar.l;
                                                String str = tebVar.m;
                                                int i28 = tebVar.n;
                                                vn6Var.e = i27;
                                                vn6Var.f = str;
                                                vn6Var.g = i28;
                                                id = view3.getId();
                                                if (tl5Var != null) {
                                                    arrayList2 = (ArrayList) tl5Var.a.get(-1);
                                                    tl5Var2 = new tl5();
                                                    tl5Var2.a = new HashMap();
                                                    size = arrayList2.size();
                                                    i9 = z ? 1 : 0;
                                                    while (i9 < size) {
                                                        Object obj3 = arrayList2.get(i9);
                                                        i9++;
                                                        kl5 kl5VarA = ((kl5) obj3).a();
                                                        kl5VarA.b = id;
                                                        tl5Var2.b(kl5VarA);
                                                    }
                                                    vn6Var.k.add(tl5Var2);
                                                }
                                                motionLayout.setTransition(vn6Var);
                                                iw9 iw9Var = new iw9(25, tebVar, viewArr);
                                                motionLayout.r(1.0f);
                                                motionLayout.x0 = iw9Var;
                                            }
                                        }
                                        tebVar3 = tebVar;
                                        action = i5;
                                        size4 = i6;
                                        arrayList4 = arrayList7;
                                        it = it2;
                                        x = f3;
                                        rect3 = rect2;
                                        y = f4;
                                    } else {
                                        it2 = it;
                                    }
                                    f3 = x;
                                    f4 = y;
                                    rect2 = rect3;
                                    i5 = action;
                                    i6 = size4;
                                    tebVar = tebVar3;
                                    tebVar3 = tebVar;
                                    action = i5;
                                    size4 = i6;
                                    arrayList4 = arrayList7;
                                    it = it2;
                                    x = f3;
                                    rect3 = rect2;
                                    y = f4;
                                }
                            }
                            arrayList = arrayList4;
                            f = x;
                            f2 = y;
                            rect = rect3;
                            i3 = action;
                            i4 = size4;
                        } else if (action == 0) {
                            it = ((HashSet) x72Var.d).iterator();
                            while (it.hasNext()) {
                                view = (View) it.next();
                                if (!tebVar3.a(view)) {
                                    view.getHitRect(rect3);
                                    ArrayList arrayList8 = arrayList4;
                                    if (rect3.contains((int) x, (int) y)) {
                                        viewArr = new View[]{view};
                                        tl5Var = tebVar3.f;
                                        cVar = tebVar3.g;
                                        it2 = it;
                                        if (tebVar3.c) {
                                            i7 = tebVar3.e;
                                            f3 = x;
                                            if (i7 == 2) {
                                                view2 = viewArr[z ? 1 : 0];
                                                float f6 = y;
                                                gn6Var = new gn6(view2);
                                                qn6 qn6Var2 = gn6Var.f;
                                                qn6Var2.c = 0.0f;
                                                qn6Var2.d = 0.0f;
                                                gn6Var.G = true;
                                                f4 = f6;
                                                x72 x72Var3 = x72Var;
                                                qn6Var2.e(view2.getX(), view2.getY(), view2.getWidth(), view2.getHeight());
                                                gn6Var.g.e(view2.getX(), view2.getY(), view2.getWidth(), view2.getHeight());
                                                en6 en6Var3 = gn6Var.f2871h;
                                                en6Var3.getClass();
                                                view2.getX();
                                                view2.getY();
                                                view2.getWidth();
                                                view2.getHeight();
                                                en6Var3.c = view2.getVisibility();
                                                if (view2.getVisibility() != 0) {
                                                    alpha = 0.0f;
                                                } else {
                                                    alpha = view2.getAlpha();
                                                }
                                                en6Var3.a = alpha;
                                                en6Var3.d = view2.getElevation();
                                                en6Var3.e = view2.getRotation();
                                                en6Var3.f = view2.getRotationX();
                                                en6Var3.g = view2.getRotationY();
                                                en6Var3.f2699h = view2.getScaleX();
                                                en6Var3.f2700i = view2.getScaleY();
                                                en6Var3.j = view2.getPivotX();
                                                en6Var3.k = view2.getPivotY();
                                                en6Var3.l = view2.getTranslationX();
                                                en6Var3.m = view2.getTranslationY();
                                                en6Var3.n = view2.getTranslationZ();
                                                en6 en6Var4 = gn6Var.f2872i;
                                                en6Var4.getClass();
                                                view2.getX();
                                                view2.getY();
                                                view2.getWidth();
                                                view2.getHeight();
                                                en6Var4.c = view2.getVisibility();
                                                if (view2.getVisibility() != 0) {
                                                    alpha2 = 0.0f;
                                                } else {
                                                    alpha2 = view2.getAlpha();
                                                }
                                                en6Var4.a = alpha2;
                                                en6Var4.d = view2.getElevation();
                                                en6Var4.e = view2.getRotation();
                                                en6Var4.f = view2.getRotationX();
                                                en6Var4.g = view2.getRotationY();
                                                en6Var4.f2699h = view2.getScaleX();
                                                en6Var4.f2700i = view2.getScaleY();
                                                en6Var4.j = view2.getPivotX();
                                                en6Var4.k = view2.getPivotY();
                                                en6Var4.l = view2.getTranslationX();
                                                en6Var4.m = view2.getTranslationY();
                                                en6Var4.n = view2.getTranslationZ();
                                                arrayList3 = (ArrayList) tl5Var.a.get(-1);
                                                if (arrayList3 != null) {
                                                    gn6Var.w.addAll(arrayList3);
                                                }
                                                gn6Var.h(motionLayout.getWidth(), motionLayout.getHeight(), System.nanoTime());
                                                Rect rect6 = rect3;
                                                int i29 = tebVar3.f4191h;
                                                int i210 = action;
                                                int i211 = tebVar3.f4192i;
                                                int i212 = size4;
                                                int i213 = tebVar3.b;
                                                context = motionLayout.getContext();
                                                i12 = tebVar3.l;
                                                rect2 = rect6;
                                                if (i12 != -2) {
                                                    c = 2;
                                                    interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, tebVar3.n);
                                                } else if (i12 != -1) {
                                                    if (i12 != 0) {
                                                        interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                                                    } else if (i12 != 1) {
                                                        interpolatorLoadInterpolator = new AccelerateInterpolator();
                                                    } else if (i12 != 2) {
                                                        interpolatorLoadInterpolator = new DecelerateInterpolator();
                                                    } else if (i12 != 4) {
                                                        interpolatorLoadInterpolator = new BounceInterpolator();
                                                    } else if (i12 != 5) {
                                                        interpolatorLoadInterpolator = new OvershootInterpolator();
                                                    } else if (i12 != 6) {
                                                        c = 2;
                                                        interpolatorLoadInterpolator = null;
                                                    } else {
                                                        interpolatorLoadInterpolator = new AnticipateInterpolator();
                                                    }
                                                    c = 2;
                                                } else {
                                                    c = 2;
                                                    interpolatorLoadInterpolator = new fn6(a53.f(tebVar3.m), 2);
                                                }
                                                i6 = i212;
                                                x72Var = x72Var3;
                                                i5 = i210;
                                                new seb(x72Var, gn6Var, i29, i211, i213, interpolatorLoadInterpolator, tebVar3.p, tebVar3.q);
                                                tebVar = tebVar3;
                                            } else {
                                                f4 = y;
                                                rect2 = rect3;
                                                i5 = action;
                                                i6 = size4;
                                                tebVar = tebVar3;
                                                if (i7 == 1) {
                                                    constraintSetIds = motionLayout.getConstraintSetIds();
                                                    while (i10 < constraintSetIds.length) {
                                                        i11 = constraintSetIds[i10];
                                                        if (i11 != currentState) {
                                                            cVar3 = motionLayout.s;
                                                            if (cVar3 == null) {
                                                                dVarB = null;
                                                            } else {
                                                                dVarB = cVar3.b(i11);
                                                            }
                                                            cVarL2 = dVarB.l(viewArr[z ? 1 : 0].getId());
                                                            if (cVar == null) {
                                                                co1Var2 = cVar.f201h;
                                                                if (co1Var2 != null) {
                                                                    co1Var2.e(cVarL2);
                                                                }
                                                                cVarL2.g.putAll(cVar.g);
                                                            }
                                                        }
                                                    }
                                                }
                                                androidx.constraintlayout.widget.d dVar3 = new androidx.constraintlayout.widget.d();
                                                map = dVar3.f;
                                                map.clear();
                                                while (r10.hasNext()) {
                                                    cVar2 = (androidx.constraintlayout.widget.c) dVarB2.f.get(num);
                                                    if (cVar2 == null) {
                                                        map.put(num, cVar2.clone());
                                                    }
                                                }
                                                cVarL = dVar3.l(viewArr[z ? 1 : 0].getId());
                                                if (cVar != null) {
                                                    co1Var = cVar.f201h;
                                                    if (co1Var != null) {
                                                        co1Var.e(cVarL);
                                                    }
                                                    cVarL.g.putAll(cVar.g);
                                                }
                                                motionLayout.J(currentState, dVar3);
                                                motionLayout.J(R.id.view_transition, dVarB2);
                                                motionLayout.E(R.id.view_transition);
                                                vn6Var = new vn6(motionLayout.s, currentState);
                                                View view4 = viewArr[z ? 1 : 0];
                                                i8 = tebVar.f4191h;
                                                if (i8 != -1) {
                                                    vn6Var.f4398h = Math.max(i8, 8);
                                                }
                                                vn6Var.p = tebVar.d;
                                                int i214 = tebVar.l;
                                                String str2 = tebVar.m;
                                                int i215 = tebVar.n;
                                                vn6Var.e = i214;
                                                vn6Var.f = str2;
                                                vn6Var.g = i215;
                                                id = view4.getId();
                                                if (tl5Var != null) {
                                                    arrayList2 = (ArrayList) tl5Var.a.get(-1);
                                                    tl5Var2 = new tl5();
                                                    tl5Var2.a = new HashMap();
                                                    size = arrayList2.size();
                                                    i9 = z ? 1 : 0;
                                                    while (i9 < size) {
                                                        Object obj4 = arrayList2.get(i9);
                                                        i9++;
                                                        kl5 kl5VarA2 = ((kl5) obj4).a();
                                                        kl5VarA2.b = id;
                                                        tl5Var2.b(kl5VarA2);
                                                    }
                                                    vn6Var.k.add(tl5Var2);
                                                }
                                                motionLayout.setTransition(vn6Var);
                                                iw9 iw9Var2 = new iw9(25, tebVar, viewArr);
                                                motionLayout.r(1.0f);
                                                motionLayout.x0 = iw9Var2;
                                            }
                                        }
                                        tebVar3 = tebVar;
                                        action = i5;
                                        size4 = i6;
                                        arrayList4 = arrayList8;
                                        it = it2;
                                        x = f3;
                                        rect3 = rect2;
                                        y = f4;
                                    } else {
                                        it2 = it;
                                    }
                                    f3 = x;
                                    f4 = y;
                                    rect2 = rect3;
                                    i5 = action;
                                    i6 = size4;
                                    tebVar = tebVar3;
                                    tebVar3 = tebVar;
                                    action = i5;
                                    size4 = i6;
                                    arrayList4 = arrayList8;
                                    it = it2;
                                    x = f3;
                                    rect3 = rect2;
                                    y = f4;
                                }
                            }
                            arrayList = arrayList4;
                            f = x;
                            f2 = y;
                            rect = rect3;
                            i3 = action;
                            i4 = size4;
                        } else {
                            arrayList = arrayList4;
                            f = x;
                            f2 = y;
                            rect = rect3;
                            i3 = action;
                            i4 = size4;
                        }
                        i19 = i20;
                        action = i3;
                        size4 = i4;
                        arrayList4 = arrayList;
                        x = f;
                        rect3 = rect;
                        y = f2;
                    }
                }
            }
        } else {
            z = false;
        }
        vn6 vn6Var2 = this.s.c;
        if (vn6Var2 == null || vn6Var2.o || (dVar = vn6Var2.l) == null) {
            return z;
        }
        if ((motionEvent.getAction() == 0 && (rectFB = dVar.b(this, new RectF())) != null && !rectFB.contains(motionEvent.getX(), motionEvent.getY())) || (i2 = dVar.e) == -1) {
            return z;
        }
        View view5 = this.E0;
        if (view5 == null || view5.getId() != i2) {
            this.E0 = findViewById(i2);
        }
        View view6 = this.E0;
        if (view6 == null) {
            return z;
        }
        float left = view6.getLeft();
        float top = this.E0.getTop();
        float right = this.E0.getRight();
        float bottom = this.E0.getBottom();
        RectF rectF = this.D0;
        rectF.set(left, top, right, bottom);
        return (!rectF.contains(motionEvent.getX(), motionEvent.getY()) || y((float) this.E0.getLeft(), (float) this.E0.getTop(), this.E0, motionEvent)) ? z : onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.v0 = true;
        try {
            if (this.s == null) {
                super.onLayout(z, i2, i3, i4, i5);
                return;
            }
            int i6 = i4 - i2;
            int i7 = i5 - i3;
            if (this.S != i6 || this.T != i7) {
                C();
                t(true);
            }
            this.S = i6;
            this.T = i7;
        } finally {
            this.v0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        boolean z;
        if (this.s == null) {
            super.onMeasure(i2, i3);
            return;
        }
        boolean z2 = true;
        boolean z3 = (this.z == i2 && this.A == i3) ? false : true;
        if (this.C0) {
            this.C0 = false;
            A();
            B();
            z3 = true;
        }
        if (this.f195h) {
            z3 = true;
        }
        this.z = i2;
        this.A = i3;
        int iH = this.s.h();
        vn6 vn6Var = this.s.c;
        int i4 = vn6Var == null ? -1 : vn6Var.c;
        on6 on6Var = this.B0;
        if ((!z3 && iH == on6Var.e && i4 == on6Var.f) || this.w == -1) {
            if (z3) {
                super.onMeasure(i2, i3);
            }
            z = true;
        } else {
            super.onMeasure(i2, i3);
            on6Var.e(this.s.b(iH), this.s.b(i4));
            on6Var.f();
            on6Var.e = iH;
            on6Var.f = i4;
            z = false;
        }
        if (this.m0 || z) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingRight = getPaddingRight() + getPaddingLeft();
            mo1 mo1Var = this.c;
            int iU = mo1Var.u() + paddingRight;
            int iO = mo1Var.o() + paddingBottom;
            int i5 = this.r0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.n0;
                iU = (int) ((this.t0 * (this.p0 - i6)) + i6);
                requestLayout();
            }
            int i7 = this.s0;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                int i8 = this.o0;
                iO = (int) ((this.t0 * (this.q0 - i8)) + i8);
                requestLayout();
            }
            setMeasuredDimension(iU, iO);
        }
        float fSignum = Math.signum(this.I - this.G);
        long nanoTime = getNanoTime();
        kn6 kn6Var = this.t;
        float interpolation = this.G + (!(kn6Var instanceof sw9) ? (((nanoTime - this.H) * fSignum) * 1.0E-9f) / this.E : 0.0f);
        if (this.J) {
            interpolation = this.I;
        }
        if ((fSignum <= 0.0f || interpolation < this.I) && (fSignum > 0.0f || interpolation > this.I)) {
            z2 = false;
        } else {
            interpolation = this.I;
        }
        if (kn6Var != null && !z2) {
            interpolation = this.O ? kn6Var.getInterpolation((nanoTime - this.D) * 1.0E-9f) : kn6Var.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.I) || (fSignum <= 0.0f && interpolation <= this.I)) {
            interpolation = this.I;
        }
        this.t0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator = this.u;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        float f = interpolation;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            gn6 gn6Var = (gn6) this.C.get(childAt);
            if (gn6Var != null) {
                gn6Var.e(f, nanoTime2, this.u0, childAt);
            }
        }
        if (this.m0) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        d dVar;
        c cVar = this.s;
        if (cVar != null) {
            boolean zL = l();
            cVar.p = zL;
            vn6 vn6Var = cVar.c;
            if (vn6Var == null || (dVar = vn6Var.l) == null) {
                return;
            }
            dVar.c(zL);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x022b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0231  */
    /* JADX WARN: Code duplicated, block: B:112:0x0235  */
    /* JADX WARN: Code duplicated, block: B:116:0x023f  */
    /* JADX WARN: Code duplicated, block: B:118:0x024d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0255  */
    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:128:0x026a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0283  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:135:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:136:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:139:0x0338  */
    /* JADX WARN: Code duplicated, block: B:141:0x033d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0343  */
    /* JADX WARN: Code duplicated, block: B:146:0x034f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0353  */
    /* JADX WARN: Code duplicated, block: B:150:0x035b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0362  */
    /* JADX WARN: Code duplicated, block: B:154:0x0368  */
    /* JADX WARN: Code duplicated, block: B:155:0x0384  */
    /* JADX WARN: Code duplicated, block: B:158:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:165:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:168:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:169:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:172:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:175:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:177:0x040a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0415  */
    /* JADX WARN: Code duplicated, block: B:182:0x0420  */
    /* JADX WARN: Code duplicated, block: B:183:0x0427  */
    /* JADX WARN: Code duplicated, block: B:186:0x042f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0435  */
    /* JADX WARN: Code duplicated, block: B:190:0x044f  */
    /* JADX WARN: Code duplicated, block: B:192:0x047c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0481  */
    /* JADX WARN: Code duplicated, block: B:195:0x04b8 A[PHI: r7 r8
      0x04b8: PHI (r7v18 float) = (r7v13 float), (r7v30 float) binds: [B:193:0x047f, B:191:0x0475] A[DONT_GENERATE, DONT_INLINE]
      0x04b8: PHI (r8v14 float) = (r8v9 float), (r8v22 float) binds: [B:193:0x047f, B:191:0x0475] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:197:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:198:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:201:0x050e  */
    /* JADX WARN: Code duplicated, block: B:203:0x051c  */
    /* JADX WARN: Code duplicated, block: B:206:0x0522  */
    /* JADX WARN: Code duplicated, block: B:231:0x0574  */
    /* JADX WARN: Code duplicated, block: B:233:0x057a  */
    /* JADX WARN: Code duplicated, block: B:235:0x057e  */
    /* JADX WARN: Code duplicated, block: B:236:0x0585  */
    /* JADX WARN: Code duplicated, block: B:237:0x0596  */
    /* JADX WARN: Code duplicated, block: B:239:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:242:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:244:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:247:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:249:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:251:0x05db  */
    /* JADX WARN: Code duplicated, block: B:253:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:256:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:257:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:260:0x0633  */
    /* JADX WARN: Code duplicated, block: B:263:0x063e  */
    /* JADX WARN: Code duplicated, block: B:264:0x0642  */
    /* JADX WARN: Code duplicated, block: B:267:0x0654  */
    /* JADX WARN: Code duplicated, block: B:270:0x065d  */
    /* JADX WARN: Code duplicated, block: B:273:0x066c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0672  */
    /* JADX WARN: Code duplicated, block: B:277:0x0676  */
    /* JADX WARN: Code duplicated, block: B:280:0x0682  */
    /* JADX WARN: Code duplicated, block: B:283:0x068b  */
    /* JADX WARN: Code duplicated, block: B:284:0x0690  */
    /* JADX WARN: Code duplicated, block: B:287:0x0697  */
    /* JADX WARN: Code duplicated, block: B:288:0x069c  */
    /* JADX WARN: Code duplicated, block: B:291:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:292:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:294:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:296:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:298:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:301:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:302:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:305:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:306:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:309:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:310:0x0701  */
    /* JADX WARN: Code duplicated, block: B:313:0x0728  */
    /* JADX WARN: Code duplicated, block: B:314:0x072a  */
    /* JADX WARN: Code duplicated, block: B:317:0x0732  */
    /* JADX WARN: Code duplicated, block: B:319:0x0738  */
    /* JADX WARN: Code duplicated, block: B:322:0x073e  */
    /* JADX WARN: Code duplicated, block: B:347:0x0785  */
    /* JADX WARN: Code duplicated, block: B:349:0x078b  */
    /* JADX WARN: Code duplicated, block: B:351:0x078f  */
    /* JADX WARN: Code duplicated, block: B:352:0x0795  */
    /* JADX WARN: Code duplicated, block: B:355:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:359:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:360:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:363:0x07d0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vn6 vn6Var;
        ab6 ab6Var;
        VelocityTracker velocityTracker;
        ab6 ab6Var2;
        int i2;
        d dVar;
        float[] fArr;
        ab6 ab6Var3;
        MotionLayout motionLayout;
        VelocityTracker velocityTracker2;
        int action;
        VelocityTracker velocityTracker3;
        VelocityTracker velocityTracker4;
        float xVelocity;
        VelocityTracker velocityTracker5;
        float yVelocity;
        float progress;
        int i3;
        MotionLayout motionLayout2;
        char c;
        char c2;
        float f;
        float f2;
        float f3;
        float fAbs;
        float f4;
        int i4;
        float rawY;
        float rawX;
        float progress2;
        int i5;
        MotionLayout motionLayout3;
        char c3;
        char c4;
        float f5;
        float fMax;
        float progress3;
        VelocityTracker velocityTracker6;
        VelocityTracker velocityTracker7;
        float xVelocity2;
        VelocityTracker velocityTracker8;
        float yVelocity2;
        float f6;
        int[] iArr;
        VelocityTracker velocityTracker9;
        int action2;
        VelocityTracker velocityTracker10;
        VelocityTracker velocityTracker11;
        float xVelocity3;
        VelocityTracker velocityTracker12;
        float yVelocity3;
        float progress4;
        float width;
        int i6;
        int i7;
        float f7;
        int top;
        int bottom;
        int i8;
        float f8;
        float f9;
        float degrees;
        float f10;
        int i9;
        float width2;
        float height;
        int i10;
        int i11;
        View viewFindViewById;
        float rawX2;
        float rawY2;
        double dAtan2;
        float fAtan2;
        float f11;
        float progress5;
        boolean z;
        int i12;
        int i13;
        float f12;
        ?? r19;
        float fMax2;
        float progress6;
        VelocityTracker velocityTracker13;
        VelocityTracker velocityTracker14;
        float xVelocity4;
        VelocityTracker velocityTracker15;
        float yVelocity4;
        MotionEvent motionEvent2;
        vn6 vn6Var2;
        int iY;
        int i14;
        float f13;
        c cVar = this.s;
        if (cVar == null || !this.B || !cVar.o()) {
            return super.onTouchEvent(motionEvent);
        }
        c cVar2 = this.s;
        vn6 vn6Var3 = cVar2.c;
        if (vn6Var3 != null && vn6Var3.o) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        MotionLayout motionLayout4 = cVar2.a;
        RectF rectF = new RectF();
        if (cVar2.o == null) {
            motionLayout4.getClass();
            ab6 ab6Var4 = ab6.d;
            ab6Var4.b = VelocityTracker.obtain();
            cVar2.o = ab6Var4;
        }
        VelocityTracker velocityTracker16 = (VelocityTracker) cVar2.o.b;
        if (velocityTracker16 != null) {
            velocityTracker16.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action3 = motionEvent.getAction();
            if (action3 == 0) {
                cVar2.r = motionEvent.getRawX();
                cVar2.s = motionEvent.getRawY();
                cVar2.l = motionEvent;
                cVar2.m = false;
                d dVar2 = cVar2.c.l;
                if (dVar2 != null) {
                    RectF rectFA = dVar2.a(motionLayout4, rectF);
                    if (rectFA == null || rectFA.contains(cVar2.l.getX(), cVar2.l.getY())) {
                        RectF rectFB = cVar2.c.l.b(motionLayout4, rectF);
                        if (rectFB == null || rectFB.contains(cVar2.l.getX(), cVar2.l.getY())) {
                            cVar2.n = false;
                        } else {
                            cVar2.n = true;
                        }
                        d dVar3 = cVar2.c.l;
                        float f14 = cVar2.r;
                        float f15 = cVar2.s;
                        dVar3.p = f14;
                        dVar3.q = f15;
                    } else {
                        cVar2.l = null;
                        cVar2.m = true;
                    }
                }
            } else if (action3 == 2 && !cVar2.m) {
                float rawY3 = motionEvent.getRawY() - cVar2.s;
                float rawX3 = motionEvent.getRawX() - cVar2.r;
                if ((rawX3 != 0.0d || rawY3 != 0.0d) && (motionEvent2 = cVar2.l) != null) {
                    if (currentState != -1) {
                        m10 m10Var = cVar2.b;
                        if (m10Var == null || (iY = m10Var.y(currentState)) == -1) {
                            iY = currentState;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = cVar2.d;
                        int size = arrayList2.size();
                        int i15 = 0;
                        while (i15 < size) {
                            Object obj = arrayList2.get(i15);
                            i15++;
                            vn6 vn6Var4 = (vn6) obj;
                            if (vn6Var4.d == iY || vn6Var4.c == iY) {
                                arrayList.add(vn6Var4);
                            }
                        }
                        RectF rectF2 = new RectF();
                        int size2 = arrayList.size();
                        float f16 = 0.0f;
                        int i16 = 0;
                        vn6Var2 = null;
                        while (i16 < size2) {
                            Object obj2 = arrayList.get(i16);
                            i16++;
                            vn6 vn6Var5 = (vn6) obj2;
                            arrayList = arrayList;
                            if (vn6Var5.o) {
                                i14 = size2;
                                f13 = f16;
                            } else {
                                d dVar4 = vn6Var5.l;
                                if (dVar4 != null) {
                                    i14 = size2;
                                    dVar4.c(cVar2.p);
                                    RectF rectFB2 = vn6Var5.l.b(motionLayout4, rectF2);
                                    if (rectFB2 != null) {
                                        f13 = f16;
                                        if (!rectFB2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        }
                                    } else {
                                        f13 = f16;
                                    }
                                    RectF rectFA2 = vn6Var5.l.a(motionLayout4, rectF2);
                                    if (rectFA2 == null || rectFA2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        d dVar5 = vn6Var5.l;
                                        float fAtan3 = (dVar5.l * rawY3) + (dVar5.k * rawX3);
                                        if (dVar5.j) {
                                            float x = motionEvent2.getX();
                                            vn6Var5.l.getClass();
                                            float f17 = x - 0.5f;
                                            float y = motionEvent2.getY();
                                            vn6Var5.l.getClass();
                                            float f18 = y - 0.5f;
                                            fAtan3 = ((float) (Math.atan2(rawY3 + f18, rawX3 + f17) - Math.atan2(f17, f18))) * 10.0f;
                                        }
                                        f16 = fAtan3 * (vn6Var5.c == currentState ? -1.0f : 1.1f);
                                        if (f16 > f13) {
                                            vn6Var2 = vn6Var5;
                                        }
                                        size2 = i14;
                                        rectF2 = rectF2;
                                        i16 = i16;
                                    }
                                } else {
                                    rectF2 = rectF2;
                                    i14 = size2;
                                    f13 = f16;
                                    i16 = i16;
                                    vn6Var2 = vn6Var2;
                                }
                                f16 = f13;
                                vn6Var2 = vn6Var2;
                                size2 = i14;
                                rectF2 = rectF2;
                                i16 = i16;
                            }
                            size2 = i14;
                            f16 = f13;
                        }
                    } else {
                        vn6Var2 = cVar2.c;
                    }
                    if (vn6Var2 != null) {
                        setTransition(vn6Var2);
                        RectF rectFB3 = cVar2.c.l.b(motionLayout4, rectF);
                        cVar2.n = (rectFB3 == null || rectFB3.contains(cVar2.l.getX(), cVar2.l.getY())) ? false : true;
                        d dVar6 = cVar2.c.l;
                        float f19 = cVar2.r;
                        float f20 = cVar2.s;
                        dVar6.p = f19;
                        dVar6.q = f20;
                        dVar6.m = false;
                    }
                    if (!cVar2.m) {
                        vn6Var = cVar2.c;
                        if (vn6Var != null) {
                            fArr = dVar.n;
                            if (!cVar2.n) {
                                ab6Var3 = cVar2.o;
                                motionLayout = dVar.r;
                                if (dVar.j) {
                                    iArr = dVar.o;
                                    velocityTracker9 = (VelocityTracker) ab6Var3.b;
                                    if (velocityTracker9 != null) {
                                        velocityTracker9.addMovement(motionEvent);
                                    }
                                    action2 = motionEvent.getAction();
                                    if (action2 == 0) {
                                        dVar.p = motionEvent.getRawX();
                                        dVar.q = motionEvent.getRawY();
                                        dVar.m = false;
                                    } else if (action2 == 1) {
                                        dVar.m = false;
                                        velocityTracker10 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker10 != null) {
                                            velocityTracker10.computeCurrentVelocity(16);
                                        }
                                        velocityTracker11 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker11 != null) {
                                            xVelocity3 = velocityTracker11.getXVelocity();
                                        } else {
                                            xVelocity3 = 0.0f;
                                        }
                                        velocityTracker12 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker12 != null) {
                                            yVelocity3 = velocityTracker12.getYVelocity();
                                        } else {
                                            yVelocity3 = 0.0f;
                                        }
                                        progress4 = motionLayout.getProgress();
                                        width = motionLayout.getWidth() / 2.0f;
                                        float height2 = motionLayout.getHeight() / 2.0f;
                                        i6 = dVar.f183i;
                                        if (i6 != -1) {
                                            View viewFindViewById2 = motionLayout.findViewById(i6);
                                            motionLayout.getLocationOnScreen(iArr);
                                            width = iArr[0] + ((viewFindViewById2.getRight() + viewFindViewById2.getLeft()) / 2.0f);
                                            f7 = iArr[1];
                                            top = viewFindViewById2.getTop();
                                            bottom = viewFindViewById2.getBottom();
                                        } else {
                                            i7 = dVar.d;
                                            if (i7 != -1) {
                                                View viewFindViewById3 = motionLayout.findViewById(((gn6) motionLayout.C.get(motionLayout.findViewById(i7))).f.k);
                                                motionLayout.getLocationOnScreen(iArr);
                                                width = iArr[0] + ((viewFindViewById3.getRight() + viewFindViewById3.getLeft()) / 2.0f);
                                                f7 = iArr[1];
                                                top = viewFindViewById3.getTop();
                                                bottom = viewFindViewById3.getBottom();
                                            } else {
                                                float rawX4 = motionEvent.getRawX() - width;
                                                float rawY4 = motionEvent.getRawY() - height2;
                                                double degrees2 = Math.toDegrees(Math.atan2(rawY4, rawX4));
                                                i8 = dVar.d;
                                                if (i8 != -1) {
                                                    f8 = 1.0f;
                                                    f9 = 3.0f;
                                                    dVar.r.w(i8, progress4, dVar.f182h, dVar.g, fArr);
                                                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                                                } else {
                                                    f8 = 1.0f;
                                                    f9 = 3.0f;
                                                    fArr[1] = 360.0f;
                                                }
                                                degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY4, xVelocity3 + rawX4)) - degrees2)) * 62.5f;
                                                if (Float.isNaN(degrees)) {
                                                    f10 = progress4;
                                                } else {
                                                    f10 = (((degrees * f9) * dVar.v) / fArr[1]) + progress4;
                                                }
                                                if (f10 == 0.0f) {
                                                    if (0.0f < f10) {
                                                        motionLayout.setState(TransitionState.FINISHED);
                                                    } else {
                                                        motionLayout.setState(TransitionState.FINISHED);
                                                    }
                                                } else if (0.0f < f10) {
                                                    motionLayout.setState(TransitionState.FINISHED);
                                                } else {
                                                    motionLayout.setState(TransitionState.FINISHED);
                                                }
                                            }
                                        }
                                        height2 = ((bottom + top) / 2.0f) + f7;
                                        float rawX5 = motionEvent.getRawX() - width;
                                        float rawY5 = motionEvent.getRawY() - height2;
                                        double degrees3 = Math.toDegrees(Math.atan2(rawY5, rawX5));
                                        i8 = dVar.d;
                                        if (i8 != -1) {
                                            f8 = 1.0f;
                                            f9 = 3.0f;
                                            dVar.r.w(i8, progress4, dVar.f182h, dVar.g, fArr);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            f8 = 1.0f;
                                            f9 = 3.0f;
                                            fArr[1] = 360.0f;
                                        }
                                        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY5, xVelocity3 + rawX5)) - degrees3)) * 62.5f;
                                        if (Float.isNaN(degrees)) {
                                            f10 = (((degrees * f9) * dVar.v) / fArr[1]) + progress4;
                                        } else {
                                            f10 = progress4;
                                        }
                                        if (f10 == 0.0f) {
                                            if (0.0f < f10) {
                                                motionLayout.setState(TransitionState.FINISHED);
                                            } else {
                                                motionLayout.setState(TransitionState.FINISHED);
                                            }
                                        } else if (0.0f < f10) {
                                            motionLayout.setState(TransitionState.FINISHED);
                                        } else {
                                            motionLayout.setState(TransitionState.FINISHED);
                                        }
                                    } else if (action2 == 2) {
                                        motionEvent.getRawY();
                                        motionEvent.getRawX();
                                        width2 = motionLayout.getWidth() / 2.0f;
                                        height = motionLayout.getHeight() / 2.0f;
                                        i10 = dVar.f183i;
                                        if (i10 != -1) {
                                            View viewFindViewById4 = motionLayout.findViewById(i10);
                                            motionLayout.getLocationOnScreen(iArr);
                                            float right = iArr[0] + ((viewFindViewById4.getRight() + viewFindViewById4.getLeft()) / 2.0f);
                                            float bottom2 = iArr[1] + ((viewFindViewById4.getBottom() + viewFindViewById4.getTop()) / 2.0f);
                                            width2 = right;
                                            height = bottom2;
                                        } else {
                                            i11 = dVar.d;
                                            if (i11 != -1) {
                                                viewFindViewById = motionLayout.findViewById(((gn6) motionLayout.C.get(motionLayout.findViewById(i11))).f.k);
                                                if (viewFindViewById == null) {
                                                    Log.e("TouchResponse", "could not find view to animate to");
                                                } else {
                                                    motionLayout.getLocationOnScreen(iArr);
                                                    width2 = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                                    height = ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f) + iArr[1];
                                                }
                                            }
                                        }
                                        rawX2 = motionEvent.getRawX() - width2;
                                        rawY2 = motionEvent.getRawY() - height;
                                        dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width2);
                                        fAtan2 = (float) (((dAtan2 - Math.atan2(dVar.q - height, dVar.p - width2)) * 180.0d) / 3.141592653589793d);
                                        if (fAtan2 > 330.0f) {
                                            fAtan2 -= 360.0f;
                                        } else if (fAtan2 < -330.0f) {
                                            fAtan2 += 360.0f;
                                        }
                                        f11 = fAtan2;
                                        if (Math.abs(f11) <= 0.01d) {
                                            progress5 = motionLayout.getProgress();
                                            if (dVar.m) {
                                                z = true;
                                            } else {
                                                z = true;
                                                dVar.m = true;
                                                motionLayout.setProgress(progress5);
                                            }
                                            i12 = dVar.d;
                                            if (i12 != -1) {
                                                boolean z2 = z;
                                                i13 = 1000;
                                                f12 = 1.0f;
                                                dVar.r.w(i12, progress5, dVar.f182h, dVar.g, fArr);
                                                fArr[z2 ? 1 : 0] = (float) Math.toDegrees(fArr[z2 ? 1 : 0]);
                                                r19 = z2;
                                            } else {
                                                boolean z3 = z;
                                                i13 = 1000;
                                                f12 = 1.0f;
                                                fArr[z3 ? 1 : 0] = 360.0f;
                                                r19 = z3;
                                            }
                                            fMax2 = Math.max(Math.min(((f11 * dVar.v) / fArr[r19]) + progress5, f12), 0.0f);
                                            progress6 = motionLayout.getProgress();
                                            if (fMax2 != progress6) {
                                                if (progress6 != 0.0f) {
                                                    motionLayout.s();
                                                } else {
                                                    motionLayout.s();
                                                }
                                                motionLayout.setProgress(fMax2);
                                                velocityTracker13 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker13 != null) {
                                                    velocityTracker13.computeCurrentVelocity(i13);
                                                }
                                                velocityTracker14 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker14 != null) {
                                                    xVelocity4 = velocityTracker14.getXVelocity();
                                                } else {
                                                    xVelocity4 = 0.0f;
                                                }
                                                velocityTracker15 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker15 != null) {
                                                    yVelocity4 = velocityTracker15.getYVelocity();
                                                } else {
                                                    yVelocity4 = 0.0f;
                                                }
                                                double d = yVelocity4;
                                                double d2 = xVelocity4;
                                                motionLayout.v = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d, d2) - dAtan2) * Math.hypot(d, d2)) / Math.hypot(rawX2, rawY2)));
                                            } else {
                                                motionLayout.v = 0.0f;
                                            }
                                            dVar.p = motionEvent.getRawX();
                                            dVar.q = motionEvent.getRawY();
                                        } else {
                                            progress5 = motionLayout.getProgress();
                                            if (dVar.m) {
                                                z = true;
                                                dVar.m = true;
                                                motionLayout.setProgress(progress5);
                                            } else {
                                                z = true;
                                            }
                                            i12 = dVar.d;
                                            if (i12 != -1) {
                                                boolean z4 = z;
                                                i13 = 1000;
                                                f12 = 1.0f;
                                                dVar.r.w(i12, progress5, dVar.f182h, dVar.g, fArr);
                                                fArr[z4 ? 1 : 0] = (float) Math.toDegrees(fArr[z4 ? 1 : 0]);
                                                r19 = z4;
                                            } else {
                                                boolean z5 = z;
                                                i13 = 1000;
                                                f12 = 1.0f;
                                                fArr[z5 ? 1 : 0] = 360.0f;
                                                r19 = z5;
                                            }
                                            fMax2 = Math.max(Math.min(((f11 * dVar.v) / fArr[r19]) + progress5, f12), 0.0f);
                                            progress6 = motionLayout.getProgress();
                                            if (fMax2 != progress6) {
                                                if (progress6 != 0.0f) {
                                                    motionLayout.s();
                                                } else {
                                                    motionLayout.s();
                                                }
                                                motionLayout.setProgress(fMax2);
                                                velocityTracker13 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker13 != null) {
                                                    velocityTracker13.computeCurrentVelocity(i13);
                                                }
                                                velocityTracker14 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker14 != null) {
                                                    xVelocity4 = velocityTracker14.getXVelocity();
                                                } else {
                                                    xVelocity4 = 0.0f;
                                                }
                                                velocityTracker15 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker15 != null) {
                                                    yVelocity4 = velocityTracker15.getYVelocity();
                                                } else {
                                                    yVelocity4 = 0.0f;
                                                }
                                                double d3 = yVelocity4;
                                                double d4 = xVelocity4;
                                                motionLayout.v = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d3, d4) - dAtan2) * Math.hypot(d3, d4)) / Math.hypot(rawX2, rawY2)));
                                            } else {
                                                motionLayout.v = 0.0f;
                                            }
                                            dVar.p = motionEvent.getRawX();
                                            dVar.q = motionEvent.getRawY();
                                        }
                                    }
                                } else {
                                    velocityTracker2 = (VelocityTracker) ab6Var3.b;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    action = motionEvent.getAction();
                                    if (action == 0) {
                                        dVar.p = motionEvent.getRawX();
                                        dVar.q = motionEvent.getRawY();
                                        dVar.m = false;
                                    } else if (action == 1) {
                                        dVar.m = false;
                                        velocityTracker3 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker3 != null) {
                                            velocityTracker3.computeCurrentVelocity(1000);
                                        }
                                        velocityTracker4 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker4 != null) {
                                            xVelocity = velocityTracker4.getXVelocity();
                                        } else {
                                            xVelocity = 0.0f;
                                        }
                                        velocityTracker5 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker5 != null) {
                                            yVelocity = velocityTracker5.getYVelocity();
                                        } else {
                                            yVelocity = 0.0f;
                                        }
                                        progress = motionLayout.getProgress();
                                        i3 = dVar.d;
                                        motionLayout2 = dVar.r;
                                        if (i3 != -1) {
                                            motionLayout2.w(i3, progress, dVar.f182h, dVar.g, fArr);
                                            c = 1;
                                            c2 = 0;
                                        } else {
                                            float fMin = Math.min(motionLayout2.getWidth(), motionLayout.getHeight());
                                            c = 1;
                                            fArr[1] = dVar.l * fMin;
                                            c2 = 0;
                                            fArr[0] = fMin * dVar.k;
                                        }
                                        f = dVar.k;
                                        f2 = fArr[c2];
                                        f3 = fArr[c];
                                        if (f != 0.0f) {
                                            fAbs = xVelocity / f2;
                                        } else {
                                            fAbs = yVelocity / f3;
                                        }
                                        if (Float.isNaN(fAbs)) {
                                            f4 = progress;
                                        } else {
                                            f4 = (fAbs / 3.0f) + progress;
                                        }
                                        if (f4 == 0.0f) {
                                            if (0.0f < f4) {
                                                motionLayout.setState(TransitionState.FINISHED);
                                            } else {
                                                motionLayout.setState(TransitionState.FINISHED);
                                            }
                                        } else if (0.0f < f4) {
                                            motionLayout.setState(TransitionState.FINISHED);
                                        } else {
                                            motionLayout.setState(TransitionState.FINISHED);
                                        }
                                    } else if (action == 2) {
                                        rawY = motionEvent.getRawY() - dVar.q;
                                        rawX = motionEvent.getRawX() - dVar.p;
                                        if (Math.abs((dVar.l * rawY) + (dVar.k * rawX)) <= dVar.x) {
                                            progress2 = motionLayout.getProgress();
                                            if (!dVar.m) {
                                                dVar.m = true;
                                                motionLayout.setProgress(progress2);
                                            }
                                            i5 = dVar.d;
                                            motionLayout3 = dVar.r;
                                            if (i5 != -1) {
                                                motionLayout3.w(i5, progress2, dVar.f182h, dVar.g, fArr);
                                                c3 = 1;
                                                c4 = 0;
                                            } else {
                                                float fMin2 = Math.min(motionLayout3.getWidth(), motionLayout.getHeight());
                                                c3 = 1;
                                                fArr[1] = dVar.l * fMin2;
                                                c4 = 0;
                                                fArr[0] = fMin2 * dVar.k;
                                            }
                                            if (Math.abs(((dVar.l * fArr[c3]) + (dVar.k * fArr[c4])) * dVar.v) < 0.01d) {
                                                fArr[0] = 0.01f;
                                                fArr[c3] = 0.01f;
                                            }
                                            if (dVar.k != 0.0f) {
                                                f5 = rawX / fArr[0];
                                            } else {
                                                f5 = rawY / fArr[c3];
                                            }
                                            fMax = Math.max(Math.min(progress2 + f5, 1.0f), 0.0f);
                                            if (dVar.c == 6) {
                                                fMax = Math.max(fMax, 0.01f);
                                            }
                                            if (dVar.c == 7) {
                                                fMax = Math.min(fMax, 0.99f);
                                            }
                                            progress3 = motionLayout.getProgress();
                                            if (fMax != progress3) {
                                                if (progress3 != 0.0f) {
                                                    motionLayout.s();
                                                } else {
                                                    motionLayout.s();
                                                }
                                                motionLayout.setProgress(fMax);
                                                velocityTracker6 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker6 != null) {
                                                    velocityTracker6.computeCurrentVelocity(1000);
                                                }
                                                velocityTracker7 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker7 != null) {
                                                    xVelocity2 = velocityTracker7.getXVelocity();
                                                } else {
                                                    xVelocity2 = 0.0f;
                                                }
                                                velocityTracker8 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker8 != null) {
                                                    yVelocity2 = velocityTracker8.getYVelocity();
                                                } else {
                                                    yVelocity2 = 0.0f;
                                                }
                                                if (dVar.k != 0.0f) {
                                                    f6 = xVelocity2 / fArr[0];
                                                } else {
                                                    f6 = yVelocity2 / fArr[1];
                                                }
                                                motionLayout.v = f6;
                                            } else {
                                                motionLayout.v = 0.0f;
                                            }
                                            dVar.p = motionEvent.getRawX();
                                            dVar.q = motionEvent.getRawY();
                                        } else {
                                            progress2 = motionLayout.getProgress();
                                            if (!dVar.m) {
                                                dVar.m = true;
                                                motionLayout.setProgress(progress2);
                                            }
                                            i5 = dVar.d;
                                            motionLayout3 = dVar.r;
                                            if (i5 != -1) {
                                                motionLayout3.w(i5, progress2, dVar.f182h, dVar.g, fArr);
                                                c3 = 1;
                                                c4 = 0;
                                            } else {
                                                float fMin3 = Math.min(motionLayout3.getWidth(), motionLayout.getHeight());
                                                c3 = 1;
                                                fArr[1] = dVar.l * fMin3;
                                                c4 = 0;
                                                fArr[0] = fMin3 * dVar.k;
                                            }
                                            if (Math.abs(((dVar.l * fArr[c3]) + (dVar.k * fArr[c4])) * dVar.v) < 0.01d) {
                                                fArr[0] = 0.01f;
                                                fArr[c3] = 0.01f;
                                            }
                                            if (dVar.k != 0.0f) {
                                                f5 = rawX / fArr[0];
                                            } else {
                                                f5 = rawY / fArr[c3];
                                            }
                                            fMax = Math.max(Math.min(progress2 + f5, 1.0f), 0.0f);
                                            if (dVar.c == 6) {
                                                fMax = Math.max(fMax, 0.01f);
                                            }
                                            if (dVar.c == 7) {
                                                fMax = Math.min(fMax, 0.99f);
                                            }
                                            progress3 = motionLayout.getProgress();
                                            if (fMax != progress3) {
                                                if (progress3 != 0.0f) {
                                                    motionLayout.s();
                                                } else {
                                                    motionLayout.s();
                                                }
                                                motionLayout.setProgress(fMax);
                                                velocityTracker6 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker6 != null) {
                                                    velocityTracker6.computeCurrentVelocity(1000);
                                                }
                                                velocityTracker7 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker7 != null) {
                                                    xVelocity2 = velocityTracker7.getXVelocity();
                                                } else {
                                                    xVelocity2 = 0.0f;
                                                }
                                                velocityTracker8 = (VelocityTracker) ab6Var3.b;
                                                if (velocityTracker8 != null) {
                                                    yVelocity2 = velocityTracker8.getYVelocity();
                                                } else {
                                                    yVelocity2 = 0.0f;
                                                }
                                                if (dVar.k != 0.0f) {
                                                    f6 = xVelocity2 / fArr[0];
                                                } else {
                                                    f6 = yVelocity2 / fArr[1];
                                                }
                                                motionLayout.v = f6;
                                            } else {
                                                motionLayout.v = 0.0f;
                                            }
                                            dVar.p = motionEvent.getRawX();
                                            dVar.q = motionEvent.getRawY();
                                        }
                                    }
                                }
                            }
                        }
                        cVar2.r = motionEvent.getRawX();
                        cVar2.s = motionEvent.getRawY();
                        if (motionEvent.getAction() == 1) {
                            velocityTracker = (VelocityTracker) ab6Var.b;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                ab6Var2 = null;
                                ab6Var.b = null;
                            } else {
                                ab6Var2 = null;
                            }
                            cVar2.o = ab6Var2;
                            i2 = this.x;
                            if (i2 != -1) {
                                cVar2.a(i2, this);
                            }
                        }
                    }
                }
            } else if (!cVar2.m) {
                vn6Var = cVar2.c;
                if (vn6Var != null) {
                    fArr = dVar.n;
                    if (!cVar2.n) {
                        ab6Var3 = cVar2.o;
                        motionLayout = dVar.r;
                        if (dVar.j) {
                            iArr = dVar.o;
                            velocityTracker9 = (VelocityTracker) ab6Var3.b;
                            if (velocityTracker9 != null) {
                                velocityTracker9.addMovement(motionEvent);
                            }
                            action2 = motionEvent.getAction();
                            if (action2 == 0) {
                                dVar.p = motionEvent.getRawX();
                                dVar.q = motionEvent.getRawY();
                                dVar.m = false;
                            } else if (action2 == 1) {
                                dVar.m = false;
                                velocityTracker10 = (VelocityTracker) ab6Var3.b;
                                if (velocityTracker10 != null) {
                                    velocityTracker10.computeCurrentVelocity(16);
                                }
                                velocityTracker11 = (VelocityTracker) ab6Var3.b;
                                if (velocityTracker11 != null) {
                                    xVelocity3 = velocityTracker11.getXVelocity();
                                } else {
                                    xVelocity3 = 0.0f;
                                }
                                velocityTracker12 = (VelocityTracker) ab6Var3.b;
                                if (velocityTracker12 != null) {
                                    yVelocity3 = velocityTracker12.getYVelocity();
                                } else {
                                    yVelocity3 = 0.0f;
                                }
                                progress4 = motionLayout.getProgress();
                                width = motionLayout.getWidth() / 2.0f;
                                float height3 = motionLayout.getHeight() / 2.0f;
                                i6 = dVar.f183i;
                                if (i6 != -1) {
                                    View viewFindViewById5 = motionLayout.findViewById(i6);
                                    motionLayout.getLocationOnScreen(iArr);
                                    width = iArr[0] + ((viewFindViewById5.getRight() + viewFindViewById5.getLeft()) / 2.0f);
                                    f7 = iArr[1];
                                    top = viewFindViewById5.getTop();
                                    bottom = viewFindViewById5.getBottom();
                                } else {
                                    i7 = dVar.d;
                                    if (i7 != -1) {
                                        View viewFindViewById6 = motionLayout.findViewById(((gn6) motionLayout.C.get(motionLayout.findViewById(i7))).f.k);
                                        motionLayout.getLocationOnScreen(iArr);
                                        width = iArr[0] + ((viewFindViewById6.getRight() + viewFindViewById6.getLeft()) / 2.0f);
                                        f7 = iArr[1];
                                        top = viewFindViewById6.getTop();
                                        bottom = viewFindViewById6.getBottom();
                                    } else {
                                        float rawX6 = motionEvent.getRawX() - width;
                                        float rawY6 = motionEvent.getRawY() - height3;
                                        double degrees4 = Math.toDegrees(Math.atan2(rawY6, rawX6));
                                        i8 = dVar.d;
                                        if (i8 != -1) {
                                            f8 = 1.0f;
                                            f9 = 3.0f;
                                            dVar.r.w(i8, progress4, dVar.f182h, dVar.g, fArr);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            f8 = 1.0f;
                                            f9 = 3.0f;
                                            fArr[1] = 360.0f;
                                        }
                                        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY6, xVelocity3 + rawX6)) - degrees4)) * 62.5f;
                                        if (Float.isNaN(degrees)) {
                                            f10 = (((degrees * f9) * dVar.v) / fArr[1]) + progress4;
                                        } else {
                                            f10 = progress4;
                                        }
                                        if (f10 == 0.0f) {
                                            if (0.0f < f10) {
                                                motionLayout.setState(TransitionState.FINISHED);
                                            } else {
                                                motionLayout.setState(TransitionState.FINISHED);
                                            }
                                        } else if (0.0f < f10) {
                                            motionLayout.setState(TransitionState.FINISHED);
                                        } else {
                                            motionLayout.setState(TransitionState.FINISHED);
                                        }
                                    }
                                }
                                height3 = ((bottom + top) / 2.0f) + f7;
                                float rawX7 = motionEvent.getRawX() - width;
                                float rawY7 = motionEvent.getRawY() - height3;
                                double degrees5 = Math.toDegrees(Math.atan2(rawY7, rawX7));
                                i8 = dVar.d;
                                if (i8 != -1) {
                                    f8 = 1.0f;
                                    f9 = 3.0f;
                                    dVar.r.w(i8, progress4, dVar.f182h, dVar.g, fArr);
                                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                                } else {
                                    f8 = 1.0f;
                                    f9 = 3.0f;
                                    fArr[1] = 360.0f;
                                }
                                degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY7, xVelocity3 + rawX7)) - degrees5)) * 62.5f;
                                if (Float.isNaN(degrees)) {
                                    f10 = (((degrees * f9) * dVar.v) / fArr[1]) + progress4;
                                } else {
                                    f10 = progress4;
                                }
                                if (f10 == 0.0f) {
                                    if (0.0f < f10) {
                                        motionLayout.setState(TransitionState.FINISHED);
                                    } else {
                                        motionLayout.setState(TransitionState.FINISHED);
                                    }
                                } else if (0.0f < f10) {
                                    motionLayout.setState(TransitionState.FINISHED);
                                } else {
                                    motionLayout.setState(TransitionState.FINISHED);
                                }
                            } else if (action2 == 2) {
                                motionEvent.getRawY();
                                motionEvent.getRawX();
                                width2 = motionLayout.getWidth() / 2.0f;
                                height = motionLayout.getHeight() / 2.0f;
                                i10 = dVar.f183i;
                                if (i10 != -1) {
                                    View viewFindViewById7 = motionLayout.findViewById(i10);
                                    motionLayout.getLocationOnScreen(iArr);
                                    float right2 = iArr[0] + ((viewFindViewById7.getRight() + viewFindViewById7.getLeft()) / 2.0f);
                                    float bottom3 = iArr[1] + ((viewFindViewById7.getBottom() + viewFindViewById7.getTop()) / 2.0f);
                                    width2 = right2;
                                    height = bottom3;
                                } else {
                                    i11 = dVar.d;
                                    if (i11 != -1) {
                                        viewFindViewById = motionLayout.findViewById(((gn6) motionLayout.C.get(motionLayout.findViewById(i11))).f.k);
                                        if (viewFindViewById == null) {
                                            Log.e("TouchResponse", "could not find view to animate to");
                                        } else {
                                            motionLayout.getLocationOnScreen(iArr);
                                            width2 = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                            height = ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f) + iArr[1];
                                        }
                                    }
                                }
                                rawX2 = motionEvent.getRawX() - width2;
                                rawY2 = motionEvent.getRawY() - height;
                                dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width2);
                                fAtan2 = (float) (((dAtan2 - Math.atan2(dVar.q - height, dVar.p - width2)) * 180.0d) / 3.141592653589793d);
                                if (fAtan2 > 330.0f) {
                                    fAtan2 -= 360.0f;
                                } else if (fAtan2 < -330.0f) {
                                    fAtan2 += 360.0f;
                                }
                                f11 = fAtan2;
                                if (Math.abs(f11) <= 0.01d) {
                                    progress5 = motionLayout.getProgress();
                                    if (dVar.m) {
                                        z = true;
                                        dVar.m = true;
                                        motionLayout.setProgress(progress5);
                                    } else {
                                        z = true;
                                    }
                                    i12 = dVar.d;
                                    if (i12 != -1) {
                                        boolean z6 = z;
                                        i13 = 1000;
                                        f12 = 1.0f;
                                        dVar.r.w(i12, progress5, dVar.f182h, dVar.g, fArr);
                                        fArr[z6 ? 1 : 0] = (float) Math.toDegrees(fArr[z6 ? 1 : 0]);
                                        r19 = z6;
                                    } else {
                                        boolean z7 = z;
                                        i13 = 1000;
                                        f12 = 1.0f;
                                        fArr[z7 ? 1 : 0] = 360.0f;
                                        r19 = z7;
                                    }
                                    fMax2 = Math.max(Math.min(((f11 * dVar.v) / fArr[r19]) + progress5, f12), 0.0f);
                                    progress6 = motionLayout.getProgress();
                                    if (fMax2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            motionLayout.s();
                                        } else {
                                            motionLayout.s();
                                        }
                                        motionLayout.setProgress(fMax2);
                                        velocityTracker13 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker13 != null) {
                                            velocityTracker13.computeCurrentVelocity(i13);
                                        }
                                        velocityTracker14 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker14 != null) {
                                            xVelocity4 = velocityTracker14.getXVelocity();
                                        } else {
                                            xVelocity4 = 0.0f;
                                        }
                                        velocityTracker15 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker15 != null) {
                                            yVelocity4 = velocityTracker15.getYVelocity();
                                        } else {
                                            yVelocity4 = 0.0f;
                                        }
                                        double d5 = yVelocity4;
                                        double d6 = xVelocity4;
                                        motionLayout.v = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d5, d6) - dAtan2) * Math.hypot(d5, d6)) / Math.hypot(rawX2, rawY2)));
                                    } else {
                                        motionLayout.v = 0.0f;
                                    }
                                    dVar.p = motionEvent.getRawX();
                                    dVar.q = motionEvent.getRawY();
                                } else {
                                    progress5 = motionLayout.getProgress();
                                    if (dVar.m) {
                                        z = true;
                                        dVar.m = true;
                                        motionLayout.setProgress(progress5);
                                    } else {
                                        z = true;
                                    }
                                    i12 = dVar.d;
                                    if (i12 != -1) {
                                        boolean z8 = z;
                                        i13 = 1000;
                                        f12 = 1.0f;
                                        dVar.r.w(i12, progress5, dVar.f182h, dVar.g, fArr);
                                        fArr[z8 ? 1 : 0] = (float) Math.toDegrees(fArr[z8 ? 1 : 0]);
                                        r19 = z8;
                                    } else {
                                        boolean z9 = z;
                                        i13 = 1000;
                                        f12 = 1.0f;
                                        fArr[z9 ? 1 : 0] = 360.0f;
                                        r19 = z9;
                                    }
                                    fMax2 = Math.max(Math.min(((f11 * dVar.v) / fArr[r19]) + progress5, f12), 0.0f);
                                    progress6 = motionLayout.getProgress();
                                    if (fMax2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            motionLayout.s();
                                        } else {
                                            motionLayout.s();
                                        }
                                        motionLayout.setProgress(fMax2);
                                        velocityTracker13 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker13 != null) {
                                            velocityTracker13.computeCurrentVelocity(i13);
                                        }
                                        velocityTracker14 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker14 != null) {
                                            xVelocity4 = velocityTracker14.getXVelocity();
                                        } else {
                                            xVelocity4 = 0.0f;
                                        }
                                        velocityTracker15 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker15 != null) {
                                            yVelocity4 = velocityTracker15.getYVelocity();
                                        } else {
                                            yVelocity4 = 0.0f;
                                        }
                                        double d7 = yVelocity4;
                                        double d8 = xVelocity4;
                                        motionLayout.v = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d7, d8) - dAtan2) * Math.hypot(d7, d8)) / Math.hypot(rawX2, rawY2)));
                                    } else {
                                        motionLayout.v = 0.0f;
                                    }
                                    dVar.p = motionEvent.getRawX();
                                    dVar.q = motionEvent.getRawY();
                                }
                            }
                        } else {
                            velocityTracker2 = (VelocityTracker) ab6Var3.b;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                            action = motionEvent.getAction();
                            if (action == 0) {
                                dVar.p = motionEvent.getRawX();
                                dVar.q = motionEvent.getRawY();
                                dVar.m = false;
                            } else if (action == 1) {
                                dVar.m = false;
                                velocityTracker3 = (VelocityTracker) ab6Var3.b;
                                if (velocityTracker3 != null) {
                                    velocityTracker3.computeCurrentVelocity(1000);
                                }
                                velocityTracker4 = (VelocityTracker) ab6Var3.b;
                                if (velocityTracker4 != null) {
                                    xVelocity = velocityTracker4.getXVelocity();
                                } else {
                                    xVelocity = 0.0f;
                                }
                                velocityTracker5 = (VelocityTracker) ab6Var3.b;
                                if (velocityTracker5 != null) {
                                    yVelocity = velocityTracker5.getYVelocity();
                                } else {
                                    yVelocity = 0.0f;
                                }
                                progress = motionLayout.getProgress();
                                i3 = dVar.d;
                                motionLayout2 = dVar.r;
                                if (i3 != -1) {
                                    motionLayout2.w(i3, progress, dVar.f182h, dVar.g, fArr);
                                    c = 1;
                                    c2 = 0;
                                } else {
                                    float fMin4 = Math.min(motionLayout2.getWidth(), motionLayout.getHeight());
                                    c = 1;
                                    fArr[1] = dVar.l * fMin4;
                                    c2 = 0;
                                    fArr[0] = fMin4 * dVar.k;
                                }
                                f = dVar.k;
                                f2 = fArr[c2];
                                f3 = fArr[c];
                                if (f != 0.0f) {
                                    fAbs = xVelocity / f2;
                                } else {
                                    fAbs = yVelocity / f3;
                                }
                                if (Float.isNaN(fAbs)) {
                                    f4 = (fAbs / 3.0f) + progress;
                                } else {
                                    f4 = progress;
                                }
                                if (f4 == 0.0f) {
                                    if (0.0f < f4) {
                                        motionLayout.setState(TransitionState.FINISHED);
                                    } else {
                                        motionLayout.setState(TransitionState.FINISHED);
                                    }
                                } else if (0.0f < f4) {
                                    motionLayout.setState(TransitionState.FINISHED);
                                } else {
                                    motionLayout.setState(TransitionState.FINISHED);
                                }
                            } else if (action == 2) {
                                rawY = motionEvent.getRawY() - dVar.q;
                                rawX = motionEvent.getRawX() - dVar.p;
                                if (Math.abs((dVar.l * rawY) + (dVar.k * rawX)) <= dVar.x) {
                                    progress2 = motionLayout.getProgress();
                                    if (!dVar.m) {
                                        dVar.m = true;
                                        motionLayout.setProgress(progress2);
                                    }
                                    i5 = dVar.d;
                                    motionLayout3 = dVar.r;
                                    if (i5 != -1) {
                                        motionLayout3.w(i5, progress2, dVar.f182h, dVar.g, fArr);
                                        c3 = 1;
                                        c4 = 0;
                                    } else {
                                        float fMin5 = Math.min(motionLayout3.getWidth(), motionLayout.getHeight());
                                        c3 = 1;
                                        fArr[1] = dVar.l * fMin5;
                                        c4 = 0;
                                        fArr[0] = fMin5 * dVar.k;
                                    }
                                    if (Math.abs(((dVar.l * fArr[c3]) + (dVar.k * fArr[c4])) * dVar.v) < 0.01d) {
                                        fArr[0] = 0.01f;
                                        fArr[c3] = 0.01f;
                                    }
                                    if (dVar.k != 0.0f) {
                                        f5 = rawX / fArr[0];
                                    } else {
                                        f5 = rawY / fArr[c3];
                                    }
                                    fMax = Math.max(Math.min(progress2 + f5, 1.0f), 0.0f);
                                    if (dVar.c == 6) {
                                        fMax = Math.max(fMax, 0.01f);
                                    }
                                    if (dVar.c == 7) {
                                        fMax = Math.min(fMax, 0.99f);
                                    }
                                    progress3 = motionLayout.getProgress();
                                    if (fMax != progress3) {
                                        if (progress3 != 0.0f) {
                                            motionLayout.s();
                                        } else {
                                            motionLayout.s();
                                        }
                                        motionLayout.setProgress(fMax);
                                        velocityTracker6 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker6 != null) {
                                            velocityTracker6.computeCurrentVelocity(1000);
                                        }
                                        velocityTracker7 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker7 != null) {
                                            xVelocity2 = velocityTracker7.getXVelocity();
                                        } else {
                                            xVelocity2 = 0.0f;
                                        }
                                        velocityTracker8 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker8 != null) {
                                            yVelocity2 = velocityTracker8.getYVelocity();
                                        } else {
                                            yVelocity2 = 0.0f;
                                        }
                                        if (dVar.k != 0.0f) {
                                            f6 = xVelocity2 / fArr[0];
                                        } else {
                                            f6 = yVelocity2 / fArr[1];
                                        }
                                        motionLayout.v = f6;
                                    } else {
                                        motionLayout.v = 0.0f;
                                    }
                                    dVar.p = motionEvent.getRawX();
                                    dVar.q = motionEvent.getRawY();
                                } else {
                                    progress2 = motionLayout.getProgress();
                                    if (!dVar.m) {
                                        dVar.m = true;
                                        motionLayout.setProgress(progress2);
                                    }
                                    i5 = dVar.d;
                                    motionLayout3 = dVar.r;
                                    if (i5 != -1) {
                                        motionLayout3.w(i5, progress2, dVar.f182h, dVar.g, fArr);
                                        c3 = 1;
                                        c4 = 0;
                                    } else {
                                        float fMin6 = Math.min(motionLayout3.getWidth(), motionLayout.getHeight());
                                        c3 = 1;
                                        fArr[1] = dVar.l * fMin6;
                                        c4 = 0;
                                        fArr[0] = fMin6 * dVar.k;
                                    }
                                    if (Math.abs(((dVar.l * fArr[c3]) + (dVar.k * fArr[c4])) * dVar.v) < 0.01d) {
                                        fArr[0] = 0.01f;
                                        fArr[c3] = 0.01f;
                                    }
                                    if (dVar.k != 0.0f) {
                                        f5 = rawX / fArr[0];
                                    } else {
                                        f5 = rawY / fArr[c3];
                                    }
                                    fMax = Math.max(Math.min(progress2 + f5, 1.0f), 0.0f);
                                    if (dVar.c == 6) {
                                        fMax = Math.max(fMax, 0.01f);
                                    }
                                    if (dVar.c == 7) {
                                        fMax = Math.min(fMax, 0.99f);
                                    }
                                    progress3 = motionLayout.getProgress();
                                    if (fMax != progress3) {
                                        if (progress3 != 0.0f) {
                                            motionLayout.s();
                                        } else {
                                            motionLayout.s();
                                        }
                                        motionLayout.setProgress(fMax);
                                        velocityTracker6 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker6 != null) {
                                            velocityTracker6.computeCurrentVelocity(1000);
                                        }
                                        velocityTracker7 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker7 != null) {
                                            xVelocity2 = velocityTracker7.getXVelocity();
                                        } else {
                                            xVelocity2 = 0.0f;
                                        }
                                        velocityTracker8 = (VelocityTracker) ab6Var3.b;
                                        if (velocityTracker8 != null) {
                                            yVelocity2 = velocityTracker8.getYVelocity();
                                        } else {
                                            yVelocity2 = 0.0f;
                                        }
                                        if (dVar.k != 0.0f) {
                                            f6 = xVelocity2 / fArr[0];
                                        } else {
                                            f6 = yVelocity2 / fArr[1];
                                        }
                                        motionLayout.v = f6;
                                    } else {
                                        motionLayout.v = 0.0f;
                                    }
                                    dVar.p = motionEvent.getRawX();
                                    dVar.q = motionEvent.getRawY();
                                }
                            }
                        }
                    }
                }
                cVar2.r = motionEvent.getRawX();
                cVar2.s = motionEvent.getRawY();
                if (motionEvent.getAction() == 1) {
                    velocityTracker = (VelocityTracker) ab6Var.b;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        ab6Var2 = null;
                        ab6Var.b = null;
                    } else {
                        ab6Var2 = null;
                    }
                    cVar2.o = ab6Var2;
                    i2 = this.x;
                    if (i2 != -1) {
                        cVar2.a(i2, this);
                    }
                }
            }
        } else if (!cVar2.m) {
            vn6Var = cVar2.c;
            if (vn6Var != null && (dVar = vn6Var.l) != null) {
                fArr = dVar.n;
                if (!cVar2.n) {
                    ab6Var3 = cVar2.o;
                    motionLayout = dVar.r;
                    if (dVar.j) {
                        iArr = dVar.o;
                        velocityTracker9 = (VelocityTracker) ab6Var3.b;
                        if (velocityTracker9 != null) {
                            velocityTracker9.addMovement(motionEvent);
                        }
                        action2 = motionEvent.getAction();
                        if (action2 == 0) {
                            dVar.p = motionEvent.getRawX();
                            dVar.q = motionEvent.getRawY();
                            dVar.m = false;
                        } else if (action2 == 1) {
                            dVar.m = false;
                            velocityTracker10 = (VelocityTracker) ab6Var3.b;
                            if (velocityTracker10 != null) {
                                velocityTracker10.computeCurrentVelocity(16);
                            }
                            velocityTracker11 = (VelocityTracker) ab6Var3.b;
                            if (velocityTracker11 != null) {
                                xVelocity3 = velocityTracker11.getXVelocity();
                            } else {
                                xVelocity3 = 0.0f;
                            }
                            velocityTracker12 = (VelocityTracker) ab6Var3.b;
                            if (velocityTracker12 != null) {
                                yVelocity3 = velocityTracker12.getYVelocity();
                            } else {
                                yVelocity3 = 0.0f;
                            }
                            progress4 = motionLayout.getProgress();
                            width = motionLayout.getWidth() / 2.0f;
                            float height4 = motionLayout.getHeight() / 2.0f;
                            i6 = dVar.f183i;
                            if (i6 != -1) {
                                View viewFindViewById8 = motionLayout.findViewById(i6);
                                motionLayout.getLocationOnScreen(iArr);
                                width = iArr[0] + ((viewFindViewById8.getRight() + viewFindViewById8.getLeft()) / 2.0f);
                                f7 = iArr[1];
                                top = viewFindViewById8.getTop();
                                bottom = viewFindViewById8.getBottom();
                            } else {
                                i7 = dVar.d;
                                if (i7 != -1) {
                                    View viewFindViewById9 = motionLayout.findViewById(((gn6) motionLayout.C.get(motionLayout.findViewById(i7))).f.k);
                                    motionLayout.getLocationOnScreen(iArr);
                                    width = iArr[0] + ((viewFindViewById9.getRight() + viewFindViewById9.getLeft()) / 2.0f);
                                    f7 = iArr[1];
                                    top = viewFindViewById9.getTop();
                                    bottom = viewFindViewById9.getBottom();
                                } else {
                                    float rawX8 = motionEvent.getRawX() - width;
                                    float rawY8 = motionEvent.getRawY() - height4;
                                    double degrees6 = Math.toDegrees(Math.atan2(rawY8, rawX8));
                                    i8 = dVar.d;
                                    if (i8 != -1) {
                                        f8 = 1.0f;
                                        f9 = 3.0f;
                                        dVar.r.w(i8, progress4, dVar.f182h, dVar.g, fArr);
                                        fArr[1] = (float) Math.toDegrees(fArr[1]);
                                    } else {
                                        f8 = 1.0f;
                                        f9 = 3.0f;
                                        fArr[1] = 360.0f;
                                    }
                                    degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY8, xVelocity3 + rawX8)) - degrees6)) * 62.5f;
                                    if (Float.isNaN(degrees)) {
                                        f10 = (((degrees * f9) * dVar.v) / fArr[1]) + progress4;
                                    } else {
                                        f10 = progress4;
                                    }
                                    if (f10 == 0.0f && f10 != f8 && (i9 = dVar.c) != 3) {
                                        float fAbs2 = (degrees * dVar.v) / fArr[1];
                                        float f21 = ((double) f10) < 0.5d ? 0.0f : f8;
                                        if (i9 == 6) {
                                            if (progress4 + fAbs2 < 0.0f) {
                                                fAbs2 = Math.abs(fAbs2);
                                            }
                                            f21 = f8;
                                        }
                                        if (dVar.c == 7) {
                                            if (progress4 + fAbs2 > f8) {
                                                fAbs2 = -Math.abs(fAbs2);
                                            }
                                            f21 = 0.0f;
                                        }
                                        motionLayout.G(dVar.c, f21, fAbs2 * f9);
                                        if (0.0f >= progress4 || f8 <= progress4) {
                                            motionLayout.setState(TransitionState.FINISHED);
                                        }
                                    } else if (0.0f < f10 || f8 <= f10) {
                                        motionLayout.setState(TransitionState.FINISHED);
                                    }
                                }
                            }
                            height4 = ((bottom + top) / 2.0f) + f7;
                            float rawX9 = motionEvent.getRawX() - width;
                            float rawY9 = motionEvent.getRawY() - height4;
                            double degrees7 = Math.toDegrees(Math.atan2(rawY9, rawX9));
                            i8 = dVar.d;
                            if (i8 != -1) {
                                f8 = 1.0f;
                                f9 = 3.0f;
                                dVar.r.w(i8, progress4, dVar.f182h, dVar.g, fArr);
                                fArr[1] = (float) Math.toDegrees(fArr[1]);
                            } else {
                                f8 = 1.0f;
                                f9 = 3.0f;
                                fArr[1] = 360.0f;
                            }
                            degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY9, xVelocity3 + rawX9)) - degrees7)) * 62.5f;
                            if (Float.isNaN(degrees)) {
                                f10 = (((degrees * f9) * dVar.v) / fArr[1]) + progress4;
                            } else {
                                f10 = progress4;
                            }
                            if (f10 == 0.0f) {
                                if (0.0f < f10) {
                                    motionLayout.setState(TransitionState.FINISHED);
                                } else {
                                    motionLayout.setState(TransitionState.FINISHED);
                                }
                            } else if (0.0f < f10) {
                                motionLayout.setState(TransitionState.FINISHED);
                            } else {
                                motionLayout.setState(TransitionState.FINISHED);
                            }
                        } else if (action2 == 2) {
                            motionEvent.getRawY();
                            motionEvent.getRawX();
                            width2 = motionLayout.getWidth() / 2.0f;
                            height = motionLayout.getHeight() / 2.0f;
                            i10 = dVar.f183i;
                            if (i10 != -1) {
                                View viewFindViewById10 = motionLayout.findViewById(i10);
                                motionLayout.getLocationOnScreen(iArr);
                                float right3 = iArr[0] + ((viewFindViewById10.getRight() + viewFindViewById10.getLeft()) / 2.0f);
                                float bottom4 = iArr[1] + ((viewFindViewById10.getBottom() + viewFindViewById10.getTop()) / 2.0f);
                                width2 = right3;
                                height = bottom4;
                            } else {
                                i11 = dVar.d;
                                if (i11 != -1) {
                                    viewFindViewById = motionLayout.findViewById(((gn6) motionLayout.C.get(motionLayout.findViewById(i11))).f.k);
                                    if (viewFindViewById == null) {
                                        Log.e("TouchResponse", "could not find view to animate to");
                                    } else {
                                        motionLayout.getLocationOnScreen(iArr);
                                        width2 = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                        height = ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f) + iArr[1];
                                    }
                                }
                            }
                            rawX2 = motionEvent.getRawX() - width2;
                            rawY2 = motionEvent.getRawY() - height;
                            dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width2);
                            fAtan2 = (float) (((dAtan2 - Math.atan2(dVar.q - height, dVar.p - width2)) * 180.0d) / 3.141592653589793d);
                            if (fAtan2 > 330.0f) {
                                fAtan2 -= 360.0f;
                            } else if (fAtan2 < -330.0f) {
                                fAtan2 += 360.0f;
                            }
                            f11 = fAtan2;
                            if (Math.abs(f11) <= 0.01d || dVar.m) {
                                progress5 = motionLayout.getProgress();
                                if (dVar.m) {
                                    z = true;
                                    dVar.m = true;
                                    motionLayout.setProgress(progress5);
                                } else {
                                    z = true;
                                }
                                i12 = dVar.d;
                                if (i12 != -1) {
                                    boolean z10 = z;
                                    i13 = 1000;
                                    f12 = 1.0f;
                                    dVar.r.w(i12, progress5, dVar.f182h, dVar.g, fArr);
                                    fArr[z10 ? 1 : 0] = (float) Math.toDegrees(fArr[z10 ? 1 : 0]);
                                    r19 = z10;
                                } else {
                                    boolean z11 = z;
                                    i13 = 1000;
                                    f12 = 1.0f;
                                    fArr[z11 ? 1 : 0] = 360.0f;
                                    r19 = z11;
                                }
                                fMax2 = Math.max(Math.min(((f11 * dVar.v) / fArr[r19]) + progress5, f12), 0.0f);
                                progress6 = motionLayout.getProgress();
                                if (fMax2 != progress6) {
                                    if (progress6 != 0.0f || progress6 == f12) {
                                        motionLayout.s();
                                    }
                                    motionLayout.setProgress(fMax2);
                                    velocityTracker13 = (VelocityTracker) ab6Var3.b;
                                    if (velocityTracker13 != null) {
                                        velocityTracker13.computeCurrentVelocity(i13);
                                    }
                                    velocityTracker14 = (VelocityTracker) ab6Var3.b;
                                    if (velocityTracker14 != null) {
                                        xVelocity4 = velocityTracker14.getXVelocity();
                                    } else {
                                        xVelocity4 = 0.0f;
                                    }
                                    velocityTracker15 = (VelocityTracker) ab6Var3.b;
                                    if (velocityTracker15 != null) {
                                        yVelocity4 = velocityTracker15.getYVelocity();
                                    } else {
                                        yVelocity4 = 0.0f;
                                    }
                                    double d9 = yVelocity4;
                                    double d10 = xVelocity4;
                                    motionLayout.v = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d9, d10) - dAtan2) * Math.hypot(d9, d10)) / Math.hypot(rawX2, rawY2)));
                                } else {
                                    motionLayout.v = 0.0f;
                                }
                                dVar.p = motionEvent.getRawX();
                                dVar.q = motionEvent.getRawY();
                            }
                        }
                    } else {
                        velocityTracker2 = (VelocityTracker) ab6Var3.b;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        action = motionEvent.getAction();
                        if (action == 0) {
                            dVar.p = motionEvent.getRawX();
                            dVar.q = motionEvent.getRawY();
                            dVar.m = false;
                        } else if (action == 1) {
                            dVar.m = false;
                            velocityTracker3 = (VelocityTracker) ab6Var3.b;
                            if (velocityTracker3 != null) {
                                velocityTracker3.computeCurrentVelocity(1000);
                            }
                            velocityTracker4 = (VelocityTracker) ab6Var3.b;
                            if (velocityTracker4 != null) {
                                xVelocity = velocityTracker4.getXVelocity();
                            } else {
                                xVelocity = 0.0f;
                            }
                            velocityTracker5 = (VelocityTracker) ab6Var3.b;
                            if (velocityTracker5 != null) {
                                yVelocity = velocityTracker5.getYVelocity();
                            } else {
                                yVelocity = 0.0f;
                            }
                            progress = motionLayout.getProgress();
                            i3 = dVar.d;
                            motionLayout2 = dVar.r;
                            if (i3 != -1) {
                                motionLayout2.w(i3, progress, dVar.f182h, dVar.g, fArr);
                                c = 1;
                                c2 = 0;
                            } else {
                                float fMin7 = Math.min(motionLayout2.getWidth(), motionLayout.getHeight());
                                c = 1;
                                fArr[1] = dVar.l * fMin7;
                                c2 = 0;
                                fArr[0] = fMin7 * dVar.k;
                            }
                            f = dVar.k;
                            f2 = fArr[c2];
                            f3 = fArr[c];
                            if (f != 0.0f) {
                                fAbs = xVelocity / f2;
                            } else {
                                fAbs = yVelocity / f3;
                            }
                            if (Float.isNaN(fAbs)) {
                                f4 = (fAbs / 3.0f) + progress;
                            } else {
                                f4 = progress;
                            }
                            if (f4 == 0.0f && f4 != 1.0f && (i4 = dVar.c) != 3) {
                                float f22 = ((double) f4) < 0.5d ? 0.0f : 1.0f;
                                if (i4 == 6) {
                                    if (progress + fAbs < 0.0f) {
                                        fAbs = Math.abs(fAbs);
                                    }
                                    f22 = 1.0f;
                                }
                                if (dVar.c == 7) {
                                    if (progress + fAbs > 1.0f) {
                                        fAbs = -Math.abs(fAbs);
                                    }
                                    f22 = 0.0f;
                                }
                                motionLayout.G(dVar.c, f22, fAbs);
                                if (0.0f >= progress || 1.0f <= progress) {
                                    motionLayout.setState(TransitionState.FINISHED);
                                }
                            } else if (0.0f < f4 || 1.0f <= f4) {
                                motionLayout.setState(TransitionState.FINISHED);
                            }
                        } else if (action == 2) {
                            rawY = motionEvent.getRawY() - dVar.q;
                            rawX = motionEvent.getRawX() - dVar.p;
                            if (Math.abs((dVar.l * rawY) + (dVar.k * rawX)) <= dVar.x || dVar.m) {
                                progress2 = motionLayout.getProgress();
                                if (!dVar.m) {
                                    dVar.m = true;
                                    motionLayout.setProgress(progress2);
                                }
                                i5 = dVar.d;
                                motionLayout3 = dVar.r;
                                if (i5 != -1) {
                                    motionLayout3.w(i5, progress2, dVar.f182h, dVar.g, fArr);
                                    c3 = 1;
                                    c4 = 0;
                                } else {
                                    float fMin8 = Math.min(motionLayout3.getWidth(), motionLayout.getHeight());
                                    c3 = 1;
                                    fArr[1] = dVar.l * fMin8;
                                    c4 = 0;
                                    fArr[0] = fMin8 * dVar.k;
                                }
                                if (Math.abs(((dVar.l * fArr[c3]) + (dVar.k * fArr[c4])) * dVar.v) < 0.01d) {
                                    fArr[0] = 0.01f;
                                    fArr[c3] = 0.01f;
                                }
                                if (dVar.k != 0.0f) {
                                    f5 = rawX / fArr[0];
                                } else {
                                    f5 = rawY / fArr[c3];
                                }
                                fMax = Math.max(Math.min(progress2 + f5, 1.0f), 0.0f);
                                if (dVar.c == 6) {
                                    fMax = Math.max(fMax, 0.01f);
                                }
                                if (dVar.c == 7) {
                                    fMax = Math.min(fMax, 0.99f);
                                }
                                progress3 = motionLayout.getProgress();
                                if (fMax != progress3) {
                                    if (progress3 != 0.0f || progress3 == 1.0f) {
                                        motionLayout.s();
                                    }
                                    motionLayout.setProgress(fMax);
                                    velocityTracker6 = (VelocityTracker) ab6Var3.b;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.computeCurrentVelocity(1000);
                                    }
                                    velocityTracker7 = (VelocityTracker) ab6Var3.b;
                                    if (velocityTracker7 != null) {
                                        xVelocity2 = velocityTracker7.getXVelocity();
                                    } else {
                                        xVelocity2 = 0.0f;
                                    }
                                    velocityTracker8 = (VelocityTracker) ab6Var3.b;
                                    if (velocityTracker8 != null) {
                                        yVelocity2 = velocityTracker8.getYVelocity();
                                    } else {
                                        yVelocity2 = 0.0f;
                                    }
                                    if (dVar.k != 0.0f) {
                                        f6 = xVelocity2 / fArr[0];
                                    } else {
                                        f6 = yVelocity2 / fArr[1];
                                    }
                                    motionLayout.v = f6;
                                } else {
                                    motionLayout.v = 0.0f;
                                }
                                dVar.p = motionEvent.getRawX();
                                dVar.q = motionEvent.getRawY();
                            }
                        }
                    }
                }
            }
            cVar2.r = motionEvent.getRawX();
            cVar2.s = motionEvent.getRawY();
            if (motionEvent.getAction() == 1 && (ab6Var = cVar2.o) != null) {
                velocityTracker = (VelocityTracker) ab6Var.b;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    ab6Var2 = null;
                    ab6Var.b = null;
                } else {
                    ab6Var2 = null;
                }
                cVar2.o = ab6Var2;
                i2 = this.x;
                if (i2 != -1) {
                    cVar2.a(i2, this);
                }
            }
        }
        vn6 vn6Var6 = this.s.c;
        if ((vn6Var6.r & 4) != 0) {
            return vn6Var6.l.m;
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.g0 == null) {
                this.g0 = new CopyOnWriteArrayList();
            }
            this.g0.add(motionHelper);
            if (motionHelper.f179i) {
                if (this.d0 == null) {
                    this.d0 = new ArrayList();
                }
                this.d0.add(motionHelper);
            }
            if (motionHelper.j) {
                if (this.e0 == null) {
                    this.e0 = new ArrayList();
                }
                this.e0.add(motionHelper);
            }
            if (motionHelper instanceof MotionEffect) {
                if (this.f0 == null) {
                    this.f0 = new ArrayList();
                }
                this.f0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.d0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.e0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public final void r(float f) {
        c cVar = this.s;
        if (cVar == null) {
            return;
        }
        float f2 = this.G;
        float f3 = this.F;
        if (f2 != f3 && this.J) {
            this.G = f3;
        }
        float f4 = this.G;
        if (f4 == f) {
            return;
        }
        this.O = false;
        this.I = f;
        this.E = cVar.c() / 1000.0f;
        setProgress(this.I);
        this.t = null;
        this.u = this.s.e();
        this.J = false;
        this.D = getNanoTime();
        this.K = true;
        this.F = f4;
        this.G = f4;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        c cVar;
        vn6 vn6Var;
        if (!this.m0 && this.x == -1 && (cVar = this.s) != null && (vn6Var = cVar.c) != null) {
            int i2 = vn6Var.q;
            if (i2 == 0) {
                return;
            }
            if (i2 == 2) {
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    ((gn6) this.C.get(getChildAt(i3))).d = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    public final void s() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            gn6 gn6Var = (gn6) this.C.get(getChildAt(i2));
            if (gn6Var != null) {
                "button".equals(bxb.C(gn6Var.b));
            }
        }
    }

    public void setDebugMode(int i2) {
        this.M = i2;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z) {
        this.z0 = z;
    }

    public void setInteractionEnabled(boolean z) {
        this.B = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.s != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorE = this.s.e();
            if (interpolatorE != null) {
                setProgress(interpolatorE.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList arrayList = this.e0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.e0.get(i2)).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList arrayList = this.d0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((MotionHelper) this.d0.get(i2)).setProgress(f);
            }
        }
    }

    public void setProgress(float f) {
        if (f >= 0.0f) {
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        }
        if (!super.isAttachedToWindow()) {
            if (this.w0 == null) {
                this.w0 = new b(this);
            }
            this.w0.a = f;
            return;
        }
        if (f <= 0.0f) {
            if (this.G == 1.0f && this.x == this.y) {
                setState(TransitionState.MOVING);
            }
            this.x = this.w;
            if (this.G == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f >= 1.0f) {
            if (this.G == 0.0f && this.x == this.w) {
                setState(TransitionState.MOVING);
            }
            this.x = this.y;
            if (this.G == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.x = -1;
            setState(TransitionState.MOVING);
        }
        if (this.s == null) {
            return;
        }
        this.J = true;
        this.I = f;
        this.F = f;
        this.H = -1L;
        this.D = -1L;
        this.t = null;
        this.K = true;
        invalidate();
    }

    public void setScene(c cVar) {
        d dVar;
        this.s = cVar;
        boolean zL = l();
        cVar.p = zL;
        vn6 vn6Var = cVar.c;
        if (vn6Var != null && (dVar = vn6Var.l) != null) {
            dVar.c(zL);
        }
        C();
    }

    public void setStartState(int i2) {
        if (super.isAttachedToWindow()) {
            this.x = i2;
            return;
        }
        if (this.w0 == null) {
            this.w0 = new b(this);
        }
        b bVar = this.w0;
        bVar.c = i2;
        bVar.d = i2;
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.x == -1) {
            return;
        }
        TransitionState transitionState3 = this.A0;
        this.A0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            u();
        }
        int i2 = a.a[transitionState3.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3 && transitionState == transitionState2) {
                v();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            u();
        }
        if (transitionState == transitionState2) {
            v();
        }
    }

    public void setTransition(int i2) {
        float f;
        if (this.s != null) {
            vn6 vn6VarX = x(i2);
            this.w = vn6VarX.d;
            this.y = vn6VarX.c;
            if (!super.isAttachedToWindow()) {
                if (this.w0 == null) {
                    this.w0 = new b(this);
                }
                b bVar = this.w0;
                bVar.c = this.w;
                bVar.d = this.y;
                return;
            }
            int i3 = this.x;
            if (i3 == this.w) {
                f = 0.0f;
            } else {
                f = i3 == this.y ? 1.0f : Float.NaN;
            }
            c cVar = this.s;
            cVar.c = vn6VarX;
            d dVar = vn6VarX.l;
            if (dVar != null) {
                dVar.c(cVar.p);
            }
            this.B0.e(this.s.b(this.w), this.s.b(this.y));
            C();
            if (this.G != f) {
                if (f == 0.0f) {
                    s();
                    this.s.b(this.w).b(this);
                } else if (f == 1.0f) {
                    s();
                    this.s.b(this.y).b(this);
                }
            }
            this.G = Float.isNaN(f) ? 0.0f : f;
            if (!Float.isNaN(f)) {
                setProgress(f);
            } else {
                bxb.A();
                r(0.0f);
            }
        }
    }

    public void setTransitionDuration(int i2) {
        c cVar = this.s;
        if (cVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        vn6 vn6Var = cVar.c;
        if (vn6Var != null) {
            vn6Var.f4398h = Math.max(i2, 8);
        } else {
            cVar.j = i2;
        }
    }

    public void setTransitionListener(pn6 pn6Var) {
        this.L = pn6Var;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.w0 == null) {
            this.w0 = new b(this);
        }
        b bVar = this.w0;
        bVar.getClass();
        bVar.a = bundle.getFloat("motion.progress");
        bVar.b = bundle.getFloat("motion.velocity");
        bVar.c = bundle.getInt("motion.StartState");
        bVar.d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.w0.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:127:0x01da  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:143:0x020e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00db A[PHI: r3
      0x00db: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00a9, B:58:0x00cf, B:60:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0106  */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0142  */
    /* JADX WARN: Code duplicated, block: B:90:0x0144  */
    /* JADX WARN: Code duplicated, block: B:93:0x014d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0164  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173  */
    public final void t(boolean z) {
        boolean z2;
        char c;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i2;
        int i3;
        int i4;
        int i5;
        View childAt;
        gn6 gn6Var;
        boolean z3;
        if (this.H == -1) {
            this.H = getNanoTime();
        }
        float f = this.G;
        if (f > 0.0f && f < 1.0f) {
            this.x = -1;
        }
        boolean z4 = false;
        if (this.c0 || (this.K && (z || this.I != f))) {
            float fSignum = Math.signum(this.I - f);
            long nanoTime2 = getNanoTime();
            kn6 kn6Var = this.t;
            float f2 = kn6Var == null ? (((nanoTime2 - this.H) * fSignum) * 1.0E-9f) / this.E : 0.0f;
            float f3 = this.G + f2;
            if (this.J) {
                f3 = this.I;
            }
            if ((fSignum <= 0.0f || f3 < this.I) && (fSignum > 0.0f || f3 > this.I)) {
                z2 = false;
            } else {
                f3 = this.I;
                this.K = false;
                z2 = true;
            }
            this.G = f3;
            this.F = f3;
            this.H = nanoTime2;
            if (kn6Var == null || z2) {
                this.v = f2;
            } else {
                if (this.O) {
                    float interpolation2 = kn6Var.getInterpolation((nanoTime2 - this.D) * 1.0E-9f);
                    kn6 kn6Var2 = this.t;
                    sw9 sw9Var = this.P;
                    c = kn6Var2 == sw9Var ? sw9Var.c.b() ? (char) 2 : (char) 1 : (char) 0;
                    this.G = interpolation2;
                    this.H = nanoTime2;
                    kn6 kn6Var3 = this.t;
                    if (kn6Var3 != null) {
                        float fA = kn6Var3.a();
                        this.v = fA;
                        if (Math.abs(fA) * this.E <= 1.0E-5f && c == 2) {
                            this.K = false;
                        }
                        if (fA > 0.0f && interpolation2 >= 1.0f) {
                            this.G = 1.0f;
                            this.K = false;
                            interpolation2 = 1.0f;
                        }
                        if (fA >= 0.0f || interpolation2 > 0.0f) {
                            f3 = interpolation2;
                        } else {
                            this.G = 0.0f;
                            this.K = false;
                            f3 = 0.0f;
                        }
                    } else {
                        f3 = interpolation2;
                    }
                } else {
                    float interpolation3 = kn6Var.getInterpolation(f3);
                    kn6 kn6Var4 = this.t;
                    if (kn6Var4 != null) {
                        this.v = kn6Var4.a();
                    } else {
                        this.v = ((kn6Var4.getInterpolation(f3 + f2) - interpolation3) * fSignum) / f2;
                    }
                    f3 = interpolation3;
                }
                if (Math.abs(this.v) > 1.0E-5f) {
                    setState(TransitionState.MOVING);
                }
                if (c != 1) {
                    if ((fSignum <= 0.0f && f3 >= this.I) || (fSignum <= 0.0f && f3 <= this.I)) {
                        f3 = this.I;
                        this.K = false;
                    }
                    if (f3 < 1.0f || f3 <= 0.0f) {
                        this.K = false;
                        setState(TransitionState.FINISHED);
                    }
                }
                childCount = getChildCount();
                this.c0 = false;
                nanoTime = getNanoTime();
                this.t0 = f3;
                interpolator = this.u;
                if (interpolator == null) {
                    interpolation = f3;
                } else {
                    interpolation = interpolator.getInterpolation(f3);
                }
                interpolator2 = this.u;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.E) + f3);
                    this.v = interpolation4;
                    this.v = interpolation4 - this.u.getInterpolation(f3);
                }
                for (i2 = 0; i2 < childCount; i2++) {
                    childAt = getChildAt(i2);
                    gn6Var = (gn6) this.C.get(childAt);
                    if (gn6Var != null) {
                        this.c0 = gn6Var.e(interpolation, nanoTime, this.u0, childAt) | this.c0;
                    }
                }
                boolean z5 = (fSignum <= 0.0f && f3 >= this.I) || (fSignum <= 0.0f && f3 <= this.I);
                if (!this.c0 && !this.K && z5) {
                    setState(TransitionState.FINISHED);
                }
                if (this.m0) {
                    requestLayout();
                }
                this.c0 = (!z5) | this.c0;
                if (f3 <= 0.0f && (i5 = this.w) != -1 && this.x != i5) {
                    this.x = i5;
                    this.s.b(i5).a(this);
                    setState(TransitionState.FINISHED);
                    z4 = true;
                }
                if (f3 >= 1.0d) {
                    i3 = this.x;
                    i4 = this.y;
                    if (i3 != i4) {
                        this.x = i4;
                        this.s.b(i4).a(this);
                        setState(TransitionState.FINISHED);
                        z4 = true;
                    }
                }
                if (!this.c0 || this.K) {
                    invalidate();
                } else if ((fSignum > 0.0f && f3 == 1.0f) || (fSignum < 0.0f && f3 == 0.0f)) {
                    setState(TransitionState.FINISHED);
                }
                if (!this.c0 && !this.K && ((fSignum > 0.0f && f3 == 1.0f) || (fSignum < 0.0f && f3 == 0.0f))) {
                    A();
                }
            }
            c = 0;
            if (Math.abs(this.v) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if (c != 1) {
                if (fSignum <= 0.0f) {
                    f3 = this.I;
                    this.K = false;
                } else {
                    f3 = this.I;
                    this.K = false;
                }
                if (f3 < 1.0f) {
                    this.K = false;
                    setState(TransitionState.FINISHED);
                } else {
                    this.K = false;
                    setState(TransitionState.FINISHED);
                }
            }
            childCount = getChildCount();
            this.c0 = false;
            nanoTime = getNanoTime();
            this.t0 = f3;
            interpolator = this.u;
            if (interpolator == null) {
                interpolation = f3;
            } else {
                interpolation = interpolator.getInterpolation(f3);
            }
            interpolator2 = this.u;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.E) + f3);
                this.v = interpolation5;
                this.v = interpolation5 - this.u.getInterpolation(f3);
            }
            while (i2 < childCount) {
                childAt = getChildAt(i2);
                gn6Var = (gn6) this.C.get(childAt);
                if (gn6Var != null) {
                    this.c0 = gn6Var.e(interpolation, nanoTime, this.u0, childAt) | this.c0;
                }
            }
            if (fSignum <= 0.0f) {
            }
            if (!this.c0) {
                setState(TransitionState.FINISHED);
            }
            if (this.m0) {
                requestLayout();
            }
            this.c0 = (!z5) | this.c0;
            if (f3 <= 0.0f) {
                this.x = i5;
                this.s.b(i5).a(this);
                setState(TransitionState.FINISHED);
                z4 = true;
            }
            if (f3 >= 1.0d) {
                i3 = this.x;
                i4 = this.y;
                if (i3 != i4) {
                    this.x = i4;
                    this.s.b(i4).a(this);
                    setState(TransitionState.FINISHED);
                    z4 = true;
                }
            }
            if (this.c0) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.c0) {
                A();
            }
        }
        float f4 = this.G;
        if (f4 < 1.0f) {
            if (f4 <= 0.0f) {
                int i6 = this.x;
                int i7 = this.w;
                z3 = i6 == i7 ? z4 : true;
                this.x = i7;
            }
            this.C0 |= z4;
            if (z4 && !this.v0) {
                requestLayout();
            }
            this.F = this.G;
        }
        int i8 = this.x;
        int i9 = this.y;
        z3 = i8 == i9 ? z4 : true;
        this.x = i9;
        z4 = z3;
        this.C0 |= z4;
        if (z4) {
            requestLayout();
        }
        this.F = this.G;
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return bxb.B(this.w, context) + "->" + bxb.B(this.y, context) + " (pos:" + this.G + " Dpos/Dt:" + this.v;
    }

    public final void u() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        if ((this.L == null && ((copyOnWriteArrayList2 = this.g0) == null || copyOnWriteArrayList2.isEmpty())) || this.l0 == this.F) {
            return;
        }
        if (this.k0 != -1 && (copyOnWriteArrayList = this.g0) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((pn6) it.next()).getClass();
            }
        }
        this.k0 = -1;
        this.l0 = this.F;
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.g0;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((pn6) it2.next()).getClass();
            }
        }
    }

    public final void v() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.L != null || ((copyOnWriteArrayList = this.g0) != null && !copyOnWriteArrayList.isEmpty())) && this.k0 == -1) {
            this.k0 = this.x;
            ArrayList arrayList = this.G0;
            int iIntValue = !arrayList.isEmpty() ? ((Integer) yz0.e(1, arrayList)).intValue() : -1;
            int i2 = this.x;
            if (iIntValue != i2 && i2 != -1) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        B();
        iw9 iw9Var = this.x0;
        if (iw9Var != null) {
            iw9Var.run();
        }
    }

    public final void w(int i2, float f, float f2, float f3, float[] fArr) {
        View viewF = f(i2);
        gn6 gn6Var = (gn6) this.C.get(viewF);
        if (gn6Var != null) {
            gn6Var.d(f, f2, f3, fArr);
            viewF.getY();
        } else {
            if (viewF == null) {
                return;
            }
            viewF.getContext().getResources().getResourceName(i2);
        }
    }

    public final vn6 x(int i2) {
        ArrayList arrayList = this.s.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            vn6 vn6Var = (vn6) obj;
            if (vn6Var.a == i2) {
                return vn6Var;
            }
        }
        return null;
    }

    public final boolean y(float f, float f2, View view, MotionEvent motionEvent) {
        boolean z;
        boolean zOnTouchEvent;
        if (!(view instanceof ViewGroup)) {
            z = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (y((childAt.getLeft() + f) - view.getScrollX(), (childAt.getTop() + f2) - view.getScrollY(), childAt, motionEvent)) {
                z = true;
                break;
            }
            childCount--;
        }
        if (!z) {
            float right = (view.getRight() + f) - view.getLeft();
            float bottom = (view.getBottom() + f2) - view.getTop();
            RectF rectF = this.D0;
            rectF.set(f, f2, right, bottom);
            if (motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                float f3 = -f;
                float f4 = -f2;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f3, f4);
                    zOnTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f3, -f4);
                } else {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(f3, f4);
                    if (this.F0 == null) {
                        this.F0 = new Matrix();
                    }
                    matrix.invert(this.F0);
                    motionEventObtain.transform(this.F0);
                    zOnTouchEvent = view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zOnTouchEvent) {
                    return true;
                }
            }
        }
        return z;
    }

    public final void z(AttributeSet attributeSet) {
        c cVar;
        H0 = isInEditMode();
        int i2 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, we8.r);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 2) {
                    this.s = new c(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.x = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.I = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.K = true;
                } else if (index == 0) {
                    z = typedArrayObtainStyledAttributes.getBoolean(index, z);
                } else if (index == 5) {
                    if (this.M == 0) {
                        this.M = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.M = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.s == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.s = null;
            }
        }
        if (this.M != 0) {
            c cVar2 = this.s;
            if (cVar2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int iH = cVar2.h();
                c cVar3 = this.s;
                androidx.constraintlayout.widget.d dVarB = cVar3.b(cVar3.h());
                bxb.B(iH, getContext());
                int childCount = getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    if (dVarB.l(childAt.getId()) == null) {
                        bxb.C(childAt);
                    }
                }
                Integer[] numArr = (Integer[]) dVarB.f.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i5 = 0; i5 < length; i5++) {
                    iArr[i5] = numArr[i5].intValue();
                }
                for (int i6 = 0; i6 < length; i6++) {
                    int i7 = iArr[i6];
                    bxb.B(i7, getContext());
                    findViewById(iArr[i6]);
                    int i8 = dVarB.k(i7).e.d;
                    int i9 = dVarB.k(i7).e.c;
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                ArrayList arrayList = this.s.d;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    vn6 vn6Var = (vn6) obj;
                    vn6 vn6Var2 = this.s.c;
                    if (vn6Var.d == vn6Var.c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i10 = vn6Var.d;
                    int i11 = vn6Var.c;
                    String strB = bxb.B(i10, getContext());
                    String strB2 = bxb.B(i11, getContext());
                    if (sparseIntArray.get(i10) == i11) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strB + "->" + strB2);
                    }
                    if (sparseIntArray2.get(i11) == i10) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strB + "->" + strB2);
                    }
                    sparseIntArray.put(i10, i11);
                    sparseIntArray2.put(i11, i10);
                    if (this.s.b(i10) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + strB);
                    }
                    if (this.s.b(i11) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + strB);
                    }
                }
            }
        }
        if (this.x != -1 || (cVar = this.s) == null) {
            return;
        }
        this.x = cVar.h();
        this.w = this.s.h();
        vn6 vn6Var3 = this.s.c;
        this.y = vn6Var3 != null ? vn6Var3.c : -1;
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = null;
        this.v = 0.0f;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.z = 0;
        this.A = 0;
        this.B = true;
        this.C = new HashMap();
        this.D = 0L;
        this.E = 1.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.I = 0.0f;
        this.K = false;
        this.M = 0;
        this.O = false;
        this.P = new sw9();
        this.Q = new mn6(this);
        this.U = false;
        this.c0 = false;
        this.d0 = null;
        this.e0 = null;
        this.f0 = null;
        this.g0 = null;
        this.h0 = 0;
        this.i0 = -1L;
        this.j0 = 0.0f;
        this.k0 = 0;
        this.l0 = 0.0f;
        this.m0 = false;
        this.u0 = new m94(1);
        this.v0 = false;
        this.x0 = null;
        new HashMap();
        this.y0 = new Rect();
        this.z0 = false;
        this.A0 = TransitionState.UNDEFINED;
        this.B0 = new on6(this);
        this.C0 = false;
        this.D0 = new RectF();
        this.E0 = null;
        this.F0 = null;
        this.G0 = new ArrayList();
        z(attributeSet);
    }

    public void setTransition(vn6 vn6Var) {
        d dVar;
        c cVar = this.s;
        cVar.c = vn6Var;
        if (vn6Var != null && (dVar = vn6Var.l) != null) {
            dVar.c(cVar.p);
        }
        setState(TransitionState.SETUP);
        int i2 = this.x;
        vn6 vn6Var2 = this.s.c;
        if (i2 == (vn6Var2 == null ? -1 : vn6Var2.c)) {
            this.G = 1.0f;
            this.F = 1.0f;
            this.I = 1.0f;
        } else {
            this.G = 0.0f;
            this.F = 0.0f;
            this.I = 0.0f;
        }
        this.H = (vn6Var.r & 1) != 0 ? -1L : getNanoTime();
        int iH = this.s.h();
        c cVar2 = this.s;
        vn6 vn6Var3 = cVar2.c;
        int i3 = vn6Var3 != null ? vn6Var3.c : -1;
        if (iH == this.w && i3 == this.y) {
            return;
        }
        this.w = iH;
        this.y = i3;
        cVar2.n(iH, i3);
        androidx.constraintlayout.widget.d dVarB = this.s.b(this.w);
        androidx.constraintlayout.widget.d dVarB2 = this.s.b(this.y);
        on6 on6Var = this.B0;
        on6Var.e(dVarB, dVarB2);
        int i4 = this.w;
        int i5 = this.y;
        on6Var.e = i4;
        on6Var.f = i5;
        on6Var.f();
        C();
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.u = null;
        this.v = 0.0f;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.z = 0;
        this.A = 0;
        this.B = true;
        this.C = new HashMap();
        this.D = 0L;
        this.E = 1.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.I = 0.0f;
        this.K = false;
        this.M = 0;
        this.O = false;
        this.P = new sw9();
        this.Q = new mn6(this);
        this.U = false;
        this.c0 = false;
        this.d0 = null;
        this.e0 = null;
        this.f0 = null;
        this.g0 = null;
        this.h0 = 0;
        this.i0 = -1L;
        this.j0 = 0.0f;
        this.k0 = 0;
        this.l0 = 0.0f;
        this.m0 = false;
        this.u0 = new m94(1);
        this.v0 = false;
        this.x0 = null;
        new HashMap();
        this.y0 = new Rect();
        this.z0 = false;
        this.A0 = TransitionState.UNDEFINED;
        this.B0 = new on6(this);
        this.C0 = false;
        this.D0 = new RectF();
        this.E0 = null;
        this.F0 = null;
        this.G0 = new ArrayList();
        z(attributeSet);
    }

    @Override // defpackage.zy6
    public final void e(View view, int i2, int i3, int i4, int i5, int i6) {
    }
}

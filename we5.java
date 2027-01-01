package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.s;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class we5 extends s implements op8 {
    public long A;
    public float d;
    public float e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4486i;
    public float j;
    public float k;
    public final bqa m;
    public int o;
    public RecyclerView q;
    public VelocityTracker s;
    public ArrayList t;
    public ArrayList u;
    public wt9 w;
    public ue5 x;
    public Rect z;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public c0 c = null;
    public int l = -1;
    public int n = 0;
    public final ArrayList p = new ArrayList();
    public final c6 r = new c6(this, 29);
    public View v = null;
    public final qe5 y = new qe5(this);

    public we5(bqa bqaVar) {
        this.m = bqaVar;
    }

    public static boolean k(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // defpackage.op8
    public final void b(View view) {
        if (view == this.v) {
            this.v = null;
        }
        c0 childViewHolder = this.q.getChildViewHolder(view);
        if (childViewHolder == null) {
            return;
        }
        c0 c0Var = this.c;
        if (c0Var != null && childViewHolder == c0Var) {
            m(null, 0);
            return;
        }
        h(childViewHolder, false);
        if (this.a.remove(childViewHolder.itemView)) {
            this.m.e(this.q, childViewHolder);
        }
    }

    public final int f(int i2) {
        if ((i2 & 12) == 0) {
            return 0;
        }
        int i3 = this.f4485h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.s;
        bqa bqaVar = this.m;
        if (velocityTracker != null && this.l > -1) {
            float f = this.g;
            bqaVar.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.s.getXVelocity(this.l);
            float yVelocity = this.s.getYVelocity(this.l);
            int i4 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i4 & i2) != 0 && i3 == i4 && fAbs >= this.f && fAbs > Math.abs(yVelocity)) {
                return i4;
            }
        }
        float width = this.q.getWidth();
        bqaVar.getClass();
        float f2 = width * 0.5f;
        if ((i2 & i3) == 0 || Math.abs(this.f4485h) <= f2) {
            return 0;
        }
        return i3;
    }

    public final int g(int i2) {
        if ((i2 & 3) == 0) {
            return 0;
        }
        int i3 = this.f4486i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.s;
        bqa bqaVar = this.m;
        if (velocityTracker != null && this.l > -1) {
            float f = this.g;
            bqaVar.getClass();
            velocityTracker.computeCurrentVelocity(1000, f);
            float xVelocity = this.s.getXVelocity(this.l);
            float yVelocity = this.s.getYVelocity(this.l);
            int i4 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i4 & i2) != 0 && i4 == i3 && fAbs >= this.f && fAbs > Math.abs(xVelocity)) {
                return i4;
            }
        }
        float height = this.q.getHeight();
        bqaVar.getClass();
        float f2 = height * 0.5f;
        if ((i2 & i3) == 0 || Math.abs(this.f4486i) <= f2) {
            return 0;
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        rect.setEmpty();
    }

    public final void h(c0 c0Var, boolean z) {
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            re5 re5Var = (re5) arrayList.get(size);
            if (re5Var.e == c0Var) {
                re5Var.k |= z;
                if (!re5Var.l) {
                    re5Var.g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View i(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        c0 c0Var = this.c;
        if (c0Var != null) {
            View view = c0Var.itemView;
            if (k(view, x, y, this.j + this.f4485h, this.k + this.f4486i)) {
                return view;
            }
        }
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            re5 re5Var = (re5) arrayList.get(size);
            View view2 = re5Var.e.itemView;
            if (k(view2, x, y, re5Var.f4041i, re5Var.j)) {
                return view2;
            }
        }
        return this.q.findChildViewUnder(x, y);
    }

    public final void j(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.f4485h) - this.c.itemView.getLeft();
        } else {
            fArr[0] = this.c.itemView.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.f4486i) - this.c.itemView.getTop();
        } else {
            fArr[1] = this.c.itemView.getTranslationY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bb  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l(c0 c0Var) {
        boolean zBooleanValue;
        boolean z;
        int iAbs;
        if (this.q.isLayoutRequested()) {
            return;
        }
        char c = 2;
        if (this.n != 2) {
            return;
        }
        bqa bqaVar = this.m;
        bqaVar.getClass();
        c0Var.getClass();
        int i2 = (int) (this.j + this.f4485h);
        int i3 = (int) (this.k + this.f4486i);
        if (Math.abs(i3 - c0Var.itemView.getTop()) >= c0Var.itemView.getHeight() * 0.1f || Math.abs(i2 - c0Var.itemView.getLeft()) >= c0Var.itemView.getWidth() * 0.1f) {
            ArrayList arrayList = this.t;
            if (arrayList == null) {
                this.t = new ArrayList();
                this.u = new ArrayList();
            } else {
                arrayList.clear();
                this.u.clear();
            }
            bqaVar.getClass();
            int iRound = Math.round(this.j + this.f4485h);
            int iRound2 = Math.round(this.k + this.f4486i);
            int width = c0Var.itemView.getWidth() + iRound;
            int height = c0Var.itemView.getHeight() + iRound2;
            int i4 = (iRound + width) / 2;
            int i5 = (iRound2 + height) / 2;
            v layoutManager = this.q.getLayoutManager();
            int childCount = layoutManager.getChildCount();
            int i6 = 0;
            while (i6 < childCount) {
                char c2 = c;
                View childAt = layoutManager.getChildAt(i6);
                if (childAt != c0Var.itemView && childAt.getBottom() >= iRound2 && childAt.getTop() <= height && childAt.getRight() >= iRound && childAt.getLeft() <= width) {
                    c0 childViewHolder = this.q.getChildViewHolder(childAt);
                    RecyclerView recyclerView = this.q;
                    c0 c0Var2 = this.c;
                    recyclerView.getClass();
                    c0Var2.getClass();
                    childViewHolder.getClass();
                    if (childViewHolder.getBindingAdapterPosition() > 0) {
                        int iAbs2 = Math.abs(i4 - ((childAt.getRight() + childAt.getLeft()) / 2));
                        int iAbs3 = Math.abs(i5 - ((childAt.getBottom() + childAt.getTop()) / 2));
                        int i7 = (iAbs3 * iAbs3) + (iAbs2 * iAbs2);
                        int size = this.t.size();
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < size) {
                            int i10 = size;
                            if (i7 <= ((Integer) this.u.get(i8)).intValue()) {
                                break;
                            }
                            i9++;
                            i8++;
                            size = i10;
                        }
                        this.t.add(i9, childViewHolder);
                        this.u.add(i9, Integer.valueOf(i7));
                    }
                }
                i6++;
                c = c2;
                iRound = iRound;
                iRound2 = iRound2;
                width = width;
            }
            ArrayList arrayList2 = this.t;
            if (arrayList2.size() == 0) {
                return;
            }
            int height2 = c0Var.itemView.getHeight() + i3;
            int bindingAdapterPosition = c0Var.getBindingAdapterPosition();
            int size2 = arrayList2.size();
            c0 c0Var3 = null;
            int i11 = Integer.MAX_VALUE;
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList2.get(i12);
                i12++;
                c0 c0Var4 = (c0) obj;
                int height3 = (c0Var4.itemView.getHeight() / 2) + c0Var4.itemView.getTop();
                if (c0Var4.getBindingAdapterPosition() > bindingAdapterPosition) {
                    z = height2 > height3;
                    iAbs = Math.abs(height2 - height3);
                } else {
                    z = i3 < height3;
                    iAbs = Math.abs(i3 - height3);
                }
                if (z && iAbs < i11) {
                    c0Var3 = c0Var4;
                    i11 = iAbs;
                }
            }
            if (c0Var3 == null) {
                this.t.clear();
                this.u.clear();
                return;
            }
            int absoluteAdapterPosition = c0Var3.getAbsoluteAdapterPosition();
            c0Var.getAbsoluteAdapterPosition();
            RecyclerView recyclerView2 = this.q;
            recyclerView2.getClass();
            int bindingAdapterPosition2 = c0Var.getBindingAdapterPosition();
            int bindingAdapterPosition3 = c0Var3.getBindingAdapterPosition();
            if (bindingAdapterPosition2 == -1 || bindingAdapterPosition3 == -1) {
                zBooleanValue = false;
            } else {
                zBooleanValue = ((Boolean) bqaVar.d.invoke(Integer.valueOf(bindingAdapterPosition2), Integer.valueOf(bindingAdapterPosition3))).booleanValue();
                if (zBooleanValue) {
                    recyclerView2.performHapticFeedback(4);
                }
            }
            if (zBooleanValue) {
                RecyclerView recyclerView3 = this.q;
                v layoutManager2 = recyclerView3.getLayoutManager();
                if (layoutManager2 instanceof ve5) {
                    ((ve5) layoutManager2).prepareForDrop(c0Var.itemView, c0Var3.itemView, i2, i3);
                    return;
                }
                if (layoutManager2.canScrollHorizontally()) {
                    if (layoutManager2.getDecoratedLeft(c0Var3.itemView) <= recyclerView3.getPaddingLeft()) {
                        recyclerView3.scrollToPosition(absoluteAdapterPosition);
                    }
                    if (layoutManager2.getDecoratedRight(c0Var3.itemView) >= recyclerView3.getWidth() - recyclerView3.getPaddingRight()) {
                        recyclerView3.scrollToPosition(absoluteAdapterPosition);
                    }
                }
                if (layoutManager2.canScrollVertically()) {
                    if (layoutManager2.getDecoratedTop(c0Var3.itemView) <= recyclerView3.getPaddingTop()) {
                        recyclerView3.scrollToPosition(absoluteAdapterPosition);
                    }
                    if (layoutManager2.getDecoratedBottom(c0Var3.itemView) >= recyclerView3.getHeight() - recyclerView3.getPaddingBottom()) {
                        recyclerView3.scrollToPosition(absoluteAdapterPosition);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v4, types: [bqa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.recyclerview.widget.c0] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [bqa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v3, types: [bqa] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(c0 c0Var, int i2) {
        ?? r4;
        ?? r12;
        boolean z;
        ?? r0;
        ?? r13;
        c0 c0Var2;
        ?? r5;
        int iG;
        char c;
        float fSignum;
        long j;
        if (c0Var == this.c && i2 == this.n) {
            return;
        }
        this.A = Long.MIN_VALUE;
        int i3 = this.n;
        h(c0Var, true);
        this.n = i2;
        if (i2 == 2) {
            if (c0Var == null) {
                zg0.p("Must pass a ViewHolder when dragging");
                return;
            }
            this.v = c0Var.itemView;
        }
        int i4 = (1 << ((i2 * 8) + 8)) - 1;
        ?? r2 = this.c;
        ?? r1 = this.m;
        if (r2 != 0) {
            if (r2.itemView.getParent() != null) {
                if (i3 == 2 || this.n == 2) {
                    iG = 0;
                } else {
                    int iF = r1.f(this.q, r2);
                    RecyclerView recyclerView = this.q;
                    WeakHashMap weakHashMap = d7b.a;
                    int iA = (te5.a(iF, recyclerView.getLayoutDirection()) & 65280) >> 8;
                    if (iA == 0) {
                        iG = 0;
                    } else {
                        int i5 = (iF & 65280) >> 8;
                        if (Math.abs(this.f4485h) > Math.abs(this.f4486i)) {
                            iG = f(iA);
                            if (iG <= 0) {
                                iG = g(iA);
                                if (iG <= 0) {
                                    iG = 0;
                                }
                            } else if ((i5 & iG) == 0) {
                                iG = te5.b(iG, this.q.getLayoutDirection());
                            }
                        } else {
                            iG = g(iA);
                            if (iG <= 0) {
                                iG = f(iA);
                                if (iG <= 0) {
                                    iG = 0;
                                } else if ((i5 & iG) == 0) {
                                    iG = te5.b(iG, this.q.getLayoutDirection());
                                }
                            }
                        }
                    }
                }
                VelocityTracker velocityTracker = this.s;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.s = null;
                }
                char c2 = 4;
                float fSignum2 = 0.0f;
                if (iG == 1 || iG == 2) {
                    c = 0;
                    fSignum = Math.signum(this.f4486i) * this.q.getHeight();
                } else if (iG == 4 || iG == 8 || iG == 16 || iG == 32) {
                    c = 0;
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f4485h) * this.q.getWidth();
                } else {
                    fSignum = 0.0f;
                    c = 0;
                }
                if (i3 == 2) {
                    c2 = '\b';
                } else if (iG > 0) {
                    c2 = 2;
                }
                float[] fArr = this.b;
                j(fArr);
                char c3 = c2;
                ?? r14 = c;
                re5 re5Var = new re5(this, r2, i3, fArr[c], fArr[1], fSignum2, fSignum, iG, r2);
                RecyclerView recyclerView2 = this.q;
                r1.getClass();
                r itemAnimator = recyclerView2.getItemAnimator();
                if (itemAnimator == null) {
                    j = c3 == '\b' ? 200L : 250L;
                } else {
                    j = c3 == '\b' ? itemAnimator.e : itemAnimator.d;
                }
                ValueAnimator valueAnimator = re5Var.g;
                valueAnimator.setDuration(j);
                this.p.add(re5Var);
                r2.setIsRecyclable(r14);
                valueAnimator.start();
                r5 = r1;
                c0Var2 = null;
                z = true;
                r13 = r14;
            } else {
                r13 = 0;
                if (r2.itemView == this.v) {
                    c0Var2 = null;
                    this.v = null;
                } else {
                    c0Var2 = null;
                }
                ?? r6 = r1;
                r6.e(this.q, r2);
                z = false;
                r5 = r6;
            }
            this.c = c0Var2;
            r4 = r5;
            r12 = r13;
        } else {
            r4 = r1;
            r12 = 0;
            z = false;
        }
        if (c0Var != null) {
            RecyclerView recyclerView3 = this.q;
            int iF2 = r4.f(recyclerView3, c0Var);
            WeakHashMap weakHashMap2 = d7b.a;
            this.o = (te5.a(iF2, recyclerView3.getLayoutDirection()) & i4) >> (this.n * 8);
            this.j = c0Var.itemView.getLeft();
            this.k = c0Var.itemView.getTop();
            this.c = c0Var;
            if (i2 == 2) {
                c0Var.itemView.performHapticFeedback(r12);
            }
        }
        ?? parent = this.q.getParent();
        if (parent != 0) {
            parent.requestDisallowInterceptTouchEvent(this.c != null ? 1 : r12);
        }
        if (!z) {
            this.q.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        c0 c0Var3 = this.c;
        int i6 = this.n;
        r4.getClass();
        if (i6 == 2 && c0Var3 != null && (r0 = c0Var3.itemView) != 0) {
            int paddingLeft = r0.getPaddingLeft();
            int paddingTop = r0.getPaddingTop();
            int paddingRight = r0.getPaddingRight();
            int paddingBottom = r0.getPaddingBottom();
            r0.setBackgroundResource(R.drawable.bg_rs_fills_backgrounds_bg_2_r16_inset_h8);
            r0.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            r0.performHapticFeedback(r12);
            r0.setTranslationZ(8.0f);
        }
        this.q.invalidate();
    }

    public final void n(MotionEvent motionEvent, int i2, int i3) {
        float x = motionEvent.getX(i3);
        float y = motionEvent.getY(i3);
        float f = x - this.d;
        this.f4485h = f;
        this.f4486i = y - this.e;
        if ((i2 & 4) == 0) {
            this.f4485h = Math.max(0.0f, f);
        }
        if ((i2 & 8) == 0) {
            this.f4485h = Math.min(0.0f, this.f4485h);
        }
        if ((i2 & 1) == 0) {
            this.f4486i = Math.max(0.0f, this.f4486i);
        }
        if ((i2 & 2) == 0) {
            this.f4486i = Math.min(0.0f, this.f4486i);
        }
    }

    @Override // androidx.recyclerview.widget.s
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, wp8 wp8Var) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            j(fArr);
            f = fArr[0];
            f2 = fArr[1];
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        c0 c0Var = this.c;
        this.m.getClass();
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            re5 re5Var = (re5) arrayList.get(i2);
            c0 c0Var2 = re5Var.e;
            float f3 = re5Var.a;
            float f4 = re5Var.c;
            if (f3 == f4) {
                re5Var.f4041i = c0Var2.itemView.getTranslationX();
            } else {
                re5Var.f4041i = y02.a(f4, f3, re5Var.m, f3);
            }
            float f5 = re5Var.b;
            float f6 = re5Var.d;
            if (f5 == f6) {
                re5Var.j = c0Var2.itemView.getTranslationY();
            } else {
                re5Var.j = y02.a(f6, f5, re5Var.m, f5);
            }
            int iSave = canvas.save();
            te5.d(recyclerView, re5Var.e, re5Var.f4041i, re5Var.j, false);
            canvas.restoreToCount(iSave);
        }
        if (c0Var != null) {
            int iSave2 = canvas.save();
            te5.d(recyclerView, c0Var, f, f2, true);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // androidx.recyclerview.widget.s
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, wp8 wp8Var) {
        boolean z = false;
        if (this.c != null) {
            float[] fArr = this.b;
            j(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
        }
        c0 c0Var = this.c;
        this.m.getClass();
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            re5 re5Var = (re5) arrayList.get(i2);
            int iSave = canvas.save();
            View view = re5Var.e.itemView;
            canvas.restoreToCount(iSave);
        }
        if (c0Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            re5 re5Var2 = (re5) arrayList.get(i3);
            boolean z2 = re5Var2.l;
            if (z2 && !re5Var2.f4040h) {
                arrayList.remove(i3);
            } else if (!z2) {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    @Override // defpackage.op8
    public final void d(View view) {
    }
}

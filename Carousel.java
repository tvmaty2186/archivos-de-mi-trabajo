package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.d;
import defpackage.c6;
import defpackage.k01;
import defpackage.vn6;
import defpackage.we8;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Carousel extends MotionHelper {
    public final ArrayList m;
    public int n;
    public MotionLayout o;
    public int p;
    public boolean q;
    public int r;
    public int s;
    public int t;
    public int u;
    public float v;
    public int w;
    public int x;
    public float y;

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new ArrayList();
        this.n = 0;
        this.p = -1;
        this.q = false;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.u = -1;
        this.v = 0.9f;
        this.w = 4;
        this.x = 1;
        this.y = 2.0f;
        new c6(this, 10);
        t(context, attributeSet);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, defpackage.pn6
    public final void a(int i2) {
        int i3 = this.n;
        if (i2 == this.u) {
            this.n = i3 + 1;
        } else if (i2 == this.t) {
            this.n = i3 - 1;
        }
        if (!this.q) {
            throw null;
        }
        throw null;
    }

    public int getCount() {
        return 0;
    }

    public int getCurrentIndex() {
        return this.n;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        d dVar;
        d dVar2;
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i2 = 0; i2 < this.b; i2++) {
                this.m.add(motionLayout.f(this.a[i2]));
            }
            this.o = motionLayout;
            if (this.x == 2) {
                vn6 vn6VarX = motionLayout.x(this.s);
                if (vn6VarX != null && (dVar2 = vn6VarX.l) != null) {
                    dVar2.c = 5;
                }
                vn6 vn6VarX2 = this.o.x(this.r);
                if (vn6VarX2 == null || (dVar = vn6VarX2.l) == null) {
                    return;
                }
                dVar.c = 5;
            }
        }
    }

    public final void t(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, we8.a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 3) {
                    this.p = typedArrayObtainStyledAttributes.getResourceId(index, this.p);
                } else if (index == 1) {
                    this.r = typedArrayObtainStyledAttributes.getResourceId(index, this.r);
                } else if (index == 4) {
                    this.s = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
                } else if (index == 2) {
                    this.w = typedArrayObtainStyledAttributes.getInt(index, this.w);
                } else if (index == 7) {
                    this.t = typedArrayObtainStyledAttributes.getResourceId(index, this.t);
                } else if (index == 6) {
                    this.u = typedArrayObtainStyledAttributes.getResourceId(index, this.u);
                } else if (index == 9) {
                    this.v = typedArrayObtainStyledAttributes.getFloat(index, this.v);
                } else if (index == 8) {
                    this.x = typedArrayObtainStyledAttributes.getInt(index, this.x);
                } else if (index == 10) {
                    this.y = typedArrayObtainStyledAttributes.getFloat(index, this.y);
                } else if (index == 5) {
                    this.q = typedArrayObtainStyledAttributes.getBoolean(index, this.q);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setAdapter(k01 k01Var) {
    }

    public Carousel(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.m = new ArrayList();
        this.n = 0;
        this.p = -1;
        this.q = false;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.u = -1;
        this.v = 0.9f;
        this.w = 4;
        this.x = 1;
        this.y = 2.0f;
        new c6(this, 10);
        t(context, attributeSet);
    }
}

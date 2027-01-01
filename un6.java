package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class un6 implements View.OnClickListener {
    public final vn6 a;
    public final int b;
    public final int c;

    public un6(Context context, vn6 vn6Var, XmlResourceParser xmlResourceParser) {
        this.b = -1;
        this.c = 17;
        this.a = vn6Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), we8.u);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 1) {
                this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
            } else if (index == 0) {
                this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(MotionLayout motionLayout, int i2, vn6 vn6Var) {
        boolean z;
        View viewFindViewById;
        int i3 = this.b;
        View view = motionLayout;
        if (i3 != -1) {
            viewFindViewById = motionLayout.findViewById(i3);
        }
        if (view == null) {
            view = viewFindViewById;
            Log.e("MotionScene", "OnClick could not find id " + i3);
            return;
        }
        int i4 = vn6Var.d;
        int i5 = vn6Var.c;
        if (i4 == -1) {
            view = viewFindViewById;
            view.setOnClickListener(this);
            return;
        }
        int i6 = this.c;
        int i7 = i6 & 1;
        boolean z2 = false;
        if (i7 == 0 || i2 != i4) {
            view = viewFindViewById;
            z = false;
        } else {
            z = true;
        }
        boolean z3 = (i7 != 0 && i2 == i4) | z | ((i6 & 256) != 0 && i2 == i4) | ((i6 & 16) != 0 && i2 == i5);
        if ((i6 & 4096) != 0 && i2 == i5) {
            z2 = true;
        }
        if (z3 || z2) {
            view.setOnClickListener(this);
        }
    }

    public final void b(MotionLayout motionLayout) {
        int i2 = this.b;
        if (i2 == -1) {
            return;
        }
        View viewFindViewById = motionLayout.findViewById(i2);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
            return;
        }
        Log.e("MotionScene", " (*)  could not find id " + i2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        vn6 vn6Var = this.a;
        c cVar = vn6Var.j;
        MotionLayout motionLayout = cVar.a;
        if (motionLayout.B) {
            if (vn6Var.d == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.I(vn6Var.c);
                    return;
                }
                vn6 vn6Var2 = new vn6(cVar, vn6Var);
                vn6Var2.d = currentState;
                vn6Var2.c = vn6Var.c;
                motionLayout.setTransition(vn6Var2);
                motionLayout.H();
                return;
            }
            vn6 vn6Var3 = cVar.c;
            int i2 = this.c;
            int i3 = i2 & 1;
            boolean z = false;
            boolean z2 = true;
            boolean z3 = (i3 == 0 && (i2 & 256) == 0) ? false : true;
            int i4 = i2 & 16;
            if (i4 == 0 && (i2 & 4096) == 0) {
                z2 = false;
            }
            if (z3 && z2) {
                if (vn6Var3 != vn6Var) {
                    motionLayout.setTransition(vn6Var);
                }
                if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                    z2 = false;
                    z = z3;
                }
            } else {
                z = z3;
            }
            if (vn6Var != vn6Var3) {
                int i5 = vn6Var.c;
                int i6 = vn6Var.d;
                int i7 = motionLayout.x;
                if (i6 == -1) {
                    if (i7 == i5) {
                        return;
                    }
                } else if (i7 != i6 && i7 != i5) {
                    return;
                }
            }
            if (z && i3 != 0) {
                motionLayout.setTransition(vn6Var);
                motionLayout.H();
                return;
            }
            if (z2 && i4 != 0) {
                motionLayout.setTransition(vn6Var);
                motionLayout.r(0.0f);
            } else if (z && (i2 & 256) != 0) {
                motionLayout.setTransition(vn6Var);
                motionLayout.setProgress(1.0f);
            } else {
                if (!z2 || (i2 & 4096) == 0) {
                    return;
                }
                motionLayout.setTransition(vn6Var);
                motionLayout.setProgress(0.0f);
            }
        }
    }
}

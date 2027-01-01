package com.facebook.yoga;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import defpackage.j2b;
import defpackage.my5;
import defpackage.px2;
import defpackage.ql8;
import defpackage.rl8;
import defpackage.sp3;
import defpackage.zg0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@px2
public abstract class YogaNodeJNIBase implements Cloneable {
    public YogaNodeJNIBase a;

    @px2
    private float[] arr;
    public sp3 b;
    public ArrayList c;
    public c d;
    public ql8 e;
    public long f;
    public boolean g;

    @px2
    private int mLayoutDirection;

    public YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.g = true;
        if (j != 0) {
            this.f = j;
        } else {
            j2b.h("Failed to allocate native memory");
            throw null;
        }
    }

    @px2
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i2) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            j2b.h("Cannot replace child. YogaNode does not have children");
            return 0L;
        }
        arrayList.remove(i2);
        this.c.add(i2, yogaNodeJNIBase);
        yogaNodeJNIBase.a = this;
        return yogaNodeJNIBase.f;
    }

    public final YogaDirection a() {
        float[] fArr = this.arr;
        return YogaDirection.fromInt(fArr != null ? (int) fArr[5] : this.mLayoutDirection);
    }

    public final float b() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @px2
    public final float baseline(float f, float f2) {
        rl8 rl8Var = this.e.a;
        SpannableStringBuilder spannableStringBuilder = rl8Var.a0;
        if (spannableStringBuilder != null) {
            Layout layoutJ = rl8Var.J(spannableStringBuilder, f, YogaMeasureMode.EXACTLY);
            return layoutJ.getLineBaseline(layoutJ.getLineCount() - 1);
        }
        j2b.h("Spannable element has not been prepared in onBeforeLayout");
        return 0.0f;
    }

    public final float c(YogaEdge yogaEdge) {
        float[] fArr = this.arr;
        if (fArr != null) {
            int i2 = (int) fArr[0];
            if ((i2 & 2) == 2) {
                int i3 = (i2 & 1) != 1 ? 4 : 0;
                int i4 = 10 - i3;
                switch (d.a[yogaEdge.ordinal()]) {
                    case 1:
                        return this.arr[i4];
                    case 2:
                        return this.arr[11 - i3];
                    case 3:
                        return this.arr[12 - i3];
                    case 4:
                        return this.arr[13 - i3];
                    case 5:
                        YogaDirection yogaDirectionA = a();
                        YogaDirection yogaDirection = YogaDirection.RTL;
                        float[] fArr2 = this.arr;
                        return yogaDirectionA == yogaDirection ? fArr2[12 - i3] : fArr2[i4];
                    case 6:
                        YogaDirection yogaDirectionA2 = a();
                        YogaDirection yogaDirection2 = YogaDirection.RTL;
                        float[] fArr3 = this.arr;
                        return yogaDirectionA2 == yogaDirection2 ? fArr3[i4] : fArr3[12 - i3];
                    default:
                        zg0.p("Cannot get layout paddings of multi-edge shorthands");
                        return 0.0f;
                }
            }
        }
        return 0.0f;
    }

    public final float e() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    public final float f() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    public final float g() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    public final boolean i() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return (((int) fArr[0]) & 16) == 16;
        }
        return this.g;
    }

    public final void j() {
        float[] fArr = this.arr;
        if (fArr != null) {
            fArr[0] = ((int) fArr[0]) & (-17);
        }
        this.g = false;
    }

    public final void k(int i2) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            j2b.h("Trying to remove a child of a YogaNode that does not have children");
            return;
        }
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.remove(i2);
        yogaNodeJNIBase.a = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f, yogaNodeJNIBase.f);
    }

    public final void l() {
        this.d = null;
        this.e = null;
        this.arr = null;
        this.g = true;
        this.mLayoutDirection = 0;
        YogaNative.jni_YGNodeResetJNI(this.f);
    }

    @px2
    public final long measure(float f, int i2, float f2, int i3) {
        c cVar = this.d;
        if (cVar != null) {
            return cVar.a(this, f, YogaMeasureMode.fromInt(i2), f2, YogaMeasureMode.fromInt(i3));
        }
        my5.h("Measure function isn't defined!");
        return 0L;
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }
}

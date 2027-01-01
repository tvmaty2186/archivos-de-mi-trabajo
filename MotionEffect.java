package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.c;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.bm5;
import defpackage.bxb;
import defpackage.gn6;
import defpackage.pl5;
import defpackage.qn6;
import defpackage.teb;
import defpackage.we8;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MotionEffect extends MotionHelper {
    public float m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public int s;
    public int t;

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = 0.1f;
        this.n = 49;
        this.o = 50;
        this.p = 0;
        this.q = 0;
        this.r = true;
        this.s = -1;
        this.t = -1;
        t(context, attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:105:0x0211  */
    /* JADX WARN: Code duplicated, block: B:106:0x0217 A[LOOP:3: B:100:0x01eb->B:106:0x0217, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x021e A[EDGE_INSN: B:118:0x021e->B:107:0x021e BREAK  A[LOOP:3: B:100:0x01eb->B:106:0x0217], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x016e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0173  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:99:0x01df  */
    @Override // androidx.constraintlayout.motion.widget.MotionHelper
    public final void s(MotionLayout motionLayout, HashMap map) {
        pl5 pl5Var;
        pl5 pl5Var2;
        pl5 pl5Var3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        c cVar;
        ArrayList arrayList;
        int size;
        int i7;
        int i8;
        teb tebVar;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i9;
        int[] iArr;
        MotionEffect motionEffect = this;
        HashMap map2 = map;
        int i10 = 1;
        View[] viewArrJ = motionEffect.j((ConstraintLayout) motionEffect.getParent());
        if (viewArrJ == null) {
            bxb.z();
            return;
        }
        pl5 pl5Var4 = new pl5();
        pl5 pl5Var5 = new pl5();
        pl5Var4.f("alpha", Float.valueOf(motionEffect.m));
        pl5Var5.f("alpha", Float.valueOf(motionEffect.m));
        int i11 = motionEffect.n;
        pl5Var4.a = i11;
        pl5Var5.a = motionEffect.o;
        bm5 bm5Var = new bm5();
        bm5Var.a = i11;
        bm5Var.m = 0;
        bm5Var.f("percentX", 0);
        bm5Var.f("percentY", 0);
        bm5 bm5Var2 = new bm5();
        bm5Var2.a = motionEffect.o;
        bm5Var2.m = 0;
        bm5Var2.f("percentX", 1);
        bm5Var2.f("percentY", 1);
        pl5 pl5Var6 = null;
        if (motionEffect.p > 0) {
            pl5Var = new pl5();
            pl5Var2 = new pl5();
            pl5Var.f("translationX", Integer.valueOf(motionEffect.p));
            pl5Var.a = motionEffect.o;
            pl5Var2.f("translationX", 0);
            pl5Var2.a = motionEffect.o - 1;
        } else {
            pl5Var = null;
            pl5Var2 = null;
        }
        if (motionEffect.q > 0) {
            pl5Var6 = new pl5();
            pl5Var3 = new pl5();
            pl5Var6.f("translationY", Integer.valueOf(motionEffect.q));
            pl5Var6.a = motionEffect.o;
            pl5Var3.f("translationY", 0);
            pl5Var3.a = motionEffect.o - 1;
        } else {
            pl5Var3 = null;
        }
        int i12 = motionEffect.t;
        if (i12 == -1) {
            int[] iArr2 = new int[4];
            int i13 = 0;
            i3 = 3;
            i4 = 2;
            while (i13 < viewArrJ.length) {
                gn6 gn6Var = (gn6) map2.get(viewArrJ[i13]);
                if (gn6Var == null) {
                    iArr = iArr2;
                    i9 = i10;
                } else {
                    i9 = i10;
                    qn6 qn6Var = gn6Var.g;
                    float f = qn6Var.e;
                    qn6 qn6Var2 = gn6Var.f;
                    iArr = iArr2;
                    float f2 = f - qn6Var2.e;
                    float f3 = qn6Var.f - qn6Var2.f;
                    if (f3 < 0.0f) {
                        iArr[i9] = iArr[i9] + 1;
                    }
                    if (f3 > 0.0f) {
                        iArr[0] = iArr[0] + 1;
                    }
                    if (f2 > 0.0f) {
                        iArr[3] = iArr[3] + 1;
                    }
                    if (f2 < 0.0f) {
                        iArr[2] = iArr[2] + 1;
                    }
                }
                i13++;
                i10 = i9;
                iArr2 = iArr;
            }
            int[] iArr3 = iArr2;
            i2 = i10;
            int i14 = iArr3[0];
            i12 = 0;
            while (i10 < 4) {
                int i15 = iArr3[i10];
                if (i14 < i15) {
                    i12 = i10;
                    i14 = i15;
                }
                i10++;
            }
        } else {
            i2 = 1;
            i3 = 3;
            i4 = 2;
        }
        int i16 = 0;
        while (i16 < viewArrJ.length) {
            gn6 gn6Var2 = (gn6) map2.get(viewArrJ[i16]);
            if (gn6Var2 == null) {
                i5 = i16;
            } else {
                qn6 qn6Var3 = gn6Var2.g;
                float f4 = qn6Var3.e;
                qn6 qn6Var4 = gn6Var2.f;
                i5 = i16;
                float f5 = f4 - qn6Var4.e;
                float f6 = qn6Var3.f - qn6Var4.f;
                if (i12 == 0) {
                    if (f6 <= 0.0f || (motionEffect.r && f5 != 0.0f)) {
                        i6 = motionEffect.s;
                        if (i6 == -1) {
                            gn6Var2.a(pl5Var4);
                            gn6Var2.a(pl5Var5);
                            gn6Var2.a(bm5Var);
                            gn6Var2.a(bm5Var2);
                            if (motionEffect.p > 0) {
                                gn6Var2.a(pl5Var);
                                gn6Var2.a(pl5Var2);
                            }
                            if (motionEffect.q > 0) {
                                gn6Var2.a(pl5Var6);
                                gn6Var2.a(pl5Var3);
                            }
                        } else {
                            cVar = motionLayout.s;
                            if (cVar != null) {
                                arrayList = (ArrayList) cVar.q.c;
                                size = arrayList.size();
                                i7 = 0;
                                while (true) {
                                    if (i7 < size) {
                                        Object obj = arrayList.get(i7);
                                        i8 = i7 + 1;
                                        tebVar = (teb) obj;
                                        arrayList2 = arrayList;
                                        if (tebVar.a == i6) {
                                            arrayList3 = (ArrayList) tebVar.f.a.get(-1);
                                            if (arrayList3 != null) {
                                                break;
                                            }
                                            gn6Var2.w.addAll(arrayList3);
                                            break;
                                        }
                                        arrayList = arrayList2;
                                        i7 = i8;
                                    }
                                }
                            }
                        }
                        i16 = i5 + 1;
                        map2 = map;
                        i3 = 3;
                        i4 = 2;
                        i2 = 1;
                        motionEffect = this;
                    }
                } else if (i12 == i2) {
                    if (f6 >= 0.0f || (motionEffect.r && f5 != 0.0f)) {
                        i6 = motionEffect.s;
                        if (i6 == -1) {
                            gn6Var2.a(pl5Var4);
                            gn6Var2.a(pl5Var5);
                            gn6Var2.a(bm5Var);
                            gn6Var2.a(bm5Var2);
                            if (motionEffect.p > 0) {
                                gn6Var2.a(pl5Var);
                                gn6Var2.a(pl5Var2);
                            }
                            if (motionEffect.q > 0) {
                                gn6Var2.a(pl5Var6);
                                gn6Var2.a(pl5Var3);
                            }
                        } else {
                            cVar = motionLayout.s;
                            if (cVar != null) {
                                arrayList = (ArrayList) cVar.q.c;
                                size = arrayList.size();
                                i7 = 0;
                                while (true) {
                                    if (i7 < size) {
                                        Object obj2 = arrayList.get(i7);
                                        i8 = i7 + 1;
                                        tebVar = (teb) obj2;
                                        arrayList2 = arrayList;
                                        if (tebVar.a == i6) {
                                            arrayList3 = (ArrayList) tebVar.f.a.get(-1);
                                            if (arrayList3 != null) {
                                                break;
                                                break;
                                            } else {
                                                gn6Var2.w.addAll(arrayList3);
                                                break;
                                                break;
                                            }
                                        }
                                        arrayList = arrayList2;
                                        i7 = i8;
                                    }
                                }
                            }
                        }
                        i16 = i5 + 1;
                        map2 = map;
                        i3 = 3;
                        i4 = 2;
                        i2 = 1;
                        motionEffect = this;
                    }
                } else if (i12 != i4) {
                    if (i12 != i3 || f5 <= 0.0f || (motionEffect.r && f6 != 0.0f)) {
                        i6 = motionEffect.s;
                        if (i6 == -1) {
                            gn6Var2.a(pl5Var4);
                            gn6Var2.a(pl5Var5);
                            gn6Var2.a(bm5Var);
                            gn6Var2.a(bm5Var2);
                            if (motionEffect.p > 0) {
                                gn6Var2.a(pl5Var);
                                gn6Var2.a(pl5Var2);
                            }
                            if (motionEffect.q > 0) {
                                gn6Var2.a(pl5Var6);
                                gn6Var2.a(pl5Var3);
                            }
                        } else {
                            cVar = motionLayout.s;
                            if (cVar != null) {
                                arrayList = (ArrayList) cVar.q.c;
                                size = arrayList.size();
                                i7 = 0;
                                while (true) {
                                    if (i7 < size) {
                                        Object obj3 = arrayList.get(i7);
                                        i8 = i7 + 1;
                                        tebVar = (teb) obj3;
                                        arrayList2 = arrayList;
                                        if (tebVar.a == i6) {
                                            arrayList3 = (ArrayList) tebVar.f.a.get(-1);
                                            if (arrayList3 != null) {
                                                break;
                                                break;
                                            } else {
                                                gn6Var2.w.addAll(arrayList3);
                                                break;
                                                break;
                                            }
                                        }
                                        arrayList = arrayList2;
                                        i7 = i8;
                                    }
                                }
                            }
                        }
                    }
                    i16 = i5 + 1;
                    map2 = map;
                    i3 = 3;
                    i4 = 2;
                    i2 = 1;
                    motionEffect = this;
                } else if (f5 >= 0.0f || (motionEffect.r && f6 != 0.0f)) {
                    i6 = motionEffect.s;
                    if (i6 == -1) {
                        gn6Var2.a(pl5Var4);
                        gn6Var2.a(pl5Var5);
                        gn6Var2.a(bm5Var);
                        gn6Var2.a(bm5Var2);
                        if (motionEffect.p > 0) {
                            gn6Var2.a(pl5Var);
                            gn6Var2.a(pl5Var2);
                        }
                        if (motionEffect.q > 0) {
                            gn6Var2.a(pl5Var6);
                            gn6Var2.a(pl5Var3);
                        }
                    } else {
                        cVar = motionLayout.s;
                        if (cVar != null) {
                            arrayList = (ArrayList) cVar.q.c;
                            size = arrayList.size();
                            i7 = 0;
                            while (true) {
                                if (i7 < size) {
                                    Object obj4 = arrayList.get(i7);
                                    i8 = i7 + 1;
                                    tebVar = (teb) obj4;
                                    arrayList2 = arrayList;
                                    if (tebVar.a == i6) {
                                        arrayList3 = (ArrayList) tebVar.f.a.get(-1);
                                        if (arrayList3 != null) {
                                            break;
                                            break;
                                        } else {
                                            gn6Var2.w.addAll(arrayList3);
                                            break;
                                            break;
                                        }
                                    }
                                    arrayList = arrayList2;
                                    i7 = i8;
                                }
                            }
                        }
                    }
                    i16 = i5 + 1;
                    map2 = map;
                    i3 = 3;
                    i4 = 2;
                    i2 = 1;
                    motionEffect = this;
                }
            }
            i16 = i5 + 1;
            map2 = map;
            i3 = 3;
            i4 = 2;
            i2 = 1;
            motionEffect = this;
        }
    }

    public final void t(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, we8.o);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 3) {
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, this.n);
                    this.n = i3;
                    this.n = Math.max(Math.min(i3, 99), 0);
                } else if (index == 1) {
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, this.o);
                    this.o = i4;
                    this.o = Math.max(Math.min(i4, 99), 0);
                } else if (index == 5) {
                    this.p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.p);
                } else if (index == 6) {
                    this.q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.q);
                } else if (index == 0) {
                    this.m = typedArrayObtainStyledAttributes.getFloat(index, this.m);
                } else if (index == 2) {
                    this.t = typedArrayObtainStyledAttributes.getInt(index, this.t);
                } else if (index == 4) {
                    this.r = typedArrayObtainStyledAttributes.getBoolean(index, this.r);
                } else if (index == 7) {
                    this.s = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
                }
            }
            int i5 = this.n;
            int i6 = this.o;
            if (i5 == i6) {
                if (i5 > 0) {
                    this.n = i5 - 1;
                } else {
                    this.o = i6 + 1;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.m = 0.1f;
        this.n = 49;
        this.o = 50;
        this.p = 0;
        this.q = 0;
        this.r = true;
        this.s = -1;
        this.t = -1;
        t(context, attributeSet);
    }
}

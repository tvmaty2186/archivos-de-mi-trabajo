package defpackage;

import android.view.animation.AnimationUtils;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ija extends pja {
    public long a = -1;
    public boolean b;
    public boolean c;
    public ws9 d;
    public final wj1 e;
    public im0 f;
    public final /* synthetic */ TransitionSet g;

    public ija(TransitionSet transitionSet) {
        this.g = transitionSet;
        wj1 wj1Var = new wj1(18);
        long[] jArr = new long[20];
        wj1Var.c = jArr;
        wj1Var.d = new float[20];
        wj1Var.b = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.e = wj1Var;
    }

    @Override // defpackage.pja, defpackage.mja
    public final void g(Transition transition) {
        this.c = true;
    }

    public final void h() {
        if (this.d != null) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.a;
        wj1 wj1Var = this.e;
        int i2 = wj1Var.b;
        float[] fArr = (float[]) wj1Var.d;
        long[] jArr = (long[]) wj1Var.c;
        char c = 20;
        int i3 = (i2 + 1) % 20;
        wj1Var.b = i3;
        jArr[i3] = jCurrentAnimationTimeMillis;
        fArr[i3] = f;
        uq3 uq3Var = new uq3();
        float fSqrt = 0.0f;
        uq3Var.a = 0.0f;
        this.d = new ws9(uq3Var);
        xs9 xs9Var = new xs9();
        xs9Var.b = 1.0d;
        int i4 = 0;
        xs9Var.c = false;
        xs9Var.a(200.0f);
        ws9 ws9Var = this.d;
        ws9Var.m = xs9Var;
        ws9Var.b = this.a;
        ws9Var.c = true;
        ArrayList arrayList = ws9Var.l;
        if (ws9Var.f) {
            zg0.v("Error: Update listeners must be added beforethe animation.");
            return;
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        ws9 ws9Var2 = this.d;
        int i5 = wj1Var.b;
        long j = Long.MIN_VALUE;
        if (i5 != 0 || jArr[i5] != Long.MIN_VALUE) {
            long j2 = jArr[i5];
            long j3 = j2;
            while (true) {
                long j4 = jArr[i5];
                if (j4 == j) {
                    break;
                }
                float f2 = j2 - j4;
                float fAbs = Math.abs(j4 - j3);
                if (f2 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                if (i5 == 0) {
                    i5 = 20;
                }
                i5--;
                i4++;
                if (i4 >= 20) {
                    break;
                }
                j3 = j4;
                j = Long.MIN_VALUE;
            }
            if (i4 >= 2) {
                int i6 = wj1Var.b;
                float f3 = 1000.0f;
                if (i4 == 2) {
                    int i7 = i6 == 0 ? 19 : i6 - 1;
                    float f4 = jArr[i6] - jArr[i7];
                    if (f4 != 0.0f) {
                        fSqrt = ((fArr[i6] - fArr[i7]) / f4) * 1000.0f;
                    }
                } else {
                    int i8 = ((i6 - i4) + 21) % 20;
                    int i9 = (i6 + 21) % 20;
                    long j5 = jArr[i8];
                    float f5 = fArr[i8];
                    int i10 = i8 + 1;
                    int i11 = i10 % 20;
                    float f6 = 0.0f;
                    while (i11 != i9) {
                        long j6 = jArr[i11];
                        float f7 = fSqrt;
                        int i12 = i9;
                        float f8 = j6 - j5;
                        if (f8 != f7) {
                            float f9 = fArr[i11];
                            float f10 = (f9 - f5) / f8;
                            float fAbs2 = (Math.abs(f10) * (f10 - ((float) (Math.sqrt(2.0f * Math.abs(f6)) * ((double) Math.signum(f6)))))) + f6;
                            if (i11 == i10) {
                                fAbs2 *= 0.5f;
                            }
                            f6 = fAbs2;
                            f5 = f9;
                            j5 = j6;
                        }
                        i11 = (i11 + 1) % 20;
                        fSqrt = f7;
                        i9 = i12;
                        c = c;
                        f3 = f3;
                    }
                    fSqrt = ((float) (Math.sqrt(Math.abs(f6) * 2.0f) * ((double) Math.signum(f6)))) * f3;
                }
            }
        }
        ws9Var2.a = fSqrt;
        ws9 ws9Var3 = this.d;
        ws9Var3.g = this.g.y + 1;
        ws9Var3.f4518h = -1.0f;
        ws9Var3.j = 4.0f;
        hja hjaVar = new hja(this);
        ArrayList arrayList2 = ws9Var3.k;
        if (arrayList2.contains(hjaVar)) {
            return;
        }
        arrayList2.add(hjaVar);
    }
}

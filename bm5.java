package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bm5 extends kl5 {
    public int e = -1;
    public String f = null;
    public int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f366h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f367i = Float.NaN;
    public float j = Float.NaN;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public int m = 0;

    @Override // defpackage.kl5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final kl5 clone() {
        bm5 bm5Var = new bm5();
        bm5Var.a = this.a;
        bm5Var.b = this.b;
        bm5Var.c = this.c;
        bm5Var.d = this.d;
        bm5Var.f = this.f;
        bm5Var.g = this.g;
        bm5Var.f366h = this.f366h;
        bm5Var.f367i = this.f367i;
        bm5Var.j = Float.NaN;
        bm5Var.k = this.k;
        bm5Var.l = this.l;
        return bm5Var;
    }

    @Override // defpackage.kl5
    public final void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, we8.k);
        SparseIntArray sparseIntArray = am5.a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = am5.a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (MotionLayout.H0) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                        this.b = resourceId;
                        if (resourceId == -1) {
                            this.c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                    }
                    break;
                case 2:
                    this.a = typedArrayObtainStyledAttributes.getInt(index, this.a);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f = a53.d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.e = typedArrayObtainStyledAttributes.getInteger(index, this.e);
                    break;
                case 5:
                    this.f366h = typedArrayObtainStyledAttributes.getInt(index, this.f366h);
                    break;
                case 6:
                    this.k = typedArrayObtainStyledAttributes.getFloat(index, this.k);
                    break;
                case 7:
                    this.l = typedArrayObtainStyledAttributes.getFloat(index, this.l);
                    break;
                case 8:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                    this.f367i = f;
                    this.j = f;
                    break;
                case 9:
                    this.m = typedArrayObtainStyledAttributes.getInt(index, this.m);
                    break;
                case 10:
                    this.g = typedArrayObtainStyledAttributes.getInt(index, this.g);
                    break;
                case 11:
                    this.f367i = typedArrayObtainStyledAttributes.getFloat(index, this.f367i);
                    break;
                case 12:
                    this.j = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                    break;
                default:
                    Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
            }
        }
        if (this.a == -1) {
            Log.e("KeyPosition", "no frame position");
        }
    }

    public final void f(String str, Object obj) {
        switch (str) {
            case "transitionEasing":
                this.f = obj.toString();
                break;
            case "percentWidth":
                this.f367i = kl5.e((Number) obj);
                break;
            case "percentHeight":
                this.j = kl5.e((Number) obj);
                break;
            case "drawPath":
                Number number = (Number) obj;
                this.f366h = number instanceof Integer ? ((Integer) number).intValue() : Integer.parseInt(number.toString());
                break;
            case "sizePercent":
                float fE = kl5.e((Number) obj);
                this.f367i = fE;
                this.j = fE;
                break;
            case "percentX":
                this.k = kl5.e((Number) obj);
                break;
            case "percentY":
                this.l = kl5.e((Number) obj);
                break;
        }
    }

    @Override // defpackage.kl5
    public final void b(HashSet hashSet) {
    }
}

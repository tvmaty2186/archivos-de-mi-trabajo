package defpackage;

import com.google.android.flexbox.FlexboxLayoutManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class eq3 {
    public int a;
    public int b;
    public int c;
    public int d = 0;
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FlexboxLayoutManager f2709h;

    public eq3(FlexboxLayoutManager flexboxLayoutManager) {
        this.f2709h = flexboxLayoutManager;
    }

    public static void a(eq3 eq3Var) {
        FlexboxLayoutManager flexboxLayoutManager = eq3Var.f2709h;
        if (!flexboxLayoutManager.j() && flexboxLayoutManager.e) {
            eq3Var.c = eq3Var.e ? flexboxLayoutManager.m.g() : flexboxLayoutManager.getWidth() - flexboxLayoutManager.m.k();
            return;
        }
        boolean z = eq3Var.e;
        sh7 sh7Var = flexboxLayoutManager.m;
        eq3Var.c = z ? sh7Var.g() : sh7Var.k();
    }

    public static void b(eq3 eq3Var) {
        eq3Var.a = -1;
        eq3Var.b = -1;
        eq3Var.c = Integer.MIN_VALUE;
        eq3Var.f = false;
        eq3Var.g = false;
        FlexboxLayoutManager flexboxLayoutManager = eq3Var.f2709h;
        boolean zJ = flexboxLayoutManager.j();
        int i2 = flexboxLayoutManager.b;
        if (zJ) {
            if (i2 == 0) {
                eq3Var.e = flexboxLayoutManager.a == 1;
                return;
            } else {
                eq3Var.e = i2 == 2;
                return;
            }
        }
        if (i2 == 0) {
            eq3Var.e = flexboxLayoutManager.a == 3;
        } else {
            eq3Var.e = i2 == 2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.a);
        sb.append(", mFlexLinePosition=");
        sb.append(this.b);
        sb.append(", mCoordinate=");
        sb.append(this.c);
        sb.append(", mPerpendicularCoordinate=");
        sb.append(this.d);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.e);
        sb.append(", mValid=");
        sb.append(this.f);
        sb.append(", mAssignedFromSavedState=");
        return v10.k(sb, this.g, '}');
    }
}

package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a83 extends hya {
    public final z73 j;

    public a83(TextView textView) {
        this.j = new z73(textView);
    }

    @Override // defpackage.hya
    public final InputFilter[] C(InputFilter[] inputFilterArr) {
        return !(m73.k != null) ? inputFilterArr : this.j.C(inputFilterArr);
    }

    @Override // defpackage.hya
    public final boolean S() {
        return this.j.l;
    }

    @Override // defpackage.hya
    public final void m0(boolean z) {
        if (m73.k != null) {
            this.j.m0(z);
        }
    }

    @Override // defpackage.hya
    public final void n0(boolean z) {
        boolean z2 = m73.k != null;
        z73 z73Var = this.j;
        if (z2) {
            z73Var.n0(z);
        } else {
            z73Var.l = z;
        }
    }

    @Override // defpackage.hya
    public final TransformationMethod w0(TransformationMethod transformationMethod) {
        return !(m73.k != null) ? transformationMethod : this.j.w0(transformationMethod);
    }
}

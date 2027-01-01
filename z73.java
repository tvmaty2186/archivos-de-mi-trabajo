package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z73 extends hya {
    public final TextView j;
    public final v73 k;
    public boolean l = true;

    public z73(TextView textView) {
        this.j = textView;
        this.k = new v73(textView);
    }

    @Override // defpackage.hya
    public final InputFilter[] C(InputFilter[] inputFilterArr) {
        if (!this.l) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i2 = 0; i2 < inputFilterArr.length; i2++) {
                InputFilter inputFilter = inputFilterArr[i2];
                if (inputFilter instanceof v73) {
                    sparseArray.put(i2, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (sparseArray.indexOfKey(i4) < 0) {
                    inputFilterArr2[i3] = inputFilterArr[i4];
                    i3++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i5 = 0;
        while (true) {
            v73 v73Var = this.k;
            if (i5 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = v73Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i5] == v73Var) {
                return inputFilterArr;
            }
            i5++;
        }
    }

    @Override // defpackage.hya
    public final boolean S() {
        return this.l;
    }

    @Override // defpackage.hya
    public final void m0(boolean z) {
        if (z) {
            TextView textView = this.j;
            textView.setTransformationMethod(w0(textView.getTransformationMethod()));
        }
    }

    @Override // defpackage.hya
    public final void n0(boolean z) {
        this.l = z;
        TextView textView = this.j;
        textView.setTransformationMethod(w0(textView.getTransformationMethod()));
        textView.setFilters(C(textView.getFilters()));
    }

    @Override // defpackage.hya
    public final TransformationMethod w0(TransformationMethod transformationMethod) {
        if (this.l) {
            return ((transformationMethod instanceof d83) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new d83(transformationMethod);
        }
        return transformationMethod instanceof d83 ? ((d83) transformationMethod).a : transformationMethod;
    }
}

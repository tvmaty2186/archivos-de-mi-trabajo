package defpackage;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class iu {
    public final TextView a;
    public final opb b;

    public iu(TextView textView) {
        this.a = textView;
        this.b = new opb(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((hya) this.b.b).C(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, ef8.j, i2, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z) {
        ((hya) this.b.b).m0(z);
    }

    public final void d(boolean z) {
        ((hya) this.b.b).n0(z);
    }
}

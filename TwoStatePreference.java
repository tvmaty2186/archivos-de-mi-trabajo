package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TwoStatePreference extends Preference {
    public boolean m;
    public CharSequence n;
    public CharSequence o;
    public boolean p;
    public boolean q;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new g();
        public final boolean a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.a ? 1 : 0);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, 0);
    }

    @Override // androidx.preference.Preference
    public final void f() {
        k(!this.m);
    }

    @Override // androidx.preference.Preference
    public final Object g(TypedArray typedArray, int i2) {
        return Boolean.valueOf(typedArray.getBoolean(i2, false));
    }

    @Override // androidx.preference.Preference
    public final boolean j() {
        boolean z = this.q;
        boolean z2 = this.m;
        if (!z) {
            z2 = !z2;
        }
        return z2 || super.j();
    }

    public final void k(boolean z) {
        boolean z2 = this.m != z;
        if (z2 || !this.p) {
            this.m = z;
            this.p = true;
            if (z2) {
                e(j());
                d();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public final void l(View view) {
        boolean z;
        int i2;
        CharSequence charSequenceA;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.m || TextUtils.isEmpty(this.n)) {
                if (this.m || TextUtils.isEmpty(this.o)) {
                    z = true;
                } else {
                    textView.setText(this.o);
                }
                if (z) {
                    charSequenceA = a();
                    if (!TextUtils.isEmpty(charSequenceA)) {
                        textView.setText(charSequenceA);
                        z = false;
                    }
                }
                i2 = z ? 8 : 0;
                if (i2 != textView.getVisibility()) {
                    textView.setVisibility(i2);
                }
            }
            textView.setText(this.n);
            z = false;
            if (z) {
                charSequenceA = a();
                if (!TextUtils.isEmpty(charSequenceA)) {
                    textView.setText(charSequenceA);
                    z = false;
                }
            }
            if (z) {
            }
            if (i2 != textView.getVisibility()) {
                textView.setVisibility(i2);
            }
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}

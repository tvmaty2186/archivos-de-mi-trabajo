package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.R;
import defpackage.bf8;
import defpackage.f6c;
import defpackage.ll4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ListPreference extends DialogPreference {
    public final CharSequence[] m;
    public final CharSequence[] n;
    public String o;
    public final String p;
    public boolean q;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();
        public final String a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeString(this.a);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bf8.d, i2, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.m = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.n = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            if (ll4.e == null) {
                ll4.e = new ll4(12);
            }
            this.l = ll4.e;
            d();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, bf8.f, i2, 0);
        String string = typedArrayObtainStyledAttributes2.getString(33);
        this.p = string == null ? typedArrayObtainStyledAttributes2.getString(7) : string;
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        int length;
        CharSequence[] charSequenceArr;
        CharSequence[] charSequenceArr2;
        ll4 ll4Var = this.l;
        if (ll4Var != null) {
            return ll4Var.H(this);
        }
        String str = this.o;
        if (str != null && (charSequenceArr2 = this.n) != null) {
            length = charSequenceArr2.length - 1;
            while (true) {
                if (length < 0) {
                    length = -1;
                    break;
                }
                if (charSequenceArr2[length].equals(str)) {
                    break;
                }
                length--;
            }
        } else {
            length = -1;
            break;
        }
        CharSequence charSequence = (length < 0 || (charSequenceArr = this.m) == null) ? null : charSequenceArr[length];
        CharSequence charSequenceA = super.a();
        String str2 = this.p;
        if (str2 != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            String str3 = String.format(str2, charSequence);
            if (!TextUtils.equals(str3, charSequenceA)) {
                return str3;
            }
        }
        return charSequenceA;
    }

    @Override // androidx.preference.Preference
    public final Object g(TypedArray typedArray, int i2) {
        return typedArray.getString(i2);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, f6c.r(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}

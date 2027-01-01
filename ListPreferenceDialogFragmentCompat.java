package androidx.preference;

import android.os.Bundle;
import defpackage.di;
import defpackage.vu5;
import defpackage.zh;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence[] f244i;
    public CharSequence[] j;

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void l(boolean z) {
        int i2;
        if (!z || (i2 = this.f243h) < 0) {
            return;
        }
        this.j[i2].toString();
        j();
        throw null;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void m(di diVar) {
        CharSequence[] charSequenceArr = this.f244i;
        int i2 = this.f243h;
        vu5 vu5Var = new vu5(this);
        zh zhVar = diVar.a;
        zhVar.n = charSequenceArr;
        zhVar.p = vu5Var;
        zhVar.u = i2;
        zhVar.t = true;
        zhVar.g = null;
        zhVar.f4737h = null;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f243h = bundle.getInt("ListPreferenceDialogFragment.index", 0);
        this.f244i = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
        this.j = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f243h);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f244i);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.j);
    }
}

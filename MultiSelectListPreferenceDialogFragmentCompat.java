package androidx.preference;

import android.os.Bundle;
import defpackage.di;
import defpackage.jq6;
import defpackage.zh;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MultiSelectListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashSet f245h = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f246i;
    public CharSequence[] j;
    public CharSequence[] k;

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void l(boolean z) {
        if (z && this.f246i) {
            j();
            throw null;
        }
        this.f246i = false;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public final void m(di diVar) {
        int length = this.k.length;
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            zArr[i2] = this.f245h.contains(this.k[i2].toString());
        }
        CharSequence[] charSequenceArr = this.j;
        jq6 jq6Var = new jq6(this);
        zh zhVar = diVar.a;
        zhVar.n = charSequenceArr;
        zhVar.v = jq6Var;
        zhVar.r = zArr;
        zhVar.s = true;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        HashSet hashSet = this.f245h;
        hashSet.clear();
        hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
        this.f246i = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
        this.j = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
        this.k = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.f245h));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.f246i);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.j);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.k);
    }
}

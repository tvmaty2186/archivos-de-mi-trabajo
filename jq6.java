package defpackage;

import android.content.DialogInterface;
import androidx.preference.MultiSelectListPreferenceDialogFragmentCompat;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jq6 implements DialogInterface.OnMultiChoiceClickListener {
    public final /* synthetic */ MultiSelectListPreferenceDialogFragmentCompat a;

    public jq6(MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat) {
        this.a = multiSelectListPreferenceDialogFragmentCompat;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i2, boolean z) {
        MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat = this.a;
        HashSet hashSet = multiSelectListPreferenceDialogFragmentCompat.f245h;
        boolean z2 = multiSelectListPreferenceDialogFragmentCompat.f246i;
        if (z) {
            multiSelectListPreferenceDialogFragmentCompat.f246i = hashSet.add(multiSelectListPreferenceDialogFragmentCompat.k[i2].toString()) | z2;
        } else {
            multiSelectListPreferenceDialogFragmentCompat.f246i = hashSet.remove(multiSelectListPreferenceDialogFragmentCompat.k[i2].toString()) | z2;
        }
    }
}

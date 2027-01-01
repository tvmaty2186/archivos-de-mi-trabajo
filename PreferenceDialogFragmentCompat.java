package androidx.preference;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.di;
import defpackage.ei;
import defpackage.j2b;
import defpackage.zh;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PreferenceDialogFragmentCompat extends DialogFragment implements DialogInterface.OnClickListener {
    public CharSequence a;
    public CharSequence b;
    public CharSequence c;
    public CharSequence d;
    public int e;
    public BitmapDrawable f;
    public int g;

    public final DialogPreference j() {
        getArguments().getString(TJKeyValueStorageKt.KEY);
        ((PreferenceFragmentCompat) getTargetFragment()).getClass();
        return null;
    }

    public void k(View view) {
        int i2;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.d;
            if (TextUtils.isEmpty(charSequence)) {
                i2 = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i2 = 0;
            }
            if (viewFindViewById.getVisibility() != i2) {
                viewFindViewById.setVisibility(i2);
            }
        }
    }

    public abstract void l(boolean z);

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        this.g = i2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!(getTargetFragment() instanceof PreferenceFragmentCompat)) {
            j2b.h("Target fragment must implement TargetFragment interface");
            return;
        }
        getArguments().getString(TJKeyValueStorageKt.KEY);
        bundle.getClass();
        this.a = bundle.getCharSequence("PreferenceDialogFragment.title");
        this.b = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
        this.c = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
        this.d = bundle.getCharSequence("PreferenceDialogFragment.message");
        this.e = bundle.getInt("PreferenceDialogFragment.layout", 0);
        Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
        if (bitmap != null) {
            this.f = new BitmapDrawable(getResources(), bitmap);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        this.g = -2;
        di title = new di(activity).setTitle(this.a);
        BitmapDrawable bitmapDrawable = this.f;
        zh zhVar = title.a;
        zhVar.c = bitmapDrawable;
        zhVar.g = this.b;
        zhVar.f4737h = this;
        zhVar.f4738i = this.c;
        zhVar.j = this;
        int i2 = this.e;
        View viewInflate = i2 != 0 ? getLayoutInflater().inflate(i2, (ViewGroup) null) : null;
        if (viewInflate != null) {
            k(viewInflate);
            title.setView(viewInflate);
        } else {
            title.a.f = this.d;
        }
        m(title);
        ei eiVarCreate = title.create();
        if (this instanceof EditTextPreferenceDialogFragmentCompat) {
            eiVarCreate.getWindow().setSoftInputMode(5);
        }
        return eiVarCreate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        l(this.g == -1);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.a);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.b);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.c);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.d);
        bundle.putInt("PreferenceDialogFragment.layout", this.e);
        BitmapDrawable bitmapDrawable = this.f;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    public void m(di diVar) {
    }
}

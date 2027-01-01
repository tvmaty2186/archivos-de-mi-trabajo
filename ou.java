package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ou implements tu, DialogInterface.OnClickListener {
    public ei a;
    public pu b;
    public CharSequence c;
    public final /* synthetic */ AppCompatSpinner d;

    public ou(AppCompatSpinner appCompatSpinner) {
        this.d = appCompatSpinner;
    }

    @Override // defpackage.tu
    public final boolean a() {
        ei eiVar = this.a;
        if (eiVar != null) {
            return eiVar.isShowing();
        }
        return false;
    }

    @Override // defpackage.tu
    public final void b(int i2) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.tu
    public final void c(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.tu
    public final void dismiss() {
        ei eiVar = this.a;
        if (eiVar != null) {
            eiVar.dismiss();
            this.a = null;
        }
    }

    @Override // defpackage.tu
    public final void e(int i2, int i3) {
        if (this.b == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.d;
        di diVar = new di(appCompatSpinner.getPopupContext());
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            diVar.setTitle(charSequence);
        }
        pu puVar = this.b;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        zh zhVar = diVar.a;
        zhVar.o = puVar;
        zhVar.p = this;
        zhVar.u = selectedItemPosition;
        zhVar.t = true;
        ei eiVarCreate = diVar.create();
        this.a = eiVarCreate;
        AlertController$RecycleListView alertController$RecycleListView = eiVarCreate.f.f;
        alertController$RecycleListView.setTextDirection(i2);
        alertController$RecycleListView.setTextAlignment(i3);
        this.a.show();
    }

    @Override // defpackage.tu
    public final int f() {
        return 0;
    }

    @Override // defpackage.tu
    public final int g() {
        return 0;
    }

    @Override // defpackage.tu
    public final Drawable getBackground() {
        return null;
    }

    @Override // defpackage.tu
    public final void i(int i2) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.tu
    public final CharSequence j() {
        return this.c;
    }

    @Override // defpackage.tu
    public final void k(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // defpackage.tu
    public final void l(ListAdapter listAdapter) {
        this.b = (pu) listAdapter;
    }

    @Override // defpackage.tu
    public final void m(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        AppCompatSpinner appCompatSpinner = this.d;
        appCompatSpinner.setSelection(i2);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i2, this.b.getItemId(i2));
        }
        dismiss();
    }
}

package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.appcompat.widget.SearchView;
import androidx.preference.DropDownPreference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j23 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j23(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i2, long j) {
        i23 i23Var;
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                DropDownPreference dropDownPreference = (DropDownPreference) obj;
                if (i2 >= 0) {
                    String string = dropDownPreference.n[i2].toString();
                    if (!string.equals(dropDownPreference.o)) {
                        boolean zEquals = TextUtils.equals(dropDownPreference.o, string);
                        if (!zEquals || !dropDownPreference.q) {
                            dropDownPreference.o = string;
                            dropDownPreference.q = true;
                            if (!zEquals) {
                                dropDownPreference.d();
                            }
                        }
                    }
                }
                break;
            case 1:
                if (i2 != -1 && (i23Var = ((ListPopupWindow) obj).c) != null) {
                    i23Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) obj).o(i2);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i2 = this.a;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    private final void c(AdapterView adapterView) {
    }
}

package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.newleaf.app.android.victor.dialog.ScoringDialog;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.search.SearchViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ct8 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ct8(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.a;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        mr6 mr6Var;
        int i5 = this.a;
        int i6 = 8;
        Object obj = this.b;
        switch (i5) {
            case 0:
                int i7 = ReportActivity.L;
                fu8 fu8Var = (fu8) ((ReportActivity) obj).D();
                String string = charSequence != null ? charSequence.toString() : null;
                if (string == null) {
                    string = "";
                }
                fu8Var.s = string;
                fu8Var.j.setValue(Boolean.valueOf(fu8Var.j()));
                fu8Var.m();
                break;
            case 1:
                if (charSequence != null) {
                    ScoringDialog scoringDialog = (ScoringDialog) obj;
                    int length = charSequence.length();
                    w7b w7bVar = scoringDialog.c;
                    if (length < 1000) {
                        km2 km2Var = (km2) w7bVar;
                        if (km2Var != null && (textView = km2Var.s) != null) {
                            textView.setVisibility(8);
                            break;
                        }
                    } else {
                        km2 km2Var2 = (km2) w7bVar;
                        if (km2Var2 != null && (textView3 = km2Var2.s) != null) {
                            textView3.setVisibility(0);
                        }
                        km2 km2Var3 = (km2) scoringDialog.c;
                        if (km2Var3 != null && (textView2 = km2Var3.s) != null) {
                            v23 v23Var = new v23();
                            v23Var.a("1000", new it8(9));
                            v23Var.a("/1000", new it8(10));
                            Unit unit = Unit.a;
                            textView2.setText(v23Var.a);
                            break;
                        }
                    }
                }
                break;
            case 2:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.p.getText();
                searchView.V = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.v(!zIsEmpty);
                if (searchView.U && !searchView.N && zIsEmpty) {
                    searchView.u.setVisibility(8);
                    i6 = 0;
                }
                searchView.w.setVisibility(i6);
                searchView.r();
                searchView.u();
                charSequence.toString();
                break;
            case 3:
                ((com.google.android.material.search.SearchView) obj).k.setVisibility(charSequence.length() > 0 ? 0 : 8);
                break;
            case 4:
                h9c h9cVar = (h9c) obj;
                if (h9cVar != null) {
                    ja jaVar = (ja) h9cVar.b;
                    String string2 = jaVar.q.getText().toString();
                    SearchViewModel searchViewModel = jaVar.x;
                    if (searchViewModel != null && (mr6Var = searchViewModel.f2323i) != null) {
                        mr6Var.setValue(string2);
                        break;
                    }
                }
                break;
            default:
                ((Function1) obj).invoke(charSequence);
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void f(Editable editable) {
    }

    private final void g(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void h(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void i(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void j(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void k(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void l(int i2, int i3, int i4, CharSequence charSequence) {
    }
}

package defpackage;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y7 implements qea, jv5, kv5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ y7(int i2, int i3, int i4) {
        this.a = i4;
        this.b = i2;
        this.c = i3;
    }

    @Override // defpackage.qea
    public void c(View view) {
        View viewFindViewById = view.findViewById(R.id.layout_bonus);
        TextView textView = (TextView) view.findViewById(R.id.tv_bonus);
        View viewFindViewById2 = view.findViewById(R.id.layout_coins);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_coins);
        boolean zN0 = xxa.a.n0();
        int i2 = this.b;
        int i3 = this.c;
        if (!zN0) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            if (textView2 != null) {
                v23 v23Var = new v23();
                v23Var.a(Marker.ANY_NON_NULL_MARKER, null);
                v23Var.a(String.valueOf(i2 + i3), null);
                Unit unit = Unit.a;
                textView2.setText(v23Var.a);
                return;
            }
            return;
        }
        if (i2 <= 0) {
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
        } else if (textView2 != null) {
            v23 v23Var2 = new v23();
            v23Var2.a(Marker.ANY_NON_NULL_MARKER, null);
            v23Var2.a(String.valueOf(i2), null);
            Unit unit2 = Unit.a;
            textView2.setText(v23Var2.a);
        }
        if (i3 <= 0) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        } else if (textView != null) {
            v23 v23Var3 = new v23();
            v23Var3.a(Marker.ANY_NON_NULL_MARKER, null);
            v23Var3.a(String.valueOf(i3), null);
            Unit unit3 = Unit.a;
            textView.setText(v23Var3.a);
        }
    }

    @Override // defpackage.jv5
    public void invoke(Object obj) {
        switch (this.a) {
            case 1:
                ((ou7) obj).a(this.b, this.c);
                break;
            default:
                ((pu7) obj).a(this.b, this.c);
                break;
        }
    }
}

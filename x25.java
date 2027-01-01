package defpackage;

import android.text.TextPaint;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x25 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ y25 b;

    public /* synthetic */ x25(y25 y25Var, int i2) {
        this.a = i2;
        this.b = y25Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        y25 y25Var = this.b;
        switch (i2) {
            case 0:
                dz7 dz7Var = y25Var.c;
                LinearLayout linearLayout = dz7Var.z;
                TextView textView = dz7Var.O;
                int width = linearLayout.getWidth();
                if (width > 0) {
                    TextPaint paint = textView.getPaint();
                    CharSequence text = textView.getText();
                    String string = text != null ? text.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    int iMeasureText = (int) (paint.measureText(string) + 0.5f);
                    TextView textView2 = dz7Var.P;
                    int iE = (width - iMeasureText) - goa.e(16.0f);
                    textView2.setMaxWidth(iE >= 0 ? iE : 0);
                }
                break;
            default:
                y25Var.e = null;
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(0);
                break;
        }
        return Unit.a;
    }
}

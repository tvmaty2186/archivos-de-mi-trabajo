package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.newleaf.app.android.victor.R;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yl9 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f4643i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl9(Context context, String str) {
        super(context, R.style.commonDialog);
        context.getClass();
        str.getClass();
        this.f4642h = str;
        this.f4643i = a.b(new nw7(this, 15));
    }

    @Override // defpackage.td0
    public final void h() {
        n(p().q, p().r, 0);
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p().s.setText(this.f4642h);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: xl9
            public final /* synthetic */ yl9 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                yl9 yl9Var = this.b;
                switch (i3) {
                    case 0:
                        yl9Var.dismiss();
                        break;
                    default:
                        yl9Var.dismiss();
                        break;
                }
                return Unit.a;
            }
        }, p().q);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: xl9
            public final /* synthetic */ yl9 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                yl9 yl9Var = this.b;
                switch (i4) {
                    case 0:
                        yl9Var.dismiss();
                        break;
                    default:
                        yl9Var.dismiss();
                        break;
                }
                return Unit.a;
            }
        }, p().t);
        setOnDismissListener(new v71(this, 6));
        n(p().q, p().r, 0);
    }

    public final nm2 p() {
        return (nm2) this.f4643i.getValue();
    }
}

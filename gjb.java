package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.common.vote.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gjb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ View c;

    public /* synthetic */ gjb(c cVar, View view, int i2) {
        this.a = i2;
        this.b = cVar;
        this.c = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        View view = this.c;
        c cVar = this.b;
        switch (i2) {
            case 0:
                if (!cVar.f1934h) {
                    cVar.d(view);
                }
                break;
            default:
                if (!cVar.g) {
                    view.setTranslationY(0.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                break;
        }
        return Unit.a;
    }
}

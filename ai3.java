package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.ad.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ai3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;

    public /* synthetic */ ai3(h hVar, int i2) {
        this.a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                Context context = hVar.a;
                return new xc(context instanceof AppCompatActivity ? (AppCompatActivity) context : null);
            case 1:
                hVar.getClass();
                hVar.d.compareAndSet(true, false);
                return Unit.a;
            case 2:
                hVar.l.run();
                return Unit.a;
            default:
                hVar.g(true);
                return Unit.a;
        }
    }
}

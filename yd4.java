package defpackage;

import com.google.gson.Gson;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yd4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Gson b;

    public /* synthetic */ yd4(Gson gson, int i2) {
        this.a = i2;
        this.b = gson;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return this.b.getAdapter(new ue4());
            case 1:
                return this.b.getAdapter(new le4());
            case 2:
                return this.b.getAdapter(new oe4());
            case 3:
                return this.b.getAdapter(new he4());
            case 4:
                return this.b.getAdapter(new je4());
            case 5:
                return this.b.getAdapter(new k4a());
            case 6:
                return this.b.getAdapter(new w4a());
            case 7:
                return this.b.getAdapter(new q4a());
            case 8:
                return this.b.getAdapter(new s4a());
            case 9:
                return this.b.getAdapter(new ixa());
            case 10:
                return this.b.getAdapter(new oxa());
            case 11:
                return this.b.getAdapter(new axa());
            default:
                return this.b.getAdapter(new jxa());
        }
    }
}

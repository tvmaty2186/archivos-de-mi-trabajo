package defpackage;

import io.adjoe.core.net.a9;
import io.adjoe.core.net.bg;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class vya implements kq5, bg {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ vya(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
    }

    @Override // io.adjoe.core.net.bg
    public void a() {
        a9.a(this.b);
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.getClass();
                break;
            case 1:
                function0.getClass();
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return (String) function0.invoke();
    }
}

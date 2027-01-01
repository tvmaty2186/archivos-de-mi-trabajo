package defpackage;

import com.google.common.reflect.TypeToken;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mma extends t55 {
    public final /* synthetic */ TypeToken c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mma(TypeToken typeToken, Method method) {
        super(method);
        this.c = typeToken;
    }

    @Override // defpackage.t55
    public final TypeToken a() {
        return this.c;
    }

    public final String toString() {
        return this.c + "." + this.b.toString();
    }
}

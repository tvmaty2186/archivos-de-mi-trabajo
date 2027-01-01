package defpackage;

import com.google.common.reflect.TypeToken;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pma extends sma {
    public final /* synthetic */ int c;

    public /* synthetic */ pma(int i2) {
        this.c = i2;
    }

    @Override // defpackage.sma
    public final Iterable c(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getGenericInterfaces();
            default:
                return Arrays.asList(((Class) obj).getInterfaces());
        }
    }

    @Override // defpackage.sma
    public final Class d(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getRawType();
            default:
                return (Class) obj;
        }
    }

    @Override // defpackage.sma
    public final Object e(Object obj) {
        switch (this.c) {
            case 0:
                return ((TypeToken) obj).getGenericSuperclass();
            default:
                return ((Class) obj).getSuperclass();
        }
    }
}

package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface n35 {
    fy0 call();

    fx8 proceed(ou8 ou8Var);

    ou8 request();

    n35 withConnectTimeout(int i2, TimeUnit timeUnit);

    n35 withReadTimeout(int i2, TimeUnit timeUnit);

    n35 withWriteTimeout(int i2, TimeUnit timeUnit);
}

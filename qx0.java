package defpackage;

import android.graphics.Bitmap;
import coil.network.a;
import coil.util.b;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import okhttp3.internal.http.DatesKt;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qx0 {
    public final ou8 a;
    public final a b;
    public final Date c;
    public final String d;
    public final Date e;
    public final String f;
    public final Date g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3996i;
    public final String j;
    public final int k;

    public qx0(ou8 ou8Var, a aVar) {
        int i2;
        this.a = ou8Var;
        this.b = aVar;
        this.k = -1;
        if (aVar != null) {
            this.f3995h = aVar.c;
            this.f3996i = aVar.d;
            zh4 zh4Var = aVar.f;
            int size = zh4Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                String strE = zh4Var.e(i3);
                if (d.q(strE, HttpHeaders.DATE, true)) {
                    String strC = zh4Var.c(HttpHeaders.DATE);
                    this.c = strC != null ? DatesKt.toHttpDateOrNull(strC) : null;
                    this.d = zh4Var.l(i3);
                } else if (d.q(strE, HttpHeaders.EXPIRES, true)) {
                    String strC2 = zh4Var.c(HttpHeaders.EXPIRES);
                    this.g = strC2 != null ? DatesKt.toHttpDateOrNull(strC2) : null;
                } else if (d.q(strE, HttpHeaders.LAST_MODIFIED, true)) {
                    String strC3 = zh4Var.c(HttpHeaders.LAST_MODIFIED);
                    this.e = strC3 != null ? DatesKt.toHttpDateOrNull(strC3) : null;
                    this.f = zh4Var.l(i3);
                } else if (d.q(strE, "ETag", true)) {
                    this.j = zh4Var.l(i3);
                } else if (d.q(strE, "Age", true)) {
                    String strL = zh4Var.l(i3);
                    Bitmap.Config[] configArr = i.a;
                    Long lW0 = StringsKt.w0(strL);
                    if (lW0 != null) {
                        long jLongValue = lW0.longValue();
                        i2 = jLongValue > 2147483647L ? Integer.MAX_VALUE : jLongValue < 0 ? 0 : (int) jLongValue;
                    } else {
                        i2 = -1;
                    }
                    this.k = i2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    public final rx0 a() {
        String string;
        long time;
        int i2;
        ou8 ou8Var = this.a;
        vm4 vm4Var = ou8Var.a;
        a aVar = this.b;
        if (aVar == null) {
            return new rx0(ou8Var, null);
        }
        Lazy lazy = aVar.a;
        if (vm4Var.j && !aVar.e) {
            return new rx0(ou8Var, null);
        }
        lx0 lx0Var = (lx0) lazy.getValue();
        if (ou8Var.a().b || ((lx0) lazy.getValue()).b || Intrinsics.b(aVar.f.c("Vary"), Marker.ANY_MARKER)) {
            return new rx0(ou8Var, null);
        }
        lx0 lx0VarA = ou8Var.a();
        if (!lx0VarA.a) {
            zh4 zh4Var = ou8Var.c;
            String str = "If-Modified-Since";
            if (zh4Var.c("If-Modified-Since") == null && zh4Var.c("If-None-Match") == null) {
                long time2 = this.f3996i;
                Date date = this.c;
                long jMax = date != null ? Math.max(0L, time2 - date.getTime()) : 0L;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                int i3 = this.k;
                if (i3 != -1) {
                    jMax = Math.max(jMax, timeUnit.toMillis(i3));
                }
                long time3 = this.f3995h;
                long jLongValue = jMax + (time2 - time3) + (((Number) b.a.invoke()).longValue() - time2);
                int i4 = ((lx0) lazy.getValue()).c;
                Date date2 = this.e;
                if (i4 != -1) {
                    time = timeUnit.toMillis(i4);
                } else {
                    Date date3 = this.g;
                    if (date3 != null) {
                        if (date != null) {
                            time2 = date.getTime();
                        }
                        time = date3.getTime() - time2;
                        if (time <= 0) {
                            time = 0;
                        }
                    } else if (date2 == null) {
                        time = 0;
                    } else {
                        List list = vm4Var.g;
                        if (list == null) {
                            string = null;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            xj6.u(list, sb);
                            string = sb.toString();
                        }
                        if (string != null) {
                            time = 0;
                        } else {
                            if (date != null) {
                                time3 = date.getTime();
                            }
                            long time4 = time3 - date2.getTime();
                            if (time4 > 0) {
                                time = time4 / 10;
                            } else {
                                time = 0;
                            }
                        }
                    }
                }
                int i5 = lx0VarA.c;
                if (i5 != -1) {
                    time = Math.min(time, timeUnit.toMillis(i5));
                }
                int i6 = lx0VarA.f3605i;
                long millis = i6 != -1 ? timeUnit.toMillis(i6) : 0L;
                long millis2 = (lx0Var.g || (i2 = lx0VarA.f3604h) == -1) ? 0L : timeUnit.toMillis(i2);
                if (!lx0Var.a && jLongValue + millis < time + millis2) {
                    return new rx0(null, aVar);
                }
                String str2 = this.j;
                if (str2 != null) {
                    str = "If-None-Match";
                } else if (date2 != null) {
                    str2 = this.f;
                    str2.getClass();
                } else {
                    if (date == null) {
                        return new rx0(ou8Var, null);
                    }
                    str2 = this.d;
                    str2.getClass();
                }
                mu8 mu8VarB = ou8Var.b();
                mu8VarB.a(str, str2);
                return new rx0(mu8VarB.b(), aVar);
            }
        }
        return new rx0(ou8Var, null);
    }
}

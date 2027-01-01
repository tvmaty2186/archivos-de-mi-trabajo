package io.ktor.client.engine.android;

import io.ktor.http.HttpHeaders;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class AndroidClientEngine$execute$lambda$1$$inlined$forEachHeader$1 implements Function2<String, String, Unit> {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ HttpURLConnection b;

    public AndroidClientEngine$execute$lambda$1$$inlined$forEachHeader$1(boolean z, HttpURLConnection httpURLConnection) {
        this.a = z;
        this.b = httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        if (this.a) {
            HttpHeaders.a.getClass();
            if (!str.equals(HttpHeaders.f3300i)) {
                this.b.addRequestProperty(str, str2);
            }
        } else {
            this.b.addRequestProperty(str, str2);
        }
        return Unit.a;
    }
}

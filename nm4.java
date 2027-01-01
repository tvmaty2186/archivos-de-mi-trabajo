package defpackage;

import com.newleaf.app.android.victor.base.multitype.OneToManyEndpoint;
import io.ktor.client.plugins.HttpRetryDelayContext;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nm4 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ nm4(Function2 function2, int i2) {
        this.a = i2;
        this.b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Long lValueOf;
        Headers headers;
        Long lW0;
        int i2 = this.a;
        Function2 function2 = this.b;
        switch (i2) {
            case 0:
                HttpRetryDelayContext httpRetryDelayContext = (HttpRetryDelayContext) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                httpRetryDelayContext.getClass();
                HttpResponse httpResponse = httpRetryDelayContext.a;
                if (httpResponse == null || (headers = httpResponse.getF3294h()) == null) {
                    lValueOf = null;
                } else {
                    HttpHeaders.a.getClass();
                    String str = headers.get(HttpHeaders.x);
                    if (str == null || (lW0 = StringsKt.w0(str)) == null) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(lW0.longValue() * 1000);
                    }
                }
                return Long.valueOf(Math.max(((Number) function2.invoke(httpRetryDelayContext, num)).longValue(), lValueOf != null ? lValueOf.longValue() : 0L));
            default:
                return OneToManyEndpoint.withKotlinClassLinker$lambda$1(function2, ((Integer) obj).intValue(), obj2);
        }
    }
}

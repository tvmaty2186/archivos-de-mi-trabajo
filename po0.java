package defpackage;

import io.ktor.client.plugins.BodyProgressKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class po0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ByteReadChannel b;

    public /* synthetic */ po0(ByteReadChannel byteReadChannel, int i2) {
        this.a = i2;
        this.b = byteReadChannel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        ByteReadChannel byteReadChannel = this.b;
        HttpResponse httpResponse = (HttpResponse) obj;
        switch (i2) {
            case 0:
                AttributeKey attributeKey = BodyProgressKt.a;
                httpResponse.getClass();
                break;
        }
        return byteReadChannel;
    }
}

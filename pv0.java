package defpackage;

import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt$NO_CALLBACK$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class pv0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ByteChannel b;

    public /* synthetic */ pv0(ByteChannel byteChannel, int i2) {
        this.a = i2;
        this.b = byteChannel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        ByteChannel byteChannel = this.b;
        Throwable th = (Throwable) obj;
        switch (i2) {
            case 0:
                if (th != null && !byteChannel.i()) {
                    byteChannel.a(th);
                }
                break;
            default:
                ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$1 = ByteWriteChannelOperationsKt.a;
                if (th != null && !byteChannel.e()) {
                    byteChannel.a(th);
                }
                break;
        }
        return Unit.a;
    }
}

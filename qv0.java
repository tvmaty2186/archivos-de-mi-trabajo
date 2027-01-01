package defpackage;

import android.os.Handler;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.ad.d;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qv0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qv0(long j, Ref$LongRef ref$LongRef, WritableByteChannel writableByteChannel) {
        this.a = 0;
        this.b = j;
        this.c = ref$LongRef;
        this.d = writableByteChannel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                long j = this.b;
                Ref$LongRef ref$LongRef = (Ref$LongRef) this.c;
                WritableByteChannel writableByteChannel = (WritableByteChannel) this.d;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                byteBuffer.getClass();
                long j2 = j - ref$LongRef.element;
                if (j2 < byteBuffer.remaining()) {
                    int iLimit = byteBuffer.limit();
                    byteBuffer.limit(byteBuffer.position() + ((int) j2));
                    while (byteBuffer.hasRemaining()) {
                        writableByteChannel.write(byteBuffer);
                    }
                    byteBuffer.limit(iLimit);
                    ref$LongRef.element += j2;
                } else {
                    long jWrite = 0;
                    while (byteBuffer.hasRemaining()) {
                        jWrite += (long) writableByteChannel.write(byteBuffer);
                    }
                    ref$LongRef.element += jWrite;
                }
                break;
            case 1:
                final cj5 cj5Var = (cj5) this.c;
                final long j3 = this.b;
                final List list = (List) this.d;
                final boolean zBooleanValue = ((Boolean) obj).booleanValue();
                opb opbVar = cj5Var.b;
                Runnable runnable = new Runnable() { // from class: bj5
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = zBooleanValue;
                        cj5Var.a(list.size(), j3, z);
                    }
                };
                opbVar.getClass();
                ((Handler) opbVar.b).post(runnable);
                break;
            default:
                d dVar = (d) this.c;
                long j4 = this.b;
                String str = (String) this.d;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                if (dVar.x == j4) {
                    jl5.t("start video card audio error=", errException.getMessage(), "VideoCardManager");
                }
                dVar.g(j4, str);
                if (dVar.x == j4) {
                    dVar.t = null;
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ qv0(int i2, long j, Object obj, Object obj2) {
        this.a = i2;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }
}

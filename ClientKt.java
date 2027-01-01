package com.crazymaple.im.client;

import com.crazymaple.im.internal.protocol.Protocol;
import com.crazymaple.im.tracking.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u001e\b\u0002\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u0002`\nH\u0000¢\u0006\u0004\b\r\u0010\u000e*0\b\u0000\u0010\u000f\"\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¨\u0006\u0010"}, d2 = {"", "code", "", "isPublishReplySuccess", "(I)Z", "Lcom/crazymaple/im/internal/protocol/Protocol$Command;", "cmd", "Lkotlin/Function2;", "Ljava/io/ByteArrayOutputStream;", "", "Lcom/crazymaple/im/client/ProtocolCommandWriter;", "writer", "", "serializeProtocolCommand", "(Lcom/crazymaple/im/internal/protocol/Protocol$Command;Lkotlin/jvm/functions/Function2;)[B", "ProtocolCommandWriter", "module_im_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ClientKt {
    public static final boolean isPublishReplySuccess(int i2) {
        return i2 == 0 || i2 == 4292;
    }

    @Nullable
    public static final byte[] serializeProtocolCommand(@NotNull Protocol.Command command, @NotNull Function2<? super Protocol.Command, ? super ByteArrayOutputStream, Unit> function2) {
        command.getClass();
        function2.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            function2.invoke(command, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            AtomicBoolean atomicBoolean = f.a;
            f.a(null, "protocol", e.getMessage());
            return null;
        }
    }

    public static /* synthetic */ byte[] serializeProtocolCommand$default(Protocol.Command command, Function2 function2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function2 = new Function2<Protocol.Command, ByteArrayOutputStream, Unit>() { // from class: com.crazymaple.im.client.ClientKt.serializeProtocolCommand.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) throws IOException {
                    invoke((Protocol.Command) obj2, (ByteArrayOutputStream) obj3);
                    return Unit.a;
                }

                public final void invoke(@NotNull Protocol.Command command2, @NotNull ByteArrayOutputStream byteArrayOutputStream) throws IOException {
                    command2.getClass();
                    byteArrayOutputStream.getClass();
                    command2.writeDelimitedTo(byteArrayOutputStream);
                }
            };
        }
        return serializeProtocolCommand(command, function2);
    }
}

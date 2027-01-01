package io.ktor.websocket.serialization;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.wq8;
import io.ktor.serialization.WebsocketContentConverter;
import io.ktor.serialization.WebsocketDeserializeException;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.Frame;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.websocket.serialization.WebsocketChannelSerializationKt", f = "WebsocketChannelSerialization.kt", i = {0, 0, 0, 1, 1}, l = {108, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "receiveDeserializedBase", n = {"typeInfo", "converter", "charset", "typeInfo", "frame"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
final class WebsocketChannelSerializationKt$receiveDeserializedBase$2 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public WebsocketChannelSerializationKt$receiveDeserializedBase$2(Continuation<? super WebsocketChannelSerializationKt$receiveDeserializedBase$2> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws WebsocketDeserializeException {
        TypeInfo typeInfo;
        Frame frame;
        this.result = obj;
        this.label = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            throw null;
        }
        if (i2 == 1) {
            WebsocketContentConverter websocketContentConverter = (WebsocketContentConverter) this.L$1;
            TypeInfo typeInfo2 = (TypeInfo) this.L$0;
            b.b(obj);
            Frame frame2 = (Frame) obj;
            if (!websocketContentConverter.a()) {
                throw new WebsocketDeserializeException("Converter doesn't support frame type " + frame2.b.name(), null, frame2, 2, null);
            }
            this.L$0 = typeInfo2;
            this.L$1 = frame2;
            this.L$2 = null;
            this.label = 2;
            obj = websocketContentConverter.deserialize();
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            typeInfo = typeInfo2;
            frame = frame2;
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Frame frame3 = (Frame) this.L$1;
            typeInfo = (TypeInfo) this.L$0;
            b.b(obj);
            frame = frame3;
        }
        if (typeInfo.a.isInstance(obj)) {
            return obj;
        }
        if (obj == null) {
            KType kType = typeInfo.b;
            if (kType == null || !kType.isMarkedNullable()) {
                throw new WebsocketDeserializeException("Frame has null content", null, frame, 2, null);
            }
            return null;
        }
        throw new WebsocketDeserializeException("Can't deserialize value: expected value of type " + typeInfo.a.getSimpleName() + ", got " + wq8.a(obj.getClass()).getSimpleName(), null, frame, 2, null);
    }
}

package io.ktor.client.statement;

import defpackage.gq9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r34;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.statement.ReadersKt", f = "Readers.kt", i = {}, l = {35}, m = "readRawBytes", n = {}, s = {})
final class ReadersKt$readRawBytes$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public ReadersKt$readRawBytes$1(Continuation<? super ReadersKt$readRawBytes$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        int i2 = this.label | Integer.MIN_VALUE;
        this.label = i2;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.label = i2 - Integer.MIN_VALUE;
        } else {
            this = new ReadersKt$readRawBytes$1(this);
        }
        Object obj2 = this.result;
        m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj2);
            throw null;
        }
        if (i3 == 1) {
            b.b(obj2);
            return r34.A((gq9) obj2);
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}

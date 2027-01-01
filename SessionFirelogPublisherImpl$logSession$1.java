package com.google.firebase.sessions;

import android.util.Log;
import com.google.firebase.sessions.api.SessionSubscriber$Name;
import defpackage.df9;
import defpackage.e12;
import defpackage.ef9;
import defpackage.ff9;
import defpackage.go3;
import defpackage.if9;
import defpackage.j2b;
import defpackage.kz4;
import defpackage.m55;
import defpackage.po3;
import defpackage.ut1;
import defpackage.ws1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", f = "SessionFirelogPublisher.kt", i = {2}, l = {63, 64, 70}, m = "invokeSuspend", n = {"installationId"}, s = {"L$0"})
final class SessionFirelogPublisherImpl$logSession$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ df9 $sessionDetails;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionFirelogPublisherImpl$logSession$1(e eVar, df9 df9Var, Continuation<? super SessionFirelogPublisherImpl$logSession$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$sessionDetails = df9Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SessionFirelogPublisherImpl$logSession$1(this.this$0, this.$sessionDetails, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((SessionFirelogPublisherImpl$logSession$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objA;
        Object objA2;
        kz4 kz4Var;
        e eVar;
        ff9 ff9Var;
        go3 go3Var;
        df9 df9Var;
        com.google.firebase.sessions.settings.b bVar;
        Object objB;
        go3 go3Var2;
        com.google.firebase.sessions.settings.b bVar2;
        ut1 ut1Var;
        DataCollectionState dataCollectionState;
        ut1 ut1Var2;
        DataCollectionState dataCollectionState2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            e eVar2 = this.this$0;
            this.label = 1;
            objA = e.a(eVar2, this);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            kotlin.b.b(obj);
            objA = obj;
        } else {
            if (i2 == 2) {
                kotlin.b.b(obj);
                objA2 = obj;
                kz4Var = (kz4) objA2;
                eVar = this.this$0;
                ff9Var = ff9.a;
                go3Var = eVar.a;
                df9Var = this.$sessionDetails;
                bVar = eVar.c;
                com.google.firebase.sessions.api.a aVar = com.google.firebase.sessions.api.a.a;
                this.L$0 = kz4Var;
                this.L$1 = eVar;
                this.L$2 = ff9Var;
                this.L$3 = go3Var;
                this.L$4 = df9Var;
                this.L$5 = bVar;
                this.label = 3;
                objB = aVar.b(this);
                if (objB != coroutine_suspended) {
                    go3Var2 = go3Var;
                    bVar2 = bVar;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar2 = (com.google.firebase.sessions.settings.b) this.L$5;
            df9 df9Var2 = (df9) this.L$4;
            go3Var2 = (go3) this.L$3;
            ff9Var = (ff9) this.L$2;
            eVar = (e) this.L$1;
            kz4 kz4Var2 = (kz4) this.L$0;
            kotlin.b.b(obj);
            df9Var = df9Var2;
            kz4Var = kz4Var2;
            objB = obj;
        }
        Map map = (Map) objB;
        String str = kz4Var.a;
        String str2 = kz4Var.b;
        ff9Var.getClass();
        go3Var2.getClass();
        df9Var.getClass();
        bVar2.getClass();
        map.getClass();
        str.getClass();
        str2.getClass();
        EventType eventType = EventType.SESSION_START;
        String str3 = df9Var.a;
        String str4 = df9Var.b;
        int i3 = df9Var.c;
        long j = df9Var.d;
        ut1Var = (ut1) map.get(SessionSubscriber$Name.PERFORMANCE);
        if (ut1Var == null) {
            dataCollectionState = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
        } else if (ut1Var.a.h()) {
            dataCollectionState = DataCollectionState.COLLECTION_ENABLED;
        } else {
            dataCollectionState = DataCollectionState.COLLECTION_DISABLED;
        }
        com.google.firebase.sessions.settings.b bVar3 = bVar2;
        ut1Var2 = (ut1) map.get(SessionSubscriber$Name.CRASHLYTICS);
        if (ut1Var2 == null) {
            dataCollectionState2 = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
        } else if (ut1Var2.a.h()) {
            dataCollectionState2 = DataCollectionState.COLLECTION_ENABLED;
        } else {
            dataCollectionState2 = DataCollectionState.COLLECTION_DISABLED;
        }
        ef9 ef9Var = new ef9(eventType, new if9(str3, str4, i3, j, new e12(dataCollectionState, dataCollectionState2, bVar3.a()), str, str2), ff9.a(go3Var2));
        int i4 = e.g;
        eVar.getClass();
        try {
            eVar.d.j(ef9Var);
        } catch (RuntimeException e) {
            Log.e("SessionFirelogPublisher", "Error logging Session Start event to DataTransport: ", e);
        }
        return Unit.a;
        if (((Boolean) objA).booleanValue()) {
            po3 po3Var = this.this$0.b;
            this.label = 2;
            objA2 = kz4.c.a(po3Var, this);
            if (objA2 != coroutine_suspended) {
                kz4Var = (kz4) objA2;
                eVar = this.this$0;
                ff9Var = ff9.a;
                go3Var = eVar.a;
                df9Var = this.$sessionDetails;
                bVar = eVar.c;
                com.google.firebase.sessions.api.a aVar2 = com.google.firebase.sessions.api.a.a;
                this.L$0 = kz4Var;
                this.L$1 = eVar;
                this.L$2 = ff9Var;
                this.L$3 = go3Var;
                this.L$4 = df9Var;
                this.L$5 = bVar;
                this.label = 3;
                objB = aVar2.b(this);
                if (objB != coroutine_suspended) {
                    go3Var2 = go3Var;
                    bVar2 = bVar;
                    Map map2 = (Map) objB;
                    String str5 = kz4Var.a;
                    String str6 = kz4Var.b;
                    ff9Var.getClass();
                    go3Var2.getClass();
                    df9Var.getClass();
                    bVar2.getClass();
                    map2.getClass();
                    str5.getClass();
                    str6.getClass();
                    EventType eventType2 = EventType.SESSION_START;
                    String str7 = df9Var.a;
                    String str8 = df9Var.b;
                    int i5 = df9Var.c;
                    long j2 = df9Var.d;
                    ut1Var = (ut1) map2.get(SessionSubscriber$Name.PERFORMANCE);
                    if (ut1Var == null) {
                        dataCollectionState = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
                    } else if (ut1Var.a.h()) {
                        dataCollectionState = DataCollectionState.COLLECTION_ENABLED;
                    } else {
                        dataCollectionState = DataCollectionState.COLLECTION_DISABLED;
                    }
                    com.google.firebase.sessions.settings.b bVar4 = bVar2;
                    ut1Var2 = (ut1) map2.get(SessionSubscriber$Name.CRASHLYTICS);
                    if (ut1Var2 == null) {
                        dataCollectionState2 = DataCollectionState.COLLECTION_SDK_NOT_INSTALLED;
                    } else if (ut1Var2.a.h()) {
                        dataCollectionState2 = DataCollectionState.COLLECTION_ENABLED;
                    } else {
                        dataCollectionState2 = DataCollectionState.COLLECTION_DISABLED;
                    }
                    ef9 ef9Var2 = new ef9(eventType2, new if9(str7, str8, i5, j2, new e12(dataCollectionState, dataCollectionState2, bVar4.a()), str5, str6), ff9.a(go3Var2));
                    int i6 = e.g;
                    eVar.getClass();
                    eVar.d.j(ef9Var2);
                }
            }
            return coroutine_suspended;
        }
        return Unit.a;
    }
}

package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.aa4;
import defpackage.l2c;
import defpackage.tm1;
import defpackage.ws1;
import io.ktor.http.ContentType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g {
    public final androidx.work.impl.a a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.NonPersistentHttpRequestImpl$send$1", f = "NonPersistentHttpRequest.kt", i = {0, 1}, l = {46, 50}, m = "invokeSuspend", n = {"runAttemptCount", "runAttemptCount"}, s = {"I$0", "I$0"})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public int b;
        public final /* synthetic */ d c;
        public final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = dVar;
            this.d = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.c, this.d, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0029  */
        /* JADX WARN: Code duplicated, block: B:15:0x0057  */
        /* JADX WARN: Code duplicated, block: B:19:0x006f  */
        /* JADX WARN: Code duplicated, block: B:21:0x0072  */
        /* JADX WARN: Code duplicated, block: B:23:0x0075  */
        /* JADX WARN: Code duplicated, block: B:27:0x0084  */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
        
            if (r14 == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
        
            if (defpackage.l8c.e(10000, r13) == r0) goto L25;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:13:0x0029, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007f -> B:26:0x0082). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                r13 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r13.b
                r2 = 0
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L22
                if (r1 == r5) goto L1c
                if (r1 != r4) goto L16
                int r1 = r13.a
                kotlin.b.b(r14)
                goto L82
            L16:
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r13)
                return r2
            L1c:
                int r1 = r13.a
                kotlin.b.b(r14)
                goto L68
            L22:
                kotlin.b.b(r14)
                r1 = r3
            L26:
                r14 = 5
                if (r1 >= r14) goto L84
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d r14 = r13.c
                android.content.Context r6 = com.moloco.sdk.internal.publisher.w.b(r2)
                r14.getClass()
                boolean r14 = com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d.b(r6)
                com.moloco.sdk.internal.MolocoLogger r6 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "Network available: "
                r7.<init>(r8)
                r7.append(r14)
                java.lang.String r8 = " for non persistent request"
                r7.append(r8)
                java.lang.String r8 = r7.toString()
                r11 = 12
                r12 = 0
                java.lang.String r7 = "NonPersistentRequest"
                r9 = 0
                r10 = 0
                com.moloco.sdk.internal.MolocoLogger.info$default(r6, r7, r8, r9, r10, r11, r12)
                if (r14 == 0) goto L6f
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d r14 = r13.c
                io.ktor.client.HttpClient r14 = r14.a
                java.lang.String r6 = r13.d
                r13.a = r1
                r13.b = r5
                java.lang.Object r14 = com.facebook.appevents.m.c(r14, r6, r13)
                if (r14 != r0) goto L68
                goto L81
            L68:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                goto L70
            L6f:
                r14 = r3
            L70:
                if (r14 == 0) goto L75
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            L75:
                r13.a = r1
                r13.b = r4
                r6 = 10000(0x2710, double:4.9407E-320)
                java.lang.Object r14 = defpackage.l8c.e(r6, r13)
                if (r14 != r0) goto L82
            L81:
                return r0
            L82:
                int r1 = r1 + r5
                goto L26
            L84:
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.g.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.NonPersistentHttpRequestImpl$sendPost$1", f = "NonPersistentHttpRequest.kt", i = {0, 1}, l = {61, 65}, m = "invokeSuspend", n = {"runAttemptCount", "runAttemptCount"}, s = {"I$0", "I$0"})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public int b;
        public final /* synthetic */ d c;
        public final /* synthetic */ String d;
        public final /* synthetic */ byte[] e;
        public final /* synthetic */ ContentType f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar, String str, byte[] bArr, ContentType contentType, Continuation<? super b> continuation) {
            super(2, continuation);
            this.c = dVar;
            this.d = str;
            this.e = bArr;
            this.f = contentType;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.c, this.d, this.e, this.f, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002c  */
        /* JADX WARN: Code duplicated, block: B:15:0x005a  */
        /* JADX WARN: Code duplicated, block: B:19:0x0078  */
        /* JADX WARN: Code duplicated, block: B:21:0x007c  */
        /* JADX WARN: Code duplicated, block: B:23:0x007f  */
        /* JADX WARN: Code duplicated, block: B:27:0x008f  */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x006e, code lost:
        
            if (r14 == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
        
            if (defpackage.l8c.e(10000, r11) == r0) goto L25;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:13:0x002c, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0089 -> B:26:0x008c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                r13 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r13.b
                r2 = 0
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L1e
                if (r1 != r4) goto L18
                int r1 = r13.a
                kotlin.b.b(r14)
                r11 = r13
                goto L8c
            L18:
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r13)
                return r2
            L1e:
                int r1 = r13.a
                kotlin.b.b(r14)
                r11 = r13
                goto L71
            L25:
                kotlin.b.b(r14)
                r1 = r3
            L29:
                r14 = 5
                if (r1 >= r14) goto L8f
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d r14 = r13.c
                android.content.Context r6 = com.moloco.sdk.internal.publisher.w.b(r2)
                r14.getClass()
                boolean r14 = com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d.b(r6)
                com.moloco.sdk.internal.MolocoLogger r6 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "Network available: "
                r7.<init>(r8)
                r7.append(r14)
                java.lang.String r8 = " for non persistent request"
                r7.append(r8)
                java.lang.String r8 = r7.toString()
                r11 = 12
                r12 = 0
                java.lang.String r7 = "NonPersistentRequest"
                r9 = 0
                r10 = 0
                com.moloco.sdk.internal.MolocoLogger.info$default(r6, r7, r8, r9, r10, r11, r12)
                if (r14 == 0) goto L78
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d r14 = r13.c
                io.ktor.client.HttpClient r6 = r14.a
                java.lang.String r7 = r13.d
                byte[] r8 = r13.e
                io.ktor.http.ContentType r9 = r13.f
                r13.a = r1
                r13.b = r5
                r10 = 0
                r11 = r13
                java.lang.Object r14 = com.facebook.appevents.m.d(r6, r7, r8, r9, r10, r11)
                if (r14 != r0) goto L71
                goto L8b
            L71:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r13 = r14.booleanValue()
                goto L7a
            L78:
                r11 = r13
                r13 = r3
            L7a:
                if (r13 == 0) goto L7f
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            L7f:
                r11.a = r1
                r11.b = r4
                r13 = 10000(0x2710, double:4.9407E-320)
                java.lang.Object r13 = defpackage.l8c.e(r13, r11)
                if (r13 != r0) goto L8c
            L8b:
                return r0
            L8c:
                int r1 = r1 + r5
                r13 = r11
                goto L29
            L8f:
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.g.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public g(Context context) {
        Context context2;
        androidx.work.impl.a aVarB;
        try {
            aVarB = androidx.work.impl.a.b(context);
            aVarB.getClass();
        } catch (IllegalStateException e) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.error$default(molocoLogger, "MolocoWorkManager", "WorkManager not initialized already, performing initialization", e, false, 8, null);
            tm1 tm1Var = new tm1(new aa4(8, false));
            try {
                MolocoLogger.info$default(molocoLogger, "MolocoWorkManager", "Trying to initialize work manager as one is not already available", null, false, 12, null);
                context2 = context;
                try {
                    try {
                        androidx.work.impl.a.c(context2, tm1Var);
                    } catch (IllegalStateException e2) {
                        e = e2;
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "WorkManager initialized already at this point, retrieving instance", e, false, 8, null);
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "Trying to retrieve work manager instance", null, false, 12, null);
                        aVarB = androidx.work.impl.a.b(context2);
                        aVarB.getClass();
                        this.a = aVarB;
                    }
                    aVarB = androidx.work.impl.a.b(context2);
                    aVarB.getClass();
                } catch (IllegalStateException e3) {
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "WorkManager instance couldn't be re-initialized, cannot provide WorkManager", null, false, 12, null);
                    l2c.q("Cannot provide MolocoWorkManager. Failed to re-initialize WorkManager", e3);
                    throw null;
                }
            } catch (IllegalStateException e4) {
                e = e4;
                context2 = context;
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "MolocoWorkManager", "Trying to retrieve work manager instance", null, false, 12, null);
        }
        this.a = aVarB;
    }
}

package com.crazymaple.im.tracking;

import com.crazymaple.eventtracking.EventTrackingClient;
import com.crazymaple.eventtracking.TrackingCallback;
import com.crazymaple.im.callback.CompletionCallback;
import defpackage.js1;
import defpackage.px8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements TrackingCallback {
    public final /* synthetic */ EventTrackingClient a;
    public final /* synthetic */ CmImEventTrackingDatabase b;

    public c(EventTrackingClient eventTrackingClient, CmImEventTrackingDatabase cmImEventTrackingDatabase) {
        this.a = eventTrackingClient;
        this.b = cmImEventTrackingDatabase;
    }

    @Override // com.crazymaple.eventtracking.TrackingCallback
    public final void onFailure(final Throwable th) {
        th.getClass();
        e eVar = e.a;
        e.b(this.a, this.b, new Function0<Unit>() { // from class: com.crazymaple.im.tracking.CmImEventTracking$createClient$1$onFailure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m374invoke() {
                e eVar2 = e.a;
                e.a(th);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m374invoke();
                return Unit.a;
            }
        });
    }

    @Override // com.crazymaple.eventtracking.TrackingCallback
    public final void onSuccess() {
        e eVar = e.a;
        EventTrackingClient eventTrackingClient = this.a;
        CmImEventTrackingDatabase cmImEventTrackingDatabase = this.b;
        synchronized (eVar) {
            if (!e.d) {
                e.b(eventTrackingClient, cmImEventTrackingDatabase, new Function0<Unit>() { // from class: com.crazymaple.im.tracking.CmImEventTracking$finishInitialization$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m378invoke();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m378invoke() {
                    }
                });
                return;
            }
            e.c = eventTrackingClient;
            e.d = false;
            ArrayList arrayList = e.f790h;
            List<CompletionCallback> listQ0 = CollectionsKt.q0(arrayList);
            arrayList.clear();
            boolean zIsEmpty = e.f791i.isEmpty();
            e.e = !zIsEmpty;
            Unit unit = Unit.a;
            try {
                px8 px8Var = Result.Companion;
                if (e.f.get()) {
                    eventTrackingClient.resumeAutoFlush();
                } else {
                    eventTrackingClient.pauseAutoFlush();
                }
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            if (!zIsEmpty) {
                eVar.h();
            }
            for (final CompletionCallback completionCallback : listQ0) {
                if (completionCallback != null) {
                    e.e(new Function0<Unit>() { // from class: com.crazymaple.im.tracking.CmImEventTracking$dispatchSuccess$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m377invoke();
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m377invoke() {
                            completionCallback.onSuccess();
                        }
                    });
                }
            }
        }
    }
}

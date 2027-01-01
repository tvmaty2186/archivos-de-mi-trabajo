package com.crazymaple.im.core;

import android.content.Context;
import com.crazymaple.eventtracking.EventTrackingClient;
import com.crazymaple.im.tracking.e;
import defpackage.xz8;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"module_im_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class MessageProviderKt {
    public static final Object access$initializeCmImTracking(Object obj, final boolean z) {
        boolean z2;
        boolean z3;
        Context context = obj instanceof Context ? (Context) obj : null;
        if (context == null) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        synchronized (e.a) {
            try {
                z2 = false;
                z3 = true;
                if (e.c != null) {
                    Unit unit = Unit.a;
                    z3 = false;
                    z2 = true;
                } else if (e.d) {
                    z3 = false;
                } else {
                    e.b = true;
                    e.d = true;
                    Unit unit2 = Unit.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2 && z3) {
            Object value = e.k.getValue();
            value.getClass();
            ((Executor) value).execute(new Runnable() { // from class: com.crazymaple.im.tracking.a
                @Override // java.lang.Runnable
                public final void run() {
                    CmImEventTrackingDatabase cmImEventTrackingDatabase;
                    boolean z4 = z;
                    e eVar = e.a;
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    applicationContext2.getClass();
                    EventTrackingClient eventTrackingClientCreate = null;
                    try {
                        Context applicationContext3 = applicationContext2.getApplicationContext();
                        applicationContext3.getClass();
                        cmImEventTrackingDatabase = (CmImEventTrackingDatabase) xz8.y(applicationContext3, CmImEventTrackingDatabase.class, "cms-im-event-tracking.db").b();
                        try {
                            cmImEventTrackingDatabase.getOpenHelper().getWritableDatabase();
                            eventTrackingClientCreate = EventTrackingClient.INSTANCE.create(applicationContext2, e.d(applicationContext2, cmImEventTrackingDatabase, z4));
                            eventTrackingClientCreate.awaitReady(new c(eventTrackingClientCreate, cmImEventTrackingDatabase));
                        } catch (Throwable th2) {
                            th = th2;
                            e.b(eventTrackingClientCreate, cmImEventTrackingDatabase, new Function0<Unit>() { // from class: com.crazymaple.im.tracking.CmImEventTracking$createClient$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m375invoke() {
                                    e eVar2 = e.a;
                                    e.a(th);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m375invoke();
                                    return Unit.a;
                                }
                            });
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cmImEventTrackingDatabase = null;
                    }
                }
            });
        }
        return applicationContext;
    }
}

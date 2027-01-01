package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.tiktok.appevents.TTAppEvent;
import com.tiktok.appevents.TTAppEventLogger;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f6a implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2741h;

    public /* synthetic */ f6a(WorkDatabase workDatabase, evb evbVar, evb evbVar2, List list, String str, Set set, boolean z) {
        this.d = workDatabase;
        this.e = evbVar;
        this.f = evbVar2;
        this.g = list;
        this.b = str;
        this.f2741h = set;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.f2741h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (i2) {
            case 0:
                ((TTAppEventLogger) obj5).lambda$addToTask$5((TTAppEvent) obj4, this.c, (JSONObject) obj3, (TTAppEvent.TTAppEventType) obj2, this.b, (String) obj);
                return;
            default:
                WorkDatabase workDatabase = (WorkDatabase) obj5;
                evb evbVar = (evb) obj4;
                evb evbVar2 = (evb) obj3;
                List list = (List) obj2;
                Set set = (Set) obj;
                fvb fvbVarWorkSpecDao = workDatabase.workSpecDao();
                lvb lvbVarWorkTagDao = workDatabase.workTagDao();
                evb evbVarB = evb.b(evbVar2, null, evbVar.b, null, null, evbVar.k, evbVar.n, evbVar.s, evbVar.t + 1, evbVar.u, evbVar.v, 12835837);
                if (evbVar2.v == 1) {
                    evbVarB.u = evbVar2.u;
                    evbVarB.v++;
                }
                evb evbVarF0 = jr0.f0(list, evbVarB);
                jvb jvbVar = (jvb) fvbVarWorkSpecDao;
                WorkDatabase_Impl workDatabase_Impl = jvbVar.a;
                workDatabase_Impl.assertNotSuspendingTransaction();
                workDatabase_Impl.beginTransaction();
                try {
                    q5a q5aVar = jvbVar.c;
                    c3a c3aVarA = q5aVar.a();
                    try {
                        q5aVar.d(c3aVarA, evbVarF0);
                        c3aVarA.x();
                        q5aVar.c(c3aVarA);
                        workDatabase_Impl.setTransactionSuccessful();
                        workDatabase_Impl.endTransaction();
                        jw jwVar = (jw) lvbVarWorkTagDao;
                        WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) jwVar.b;
                        workDatabase_Impl2.assertNotSuspendingTransaction();
                        mvb mvbVar = (mvb) jwVar.d;
                        c3a c3aVarA2 = mvbVar.a();
                        String str = this.b;
                        c3aVarA2.t(1, str);
                        try {
                            workDatabase_Impl2.beginTransaction();
                            try {
                                c3aVarA2.x();
                                workDatabase_Impl2.setTransactionSuccessful();
                                workDatabase_Impl2.endTransaction();
                                mvbVar.c(c3aVarA2);
                                lvbVarWorkTagDao.b(str, set);
                                if (this.c) {
                                    return;
                                }
                                ((jvb) fvbVarWorkSpecDao).j(-1L, str);
                                ((pq) workDatabase.workProgressDao()).e(str);
                                return;
                            } catch (Throwable th) {
                                workDatabase_Impl2.endTransaction();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            mvbVar.c(c3aVarA2);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        q5aVar.c(c3aVarA);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    workDatabase_Impl.endTransaction();
                    throw th4;
                }
        }
    }

    public /* synthetic */ f6a(TTAppEventLogger tTAppEventLogger, TTAppEvent tTAppEvent, TTAppEvent.TTAppEventType tTAppEventType, String str, JSONObject jSONObject, String str2, boolean z) {
        this.d = tTAppEventLogger;
        this.e = tTAppEvent;
        this.c = z;
        this.f = jSONObject;
        this.g = tTAppEventType;
        this.b = str;
        this.f2741h = str2;
    }
}

package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.az5;
import defpackage.cd;
import defpackage.e29;
import defpackage.fr7;
import defpackage.gf8;
import defpackage.hf6;
import defpackage.l1b;
import defpackage.rya;
import defpackage.sd8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class SessionManager {

    @NonNull
    public static final String SESSION_ID_EMPTY = "";

    @NonNull
    private static final String TAG = "SessionManager";

    @Nullable
    private static volatile SessionManager instance;

    @Nullable
    private volatile Context applicationContext;
    private long pauseTime;
    private long resumeTime;
    private long sessionResetAfterSec;
    private long sessionStartTime;

    @NonNull
    private final io.bidmachine.internal.e versionManager = new io.bidmachine.internal.e();

    @NonNull
    private final SessionManagerKtWrapper sessionManagerKtWrapper = new SessionManagerKtWrapper(this);

    @NonNull
    private String sessionId = "";

    @NonNull
    private final CopyOnWriteArraySet<Observer> observers = new CopyOnWriteArraySet<>();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Observer {
        void onSessionEvent(@NonNull Status status);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum Status {
        START,
        RESUME,
        PAUSE
    }

    private SessionManager() {
        startNewSession();
    }

    @NonNull
    public static SessionManager get() {
        SessionManager sessionManager;
        SessionManager sessionManager2 = instance;
        if (sessionManager2 != null) {
            return sessionManager2;
        }
        synchronized (SessionManager.class) {
            try {
                sessionManager = instance;
                if (sessionManager == null) {
                    sessionManager = new SessionManager();
                    instance = sessionManager;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sessionManager;
    }

    private long getLastSessionDurationMs() {
        Context context = this.applicationContext;
        if (context != null) {
            return gf8.G(gf8.a(context), "last_session_duration", 0L);
        }
        az5.d.w();
        return 0L;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void lambda$onNewSessionStarted$0(Context context) {
        Object obj;
        ArrayList arrayList;
        long j;
        Object next;
        l1b l1bVar;
        io.bidmachine.internal.e eVar = this.versionManager;
        SessionManagerKtWrapper sessionManagerKtWrapper = this.sessionManagerKtWrapper;
        eVar.getClass();
        context.getClass();
        sessionManagerKtWrapper.getClass();
        l1b l1bVar2 = (l1b) eVar.a.invoke();
        BidMachineSharedPreferenceKt bidMachineSharedPreferenceKt = BidMachineSharedPreferenceKt.INSTANCE;
        List historyVersionMilestoneList = bidMachineSharedPreferenceKt.getHistoryVersionMilestoneList(context);
        e29 currentVersionMilestone = bidMachineSharedPreferenceKt.getCurrentVersionMilestone(context);
        l1b l1bVar3 = currentVersionMilestone != null ? currentVersionMilestone.a : null;
        if (Intrinsics.b(l1bVar2, l1bVar3)) {
            obj = "VersionManager";
        } else {
            long sessionStartTime = sessionManagerKtWrapper.getSessionStartTime();
            l1b l1bVar4 = l1bVar3;
            obj = "VersionManager";
            e29 e29Var = new e29(l1bVar2, 0, sessionStartTime, sessionStartTime, 0L, 0L);
            ArrayList arrayListR0 = CollectionsKt.r0(historyVersionMilestoneList);
            if (currentVersionMilestone != null) {
                long j2 = currentVersionMilestone.e;
                arrayList = arrayListR0;
                j = sessionStartTime;
                arrayList.add(e29.a(currentVersionMilestone, 0, 0L, 0L, j2, 15));
            } else {
                arrayList = arrayListR0;
                j = sessionStartTime;
            }
            bidMachineSharedPreferenceKt.setHistoryVersionMilestoneList(context, arrayList);
            if (l1bVar4 == null) {
                if (bidMachineSharedPreferenceKt.hasBMIFV(context)) {
                    az5.c(obj, "Migration from old version detected");
                } else {
                    az5.c(obj, "Install detected");
                    bidMachineSharedPreferenceKt.setSdkInstallTime(context, j);
                }
            } else if (l1bVar2.compareTo(l1bVar4) < 0) {
                az5.d.j(obj, new hf6(4, l1bVar4, l1bVar2));
            } else {
                Iterator it = historyVersionMilestoneList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        l1b l1bVar5 = ((e29) next).a;
                        do {
                            Object next2 = it.next();
                            l1b l1bVar6 = ((e29) next2).a;
                            l1bVar5.getClass();
                            if (l1bVar5.compareTo(l1bVar6) < 0) {
                                next = next2;
                                l1bVar5 = l1bVar6;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                e29 e29Var2 = (e29) next;
                if (e29Var2 == null || (l1bVar = e29Var2.a) == null) {
                    l1bVar = l1bVar4;
                }
                az5.b(obj, new cd(l1bVar4, 18, l1bVar2, l1bVar));
            }
            currentVersionMilestone = e29Var;
        }
        e29 e29VarA = currentVersionMilestone != null ? e29.a(currentVersionMilestone, currentVersionMilestone.b + 1, sessionManagerKtWrapper.getSessionStartTime(), sessionManagerKtWrapper.getSessionDurationMs(), currentVersionMilestone.e, 5) : null;
        BidMachineSharedPreferenceKt.INSTANCE.setCurrentVersionMilestone(context, e29VarA);
        az5.b(obj, new sd8(e29VarA, 0));
        gf8.I(gf8.a(context), "session_count", Integer.valueOf(gf8.F(gf8.a(context), "session_count", 0) + 1));
        gf8.K(gf8.a(context), "last_session_duration", Long.valueOf(gf8.G(gf8.a(context), "current_session_duration", 0L)));
    }

    private void lambda$onSessionPaused$1(Context context) {
        io.bidmachine.internal.e eVar = this.versionManager;
        SessionManagerKtWrapper sessionManagerKtWrapper = this.sessionManagerKtWrapper;
        eVar.getClass();
        context.getClass();
        sessionManagerKtWrapper.getClass();
        BidMachineSharedPreferenceKt bidMachineSharedPreferenceKt = BidMachineSharedPreferenceKt.INSTANCE;
        e29 currentVersionMilestone = bidMachineSharedPreferenceKt.getCurrentVersionMilestone(context);
        e29 e29VarA = currentVersionMilestone != null ? e29.a(currentVersionMilestone, 0, 0L, sessionManagerKtWrapper.getSessionDurationMs(), 0L, 47) : null;
        bidMachineSharedPreferenceKt.setCurrentVersionMilestone(context, e29VarA);
        az5.b("VersionManager", new sd8(e29VarA, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$saveCurrentSessionDuration$2(Context context) {
        gf8.K(gf8.a(context), "current_session_duration", Long.valueOf(getSessionDurationMs()));
    }

    private void notifyObservers(@NonNull Status status) {
        Iterator<Observer> it = this.observers.iterator();
        while (it.hasNext()) {
            it.next().onSessionEvent(status);
        }
    }

    private void onContextAttached() {
        onNewSessionStarted();
    }

    private void onNewSessionStarted() {
        Context context = this.applicationContext;
        if (context != null) {
            lambda$onNewSessionStarted$0(context);
        }
        notifyObservers(Status.START);
        az5.c(TAG, "New session started");
    }

    private void onSessionPaused() {
        Context context = this.applicationContext;
        if (context != null) {
            lambda$onSessionPaused$1(context);
        }
    }

    private void saveCurrentSessionDuration(@NonNull Context context) {
        rya.k(new fr7(25, this, context));
    }

    public void addObserver(@NonNull Observer observer) {
        this.observers.add(observer);
    }

    public synchronized void attachContext(@NonNull Context context) {
        boolean z = this.applicationContext == null;
        this.applicationContext = context.getApplicationContext();
        if (z) {
            onContextAttached();
        }
    }

    public int getLastSessionDurationSec() {
        return (int) (getLastSessionDurationMs() / 1000);
    }

    public int getSessionCount() {
        Context context = this.applicationContext;
        if (context != null) {
            return gf8.F(gf8.a(context), "session_count", 0);
        }
        az5.d.w();
        return 0;
    }

    public long getSessionDurationMs() {
        if (this.resumeTime == 0) {
            return 0L;
        }
        return System.currentTimeMillis() - this.sessionStartTime;
    }

    public int getSessionDurationSec() {
        return (int) (getSessionDurationMs() / 1000);
    }

    @NonNull
    public String getSessionId() {
        return this.sessionId;
    }

    public long getSessionStartTime() {
        return this.sessionStartTime;
    }

    public void pause() {
        if (this.resumeTime == 0) {
            return;
        }
        this.pauseTime = System.currentTimeMillis();
        onSessionPaused();
        notifyObservers(Status.PAUSE);
        Context context = this.applicationContext;
        if (context != null) {
            saveCurrentSessionDuration(context);
        }
        az5.c(TAG, "Session paused: " + getSessionDurationSec() + " sec.");
    }

    public void removeObserver(@NonNull Observer observer) {
        this.observers.remove(observer);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    public void resume() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.sessionResetAfterSec;
        if (j > 0) {
            long j2 = this.pauseTime;
            if (j2 <= 0 || jCurrentTimeMillis - j2 < j * 1000) {
                notifyObservers(Status.RESUME);
                az5.c(TAG, "Session resumed");
            } else {
                startNewSession();
            }
        } else {
            notifyObservers(Status.RESUME);
            az5.c(TAG, "Session resumed");
        }
        this.resumeTime = jCurrentTimeMillis;
    }

    public void setSessionResetAfter(long j) {
        this.sessionResetAfterSec = j;
    }

    public void startNewSession() {
        this.sessionId = UUID.randomUUID().toString();
        this.sessionStartTime = System.currentTimeMillis();
        this.pauseTime = 0L;
        this.resumeTime = 0L;
        onNewSessionStarted();
    }
}

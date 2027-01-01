package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class rf9 extends vha {

    @NonNull
    private final qf9 sessionTracker;

    public rf9(Object obj, qf9 qf9Var) {
        super(obj);
        this.sessionTracker = qf9Var;
    }

    public void clear() {
        ((ConcurrentHashMap) ((rl7) this.sessionTracker).c).remove(getTrackingKey());
    }

    @Override // defpackage.uha
    public void clearEvent(@NonNull TrackEventType trackEventType) {
        rl7 rl7Var = (rl7) this.sessionTracker;
        rl7Var.getClass();
        Map map = (Map) ((ConcurrentHashMap) rl7Var.c).get(getTrackingKey());
        if (map != null) {
            map.remove(trackEventType);
        }
    }

    @Override // defpackage.uha
    public void eventFinish(@NonNull TrackEventType trackEventType, @Nullable AdsType adsType, @Nullable ac3 ac3Var, @Nullable eb0 eb0Var) {
        sga sgaVar;
        rl7 rl7Var = (rl7) this.sessionTracker;
        rl7Var.getClass();
        Object trackingKey = getTrackingKey();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) rl7Var.c;
        Map map = (Map) concurrentHashMap.get(trackingKey);
        if (map == null || !map.containsKey(trackEventType)) {
            sgaVar = null;
        } else {
            sgaVar = (sga) map.get(trackEventType);
            if (sgaVar != null) {
                sgaVar.b = Math.max(System.currentTimeMillis(), sgaVar.a);
            }
            map.remove(trackEventType);
            if (map.isEmpty()) {
                concurrentHashMap.remove(getTrackingKey());
            }
        }
        rl7Var.h0(this, trackEventType, sgaVar, adsType, eb0Var, ac3Var);
    }

    @Override // defpackage.uha
    public void eventStart(@NonNull TrackEventType trackEventType, @Nullable sga sgaVar) {
        rl7 rl7Var = (rl7) this.sessionTracker;
        rl7Var.getClass();
        Object trackingKey = getTrackingKey();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) rl7Var.c;
        Map enumMap = (Map) concurrentHashMap.get(trackingKey);
        if (enumMap == null) {
            enumMap = new EnumMap(TrackEventType.class);
            concurrentHashMap.put(trackingKey, enumMap);
        }
        if (enumMap.containsKey(trackEventType)) {
            return;
        }
        if (sgaVar == null) {
            sgaVar = new sga();
        }
        enumMap.put(trackEventType, sgaVar);
    }

    public void trackEvent(@NonNull TrackEventType trackEventType, long j, long j2, @Nullable AdsType adsType, @Nullable ac3 ac3Var, @Nullable eb0 eb0Var) {
        rl7 rl7Var = (rl7) this.sessionTracker;
        rl7Var.getClass();
        rl7Var.h0(this, trackEventType, new sga(j, j2), adsType, eb0Var, ac3Var);
    }
}

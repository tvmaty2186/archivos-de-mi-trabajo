package defpackage;

import io.bidmachine.AdsType;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.AdExtension;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface uha {
    void clearEvent(TrackEventType trackEventType);

    void eventFinish(TrackEventType trackEventType, AdsType adsType, ac3 ac3Var, eb0 eb0Var);

    void eventStart(TrackEventType trackEventType);

    void eventStart(TrackEventType trackEventType, sga sgaVar);

    AdExtension.EventConfiguration getEventConfiguration();

    Object getTrackingKey();

    List getTrackingUrls(TrackEventType trackEventType);
}

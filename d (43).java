package io.bidmachine.iab.vast.activity;

import defpackage.uza;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastPlaybackListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d {
    public final /* synthetic */ VastView a;

    public d(VastView vastView) {
        this.a = vastView;
    }

    public final void a(float f, int i2, int i3) {
        VastView vastView = this.a;
        VastView.C c = vastView.u;
        if (c.f3175h && c.c == 3) {
            return;
        }
        vastView.t.getClass();
        VastView.C c2 = vastView.u;
        String str = vastView.a;
        int i4 = c2.c;
        if (f > i4 * 25.0f) {
            if (i4 == 3) {
                uza.a(str, "Video at third quartile: (%s)", Float.valueOf(f));
                vastView.p(TrackingEvent.thirdQuartile);
                VastPlaybackListener vastPlaybackListener = vastView.w;
                if (vastPlaybackListener != null) {
                    vastPlaybackListener.onVideoThirdQuartile();
                }
            } else if (i4 == 0) {
                uza.a(str, "Video at start: (%s)", Float.valueOf(f));
                vastView.p(TrackingEvent.start);
                VastPlaybackListener vastPlaybackListener2 = vastView.w;
                if (vastPlaybackListener2 != null) {
                    vastPlaybackListener2.onVideoStarted(i2, vastView.u.f ? 0.0f : 1.0f);
                }
            } else if (i4 == 1) {
                uza.a(str, "Video at first quartile: (%s)", Float.valueOf(f));
                vastView.p(TrackingEvent.firstQuartile);
                VastPlaybackListener vastPlaybackListener3 = vastView.w;
                if (vastPlaybackListener3 != null) {
                    vastPlaybackListener3.onVideoFirstQuartile();
                }
            } else if (i4 == 2) {
                uza.a(str, "Video at midpoint: (%s)", Float.valueOf(f));
                vastView.p(TrackingEvent.midpoint);
                VastPlaybackListener vastPlaybackListener4 = vastView.w;
                if (vastPlaybackListener4 != null) {
                    vastPlaybackListener4.onVideoMidpoint();
                }
            }
            vastView.u.c++;
        }
    }
}

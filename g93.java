package defpackage;

import io.bidmachine.rendering.model.engagedclick.CreativeProfile;
import io.bidmachine.rendering.model.engagedclick.EngagedClickAction;
import io.bidmachine.rendering.model.engagedclick.ProfileSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class g93 {
    public final EngagedClickAction a;
    public final CreativeProfile b;
    public final ProfileSource c;
    public final Double d;
    public final Double e;
    public final long f;

    public g93(EngagedClickAction engagedClickAction, CreativeProfile creativeProfile, ProfileSource profileSource, Double d, Double d2, long j) {
        engagedClickAction.getClass();
        creativeProfile.getClass();
        profileSource.getClass();
        this.a = engagedClickAction;
        this.b = creativeProfile;
        this.c = profileSource;
        this.d = d;
        this.e = d2;
        this.f = j;
    }

    public final String toString() {
        return "engagedClickAction - " + this.a + ", profile - " + this.b + ", source - " + this.c + ", diffScore - " + this.d + ", ambientDiff - " + this.e + ", interactionDurationMs - " + this.f;
    }
}

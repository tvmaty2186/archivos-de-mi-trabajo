package defpackage;

import android.view.View;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.ActivityTransition;
import com.google.android.gms.location.DetectedActivity;
import io.bidmachine.AdResponse;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c79 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ c79(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ti1.b(Integer.valueOf(((a79) obj).b), Integer.valueOf(((a79) obj2).b));
            case 1:
                return ti1.b(((ti7) obj).a, ((ti7) obj2).a);
            case 2:
                return ti1.b(((w6a) obj).a, ((w6a) obj2).a);
            case 3:
                return ti1.b(((y6a) obj).a, ((y6a) obj2).a);
            case 4:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 5:
                return ((hcb) obj).b - ((hcb) obj2).b;
            case 6:
                return ti1.b(((twb) obj).a, ((twb) obj2).a);
            case 7:
                return -Double.compare(((AdResponse) obj).getPrice(), ((AdResponse) obj2).getPrice());
            case 8:
                return ti1.b(Integer.valueOf(((mc) obj).e.q), Integer.valueOf(((mc) obj2).e.q));
            case 9:
                return ((Scope) obj).getScopeUri().compareTo(((Scope) obj2).getScopeUri());
            case 10:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            case 11:
                ActivityTransition activityTransition = (ActivityTransition) obj;
                ActivityTransition activityTransition2 = (ActivityTransition) obj2;
                Preconditions.checkNotNull(activityTransition);
                Preconditions.checkNotNull(activityTransition2);
                int activityType = activityTransition.getActivityType();
                int activityType2 = activityTransition2.getActivityType();
                if (activityType == activityType2) {
                    int transitionType = activityTransition.getTransitionType();
                    int transitionType2 = activityTransition2.getTransitionType();
                    if (transitionType == transitionType2) {
                        return 0;
                    }
                    if (transitionType < transitionType2) {
                        return -1;
                    }
                } else if (activityType < activityType2) {
                    return -1;
                }
                return 1;
            default:
                DetectedActivity detectedActivity = (DetectedActivity) obj;
                DetectedActivity detectedActivity2 = (DetectedActivity) obj2;
                Preconditions.checkNotNull(detectedActivity);
                Preconditions.checkNotNull(detectedActivity2);
                int iCompareTo = Integer.valueOf(detectedActivity2.getConfidence()).compareTo(Integer.valueOf(detectedActivity.getConfidence()));
                return iCompareTo == 0 ? Integer.valueOf(detectedActivity.getType()).compareTo(Integer.valueOf(detectedActivity2.getType())) : iCompareTo;
        }
    }
}

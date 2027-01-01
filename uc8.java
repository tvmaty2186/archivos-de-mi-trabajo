package defpackage;

import com.newleaf.app.android.victor.notification.PushChannel;
import com.newleaf.app.android.victor.notification.PushItemBean;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class uc8 {
    public static PushChannel a(PushItemBean pushItemBean) {
        Object next;
        pushItemBean.getClass();
        if (pushItemBean.isCallType() != 1) {
            return PushChannel.DEFAULT;
        }
        Iterator<E> it = PushChannel.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((PushChannel) next).getChannelName(), pushItemBean.getChannel()));
        PushChannel pushChannel = (PushChannel) next;
        if (pushChannel != null) {
            return pushChannel;
        }
        int type = pushItemBean.getType();
        if (type == 3) {
            return PushChannel.CHECK_IN;
        }
        if (type == 5) {
            return PushChannel.COUPONS;
        }
        if (type == 21) {
            return PushChannel.CONTINUE_WATCHING;
        }
        if (type == 98) {
            return PushChannel.REELSHORT_PUSH;
        }
        if (type == 101) {
            return PushChannel.BONUS_TASK;
        }
        switch (type) {
            case 111:
                return PushChannel.RECOMMENDED_SERIES;
            case 112:
                return PushChannel.NEW_SERIES;
            case 113:
                return PushChannel.LIMITED_TIME_FREE;
            default:
                return PushChannel.OTHER;
        }
    }

    public static PushChannel b(String str) {
        Object next;
        Iterator<E> it = PushChannel.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((PushChannel) next).getChannelName(), str));
        PushChannel pushChannel = (PushChannel) next;
        return pushChannel == null ? PushChannel.OTHER : pushChannel;
    }
}

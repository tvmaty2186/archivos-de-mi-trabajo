package defpackage;

import com.aliyun.loader.MediaLoaderV2;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import com.newleaf.app.android.victor.player.realPlayer.PreloadResult;
import com.newleaf.app.android.victor.player.realPlayer.a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class gj {
    public static final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();

    public static void a() {
        ConcurrentLinkedQueue concurrentLinkedQueue = a;
        List<PreloadResult> listQ0 = CollectionsKt.q0(concurrentLinkedQueue);
        concurrentLinkedQueue.clear();
        for (PreloadResult preloadResult : listQ0) {
            MediaLoaderV2 mediaLoaderV2 = a.a;
            a.a(-1, preloadResult.getTaskID());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    public static void b(String str, String str2) {
        PlayInfo playInfo;
        String playURL;
        Object next;
        Integer multiBit;
        List listA = rq8.a(str);
        if (listA != null) {
            Iterator it = listA.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    multiBit = ((PlayInfo) next).getMultiBit();
                }
            } while ((multiBit != null ? multiBit.intValue() : 0) < 1);
            playInfo = (PlayInfo) next;
            if (playInfo == null) {
                if (listA != null) {
                    playInfo = (PlayInfo) listA.get(0);
                } else {
                    playInfo = null;
                }
            }
        } else if (listA != null) {
            playInfo = (PlayInfo) listA.get(0);
        } else {
            playInfo = null;
        }
        if (playInfo != null) {
            f6c.P(playInfo, null);
        }
        if (playInfo == null || (playURL = playInfo.getPlayURL()) == null) {
            return;
        }
        PlayMapInfo currentMapInfo = playInfo.getCurrentMapInfo();
        int width = currentMapInfo != null ? currentMapInfo.getWidth() : 0;
        PlayMapInfo currentMapInfo2 = playInfo.getCurrentMapInfo();
        int height = currentMapInfo2 != null ? currentMapInfo2.getHeight() : 0;
        MediaLoaderV2 mediaLoaderV2 = a.a;
        a.d(str2, playURL, Integer.valueOf(width * height), 0, new hj(), new de(23), 8);
    }
}

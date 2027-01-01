package com.newleaf.app.android.victor.player.realPlayer;

import com.aliyun.loader.MediaLoaderV2;
import com.newleaf.app.android.victor.bean.PlayInfo;
import defpackage.abc;
import defpackage.ae3;
import defpackage.bza;
import defpackage.de;
import defpackage.f6c;
import defpackage.hj;
import defpackage.ki1;
import defpackage.rq8;
import defpackage.rv;
import defpackage.uq1;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static MediaLoaderV2 a;
    public static final uq1 b;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new bza("reelshort-preload-", 4));
        executorServiceNewSingleThreadExecutor.getClass();
        b = abc.b(new ae3(executorServiceNewSingleThreadExecutor).plus(rv.b()));
    }

    public static void a(int i2, String str) {
        if (str == null) {
            return;
        }
        ki1.C(b, null, null, new AliPlayerPreload2$cancelPreloadMedia$1(str, i2, null), 3);
    }

    public static void b(String str, PlayInfo playInfo) {
        if (playInfo != null) {
            f6c.P(playInfo, null);
            ki1.C(b, null, null, new AliPlayerPreload2$preLoadDirector$2$1(str, playInfo, 1000, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    public static void c(String str, String str2) {
        PlayInfo playInfo;
        Object next;
        Integer multiBit;
        List listA = rq8.a(str2);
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
                    playInfo = (PlayInfo) CollectionsKt.firstOrNull(listA);
                } else {
                    playInfo = null;
                }
            }
        } else if (listA != null) {
            playInfo = (PlayInfo) CollectionsKt.firstOrNull(listA);
        } else {
            playInfo = null;
        }
        if (playInfo != null) {
            f6c.P(playInfo, null);
            ki1.C(b, null, null, new AliPlayerPreload2$preLoadDirector$2$1(str, playInfo, 1000, null), 3);
        }
    }

    public static void d(String str, String str2, Integer num, int i2, hj hjVar, de deVar, int i3) {
        if ((i3 & 8) != 0) {
            i2 = 1000;
        }
        ki1.C(b, null, null, new AliPlayerPreload2$preloadMedia$1(hjVar, str2, num, i2, (i3 & 32) != 0 ? null : deVar, str, null), 3);
    }
}

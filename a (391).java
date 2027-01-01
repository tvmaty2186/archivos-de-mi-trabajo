package com.newleaf.app.android.victor.hall.discover.viewmodel;

import android.os.Build;
import android.text.TextUtils;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.bean.VipEntryBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallRankDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.ag4;
import defpackage.bg4;
import defpackage.cd1;
import defpackage.cg4;
import defpackage.cr2;
import defpackage.dd1;
import defpackage.ex0;
import defpackage.ff4;
import defpackage.gg4;
import defpackage.hg4;
import defpackage.hp2;
import defpackage.if4;
import defpackage.ig4;
import defpackage.ip2;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.jg4;
import defpackage.ke0;
import defpackage.kg4;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mf4;
import defpackage.mg4;
import defpackage.n3b;
import defpackage.nf4;
import defpackage.ng4;
import defpackage.of4;
import defpackage.pf4;
import defpackage.qc4;
import defpackage.qf4;
import defpackage.qp;
import defpackage.rg4;
import defpackage.rv;
import defpackage.s2b;
import defpackage.sf4;
import defpackage.sg4;
import defpackage.tg4;
import defpackage.wd4;
import defpackage.xd4;
import defpackage.xxa;
import defpackage.z69;
import defpackage.zq2;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static void a(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new DiscoverDataHelper$Companion$asyncCacheBannerTrailerDataNew$1(arrayList, null));
    }

    public static int b(long j, long j2) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
                Instant instantOfEpochMilli2 = Instant.ofEpochMilli(j2);
                return (int) Math.abs(ChronoUnit.DAYS.between(instantOfEpochMilli.atZone(zoneIdSystemDefault).n(), instantOfEpochMilli2.atZone(zoneIdSystemDefault).n()));
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j2);
            calendar2.set(11, 0);
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            return (int) Math.abs((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static void c() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new DiscoverDataHelper$Companion$clearDiscoverCacheData$1(null));
    }

    public static int d(RefreshScene refreshScene) {
        int i2 = refreshScene == null ? -1 : hp2.$EnumSwitchMapping$0[refreshScene.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                i3 = 3;
                if (i2 != 3) {
                    return 100;
                }
            }
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x004b A[Catch: Exception -> 0x0162, TRY_LEAVE, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e A[PHI: r13
      0x006e: PHI (r13v4 int) = 
      (r13v1 int)
      (r13v1 int)
      (r13v1 int)
      (r13v1 int)
      (r13v1 int)
      (r13v1 int)
      (r13v1 int)
      (r13v1 int)
      (r13v5 int)
      (r13v1 int)
      (r13v1 int)
      (r13v1 int)
     binds: [B:82:0x0145, B:84:0x014c, B:77:0x0132, B:79:0x0139, B:69:0x0111, B:71:0x0118, B:56:0x00d9, B:58:0x00e0, B:49:0x00a8, B:41:0x008c, B:43:0x0093, B:35:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0071 A[Catch: Exception -> 0x0162, TRY_ENTER, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0078 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0086 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:62:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0102 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0108 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x010d A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x012e A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0141 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0155 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0018, B:10:0x0022, B:12:0x0026, B:14:0x002d, B:16:0x0039, B:18:0x003f, B:20:0x0046, B:21:0x004b, B:87:0x0155, B:37:0x0071, B:38:0x0078, B:39:0x007f, B:40:0x0086, B:42:0x008e, B:44:0x0095, B:48:0x009f, B:49:0x00a8, B:50:0x00ab, B:51:0x00b2, B:52:0x00b9, B:53:0x00c5, B:54:0x00cc, B:55:0x00d3, B:57:0x00db, B:59:0x00e2, B:63:0x00ec, B:64:0x00f6, B:65:0x00fc, B:66:0x0102, B:67:0x0108, B:68:0x010d, B:70:0x0113, B:72:0x011a, B:74:0x0122, B:75:0x0128, B:76:0x012e, B:78:0x0134, B:80:0x013b, B:81:0x0141, B:83:0x0147, B:85:0x014e, B:89:0x015d, B:90:0x0160), top: B:94:0x0003 }] */
    public static ArrayList e(int i2, ArrayList arrayList, c cVar, int i3, boolean z) {
        int ui_style;
        ArrayList<HallBookBean> books;
        Object tg4Var;
        ArrayList<HallBookBean> books2;
        ArrayList<HallBookBean> books3;
        String str;
        ArrayList arrayListV;
        String bookshelf_name;
        ArrayList arrayListT;
        String bookshelf_name2;
        if (arrayList != null) {
            try {
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i4 = 0;
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        int i6 = i4 + 1;
                        if (i4 < 0) {
                            cd1.n();
                            throw null;
                        }
                        HallBookShelf hallBookShelf = (HallBookShelf) obj;
                        if (z || i4 != arrayList.size() - 1) {
                            ui_style = hallBookShelf.getUi_style();
                            if (ui_style != 15) {
                                books = hallBookShelf.getBooks();
                                if (books == null && (!books.isEmpty())) {
                                    tg4Var = new tg4(i3, i2, hallBookShelf);
                                } else {
                                    tg4Var = null;
                                }
                            } else if (ui_style != 17) {
                                books2 = hallBookShelf.getBooks();
                                if (books2 == null && (!books2.isEmpty())) {
                                    tg4Var = new kg4(i3, i2, hallBookShelf);
                                } else {
                                    tg4Var = null;
                                }
                            } else if (ui_style != 21) {
                                books3 = hallBookShelf.getBooks();
                                if (books3 == null && (!books3.isEmpty())) {
                                    tg4Var = xxa.a.h0() ? new zq2(i3, i2, hallBookShelf) : new cr2(i3, i2, hallBookShelf);
                                } else {
                                    tg4Var = null;
                                }
                            } else if (ui_style != 23) {
                                tg4Var = iw6.y(i3, i2, hallBookShelf);
                            } else if (ui_style != 10001) {
                                str = "";
                                switch (ui_style) {
                                    case 1:
                                        tg4Var = new wd4(i3, i2, hallBookShelf);
                                        break;
                                    case 2:
                                        tg4Var = new sf4(i3, i2, hallBookShelf);
                                        break;
                                    case 3:
                                        a aVar = ip2.a;
                                        arrayListV = v(i3, i2, hallBookShelf);
                                        if (arrayListV != null && (!arrayListV.isEmpty())) {
                                            bookshelf_name = hallBookShelf.getBookshelf_name();
                                            if (bookshelf_name == null) {
                                                str = bookshelf_name;
                                            }
                                            arrayList2.add(new ag4(str));
                                            arrayList2.addAll(arrayListV);
                                            i3++;
                                        }
                                        tg4Var = null;
                                        break;
                                    case 4:
                                        tg4Var = new if4(i3, i2, hallBookShelf);
                                        break;
                                    case 5:
                                        tg4Var = new mg4(i3, i2, hallBookShelf);
                                        break;
                                    case 6:
                                        a aVar2 = ip2.a;
                                        tg4Var = f(hallBookShelf, i3, Integer.valueOf(i2), cVar);
                                        break;
                                    default:
                                        switch (ui_style) {
                                            case 9:
                                                tg4Var = new pf4(i3, i2, hallBookShelf);
                                                break;
                                            case 10:
                                                tg4Var = new ig4(i3, i2, hallBookShelf);
                                                break;
                                            case 11:
                                                a aVar3 = ip2.a;
                                                arrayListT = t(i3, i2, hallBookShelf);
                                                if (arrayListT != null && (!arrayListT.isEmpty())) {
                                                    bookshelf_name2 = hallBookShelf.getBookshelf_name();
                                                    if (bookshelf_name2 == null) {
                                                        str = bookshelf_name2;
                                                    }
                                                    arrayList2.add(new ag4(str));
                                                    arrayList2.addAll(arrayListT);
                                                    i3++;
                                                }
                                                tg4Var = null;
                                                break;
                                            default:
                                                switch (ui_style) {
                                                    case 1001:
                                                        tg4Var = new mf4(i3, i2, hallBookShelf);
                                                        break;
                                                    case 1002:
                                                        tg4Var = new nf4(i3, i2, hallBookShelf);
                                                        break;
                                                    case 1003:
                                                        tg4Var = new of4(i3, i2, hallBookShelf);
                                                        break;
                                                    default:
                                                        tg4Var = null;
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                tg4Var = new rg4(i3, i2, hallBookShelf);
                            }
                            if (tg4Var != null) {
                                arrayList2.add(tg4Var);
                                i3++;
                            }
                        } else {
                            a aVar4 = ip2.a;
                            if (m(hallBookShelf.getUi_style())) {
                                ArrayList arrayListS = s(i3, i2, hallBookShelf);
                                if (arrayListS != null && (!arrayListS.isEmpty())) {
                                    arrayList2.addAll(arrayListS);
                                }
                            } else {
                                ui_style = hallBookShelf.getUi_style();
                                if (ui_style != 15) {
                                    books = hallBookShelf.getBooks();
                                    if (books == null) {
                                        tg4Var = null;
                                    } else {
                                        tg4Var = null;
                                    }
                                } else if (ui_style != 17) {
                                    books2 = hallBookShelf.getBooks();
                                    if (books2 == null) {
                                        tg4Var = null;
                                    } else {
                                        tg4Var = null;
                                    }
                                } else if (ui_style != 21) {
                                    books3 = hallBookShelf.getBooks();
                                    if (books3 == null) {
                                        tg4Var = null;
                                    } else {
                                        tg4Var = null;
                                    }
                                } else if (ui_style != 23) {
                                    tg4Var = iw6.y(i3, i2, hallBookShelf);
                                } else if (ui_style != 10001) {
                                    str = "";
                                    switch (ui_style) {
                                        case 1:
                                            tg4Var = new wd4(i3, i2, hallBookShelf);
                                            break;
                                        case 2:
                                            tg4Var = new sf4(i3, i2, hallBookShelf);
                                            break;
                                        case 3:
                                            a aVar5 = ip2.a;
                                            arrayListV = v(i3, i2, hallBookShelf);
                                            if (arrayListV != null) {
                                                bookshelf_name = hallBookShelf.getBookshelf_name();
                                                if (bookshelf_name == null) {
                                                    str = bookshelf_name;
                                                }
                                                arrayList2.add(new ag4(str));
                                                arrayList2.addAll(arrayListV);
                                                i3++;
                                            }
                                            tg4Var = null;
                                            break;
                                        case 4:
                                            tg4Var = new if4(i3, i2, hallBookShelf);
                                            break;
                                        case 5:
                                            tg4Var = new mg4(i3, i2, hallBookShelf);
                                            break;
                                        case 6:
                                            a aVar6 = ip2.a;
                                            tg4Var = f(hallBookShelf, i3, Integer.valueOf(i2), cVar);
                                            break;
                                        default:
                                            switch (ui_style) {
                                                case 9:
                                                    tg4Var = new pf4(i3, i2, hallBookShelf);
                                                    break;
                                                case 10:
                                                    tg4Var = new ig4(i3, i2, hallBookShelf);
                                                    break;
                                                case 11:
                                                    a aVar7 = ip2.a;
                                                    arrayListT = t(i3, i2, hallBookShelf);
                                                    if (arrayListT != null) {
                                                        bookshelf_name2 = hallBookShelf.getBookshelf_name();
                                                        if (bookshelf_name2 == null) {
                                                            str = bookshelf_name2;
                                                        }
                                                        arrayList2.add(new ag4(str));
                                                        arrayList2.addAll(arrayListT);
                                                        i3++;
                                                    }
                                                    tg4Var = null;
                                                    break;
                                                default:
                                                    switch (ui_style) {
                                                        case 1001:
                                                            tg4Var = new mf4(i3, i2, hallBookShelf);
                                                            break;
                                                        case 1002:
                                                            tg4Var = new nf4(i3, i2, hallBookShelf);
                                                            break;
                                                        case 1003:
                                                            tg4Var = new of4(i3, i2, hallBookShelf);
                                                            break;
                                                        default:
                                                            tg4Var = null;
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    tg4Var = new rg4(i3, i2, hallBookShelf);
                                }
                                if (tg4Var != null) {
                                    arrayList2.add(tg4Var);
                                    i3++;
                                }
                            }
                        }
                        i4 = i6;
                    }
                    return arrayList2;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static ng4 f(HallBookShelf hallBookShelf, int i2, Integer num, c cVar) {
        HallRankDetail hallRankDetail;
        ArrayList<HallRankDetail> rank_list = hallBookShelf.getRank_list();
        if (rank_list == null || rank_list.isEmpty()) {
            return null;
        }
        if (cVar != null) {
            cVar.q.clear();
        }
        if (cVar != null) {
            int bs_id = hallBookShelf.getBs_id();
            ArrayList<HallRankDetail> rank_list2 = hallBookShelf.getRank_list();
            cVar.j(bs_id, (rank_list2 == null || (hallRankDetail = (HallRankDetail) CollectionsKt.R(0, rank_list2)) == null) ? null : hallRankDetail.getTitle(), hallBookShelf.getBooks());
        }
        ng4 ng4Var = new ng4(i2, num.intValue(), hallBookShelf);
        ArrayList<HallRankDetail> rank_list3 = hallBookShelf.getRank_list();
        if (rank_list3 != null) {
            int size = rank_list3.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                HallRankDetail hallRankDetail2 = rank_list3.get(i4);
                i4++;
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                HallRankDetail hallRankDetail3 = hallRankDetail2;
                hallRankDetail3.setSelect(i3 == 0);
                hallRankDetail3.setShelfId(hallBookShelf.getBs_id());
                i3 = i5;
            }
        }
        return ng4Var;
    }

    public static int h() {
        return ip2.c;
    }

    public static /* synthetic */ Object j(int i2, int i3, String str, String str2, String str3, RefreshScene refreshScene, Integer num, Integer num2, String str4, String str5, SuspendLambda suspendLambda, int i4) {
        int i5 = i2;
        a aVar = ip2.a;
        if ((i4 & 1) != 0) {
            i5 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            str = "";
        }
        if ((i4 & 8) != 0) {
            str2 = "";
        }
        if ((i4 & 16) != 0) {
            str3 = "";
        }
        if ((i4 & 32) != 0) {
            refreshScene = RefreshScene.OTHER;
        }
        if ((i4 & 64) != 0) {
            num = null;
        }
        if ((i4 & 128) != 0) {
            num2 = null;
        }
        if ((i4 & 256) != 0) {
            str4 = null;
        }
        String str6 = (i4 & 512) != 0 ? null : str5;
        String str7 = str4;
        Integer num3 = num2;
        Integer num4 = num;
        RefreshScene refreshScene2 = refreshScene;
        String str8 = str3;
        return aVar.i(i5, i3, str, str2, str8, refreshScene2, num4, num3, str7, str6, suspendLambda);
    }

    public static void k(List list, VipEntryBannerInfo vipEntryBannerInfo) {
        list.getClass();
        sg4 sg4Var = new sg4();
        sg4Var.a = vipEntryBannerInfo;
        list.add(1, sg4Var);
    }

    public static boolean l(VipEntryBannerInfo vipEntryBannerInfo) {
        int popupOrder = vipEntryBannerInfo.getPopupOrder();
        int triggerFrequency = vipEntryBannerInfo.getTriggerFrequency();
        Lazy lazy = s2b.a;
        Pair pairG = s2b.g();
        long jLongValue = pairG != null ? ((Number) pairG.getFirst()).longValue() : 0L;
        int iIntValue = pairG != null ? ((Number) pairG.getSecond()).intValue() : 0;
        return jLongValue == 0 || iIntValue == 0 || b(jLongValue, System.currentTimeMillis()) >= popupOrder || iIntValue < triggerFrequency;
    }

    public static boolean m(int i2) {
        return i2 == 4 || i2 == 9 || i2 == 10 || i2 == 12;
    }

    public static void n(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "discover");
        lt8.a.I("m_custom_event", "refresh_home_click", linkedHashMap);
    }

    public static void p(int i2) {
        Lazy lazy = s2b.a;
        Pair pairG = s2b.g();
        long jLongValue = pairG != null ? ((Number) pairG.getFirst()).longValue() : 0L;
        int iIntValue = pairG != null ? ((Number) pairG.getSecond()).intValue() : 0;
        int iB = b(jLongValue, System.currentTimeMillis());
        int i3 = 1;
        if (jLongValue == 0 || iIntValue == 0 || iB >= i2) {
            jLongValue = System.currentTimeMillis();
        } else {
            i3 = 1 + iIntValue;
        }
        try {
            String str = "discover_vip_entry_record_mark_" + xxa.a.A();
            s2b.k().j(str, jLongValue + SubSlotAdStatusManager.SPLIT_S + i3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        if ((!r2.isEmpty()) == true) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList q(int r23, com.newleaf.app.android.victor.hall.bean.HallBookShelf r24) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.viewmodel.a.q(int, com.newleaf.app.android.victor.hall.bean.HallBookShelf):java.util.ArrayList");
    }

    public static ArrayList r(Integer num, List list, ke0 ke0Var, boolean z, boolean z2, Integer num2) {
        ArrayList arrayList;
        int iIntValue;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    int iIntValue2 = ke0Var != null ? ke0Var.g : num2.intValue();
                    int i2 = ke0Var != null ? ke0Var.c : 0;
                    Integer numValueOf = ke0Var != null ? Integer.valueOf(ke0Var.f3480h) : null;
                    int i3 = z2 ? 1 : ke0Var != null ? ke0Var.d : 0;
                    String str = ke0Var != null ? ke0Var.f : null;
                    int i4 = ke0Var != null ? ke0Var.a + 1 : 0;
                    List list2 = list;
                    ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
                    int i5 = 0;
                    for (Object obj : list2) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            arrayList = null;
                            cd1.n();
                            throw null;
                        }
                        HallBookBean hallBookBean = (HallBookBean) obj;
                        if (!z2) {
                            i5 += i4;
                        }
                        ArrayList arrayList3 = arrayList2;
                        String str2 = str == null ? "" : str;
                        int iIntValue3 = numValueOf != null ? numValueOf.intValue() : 0;
                        if (num != null) {
                            iIntValue = num.intValue();
                            arrayList = null;
                        } else {
                            iIntValue = 0;
                            arrayList = null;
                        }
                        try {
                            arrayList3.add(new ff4(i5, hallBookBean, i2, i3, iIntValue2, str2, iIntValue3, iIntValue, z, z2));
                            arrayList2 = arrayList3;
                            i5 = i6;
                        } catch (Exception unused) {
                            return arrayList;
                        }
                        return arrayList;
                    }
                    return arrayList2;
                }
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
    
        if ((!r15.isEmpty()) == true) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x029e: RETURN (r19 I:java.util.ArrayList) A[SYNTHETIC] (LINE:3178), block:B:147:? */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList s(int r22, int r23, com.newleaf.app.android.victor.hall.bean.HallBookShelf r24) {
        /*
            Method dump skipped, instruction units count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.viewmodel.a.s(int, int, com.newleaf.app.android.victor.hall.bean.HallBookShelf):java.util.ArrayList");
    }

    public static ArrayList t(int i2, int i3, HallBookShelf hallBookShelf) {
        ArrayList<HallBookBean> books;
        try {
            ArrayList<HallBookBean> books2 = hallBookShelf.getBooks();
            if (books2 != null && (!books2.isEmpty()) && (books = hallBookShelf.getBooks()) != null) {
                ArrayList arrayList = new ArrayList(dd1.o(books, 10));
                int size = books.size();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    HallBookBean hallBookBean = books.get(i4);
                    i4++;
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        cd1.n();
                        throw null;
                    }
                    HallBookBean hallBookBean2 = hallBookBean;
                    int bs_id = hallBookShelf.getBs_id();
                    int ui_style = hallBookShelf.getUi_style();
                    String bookshelf_name = hallBookShelf.getBookshelf_name();
                    if (bookshelf_name == null) {
                        bookshelf_name = "";
                    }
                    int batchId = hallBookShelf.getBatchId();
                    hallBookBean2.getClass();
                    arrayList.add(new qf4(i5, hallBookBean2, bs_id, i2, "", bookshelf_name, ui_style, batchId, false, false, i3, 1792));
                    i5 = i6;
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static cg4 u(int i2, HallBookBean hallBookBean, int i3, int i4, String str, String str2, int i5, int i6, int i7, boolean z, boolean z2, int i8) {
        hallBookBean.getClass();
        str.getClass();
        str2.getClass();
        switch (hallBookBean.getItem_type()) {
            case 2:
                return new hg4(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
            case 3:
                return hallBookBean.getContent_type() == 2 ? new bg4(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8) : new d(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
            case 4:
                return new gg4(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
            case 5:
                return new g(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
            case 6:
                return new f(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
            case 7:
                return new h(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
            case 8:
                return xxa.a.h0() ? new i(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8) : new j(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
            case 9:
                PreferenceEntryInfo userPreference = hallBookBean.getUserPreference();
                if (userPreference != null) {
                    userPreference.setConvertList(com.newleaf.app.android.victor.profile.preference.a.g(userPreference.getTasteProfile(), true));
                }
                return new jg4(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
            default:
                e eVar = new e(i2, hallBookBean, i3, i4, str, str2, i5, i6, z, z2, i7, i8);
                eVar.o = new ArrayList();
                return eVar;
        }
    }

    public static ArrayList v(int i2, int i3, HallBookShelf hallBookShelf) {
        ArrayList<HallBookBean> books;
        try {
            ArrayList<HallBookBean> books2 = hallBookShelf.getBooks();
            if (books2 != null && (!books2.isEmpty()) && (books = hallBookShelf.getBooks()) != null) {
                ArrayList arrayList = new ArrayList(dd1.o(books, 10));
                int size = books.size();
                int i4 = 0;
                int i5 = 0;
                while (i4 < size) {
                    HallBookBean hallBookBean = books.get(i4);
                    i4++;
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        cd1.n();
                        throw null;
                    }
                    HallBookBean hallBookBean2 = hallBookBean;
                    int bs_id = hallBookShelf.getBs_id();
                    String bookshelf_name = hallBookShelf.getBookshelf_name();
                    if (bookshelf_name == null) {
                        bookshelf_name = "";
                    }
                    int ui_style = hallBookShelf.getUi_style();
                    int batchId = hallBookShelf.getBatchId();
                    hallBookBean2.getClass();
                    arrayList.add(new xd4(i5, hallBookBean2, bs_id, i2, "", bookshelf_name, ui_style, batchId, false, false, i3, 1792));
                    i5 = i6;
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, java.lang.String] */
    public final Object g(ContinuationImpl continuationImpl) {
        DiscoverDataHelper$Companion$getCacheDiscoverDataV4$1 discoverDataHelper$Companion$getCacheDiscoverDataV4$1;
        Ref$ObjectRef ref$ObjectRef;
        Mutex mutex;
        if (continuationImpl instanceof DiscoverDataHelper$Companion$getCacheDiscoverDataV4$1) {
            discoverDataHelper$Companion$getCacheDiscoverDataV4$1 = (DiscoverDataHelper$Companion$getCacheDiscoverDataV4$1) continuationImpl;
            int i2 = discoverDataHelper$Companion$getCacheDiscoverDataV4$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoverDataHelper$Companion$getCacheDiscoverDataV4$1.label = i2 - Integer.MIN_VALUE;
            } else {
                discoverDataHelper$Companion$getCacheDiscoverDataV4$1 = new DiscoverDataHelper$Companion$getCacheDiscoverDataV4$1(this, continuationImpl);
            }
        } else {
            discoverDataHelper$Companion$getCacheDiscoverDataV4$1 = new DiscoverDataHelper$Companion$getCacheDiscoverDataV4$1(this, continuationImpl);
        }
        Object obj = discoverDataHelper$Companion$getCacheDiscoverDataV4$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = discoverDataHelper$Companion$getCacheDiscoverDataV4$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                kotlinx.coroutines.sync.a aVar = ip2.b;
                discoverDataHelper$Companion$getCacheDiscoverDataV4$1.L$0 = ref$ObjectRef2;
                discoverDataHelper$Companion$getCacheDiscoverDataV4$1.L$1 = aVar;
                discoverDataHelper$Companion$getCacheDiscoverDataV4$1.I$0 = 0;
                discoverDataHelper$Companion$getCacheDiscoverDataV4$1.label = 1;
                if (aVar.a(discoverDataHelper$Companion$getCacheDiscoverDataV4$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ref$ObjectRef = ref$ObjectRef2;
                mutex = aVar;
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex = (Mutex) discoverDataHelper$Companion$getCacheDiscoverDataV4$1.L$1;
                ref$ObjectRef = (Ref$ObjectRef) discoverDataHelper$Companion$getCacheDiscoverDataV4$1.L$0;
                kotlin.b.b(obj);
            }
            try {
                ref$ObjectRef.element = ex0.h(ex0.c);
                Unit unit = Unit.a;
                mutex.b(null);
                String str = (String) ref$ObjectRef.element;
                if (str == null || str.length() <= 0) {
                    return null;
                }
                Object objFromJson = qc4.a.fromJson((String) ref$ObjectRef.element, (Class<Object>) HallResponse.class);
                ((HallResponse) objFromJson).setNetData(false);
                return (HallResponse) objFromJson;
            } catch (Throwable th) {
                mutex.b(null);
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object i(int i2, int i3, String str, String str2, String str3, RefreshScene refreshScene, Integer num, Integer num2, String str4, String str5, ContinuationImpl continuationImpl) {
        DiscoverDataHelper$Companion$getHallDataByNetV4$1 discoverDataHelper$Companion$getHallDataByNetV4$1;
        int i4;
        UserTestGroupInfo userTestGroupInfo;
        ArrayList<UserTestGroupInfo> test_group;
        UserTestGroupInfo userTestGroupInfo2;
        Integer is_new_user;
        if (continuationImpl instanceof DiscoverDataHelper$Companion$getHallDataByNetV4$1) {
            discoverDataHelper$Companion$getHallDataByNetV4$1 = (DiscoverDataHelper$Companion$getHallDataByNetV4$1) continuationImpl;
            int i5 = discoverDataHelper$Companion$getHallDataByNetV4$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                discoverDataHelper$Companion$getHallDataByNetV4$1.label = i5 - Integer.MIN_VALUE;
            } else {
                discoverDataHelper$Companion$getHallDataByNetV4$1 = new DiscoverDataHelper$Companion$getHallDataByNetV4$1(this, continuationImpl);
            }
        } else {
            discoverDataHelper$Companion$getHallDataByNetV4$1 = new DiscoverDataHelper$Companion$getHallDataByNetV4$1(this, continuationImpl);
        }
        Object obj = discoverDataHelper$Companion$getHallDataByNetV4$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i6 = discoverDataHelper$Companion$getHallDataByNetV4$1.label;
        try {
            if (i6 == 0) {
                kotlin.b.b(obj);
                a aVar = ip2.a;
                try {
                    UserInfo userInfoB = xxa.a.B();
                    if (userInfoB == null || (is_new_user = userInfoB.getIs_new_user()) == null || is_new_user.intValue() != 1) {
                        i4 = 0;
                    } else {
                        Lazy lazy = s2b.a;
                        if (s2b.k().a("first_request_hall_data_v4", true).booleanValue()) {
                            s2b.k().g("first_request_hall_data_v4", false);
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                    }
                } catch (Exception unused) {
                }
                a aVar2 = ip2.a;
                int iD = d(refreshScene);
                n3b n3bVarC = qp.c();
                UserInfo userInfoB2 = xxa.a.B();
                if (userInfoB2 == null || (test_group = userInfoB2.getTest_group()) == null) {
                    userTestGroupInfo = null;
                } else {
                    int size = test_group.size();
                    int i7 = 0;
                    do {
                        if (i7 >= size) {
                            userTestGroupInfo2 = null;
                            break;
                        }
                        userTestGroupInfo2 = test_group.get(i7);
                        i7++;
                    } while (!TextUtils.equals(userTestGroupInfo2.getName(), "HallV4AbTest"));
                    userTestGroupInfo = userTestGroupInfo2;
                }
                String group = userTestGroupInfo != null ? userTestGroupInfo.getGroup() : null;
                boolean z = z69.c;
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$3 = SpillingKt.nullOutSpilledVariable(refreshScene);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$4 = SpillingKt.nullOutSpilledVariable(num);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$5 = SpillingKt.nullOutSpilledVariable(num2);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$8 = SpillingKt.nullOutSpilledVariable(this);
                discoverDataHelper$Companion$getHallDataByNetV4$1.L$9 = SpillingKt.nullOutSpilledVariable(this);
                discoverDataHelper$Companion$getHallDataByNetV4$1.I$0 = i2;
                discoverDataHelper$Companion$getHallDataByNetV4$1.I$1 = i3;
                discoverDataHelper$Companion$getHallDataByNetV4$1.I$2 = 0;
                discoverDataHelper$Companion$getHallDataByNetV4$1.I$3 = 0;
                discoverDataHelper$Companion$getHallDataByNetV4$1.I$4 = i4;
                discoverDataHelper$Companion$getHallDataByNetV4$1.I$5 = 1;
                discoverDataHelper$Companion$getHallDataByNetV4$1.I$6 = iD;
                discoverDataHelper$Companion$getHallDataByNetV4$1.label = 1;
                Object objV1 = n3bVarC.v1(group, i4, z ? 1 : 0, 1, i2, i3, str, str2, str3, iD, num, num2, str4, str5, discoverDataHelper$Companion$getHallDataByNetV4$1);
                if (objV1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objV1;
            } else {
                if (i6 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return (BaseResp) obj;
        } catch (Throwable th) {
            th.printStackTrace();
            rv.B("getHallDataByNetV4  error-->" + th);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, ContinuationImpl continuationImpl) {
        DiscoverDataHelper$Companion$saveDiscoverDataV4$1 discoverDataHelper$Companion$saveDiscoverDataV4$1;
        Mutex mutex;
        if (continuationImpl instanceof DiscoverDataHelper$Companion$saveDiscoverDataV4$1) {
            discoverDataHelper$Companion$saveDiscoverDataV4$1 = (DiscoverDataHelper$Companion$saveDiscoverDataV4$1) continuationImpl;
            int i2 = discoverDataHelper$Companion$saveDiscoverDataV4$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoverDataHelper$Companion$saveDiscoverDataV4$1.label = i2 - Integer.MIN_VALUE;
            } else {
                discoverDataHelper$Companion$saveDiscoverDataV4$1 = new DiscoverDataHelper$Companion$saveDiscoverDataV4$1(this, continuationImpl);
            }
        } else {
            discoverDataHelper$Companion$saveDiscoverDataV4$1 = new DiscoverDataHelper$Companion$saveDiscoverDataV4$1(this, continuationImpl);
        }
        Object obj = discoverDataHelper$Companion$saveDiscoverDataV4$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = discoverDataHelper$Companion$saveDiscoverDataV4$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                if (str != null && str.length() > 0) {
                    mutex = ip2.b;
                    discoverDataHelper$Companion$saveDiscoverDataV4$1.L$0 = str;
                    discoverDataHelper$Companion$saveDiscoverDataV4$1.L$1 = mutex;
                    discoverDataHelper$Companion$saveDiscoverDataV4$1.I$0 = 0;
                    discoverDataHelper$Companion$saveDiscoverDataV4$1.label = 1;
                    if (mutex.a(discoverDataHelper$Companion$saveDiscoverDataV4$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.a;
            }
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) discoverDataHelper$Companion$saveDiscoverDataV4$1.L$1;
            String str2 = (String) discoverDataHelper$Companion$saveDiscoverDataV4$1.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            str = str2;
            ex0.j(ex0.c, str);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }
}

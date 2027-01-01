package com.cms.ad.sdk.store;

import androidx.room.RoomDatabase;
import androidx.room.util.a;
import defpackage.bh7;
import defpackage.cb;
import defpackage.d0;
import defpackage.g29;
import defpackage.js1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.n29;
import defpackage.vd;
import defpackage.wd;
import defpackage.xd;
import defpackage.y93;
import defpackage.z93;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0018\u0010\u0012J\u001e\u0010\u001a\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\fH\u0096@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/cms/ad/sdk/store/AdPointDao_Impl;", "Lcom/cms/ad/sdk/store/AdPointDao;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/cms/ad/sdk/store/AdPoint;", "adPoint", "", "insert", "(Lcom/cms/ad/sdk/store/AdPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "time", "getPointFromTime", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "getPointsByLimit", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pointId", "deleteByPointId", "ids", "deleteByIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/RoomDatabase;", "Lz93;", "__insertAdapterOfAdPoint", "Lz93;", "Ly93;", "__updateAdapterOfAdPoint", "Ly93;", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdPointDao_Impl implements AdPointDao {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final RoomDatabase __db;

    @NotNull
    private final z93 __insertAdapterOfAdPoint;

    @NotNull
    private final y93 __updateAdapterOfAdPoint;

    public AdPointDao_Impl(@NotNull RoomDatabase roomDatabase) {
        roomDatabase.getClass();
        this.__db = roomDatabase;
        this.__insertAdapterOfAdPoint = new z93() { // from class: com.cms.ad.sdk.store.AdPointDao_Impl.1
            @Override // defpackage.z93
            public void bind(n29 statement, AdPoint entity) {
                statement.getClass();
                entity.getClass();
                statement.e(1, entity.getId());
                String eventName = entity.getEventName();
                if (eventName == null) {
                    statement.g(2);
                } else {
                    statement.a0(2, eventName);
                }
                String eventTime = entity.getEventTime();
                if (eventTime == null) {
                    statement.g(3);
                } else {
                    statement.a0(3, eventTime);
                }
                String pointId = entity.getPointId();
                if (pointId == null) {
                    statement.g(4);
                } else {
                    statement.a0(4, pointId);
                }
                String subSlotLinkId = entity.getSubSlotLinkId();
                if (subSlotLinkId == null) {
                    statement.g(5);
                } else {
                    statement.a0(5, subSlotLinkId);
                }
                String subSlotId = entity.getSubSlotId();
                if (subSlotId == null) {
                    statement.g(6);
                } else {
                    statement.a0(6, subSlotId);
                }
                String adUnitId = entity.getAdUnitId();
                if (adUnitId == null) {
                    statement.g(7);
                } else {
                    statement.a0(7, adUnitId);
                }
                statement.a0(8, entity.getData());
            }

            @Override // defpackage.z93
            public String createQuery() {
                return "INSERT OR ABORT INTO `ad_point` (`id`,`event_name`,`event_time`,`point_id`,`sub_slot_link_id`,`sub_slot_id`,`ad_unit_id`,`data`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            }
        };
        this.__updateAdapterOfAdPoint = new y93() { // from class: com.cms.ad.sdk.store.AdPointDao_Impl.2
            @Override // defpackage.y93
            public void bind(n29 statement, AdPoint entity) {
                statement.getClass();
                entity.getClass();
                statement.e(1, entity.getId());
                String eventName = entity.getEventName();
                if (eventName == null) {
                    statement.g(2);
                } else {
                    statement.a0(2, eventName);
                }
                String eventTime = entity.getEventTime();
                if (eventTime == null) {
                    statement.g(3);
                } else {
                    statement.a0(3, eventTime);
                }
                String pointId = entity.getPointId();
                if (pointId == null) {
                    statement.g(4);
                } else {
                    statement.a0(4, pointId);
                }
                String subSlotLinkId = entity.getSubSlotLinkId();
                if (subSlotLinkId == null) {
                    statement.g(5);
                } else {
                    statement.a0(5, subSlotLinkId);
                }
                String subSlotId = entity.getSubSlotId();
                if (subSlotId == null) {
                    statement.g(6);
                } else {
                    statement.a0(6, subSlotId);
                }
                String adUnitId = entity.getAdUnitId();
                if (adUnitId == null) {
                    statement.g(7);
                } else {
                    statement.a0(7, adUnitId);
                }
                statement.a0(8, entity.getData());
                statement.e(9, entity.getId());
            }

            @Override // defpackage.y93
            public String createQuery() {
                return "UPDATE OR ABORT `ad_point` SET `id` = ?,`event_name` = ?,`event_time` = ?,`point_id` = ?,`sub_slot_link_id` = ?,`sub_slot_id` = ?,`ad_unit_id` = ?,`data` = ? WHERE `id` = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteByIds$lambda$0(String str, List list, g29 g29Var) throws Exception {
        g29Var.getClass();
        n29 n29VarO = g29Var.O(str);
        try {
            Iterator it = list.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                n29VarO.e(i2, ((Number) it.next()).intValue());
                i2++;
            }
            n29VarO.N();
            return Unit.a;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteByPointId$lambda$0(String str, String str2, g29 g29Var) throws Exception {
        g29Var.getClass();
        n29 n29VarO = g29Var.O(str);
        try {
            n29VarO.a0(1, str2);
            n29VarO.N();
            return Unit.a;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAll$lambda$0(String str, g29 g29Var) throws Exception {
        g29Var.getClass();
        n29 n29VarO = g29Var.O(str);
        try {
            int iR = ki1.r(n29VarO, "id");
            int iR2 = ki1.r(n29VarO, "event_name");
            int iR3 = ki1.r(n29VarO, "event_time");
            int iR4 = ki1.r(n29VarO, "point_id");
            int iR5 = ki1.r(n29VarO, "sub_slot_link_id");
            int iR6 = ki1.r(n29VarO, "sub_slot_id");
            int iR7 = ki1.r(n29VarO, "ad_unit_id");
            int iR8 = ki1.r(n29VarO, "data");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                arrayList.add(new AdPoint((int) n29VarO.getLong(iR), n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2), n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3), n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4), n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5), n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6), n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7), n29VarO.t0(iR8)));
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdPoint getPointFromTime$lambda$0(String str, String str2, g29 g29Var) throws Exception {
        g29Var.getClass();
        n29 n29VarO = g29Var.O(str);
        try {
            n29VarO.a0(1, str2);
            int iR = ki1.r(n29VarO, "id");
            int iR2 = ki1.r(n29VarO, "event_name");
            int iR3 = ki1.r(n29VarO, "event_time");
            int iR4 = ki1.r(n29VarO, "point_id");
            int iR5 = ki1.r(n29VarO, "sub_slot_link_id");
            int iR6 = ki1.r(n29VarO, "sub_slot_id");
            int iR7 = ki1.r(n29VarO, "ad_unit_id");
            int iR8 = ki1.r(n29VarO, "data");
            AdPoint adPoint = null;
            if (n29VarO.N()) {
                adPoint = new AdPoint((int) n29VarO.getLong(iR), n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2), n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3), n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4), n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5), n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6), n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7), n29VarO.t0(iR8));
            }
            return adPoint;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getPointsByLimit$lambda$0(String str, int i2, g29 g29Var) throws Exception {
        g29Var.getClass();
        n29 n29VarO = g29Var.O(str);
        try {
            n29VarO.e(1, i2);
            int iR = ki1.r(n29VarO, "id");
            int iR2 = ki1.r(n29VarO, "event_name");
            int iR3 = ki1.r(n29VarO, "event_time");
            int iR4 = ki1.r(n29VarO, "point_id");
            int iR5 = ki1.r(n29VarO, "sub_slot_link_id");
            int iR6 = ki1.r(n29VarO, "sub_slot_id");
            int iR7 = ki1.r(n29VarO, "ad_unit_id");
            int iR8 = ki1.r(n29VarO, "data");
            ArrayList arrayList = new ArrayList();
            while (n29VarO.N()) {
                arrayList.add(new AdPoint((int) n29VarO.getLong(iR), n29VarO.isNull(iR2) ? null : n29VarO.t0(iR2), n29VarO.isNull(iR3) ? null : n29VarO.t0(iR3), n29VarO.isNull(iR4) ? null : n29VarO.t0(iR4), n29VarO.isNull(iR5) ? null : n29VarO.t0(iR5), n29VarO.isNull(iR6) ? null : n29VarO.t0(iR6), n29VarO.isNull(iR7) ? null : n29VarO.t0(iR7), n29VarO.t0(iR8)));
            }
            return arrayList;
        } finally {
            n29VarO.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit insert$lambda$0(AdPointDao_Impl adPointDao_Impl, AdPoint adPoint, g29 g29Var) {
        g29Var.getClass();
        adPointDao_Impl.__insertAdapterOfAdPoint.insert(g29Var, adPoint);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit update$lambda$0(AdPointDao_Impl adPointDao_Impl, AdPoint adPoint, g29 g29Var) {
        g29Var.getClass();
        adPointDao_Impl.__updateAdapterOfAdPoint.handle(g29Var, adPoint);
        return Unit.a;
    }

    @Override // com.cms.ad.sdk.store.AdPointDao
    @Nullable
    public Object deleteByIds(@NotNull List<Integer> list, @NotNull Continuation<? super Unit> continuation) {
        StringBuilder sbN = js1.n("DELETE FROM ad_point WHERE id IN (");
        bh7.d(list.size(), sbN);
        sbN.append(")");
        Object objC = a.c(this.__db, false, true, new wd(sbN.toString(), list, 0), continuation);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }

    @Override // com.cms.ad.sdk.store.AdPointDao
    @Nullable
    public Object deleteByPointId(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objC = a.c(this.__db, false, true, new d0(str, 1), continuation);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }

    @Override // com.cms.ad.sdk.store.AdPointDao
    @Nullable
    public Object getAll(@NotNull Continuation<? super List<AdPoint>> continuation) {
        return a.c(this.__db, true, false, new cb(4), continuation);
    }

    @Override // com.cms.ad.sdk.store.AdPointDao
    @Nullable
    public Object getPointFromTime(@NotNull String str, @NotNull Continuation<? super AdPoint> continuation) {
        return a.c(this.__db, true, false, new d0(str, 2), continuation);
    }

    @Override // com.cms.ad.sdk.store.AdPointDao
    @Nullable
    public Object getPointsByLimit(int i2, @NotNull Continuation<? super List<AdPoint>> continuation) {
        return a.c(this.__db, true, false, new vd(i2, 0), continuation);
    }

    @Override // com.cms.ad.sdk.store.AdPointDao
    @Nullable
    public Object insert(@NotNull AdPoint adPoint, @NotNull Continuation<? super Unit> continuation) {
        Object objC = a.c(this.__db, false, true, new xd(this, adPoint, 0), continuation);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }

    @Override // com.cms.ad.sdk.store.AdPointDao
    @Nullable
    public Object update(@NotNull AdPoint adPoint, @NotNull Continuation<? super Unit> continuation) {
        Object objC = a.c(this.__db, false, true, new xd(this, adPoint, 1), continuation);
        return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Unit.a;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cms/ad/sdk/store/AdPointDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> getRequiredConverters() {
            return EmptyList.INSTANCE;
        }

        private Companion() {
        }
    }
}

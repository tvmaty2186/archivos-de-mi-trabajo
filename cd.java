package defpackage;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.concurrent.futures.b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.DirectExecutor;
import com.applovin.impl.c3;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.h;
import com.applovin.impl.n;
import com.applovin.impl.n2;
import com.applovin.impl.p;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.q;
import com.applovin.impl.r8;
import com.applovin.impl.sdk.l;
import com.applovin.impl.v2;
import com.applovin.impl.w2;
import com.applovin.impl.x4;
import com.applovin.sdk.AppLovinPostbackListener;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerAdNetworkEventType;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.MediationNetwork;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.internal.protocol.Protocol;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.google.common.collect.ImmutableList;
import com.newleaf.app.android.victor.actor.ActorDetailActivity;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cd implements OnPaidEventListener, ConsentInformation.OnConsentInfoUpdateSuccessListener, v44, Continuation, z3a, wb2, mp4, py0, xo1, x4.a, vh1, kq5, nj8, k29, UserMessagingPlatform.OnConsentFormLoadFailureListener, w2.a, x4.b {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cd(String str, Activity activity, Function0 function0) {
        this.a = 15;
        this.d = str;
        this.b = activity;
        this.c = function0;
    }

    @Override // defpackage.vh1
    public void a() {
        String str = (String) this.d;
        Activity activity = (Activity) this.b;
        Function0 function0 = (Function0) this.c;
        lt8.a.A0("allow_click", str);
        AtomicBoolean atomicBoolean = oq7.o;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                activity.startActivity(new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS", Uri.parse("package:" + AppConfig.INSTANCE.getApplication().getPackageName())));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        function0.invoke();
    }

    @Override // defpackage.xo1
    public void accept(Object obj) {
        u13 u13Var = (u13) this.b;
        ((kf6) obj).C(u13Var.a, (xe6) this.c, (xd6) this.d);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046 A[PHI: r13
      0x0046: PHI (r13v26 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason) = 
      (r13v19 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r13v20 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r13v21 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r13v22 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r13v23 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
      (r13v24 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
     binds: [B:11:0x0044, B:14:0x004e, B:17:0x0057, B:20:0x0060, B:23:0x0069, B:26:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.k29
    public Object apply(Object obj) {
        long jInsert;
        m29 m29Var;
        int i2 = this.a;
        int i3 = 2;
        int i4 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i5 = 0;
        switch (i2) {
            case 20:
                m29 m29Var2 = (m29) obj4;
                w80 w80Var = (w80) obj3;
                q83 q83Var = w80Var.c;
                String str = w80Var.a;
                y90 y90Var = (y90) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = m29Var2.d().compileStatement("PRAGMA page_size").simpleQueryForLong() * m29Var2.d().compileStatement("PRAGMA page_count").simpleQueryForLong();
                x80 x80Var = m29Var2.d;
                if (jSimpleQueryForLong >= x80Var.a) {
                    m29Var2.m(1L, LogEventDropped$Reason.CACHE_FULL, str);
                    return -1L;
                }
                Long lH = m29.h(sQLiteDatabase, y90Var);
                if (lH != null) {
                    jInsert = lH.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", y90Var.a);
                    contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(w68.a(y90Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = y90Var.b;
                    if (bArr != null) {
                        contentValues.put(HandleInvocationsFromAdViewer.KEY_EXTRAS, Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i6 = x80Var.e;
                byte[] bArr2 = q83Var.b;
                boolean z = bArr2.length <= i6;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(w80Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(w80Var.e));
                contentValues2.put("payload_encoding", q83Var.a.a);
                contentValues2.put("code", w80Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put(HandleInvocationsFromAdViewer.KEY_PAYLOAD, z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", w80Var.g);
                contentValues2.put("pseudonymous_id", w80Var.f4467h);
                contentValues2.put("experiment_ids_clear_blob", w80Var.f4468i);
                contentValues2.put("experiment_ids_encrypted_blob", w80Var.j);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i6));
                    for (int i7 = 1; i7 <= iCeil; i7++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i7 - 1) * i6, Math.min(i7 * i6, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i7));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(w80Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            case 21:
                m29 m29Var3 = (m29) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                y90 y90Var2 = (y90) obj2;
                Cursor cursor = (Cursor) obj;
                while (true) {
                    if (!cursor.moveToNext()) {
                        return null;
                    }
                    long j = cursor.getLong(i5);
                    int i8 = cursor.getInt(7) != 0 ? i4 : i5;
                    v80 v80Var = new v80();
                    v80Var.f = new HashMap();
                    String string = cursor.getString(i4);
                    if (string == null) {
                        j2b.o("Null transportName");
                        return null;
                    }
                    v80Var.a = string;
                    v80Var.d = Long.valueOf(cursor.getLong(i3));
                    v80Var.e = Long.valueOf(cursor.getLong(3));
                    if (i8 != 0) {
                        String string2 = cursor.getString(4);
                        v80Var.c = new q83(string2 == null ? m29.f : new y83(string2), cursor.getBlob(5));
                        m29Var = m29Var3;
                    } else {
                        String string3 = cursor.getString(4);
                        y83 y83Var = string3 == null ? m29.f : new y83(string3);
                        Cursor cursorQuery = m29Var3.d().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            Cursor cursor2 = cursorQuery;
                            ArrayList arrayList2 = new ArrayList();
                            int length = i5;
                            while (cursor2.moveToNext()) {
                                byte[] blob = cursor2.getBlob(i5);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr3 = new byte[length];
                            int i9 = i5;
                            int length2 = i9;
                            while (i9 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i9);
                                m29 m29Var4 = m29Var3;
                                ArrayList arrayList3 = arrayList2;
                                System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                                length2 += bArr4.length;
                                i9++;
                                arrayList2 = arrayList3;
                                m29Var3 = m29Var4;
                            }
                            m29Var = m29Var3;
                            cursorQuery.close();
                            v80Var.c = new q83(y83Var, bArr3);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        v80Var.b = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        v80Var.g = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        v80Var.f4363h = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        v80Var.f4364i = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        v80Var.j = cursor.getBlob(11);
                    }
                    arrayList.add(new l90(j, y90Var2, v80Var.b()));
                    m29Var3 = m29Var;
                    i3 = 2;
                    i4 = 1;
                    i5 = 0;
                }
                break;
            default:
                m29 m29Var5 = (m29) obj4;
                HashMap map = (HashMap) obj3;
                ve9 ve9Var = (ve9) obj2;
                ArrayList arrayList4 = (ArrayList) ve9Var.d;
                Cursor cursor3 = (Cursor) obj;
                m29Var5.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(0);
                    int i10 = cursor3.getInt(1);
                    LogEventDropped$Reason logEventDropped$Reason = LogEventDropped$Reason.REASON_UNKNOWN;
                    if (i10 != logEventDropped$Reason.getNumber()) {
                        LogEventDropped$Reason logEventDropped$Reason2 = LogEventDropped$Reason.MESSAGE_TOO_OLD;
                        if (i10 == logEventDropped$Reason2.getNumber()) {
                            logEventDropped$Reason = logEventDropped$Reason2;
                        } else {
                            logEventDropped$Reason2 = LogEventDropped$Reason.CACHE_FULL;
                            if (i10 == logEventDropped$Reason2.getNumber()) {
                                logEventDropped$Reason = logEventDropped$Reason2;
                            } else {
                                logEventDropped$Reason2 = LogEventDropped$Reason.PAYLOAD_TOO_BIG;
                                if (i10 == logEventDropped$Reason2.getNumber()) {
                                    logEventDropped$Reason = logEventDropped$Reason2;
                                } else {
                                    logEventDropped$Reason2 = LogEventDropped$Reason.MAX_RETRIES_REACHED;
                                    if (i10 == logEventDropped$Reason2.getNumber()) {
                                        logEventDropped$Reason = logEventDropped$Reason2;
                                    } else {
                                        logEventDropped$Reason2 = LogEventDropped$Reason.INVALID_PAYLOD;
                                        if (i10 == logEventDropped$Reason2.getNumber()) {
                                            logEventDropped$Reason = logEventDropped$Reason2;
                                        } else {
                                            logEventDropped$Reason2 = LogEventDropped$Reason.SERVER_ERROR;
                                            if (i10 == logEventDropped$Reason2.getNumber()) {
                                                logEventDropped$Reason = logEventDropped$Reason2;
                                            } else {
                                                r32.g(Integer.valueOf(i10), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    long j2 = cursor3.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    List list = (List) map.get(string4);
                    int i11 = oy5.c;
                    list.add(new oy5(j2, logEventDropped$Reason));
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i12 = ry5.c;
                    new ArrayList();
                    arrayList4.add(new ry5((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long time = m29Var5.b.getTime();
                SQLiteDatabase sQLiteDatabaseD = m29Var5.d();
                sQLiteDatabaseD.beginTransaction();
                try {
                    bda bdaVar = (bda) m29.r(sQLiteDatabaseD.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new j29(time));
                    sQLiteDatabaseD.setTransactionSuccessful();
                    sQLiteDatabaseD.endTransaction();
                    ve9Var.c = bdaVar;
                    ve9Var.e = new da4(new ww9(m29Var5.d().compileStatement("PRAGMA page_size").simpleQueryForLong() * m29Var5.d().compileStatement("PRAGMA page_count").simpleQueryForLong(), x80.f.a));
                    ve9Var.b = (String) m29Var5.e.get();
                    return new z91((bda) ve9Var.c, Collections.unmodifiableList(arrayList4), (da4) ve9Var.e, (String) ve9Var.b);
                } catch (Throwable th2) {
                    sQLiteDatabaseD.endTransaction();
                    throw th2;
                }
        }
    }

    @Override // defpackage.py0
    public Object attachCompleter(b bVar) {
        Executor executor = (Executor) this.b;
        String str = (String) this.d;
        Function0 function0 = (Function0) this.c;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        av5 av5Var = new av5(atomicBoolean, 0);
        DirectExecutor directExecutor = DirectExecutor.INSTANCE;
        ew8 ew8Var = bVar.c;
        if (ew8Var != null) {
            ew8Var.addListener(av5Var, directExecutor);
        }
        executor.execute(new bv5(atomicBoolean, bVar, function0, 0));
        return str;
    }

    @Override // defpackage.v44
    public void b(Throwable th) {
        Client client = (Client) this.b;
        Protocol.Command command = (Protocol.Command) this.c;
        CompletionCallback completionCallback = (CompletionCallback) this.d;
        Client.Companion companion = Client.INSTANCE;
        completionCallback.getClass();
        client.p.submit(new m91(client, command, completionCallback, th, 1));
    }

    @Override // defpackage.wb2
    public ImmutableList c(int i2, uga ugaVar, int[] iArr) {
        pb2 pb2Var = (pb2) this.b;
        String str = (String) this.d;
        String str2 = (String) this.c;
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (int i3 = 0; i3 < ugaVar.a; i3++) {
            ev4VarBuilder.d(new ub2(i2, ugaVar, i3, pb2Var, iArr[i3], str, str2));
        }
        return ev4VarBuilder.b();
    }

    @Override // defpackage.z3a
    public Object execute() {
        qa2 qa2Var = (qa2) this.b;
        y90 y90Var = (y90) this.c;
        w80 w80Var = (w80) this.d;
        m29 m29Var = qa2Var.d;
        m29Var.getClass();
        Priority priority = y90Var.c;
        if (Log.isLoggable(r32.w("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(priority);
        }
        ((Long) m29Var.i(new cd(m29Var, 20, w80Var, y90Var))).getClass();
        qa2Var.a.s(y90Var, 1, false);
        return null;
    }

    @Override // defpackage.kq5
    public Object get() {
        return "Upgrade detected: " + ((l1b) this.b) + " -> " + ((l1b) this.c) + ", last max version: " + ((l1b) this.d);
    }

    @Override // defpackage.mp4
    public void k(uk4 uk4Var, int i2, int i3) {
        String chapter_id;
        String bookId;
        int i4 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i4) {
            case 6:
                fo2 fo2Var = (fo2) obj3;
                wd4 wd4Var = (wd4) obj2;
                List list = (List) obj;
                if (ji1.x()) {
                    if (i2 != 1 || i3 != 3) {
                    }
                } else if (i2 != 2 || i3 != 3) {
                }
                Context context = ((RecyclerView) uk4Var.b.b).getContext();
                context.getClass();
                fo2Var.e(context, wd4Var, list, 3);
                c.S(lt8.a, "main_scene", "check_more_flip", null, null, null, wd4Var.b.getBs_id(), 92);
                break;
            case 7:
                kg4 kg4Var = (kg4) obj3;
                List list2 = (List) obj2;
                fo2 fo2Var2 = (fo2) obj;
                if (ji1.x()) {
                    if (i2 != 1 || i3 != 3) {
                    }
                } else if (i2 != 2 || i3 != 3) {
                }
                int i5 = SeeAllActivity.M;
                Context context2 = ((RecyclerView) uk4Var.b.b).getContext();
                context2.getClass();
                HallBookShelf hallBookShelf = kg4Var.b;
                int bs_id = hallBookShelf.getBs_id();
                String bookshelf_name = hallBookShelf.getBookshelf_name();
                String str = bookshelf_name == null ? "" : bookshelf_name;
                int i6 = kg4Var.c;
                String strU = CollectionsKt.U(list2, ",", null, null, new ls1(12), 30);
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = fo2Var2.c;
                h36.o(context2, bs_id, str, i6, 3, strU, cVar.n, cVar.l, hallBookShelf.getBatchId(), true, 2);
                c.S(lt8.a, "main_scene", "check_more_flip", null, null, null, hallBookShelf.getBs_id(), 92);
                break;
            case 8:
                kg4 kg4Var2 = (kg4) obj3;
                List list3 = (List) obj2;
                fo2 fo2Var3 = (fo2) obj;
                if (ji1.x()) {
                    if (i2 != 1 || i3 != 3) {
                    }
                } else if (i2 != 2 || i3 != 3) {
                }
                int i7 = SeeAllActivity.M;
                Context context3 = ((RecyclerView) uk4Var.b.b).getContext();
                context3.getClass();
                HallBookShelf hallBookShelf2 = kg4Var2.b;
                int bs_id2 = hallBookShelf2.getBs_id();
                String bookshelf_name2 = hallBookShelf2.getBookshelf_name();
                String str2 = bookshelf_name2 == null ? "" : bookshelf_name2;
                int i8 = kg4Var2.c;
                String strU2 = CollectionsKt.U(list3, ",", null, null, new ls1(13), 30);
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar2 = fo2Var3.c;
                h36.o(context3, bs_id2, str2, i8, 3, strU2, cVar2.n, cVar2.l, hallBookShelf2.getBatchId(), true, 2);
                c.S(lt8.a, "main_scene", "check_more_flip", null, null, null, hallBookShelf2.getBs_id(), 92);
                break;
            case 16:
                p08 p08Var = (p08) obj3;
                wc5 wc5Var = (wc5) obj2;
                k08 k08Var = (k08) obj;
                if (ji1.x()) {
                    if (i2 != 1 || i3 != 3) {
                    }
                } else if (i2 != 2 || i3 != 3) {
                }
                View view = wc5Var.d;
                view.getClass();
                p08Var.b(view, k08Var.a);
                p08Var.c();
                break;
            default:
                uc5 uc5Var = (uc5) obj3;
                u08 u08Var = (u08) obj2;
                k08 k08Var2 = (k08) obj;
                if (ji1.x()) {
                    if (i2 != 1 || i3 != 3) {
                    }
                } else if (i2 != 2 || i3 != 3) {
                }
                int i9 = ActorDetailActivity.E;
                Context context4 = uc5Var.d.getContext();
                context4.getClass();
                g gVar = u08Var.b;
                String str3 = gVar.o;
                if (str3 == null) {
                    str3 = "";
                }
                String actor_id = k08Var2.a.getActor_id();
                if (actor_id == null) {
                    actor_id = "";
                }
                h36.p(context4, str3, actor_id, gVar.r, 40);
                sp4 sp4Var = gVar.q;
                BaseEpisodeEntity curBaseEpisodeEntity = sp4Var != null ? sp4Var.getCurEpisodeEntity() : null;
                c cVar3 = lt8.a;
                String str4 = gVar.n;
                int i10 = gVar.f2056i;
                sp4 sp4Var2 = gVar.q;
                c.S(cVar3, str4, "view_all_click", (sp4Var2 == null || (bookId = sp4Var2.getBookId()) == null) ? "" : bookId, (curBaseEpisodeEntity == null || (chapter_id = curBaseEpisodeEntity.getChapter_id()) == null) ? "" : chapter_id, Integer.valueOf(curBaseEpisodeEntity != null ? curBaseEpisodeEntity.getSerial_number() : 0), i10, 64);
                break;
        }
    }

    @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
    public void onConsentFormLoadFailure(FormError formError) {
        ((a) this.b).a((a.InterfaceC0027a) this.c, (FormError) this.d, formError);
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
    public void onConsentInfoUpdateSuccess() {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 1:
                UserMessagingPlatform.loadAndShowConsentFormIfRequired((Activity) obj3, new vg(0, (wg) obj2, (j) obj));
                break;
            case 23:
                UmpManager.gatherConsent$lambda$4((UmpManager) obj3, (UmpManager.OnConsentGatheringCompleteListener) obj2, (Activity) obj);
                break;
            default:
                ((a) obj3).a((Activity) obj2, (a.InterfaceC0027a) obj);
                break;
        }
    }

    @Override // com.google.android.gms.ads.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        Object objH;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                AppOpenAd appOpenAd = (AppOpenAd) obj3;
                String str = (String) obj2;
                AppOpenAd appOpenAd2 = (AppOpenAd) obj;
                adValue.getClass();
                try {
                    px8 px8Var = Result.Companion;
                    com.newleaf.app.android.victor.ad.splash.b.i(adValue, appOpenAd, str);
                    objH = Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                if (Result.m809exceptionOrNullimpl(objH) != null) {
                    c cVar = lt8.a;
                    Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE);
                    String adUnitId = appOpenAd2.getAdUnitId();
                    ResponseInfo responseInfo = appOpenAd2.getResponseInfo();
                    String mediationAdapterClassName = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
                    ResponseInfo responseInfo2 = appOpenAd2.getResponseInfo();
                    c.n1(cVar, "impression", 0, numValueOf, adUnitId, mediationAdapterClassName, "", null, null, null, null, null, null, null, null, 0, null, responseInfo2 != null ? responseInfo2.getResponseId() : null, null, null, null, null, null, null, null, null, str, 33488832);
                }
                break;
            default:
                NativeAd nativeAd = (NativeAd) obj3;
                String str2 = (String) obj2;
                com.newleaf.app.android.victor.player.ad.c cVar2 = (com.newleaf.app.android.victor.player.ad.c) obj;
                adValue.getClass();
                long valueMicros = adValue.getValueMicros();
                String currencyCode = adValue.getCurrencyCode();
                currencyCode.getClass();
                int precisionType = adValue.getPrecisionType();
                ResponseInfo responseInfo3 = nativeAd.getResponseInfo();
                AdapterResponseInfo loadedAdapterResponseInfo = responseInfo3 != null ? responseInfo3.getLoadedAdapterResponseInfo() : null;
                loadedAdapterResponseInfo.getClass();
                String adSourceName = loadedAdapterResponseInfo.getAdSourceName();
                adSourceName.getClass();
                ResponseInfo responseInfo4 = nativeAd.getResponseInfo();
                String responseId = responseInfo4 != null ? responseInfo4.getResponseId() : null;
                HashMap map = new HashMap();
                map.put("valueMicros", Long.valueOf(valueMicros));
                map.put(AppsFlyerProperties.CURRENCY_CODE, currencyCode);
                map.put("precision", Integer.valueOf(precisionType));
                map.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, str2);
                map.put("adSourceName", adSourceName);
                map.put("adFormat", "Native");
                if (responseId == null) {
                    responseId = "";
                }
                map.put("responseIdentifier", responseId);
                EpisodeEntity episodeEntityK = cVar2.a.K();
                ResponseInfo responseInfo5 = nativeAd.getResponseInfo();
                String responseId2 = responseInfo5 != null ? responseInfo5.getResponseId() : null;
                String string = map.toString();
                ResponseInfo responseInfo6 = nativeAd.getResponseInfo();
                com.newleaf.app.android.victor.player.ad.c.i(cVar2, "impression", str2, episodeEntityK, responseId2, null, string, null, null, null, responseInfo6 != null ? responseInfo6.getMediationAdapterClassName() : null, 464);
                HashMap mapM = k5c.m(AdRevenueScheme.COUNTRY, "US", "ad_unit", str2);
                mapM.put("ad_type", AppsFlyerAdNetworkEventType.NATIVE.toString());
                mapM.put(AdRevenueScheme.PLACEMENT, "place");
                MediationNetwork mediationNetwork = MediationNetwork.GOOGLE_ADMOB;
                String currencyCode2 = Currency.getInstance(Locale.US).getCurrencyCode();
                currencyCode2.getClass();
                AppsFlyerLib.getInstance().logAdRevenue(new AFAdRevenueData(adSourceName, mediationNetwork, currencyCode2, valueMicros / 1000000.0d), mapM);
                jna.a0(adValue);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.d;
        if (task.isSuccessful()) {
            taskCompletionSource.trySetResult(task.getResult());
        } else if (task.getException() != null) {
            taskCompletionSource.trySetException(task.getException());
        } else if (atomicBoolean.getAndSet(true)) {
            cancellationTokenSource.cancel();
        }
        return Tasks.forResult(null);
    }

    public /* synthetic */ cd(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ cd(Object obj, String str, int i2, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    public /* synthetic */ cd(AppOpenAd appOpenAd, com.newleaf.app.android.victor.ad.splash.b bVar, String str, AppOpenAd appOpenAd2) {
        this.a = 0;
        this.b = appOpenAd;
        this.d = str;
        this.c = appOpenAd2;
    }

    @Override // com.applovin.impl.x4.a
    public void a(Object obj) {
        int i2 = this.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        MediationServiceImpl mediationServiceImpl = (MediationServiceImpl) this.b;
        switch (i2) {
            case 12:
                mediationServiceImpl.a((c3) obj3, (com.applovin.impl.mediation.ads.a.InterfaceC0023a) obj2, (String) obj);
                break;
            default:
                mediationServiceImpl.a((h) obj3, (x4) obj2, (String) obj);
                break;
        }
    }

    @Override // com.applovin.impl.x4.b
    public void a(boolean z, Object obj, Object obj2) {
        ((r8) this.b).a((AppLovinPostbackListener) this.c, (String) this.d, z, (String) obj, (String) obj2);
    }

    @Override // com.applovin.impl.w2.a
    public void a(n2 n2Var, v2 v2Var) {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 26:
                ((p) obj3).a((l) obj2, (n) obj, n2Var, v2Var);
                break;
            default:
                ((q) obj3).a((List) obj2, (l) obj, n2Var, v2Var);
                break;
        }
    }
}

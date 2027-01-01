package com.newleaf.app.android.victor.notice;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import androidx.core.app.NotificationCompat;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.newleaf.app.android.victor.database.NoticeDaoRepository;
import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import com.newleaf.app.android.victor.notice.bean.TrailerSubscribeResp;
import com.newleaf.app.android.victor.notice.calendar.CalendarStatus;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.ay0;
import defpackage.b46;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.js1;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.lt8;
import defpackage.m55;
import defpackage.n3b;
import defpackage.ofa;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rea;
import defpackage.rv;
import defpackage.sb3;
import defpackage.ur8;
import defpackage.vb3;
import defpackage.w34;
import defpackage.wd0;
import defpackage.ws1;
import defpackage.yg4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$allSubscribe$2", f = "NoticeSubscribeManager.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3}, l = {840, 873, 930, 935}, m = "invokeSuspend", n = {"autoReceiveCoupons", "scene", "resp", "$this$invokeSuspend_u24lambda_u241", NotificationCompat.CATEGORY_EVENT, "autoReceiveCoupons", "scene", "$i$a$-apply-NoticeSubscribeManager$allSubscribe$2$cacheData$1", "calendarEventId", "resp", "cacheData", "autoReceiveCoupons", "scene", "resp", "autoReceiveCoupons", "scene"}, nl = {839, 928, 935, 940}, s = {"I$0", "I$1", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "J$0", "L$0", "L$1", "I$0", "I$1", "L$0", "I$0", "I$1"}, v = 2)
final class NoticeSubscribeManager$allSubscribe$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.notice.NoticeSubscribeManager$allSubscribe$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$allSubscribe$2$2", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c cVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            wd0 wd0Var = this.this$0.c;
            if (wd0Var != null) {
                wd0Var.invoke(Boxing.boxBoolean(false));
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.notice.NoticeSubscribeManager$allSubscribe$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.notice.NoticeSubscribeManager$allSubscribe$2$3", f = "NoticeSubscribeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<TrailerSubscribeResp> $resp;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c cVar, BaseResp<TrailerSubscribeResp> baseResp, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = cVar;
            this.$resp = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$resp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            wd0 wd0Var = this.this$0.c;
            if (wd0Var != null) {
                wd0Var.invoke(Boxing.boxBoolean(false));
            }
            rea.j(this.$resp.msg);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeSubscribeManager$allSubscribe$2(c cVar, String str, Continuation<? super NoticeSubscribeManager$allSubscribe$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeSubscribeManager$allSubscribe$2(this.this$0, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NoticeSubscribeManager$allSubscribe$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:224:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:225:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:228:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:232:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:234:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:238:0x0506  */
    /* JADX WARN: Code duplicated, block: B:240:0x050d  */
    /* JADX WARN: Code duplicated, block: B:242:0x0514  */
    /* JADX WARN: Code duplicated, block: B:244:0x051b  */
    /* JADX WARN: Code duplicated, block: B:247:0x052b  */
    /* JADX WARN: Code duplicated, block: B:248:0x0530  */
    /* JADX WARN: Code duplicated, block: B:272:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:273:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:292:0x062e  */
    /* JADX WARN: Code duplicated, block: B:293:0x0646  */
    /* JADX WARN: Code duplicated, block: B:297:0x068c  */
    /* JADX WARN: Code duplicated, block: B:301:0x0699  */
    /* JADX WARN: Code duplicated, block: B:332:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        Object objC0;
        int i3;
        BaseResp baseResp;
        int i4;
        NoticeSubscribeManager$allSubscribe$2 noticeSubscribeManager$allSubscribe$2;
        Object obj2;
        int i5;
        NoticeSubscribeEntity noticeSubscribeEntity;
        Integer num;
        Integer num2;
        Long lValueOf;
        long j;
        long jLongValue;
        NoticeSubscribeEntity noticeSubscribeEntity2;
        yg4 yg4Var;
        NoticeSubscribeManager$allSubscribe$2$cacheData$1$2 noticeSubscribeManager$allSubscribe$2$cacheData$1$2;
        BaseResp baseResp2;
        Long l;
        ContentValues contentValues;
        Uri uriInsert;
        long value;
        Long lValueOf2;
        Iterator it;
        Long l2;
        Uri uriInsert2;
        Long l3;
        long id;
        yg4 yg4Var2;
        AnonymousClass2 anonymousClass2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        if (i6 != 0) {
            if (i6 == 1) {
                int i7 = this.I$1;
                i3 = this.I$0;
                kotlin.b.b(obj);
                i2 = i7;
                objC0 = obj;
            } else if (i6 != 2) {
                if (i6 == 3) {
                } else if (i6 != 4) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            } else {
                i5 = this.I$1;
                int i8 = this.I$0;
                NoticeSubscribeEntity noticeSubscribeEntity3 = (NoticeSubscribeEntity) this.L$1;
                BaseResp baseResp3 = (BaseResp) this.L$0;
                kotlin.b.b(obj);
                baseResp2 = baseResp3;
                noticeSubscribeManager$allSubscribe$2 = this;
                noticeSubscribeEntity2 = noticeSubscribeEntity3;
                i4 = i8;
                obj2 = coroutine_suspended;
                noticeSubscribeEntity = noticeSubscribeEntity2;
                baseResp = baseResp2;
                if (noticeSubscribeEntity == null) {
                    pa2 pa2Var = ow2.a;
                    yg4Var2 = b46.a;
                    anonymousClass2 = new AnonymousClass2(noticeSubscribeManager$allSubscribe$2.this$0, null);
                    noticeSubscribeManager$allSubscribe$2.L$0 = SpillingKt.nullOutSpilledVariable(baseResp);
                    noticeSubscribeManager$allSubscribe$2.L$1 = SpillingKt.nullOutSpilledVariable(noticeSubscribeEntity);
                    noticeSubscribeManager$allSubscribe$2.L$2 = null;
                    noticeSubscribeManager$allSubscribe$2.L$3 = null;
                    noticeSubscribeManager$allSubscribe$2.I$0 = i4;
                    noticeSubscribeManager$allSubscribe$2.I$1 = i5;
                    noticeSubscribeManager$allSubscribe$2.label = 3;
                    if (ki1.S(yg4Var2, anonymousClass2, noticeSubscribeManager$allSubscribe$2) == obj2) {
                        return obj2;
                    }
                }
            }
            return Unit.a;
        }
        kotlin.b.b(obj);
        int i9 = this.this$0.a;
        int i10 = (i9 == 6 || i9 == 11) ? 1 : 0;
        i2 = i9 == 11 ? 1 : 0;
        n3b n3bVar = (n3b) ji1.n(n3b.class);
        String str = this.$bookId;
        this.I$0 = i10;
        this.I$1 = i2;
        this.label = 1;
        objC0 = n3bVar.C0(str, 1, i10, i2, this);
        if (objC0 == coroutine_suspended) {
            return coroutine_suspended;
        }
        i3 = i10;
        baseResp = (BaseResp) objC0;
        if (baseResp.isResponceOk()) {
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            c cVar2 = this.this$0;
            b bVar = c.e;
            cVar.T0(cVar2.h(), this.this$0.g(), this.$bookId, this.this$0.j());
            Lazy lazy = a.d;
            NoticeSubscribeEntity noticeSubscribeEntityC = ofa.s().c(this.$bookId);
            if (noticeSubscribeEntityC != null) {
                c cVar3 = this.this$0;
                String str2 = this.$bookId;
                String bookName = noticeSubscribeEntityC.getBookName();
                Activity activity = cVar3.b;
                String strI = js1.i(bookName, " ", activity.getString(R.string.notice_calendar_title));
                String string = activity.getString(R.string.notice_calendar_desc);
                string.getClass();
                String str3 = String.format(string, Arrays.copyOf(new Object[]{noticeSubscribeEntityC.getBookName()}, 1));
                Long onlineTimestamp = noticeSubscribeEntityC.getOnlineTimestamp();
                onlineTimestamp.getClass();
                long jLongValue2 = noticeSubscribeEntityC.getOnlineTimestamp().longValue() + 7200000;
                boolean z = true;
                String id2 = TimeZone.getDefault().getID();
                id2.getClass();
                sb3 sb3Var = new sb3();
                sb3Var.b = Boxing.boxInt(0);
                sb3Var.a = Boxing.boxInt(0);
                sb3Var.c = Boxing.boxInt(1);
                Integer numBoxInt = Boxing.boxInt(0);
                Integer num3 = sb3Var.a;
                Integer num4 = sb3Var.b;
                int i11 = i2;
                Integer num5 = sb3Var.c;
                Long lValueOf3 = Long.valueOf(jLongValue2);
                int i12 = i3;
                ContentResolver contentResolver = activity.getContentResolver();
                String string2 = activity.getResources().getString(activity.getApplicationInfo().labelRes);
                String packageName = activity.getPackageName();
                String string3 = activity.getResources().getString(activity.getApplicationInfo().labelRes);
                String string4 = activity.getResources().getString(activity.getApplicationInfo().labelRes);
                ContentResolver contentResolver2 = activity.getContentResolver();
                contentResolver2.getClass();
                ArrayList arrayListI = jr0.I(string2, "LOCAL", string4, contentResolver2);
                if (arrayListI.isEmpty()) {
                    contentResolver.getClass();
                    if (jr0.I(string2, "LOCAL", string4, contentResolver).isEmpty()) {
                        ContentValues contentValues2 = new ContentValues();
                        num = num5;
                        contentValues2.put("account_type", "LOCAL");
                        num2 = numBoxInt;
                        if (string2 != null && string2.length() != 0) {
                            contentValues2.put("account_name", string2);
                        }
                        if (packageName != null && packageName.length() != 0) {
                            contentValues2.put("name", packageName);
                        }
                        if (string3 != null && string3.length() != 0) {
                            contentValues2.put("calendar_displayName", string3);
                        }
                        if (string4 != null && string4.length() != 0) {
                            contentValues2.put("ownerAccount", string4);
                        }
                        Uri uriInsert3 = contentResolver.insert(CalendarContract.Calendars.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", string2).appendQueryParameter("account_type", "LOCAL").build(), contentValues2);
                        id = uriInsert3 != null ? ContentUris.parseId(uriInsert3) : CalendarStatus.FAIL.getValue();
                    } else {
                        id = CalendarStatus.ALREADY_EXIST.getValue();
                        num = num5;
                        num4 = num4;
                        num2 = numBoxInt;
                    }
                    lValueOf = Long.valueOf(id);
                } else {
                    num = num5;
                    num4 = num4;
                    num2 = numBoxInt;
                    lValueOf = ((ay0) arrayListI.get(0)).a;
                }
                if (lValueOf == null || lValueOf.longValue() < 0) {
                    j = -1;
                    rv.B("CalendarManager.addDefaultCalendarEventAndReminder: calendarId is invalid calendarId=" + lValueOf + " ");
                } else {
                    contentResolver.getClass();
                    ArrayList arrayList = new ArrayList();
                    String[] strArr = {String.valueOf(lValueOf), strI, String.valueOf(lValueOf3), str3, String.valueOf(onlineTimestamp)};
                    Uri uri = CalendarContract.Events.CONTENT_URI;
                    Cursor cursorQuery = contentResolver.query(uri, null, "((calendar_id = ?) AND (title = ?) AND (dtend = ?) AND (description = ?) AND (dtstart = ?))", strArr, null);
                    try {
                        Cursor cursor = cursorQuery;
                        j = -1;
                        arrayList.addAll(w34.F(cursor));
                        if (cursor != null) {
                            cursor.close();
                        }
                        l8c.b(cursorQuery, null);
                        Long l4 = lValueOf;
                        if (arrayList.isEmpty()) {
                            Long l5 = lValueOf3;
                            ArrayList arrayList2 = new ArrayList();
                            Cursor cursorQuery2 = contentResolver.query(uri, null, "(calendar_id = ?)", new String[]{String.valueOf(l4.longValue())}, null);
                            try {
                                Cursor cursor2 = cursorQuery2;
                                arrayList2.addAll(w34.F(cursor2));
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                l8c.b(cursorQuery2, null);
                                if (arrayList2.isEmpty()) {
                                    l = l5;
                                    if (l4.longValue() < 0) {
                                        value = CalendarStatus.PARAMETER_ERROR.getValue();
                                    } else {
                                        contentValues = new ContentValues();
                                        contentValues.put("calendar_id", l4);
                                        if (strI.length() != 0) {
                                            contentValues.put("title", strI);
                                        }
                                        if (str3.length() != 0) {
                                            contentValues.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, str3);
                                        }
                                        if (num3 != null) {
                                            contentValues.put("eventStatus", num3);
                                        }
                                        contentValues.put("dtstart", onlineTimestamp);
                                        if (id2.length() != 0) {
                                            contentValues.put("eventTimezone", id2);
                                        }
                                        if (num4 != null) {
                                            contentValues.put("accessLevel", num4);
                                        }
                                        if (num2 != null) {
                                            contentValues.put("availability", num2);
                                        }
                                        if (num != null) {
                                            contentValues.put("hasAlarm", num);
                                        }
                                        contentValues.put("dtend", l);
                                        uriInsert = contentResolver.insert(CalendarContract.Events.CONTENT_URI, contentValues);
                                        if (uriInsert != null) {
                                            value = ContentUris.parseId(uriInsert);
                                        } else {
                                            value = CalendarStatus.FAIL.getValue();
                                        }
                                    }
                                } else {
                                    Iterator it2 = arrayList2.iterator();
                                    it2.getClass();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            Object next = it2.next();
                                            next.getClass();
                                            vb3 vb3Var = (vb3) next;
                                            String str4 = vb3Var.c;
                                            if (str4 != null) {
                                                it = it2;
                                                if (str4.equals(strI) == z) {
                                                    if (Intrinsics.b(vb3Var.f4371i, onlineTimestamp)) {
                                                        Long l6 = vb3Var.j;
                                                        l2 = l5;
                                                        if (Intrinsics.b(l6, l2)) {
                                                            value = CalendarStatus.ALREADY_EXIST.getValue();
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                    it2 = it;
                                                    z = true;
                                                }
                                                l5 = l2;
                                                it2 = it;
                                                z = true;
                                            } else {
                                                it = it2;
                                            }
                                            l2 = l5;
                                            l5 = l2;
                                            it2 = it;
                                            z = true;
                                        } else {
                                            l = l5;
                                            if (l4.longValue() < 0) {
                                                value = CalendarStatus.PARAMETER_ERROR.getValue();
                                            } else {
                                                contentValues = new ContentValues();
                                                contentValues.put("calendar_id", l4);
                                                if (strI.length() != 0) {
                                                    contentValues.put("title", strI);
                                                }
                                                if (str3.length() != 0) {
                                                    contentValues.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, str3);
                                                }
                                                if (num3 != null) {
                                                    contentValues.put("eventStatus", num3);
                                                }
                                                contentValues.put("dtstart", onlineTimestamp);
                                                if (id2.length() != 0) {
                                                    contentValues.put("eventTimezone", id2);
                                                }
                                                if (num4 != null) {
                                                    contentValues.put("accessLevel", num4);
                                                }
                                                if (num2 != null) {
                                                    contentValues.put("availability", num2);
                                                }
                                                if (num != null) {
                                                    contentValues.put("hasAlarm", num);
                                                }
                                                contentValues.put("dtend", l);
                                                uriInsert = contentResolver.insert(CalendarContract.Events.CONTENT_URI, contentValues);
                                                if (uriInsert != null) {
                                                    value = ContentUris.parseId(uriInsert);
                                                } else {
                                                    value = CalendarStatus.FAIL.getValue();
                                                }
                                            }
                                        }
                                    }
                                }
                                lValueOf2 = Long.valueOf(value);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    l8c.b(cursorQuery2, th);
                                    throw th2;
                                }
                            }
                        } else {
                            ((vb3) arrayList.get(0)).B = 0;
                            Object obj3 = arrayList.get(0);
                            obj3.getClass();
                            vb3 vb3Var2 = (vb3) obj3;
                            Long l7 = vb3Var2.b;
                            if (l7 == null || l7.longValue() < 0 || (l3 = vb3Var2.a) == null || l3.longValue() <= 0) {
                                CalendarStatus.PARAMETER_ERROR.getValue();
                            } else {
                                ContentValues contentValues3 = new ContentValues();
                                contentValues3.put("calendar_id", vb3Var2.b);
                                String str5 = vb3Var2.c;
                                if (str5 != null && str5.length() != 0) {
                                    contentValues3.put("title", vb3Var2.c);
                                }
                                String str6 = vb3Var2.d;
                                if (str6 != null && str6.length() != 0) {
                                    contentValues3.put("eventLocation", vb3Var2.d);
                                }
                                String str7 = vb3Var2.e;
                                if (str7 != null && str7.length() != 0) {
                                    contentValues3.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, vb3Var2.e);
                                }
                                Integer num6 = vb3Var2.f;
                                if (num6 != null) {
                                    contentValues3.put("eventColor", num6);
                                }
                                Integer num7 = vb3Var2.g;
                                if (num7 != null) {
                                    contentValues3.put("eventStatus", num7);
                                }
                                Long l8 = vb3Var2.f4371i;
                                if (l8 != null) {
                                    contentValues3.put("dtstart", l8);
                                }
                                String str8 = vb3Var2.k;
                                if (str8 != null && str8.length() != 0) {
                                    contentValues3.put("eventTimezone", vb3Var2.k);
                                }
                                Integer num8 = vb3Var2.l;
                                if (num8 != null) {
                                    contentValues3.put("allDay", num8);
                                }
                                Integer num9 = vb3Var2.m;
                                if (num9 != null) {
                                    contentValues3.put("accessLevel", num9);
                                }
                                Integer num10 = vb3Var2.n;
                                if (num10 != null) {
                                    contentValues3.put("availability", num10);
                                }
                                Integer num11 = vb3Var2.o;
                                if (num11 != null) {
                                    contentValues3.put("hasAlarm", num11);
                                }
                                Integer num12 = vb3Var2.p;
                                if (num12 != null) {
                                    contentValues3.put("hasExtendedProperties", num12);
                                }
                                String str9 = vb3Var2.q;
                                if (str9 != null && str9.length() != 0) {
                                    contentValues3.put("rrule", vb3Var2.q);
                                }
                                String str10 = vb3Var2.r;
                                if (str10 != null && str10.length() != 0) {
                                    contentValues3.put("rdate", vb3Var2.r);
                                }
                                String str11 = vb3Var2.s;
                                if (str11 != null && str11.length() != 0) {
                                    contentValues3.put("exrule", vb3Var2.s);
                                }
                                String str12 = vb3Var2.t;
                                if (str12 != null && str12.length() != 0) {
                                    contentValues3.put("exdate", vb3Var2.t);
                                }
                                Integer num13 = vb3Var2.u;
                                if (num13 != null) {
                                    contentValues3.put("original_id", num13);
                                }
                                Integer num14 = vb3Var2.v;
                                if (num14 != null) {
                                    contentValues3.put("lastDate", num14);
                                }
                                Integer num15 = vb3Var2.w;
                                if (num15 != null) {
                                    contentValues3.put("hasAttendeeData", num15);
                                }
                                Integer num16 = vb3Var2.x;
                                if (num16 != null) {
                                    contentValues3.put("guestsCanModify", num16);
                                }
                                Integer num17 = vb3Var2.y;
                                if (num17 != null) {
                                    contentValues3.put("guestsCanInviteOthers", num17);
                                }
                                Integer num18 = vb3Var2.z;
                                if (num18 != null) {
                                    contentValues3.put("guestsCanSeeGuests", num18);
                                }
                                String str13 = vb3Var2.A;
                                if (str13 != null && str13.length() != 0) {
                                    contentValues3.put("organizer", vb3Var2.A);
                                }
                                Integer num19 = vb3Var2.B;
                                if (num19 != null) {
                                    contentValues3.put("deleted", num19);
                                }
                                String str14 = vb3Var2.C;
                                if (str14 != null && str14.length() != 0) {
                                    contentValues3.put("eventEndTimezone", vb3Var2.C);
                                }
                                Long l9 = vb3Var2.j;
                                if (l9 != null) {
                                    contentValues3.put("dtend", l9);
                                }
                                contentResolver.update(uri, contentValues3, "(_id = ?)", new String[]{String.valueOf(vb3Var2.a)});
                            }
                            lValueOf2 = ((vb3) arrayList.get(0)).a;
                        }
                        if (lValueOf2 == null || lValueOf2.longValue() < 0) {
                            rv.B("CalendarManager.addDefaultCalendarEventAndReminder: eventId is invalid eventId=" + lValueOf2 + " ");
                        } else {
                            ContentResolver contentResolver3 = activity.getContentResolver();
                            contentResolver3.getClass();
                            ArrayList arrayList3 = new ArrayList();
                            Cursor cursorQuery3 = contentResolver3.query(CalendarContract.Reminders.CONTENT_URI, null, "(event_id = ?)", new String[]{String.valueOf(lValueOf2.longValue())}, null);
                            try {
                                Cursor cursor3 = cursorQuery3;
                                arrayList3.addAll(hya.i0(cursor3));
                                if (cursor3 != null) {
                                    cursor3.close();
                                }
                                l8c.b(cursorQuery3, null);
                                if (arrayList3.size() > 0) {
                                    Iterator it3 = arrayList3.iterator();
                                    it3.getClass();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            Object next2 = it3.next();
                                            next2.getClass();
                                            ur8 ur8Var = (ur8) next2;
                                            if (Intrinsics.b(ur8Var.c, 0L) && Intrinsics.b(ur8Var.d, 1)) {
                                                CalendarStatus.ALREADY_EXIST.getValue();
                                            }
                                        } else {
                                            ContentValues contentValues4 = new ContentValues();
                                            contentValues4.put("event_id", lValueOf2);
                                            contentValues4.put(TJAdUnitConstants.String.METHOD, (Integer) 1);
                                            contentValues4.put("minutes", (Long) 0L);
                                            uriInsert2 = contentResolver3.insert(CalendarContract.Reminders.CONTENT_URI, contentValues4);
                                            if (uriInsert2 == null) {
                                                CalendarStatus.FAIL.getValue();
                                            } else {
                                                ContentUris.parseId(uriInsert2);
                                            }
                                        }
                                    }
                                } else {
                                    ContentValues contentValues5 = new ContentValues();
                                    contentValues5.put("event_id", lValueOf2);
                                    contentValues5.put(TJAdUnitConstants.String.METHOD, (Integer) 1);
                                    contentValues5.put("minutes", (Long) 0L);
                                    uriInsert2 = contentResolver3.insert(CalendarContract.Reminders.CONTENT_URI, contentValues5);
                                    if (uriInsert2 == null) {
                                        CalendarStatus.FAIL.getValue();
                                    } else {
                                        ContentUris.parseId(uriInsert2);
                                    }
                                }
                                jLongValue = lValueOf2.longValue();
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    l8c.b(cursorQuery3, th3);
                                    throw th4;
                                }
                            }
                        }
                        if (jLongValue != j) {
                            noticeSubscribeEntity2 = noticeSubscribeEntityC;
                            noticeSubscribeEntity2.setNoticeType(ExtrasKt.KISS_TYPE_COMIC_STR);
                            noticeSubscribeEntity2.setCalendarEventId(Boxing.boxLong(jLongValue));
                            NoticeDaoRepository.INSTANCE.getInstance().insertNotice(noticeSubscribeEntity2);
                        } else {
                            noticeSubscribeEntity2 = noticeSubscribeEntityC;
                        }
                        com.newleaf.app.android.victor.manager.a.h(activity);
                        cVar3.n(str2);
                        yg4Var = b46.a;
                        baseResp2 = baseResp;
                        noticeSubscribeManager$allSubscribe$2$cacheData$1$2 = new NoticeSubscribeManager$allSubscribe$2$cacheData$1$2(cVar3, baseResp2, str2, null);
                        noticeSubscribeManager$allSubscribe$2 = this;
                        noticeSubscribeManager$allSubscribe$2.L$0 = SpillingKt.nullOutSpilledVariable(baseResp2);
                        noticeSubscribeManager$allSubscribe$2.L$1 = noticeSubscribeEntity2;
                        noticeSubscribeManager$allSubscribe$2.L$2 = SpillingKt.nullOutSpilledVariable(noticeSubscribeEntity2);
                        noticeSubscribeManager$allSubscribe$2.L$3 = SpillingKt.nullOutSpilledVariable(sb3Var);
                        i4 = i12;
                        noticeSubscribeManager$allSubscribe$2.I$0 = i4;
                        noticeSubscribeManager$allSubscribe$2.I$1 = i11;
                        noticeSubscribeManager$allSubscribe$2.I$2 = 0;
                        noticeSubscribeManager$allSubscribe$2.J$0 = jLongValue;
                        noticeSubscribeManager$allSubscribe$2.label = 2;
                        obj2 = coroutine_suspended;
                        if (ki1.S(yg4Var, noticeSubscribeManager$allSubscribe$2$cacheData$1$2, noticeSubscribeManager$allSubscribe$2) == obj2) {
                            return obj2;
                        }
                        i5 = i11;
                        noticeSubscribeEntity = noticeSubscribeEntity2;
                        baseResp = baseResp2;
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            l8c.b(cursorQuery, th5);
                            throw th6;
                        }
                    }
                }
                jLongValue = j;
                if (jLongValue != j) {
                    noticeSubscribeEntity2 = noticeSubscribeEntityC;
                    noticeSubscribeEntity2.setNoticeType(ExtrasKt.KISS_TYPE_COMIC_STR);
                    noticeSubscribeEntity2.setCalendarEventId(Boxing.boxLong(jLongValue));
                    NoticeDaoRepository.INSTANCE.getInstance().insertNotice(noticeSubscribeEntity2);
                } else {
                    noticeSubscribeEntity2 = noticeSubscribeEntityC;
                }
                com.newleaf.app.android.victor.manager.a.h(activity);
                cVar3.n(str2);
                yg4Var = b46.a;
                baseResp2 = baseResp;
                noticeSubscribeManager$allSubscribe$2$cacheData$1$2 = new NoticeSubscribeManager$allSubscribe$2$cacheData$1$2(cVar3, baseResp2, str2, null);
                noticeSubscribeManager$allSubscribe$2 = this;
                noticeSubscribeManager$allSubscribe$2.L$0 = SpillingKt.nullOutSpilledVariable(baseResp2);
                noticeSubscribeManager$allSubscribe$2.L$1 = noticeSubscribeEntity2;
                noticeSubscribeManager$allSubscribe$2.L$2 = SpillingKt.nullOutSpilledVariable(noticeSubscribeEntity2);
                noticeSubscribeManager$allSubscribe$2.L$3 = SpillingKt.nullOutSpilledVariable(sb3Var);
                i4 = i12;
                noticeSubscribeManager$allSubscribe$2.I$0 = i4;
                noticeSubscribeManager$allSubscribe$2.I$1 = i11;
                noticeSubscribeManager$allSubscribe$2.I$2 = 0;
                noticeSubscribeManager$allSubscribe$2.J$0 = jLongValue;
                noticeSubscribeManager$allSubscribe$2.label = 2;
                obj2 = coroutine_suspended;
                if (ki1.S(yg4Var, noticeSubscribeManager$allSubscribe$2$cacheData$1$2, noticeSubscribeManager$allSubscribe$2) == obj2) {
                    return obj2;
                }
                i5 = i11;
                noticeSubscribeEntity = noticeSubscribeEntity2;
                baseResp = baseResp2;
            } else {
                i4 = i3;
                int i13 = i2;
                noticeSubscribeManager$allSubscribe$2 = this;
                obj2 = coroutine_suspended;
                i5 = i13;
                noticeSubscribeEntity = null;
            }
            if (noticeSubscribeEntity == null) {
                pa2 pa2Var2 = ow2.a;
                yg4Var2 = b46.a;
                anonymousClass2 = new AnonymousClass2(noticeSubscribeManager$allSubscribe$2.this$0, null);
                noticeSubscribeManager$allSubscribe$2.L$0 = SpillingKt.nullOutSpilledVariable(baseResp);
                noticeSubscribeManager$allSubscribe$2.L$1 = SpillingKt.nullOutSpilledVariable(noticeSubscribeEntity);
                noticeSubscribeManager$allSubscribe$2.L$2 = null;
                noticeSubscribeManager$allSubscribe$2.L$3 = null;
                noticeSubscribeManager$allSubscribe$2.I$0 = i4;
                noticeSubscribeManager$allSubscribe$2.I$1 = i5;
                noticeSubscribeManager$allSubscribe$2.label = 3;
                if (ki1.S(yg4Var2, anonymousClass2, noticeSubscribeManager$allSubscribe$2) == obj2) {
                    return obj2;
                }
            }
        } else {
            pa2 pa2Var3 = ow2.a;
            yg4 yg4Var3 = b46.a;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, baseResp, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(baseResp);
            this.I$0 = i3;
            this.I$1 = i2;
            this.label = 4;
            if (ki1.S(yg4Var3, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }
}

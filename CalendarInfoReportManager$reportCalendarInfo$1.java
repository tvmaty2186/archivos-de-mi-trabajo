package com.newleaf.app.android.victor.manager;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.CalendarContract;
import com.google.gson.Gson;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.lt8;
import defpackage.m55;
import defpackage.w34;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.CalendarInfoReportManager$reportCalendarInfo$1", f = "CalendarInfoReportManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CalendarInfoReportManager$reportCalendarInfo$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarInfoReportManager$reportCalendarInfo$1(Context context, Continuation<? super CalendarInfoReportManager$reportCalendarInfo$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarInfoReportManager$reportCalendarInfo$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CalendarInfoReportManager$reportCalendarInfo$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String json;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Context context = this.$context;
        context.getClass();
        try {
            String[] strArr = {String.valueOf(System.currentTimeMillis() - 2592000000L), String.valueOf(System.currentTimeMillis() + 2592000000L)};
            ContentResolver contentResolver = context.getContentResolver();
            Cursor cursorQuery = contentResolver != null ? contentResolver.query(CalendarContract.Events.CONTENT_URI, null, "((dtstart >= ?) AND (dtstart <= ?))", strArr, "dtstart ASC") : null;
            try {
                json = new Gson().toJson(w34.F(cursorQuery));
                json.getClass();
                l8c.b(cursorQuery, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            json = "";
        }
        if (json.length() > 0) {
            lt8.a.X(1, json);
        }
        return Unit.a;
    }
}

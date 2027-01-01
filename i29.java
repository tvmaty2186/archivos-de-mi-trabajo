package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.Priority;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.AdsFormat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i29 implements k29, kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i29(long j, y90 y90Var) {
        this.a = 0;
        this.b = j;
        this.c = y90Var;
    }

    @Override // defpackage.k29
    public Object apply(Object obj) {
        y90 y90Var = (y90) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = y90Var.a;
        Priority priority = y90Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(w68.a(priority))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(w68.a(priority)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (i2) {
            case 1:
                wlb wlbVar = (wlb) obj;
                AdsFormat adsFormat = wlbVar.d;
                int i3 = wlbVar.n.get();
                int i4 = wlbVar.s;
                int i5 = wlbVar.r;
                StringBuilder sb = new StringBuilder("(");
                sb.append(adsFormat);
                sb.append(") Execution waterfall load started after - ");
                sb.append(j);
                v10.p(i3, i4, " ms (failedAttempts - ", ", maxRetryDegree - ", sb);
                return v10.i(sb, ", retryBase - ", i5, " sec)");
            default:
                return "(" + ((ylb) obj).d + ") Execution ad unit load started after " + j + " ms";
        }
    }

    public /* synthetic */ i29(Object obj, long j, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = j;
    }
}

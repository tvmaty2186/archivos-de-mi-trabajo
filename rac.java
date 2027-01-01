package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzkg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rac {
    public final String a;
    public long b;
    public final /* synthetic */ kac c;

    public rac(kac kacVar, String str, long j) {
        this.c = kacVar;
        Preconditions.checkNotEmpty(str);
        this.a = str;
        this.b = kacVar.R(-1L, "select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)});
    }

    public final List a() {
        kac kacVar = this.c;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(this.b);
        String str = this.a;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = kacVar.P().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, strValueOf}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    List list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                do {
                    long j = cursorQuery.getLong(0);
                    long j2 = cursorQuery.getLong(3);
                    boolean z = cursorQuery.getLong(5) == 1;
                    byte[] blob = cursorQuery.getBlob(4);
                    if (j > this.b) {
                        this.b = j;
                    }
                    try {
                        zzgf.zzf.zza zzaVar = (zzgf.zzf.zza) ghc.W(zzgf.zzf.zze(), blob);
                        String string = cursorQuery.getString(1);
                        if (string == null) {
                            string = "";
                        }
                        zzaVar.zza(string).zzb(cursorQuery.getLong(2));
                        arrayList.add(new nac(j, j2, z, (zzgf.zzf) ((zzkg) zzaVar.zzaj())));
                    } catch (IOException e) {
                        kacVar.zzj().g.c("Data loss. Failed to merge raw event. appId", odc.O(str), e);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e2) {
                kacVar.zzj().g.c("Data loss. Error querying raw events batch. appId", odc.O(str), e2);
                if (0 != 0) {
                    cursor.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public rac(kac kacVar, String str) {
        this.c = kacVar;
        Preconditions.checkNotEmpty(str);
        this.a = str;
        this.b = -1L;
    }
}

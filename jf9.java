package defpackage;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.j0;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jf9 {
    public final Long a;
    public Long b;
    public UUID c;
    public int d;
    public Long e;
    public hq9 f;

    public jf9(Long l, Long l2) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.a = l;
        this.b = l2;
        this.c = uuidRandomUUID;
    }

    public final void a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(j0.a()).edit();
        Long l = this.a;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l != null ? l.longValue() : 0L);
        Long l2 = this.b;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l2 != null ? l2.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.d);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.c.toString());
        editorEdit.apply();
        hq9 hq9Var = this.f;
        if (hq9Var == null || hq9Var == null) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(j0.a()).edit();
        editorEdit2.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", hq9Var.a);
        editorEdit2.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", hq9Var.b);
        editorEdit2.apply();
    }
}

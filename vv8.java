package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vv8 extends nk6 {
    public final /* synthetic */ int a = 1;
    public final Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv8(Context context) {
        super(9, 10);
        context.getClass();
        this.b = context;
    }

    @Override // defpackage.nk6
    public final void migrate(s2a s2aVar) {
        int i2 = this.a;
        Context context = this.b;
        s2aVar.getClass();
        switch (i2) {
            case 0:
                if (this.endVersion >= 10) {
                    s2aVar.p0(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                s2aVar.S("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    s2aVar.v();
                    try {
                        s2aVar.p0(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        s2aVar.p0(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        s2aVar.c0();
                        s2aVar.f0();
                    } catch (Throwable th) {
                        s2aVar.f0();
                        throw th;
                    }
                }
                yk7.C(context, s2aVar);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv8(Context context, int i2, int i3) {
        super(i2, i3);
        context.getClass();
        this.b = context;
    }
}

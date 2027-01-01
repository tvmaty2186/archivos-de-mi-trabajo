package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vh {
    public static final /* synthetic */ int a = 0;

    static {
        vy5.e("Alarms");
    }

    public static void a(Context context, tub tubVar, int i2) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        String str = oh1.f;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        oh1.d(intent, tubVar);
        PendingIntent service = PendingIntent.getService(context, i2, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        vy5 vy5VarC = vy5.c();
        tubVar.toString();
        vy5VarC.getClass();
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, tub tubVar, long j) {
        p5a p5aVarSystemIdInfoDao = workDatabase.systemIdInfoDao();
        o5a o5aVarA = p5aVarSystemIdInfoDao.a(tubVar);
        if (o5aVarA != null) {
            int i2 = o5aVarA.c;
            a(context, tubVar, i2);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            String str = oh1.f;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            oh1.d(intent, tubVar);
            PendingIntent service = PendingIntent.getService(context, i2, intent, 201326592);
            if (alarmManager != null) {
                alarmManager.setExact(0, j, service);
                return;
            }
            return;
        }
        Object objRunInTransaction = workDatabase.runInTransaction(new ht0(new fo4(workDatabase), 2));
        objRunInTransaction.getClass();
        int iIntValue = ((Number) objRunInTransaction).intValue();
        ((pq) p5aVarSystemIdInfoDao).g(new o5a(tubVar.a, tubVar.b, iIntValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        String str2 = oh1.f;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        oh1.d(intent2, tubVar);
        PendingIntent service2 = PendingIntent.getService(context, iIntValue, intent2, 201326592);
        if (alarmManager2 != null) {
            alarmManager2.setExact(0, j, service2);
        }
    }
}

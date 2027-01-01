package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i8a implements Iterable {
    public final ArrayList a = new ArrayList();
    public final AppCompatActivity b;

    public i8a(AppCompatActivity appCompatActivity) {
        this.b = appCompatActivity;
    }

    public static i8a c(AppCompatActivity appCompatActivity) {
        return new i8a(appCompatActivity);
    }

    public final void b(AppCompatActivity appCompatActivity) {
        Intent supportParentActivityIntent = appCompatActivity.getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = rv.L(appCompatActivity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            AppCompatActivity appCompatActivity2 = this.b;
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(appCompatActivity2.getPackageManager());
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            try {
                for (Intent intentM = rv.M(appCompatActivity2, component); intentM != null; intentM = rv.M(appCompatActivity2, intentM.getComponent())) {
                    arrayList.add(size, intentM);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                zg0.t(e);
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            j2b.h("No intents added to TaskStackBuilder; cannot startActivities");
            return;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        AppCompatActivity appCompatActivity = this.b;
        if (pq1.startActivities(appCompatActivity, intentArr, null)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        appCompatActivity.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.iterator();
    }
}

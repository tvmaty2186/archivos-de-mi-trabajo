package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import io.bidmachine.AdvertisingDataManager$AdvertisingData;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ih {
    public static final String a = UUID.randomUUID().toString();
    public static final ArrayList b;
    public static fh c;
    public static AdvertisingDataManager$AdvertisingData d;
    public static String e;

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new gh());
        arrayList.add(new hh());
    }

    public static String a(Context context) {
        AdvertisingDataManager$AdvertisingData advertisingDataManager$AdvertisingData = d;
        String id = advertisingDataManager$AdvertisingData != null ? advertisingDataManager$AdvertisingData.getId() : null;
        if (!TextUtils.isEmpty(id) && !"00000000-0000-0000-0000-000000000000".equals(id)) {
            return id;
        }
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("ad_core_preferences", 0);
        String strH = gf8.H(sharedPreferences, "uuid");
        e = strH;
        if (!TextUtils.isEmpty(strH)) {
            return e;
        }
        e = a;
        sharedPreferences.edit().putString("uuid", e).apply();
        return e;
    }

    public static void b(Context context) {
        AdvertisingDataManager$AdvertisingData advertisingDataManager$AdvertisingDataA;
        fh fhVar = c;
        AdvertisingDataManager$AdvertisingData advertisingDataManager$AdvertisingDataA2 = null;
        if (fhVar != null) {
            AtomicBoolean atomicBoolean = fhVar.a;
            if (atomicBoolean.get()) {
                try {
                    advertisingDataManager$AdvertisingDataA2 = fhVar.a(context);
                } catch (NoClassDefFoundError e2) {
                    atomicBoolean.set(false);
                    az5.i(e2);
                } catch (Throwable th) {
                    az5.i(th);
                }
            }
            if (advertisingDataManager$AdvertisingDataA2 != null) {
                d = advertisingDataManager$AdvertisingDataA2;
                return;
            }
            return;
        }
        ArrayList arrayList = b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fh fhVar2 = (fh) obj;
            AtomicBoolean atomicBoolean2 = fhVar2.a;
            if (atomicBoolean2.get()) {
                try {
                    advertisingDataManager$AdvertisingDataA = fhVar2.a(context);
                } catch (NoClassDefFoundError e3) {
                    atomicBoolean2.set(false);
                    az5.i(e3);
                    advertisingDataManager$AdvertisingDataA = null;
                } catch (Throwable th2) {
                    az5.i(th2);
                    advertisingDataManager$AdvertisingDataA = null;
                }
            } else {
                advertisingDataManager$AdvertisingDataA = null;
            }
            if (advertisingDataManager$AdvertisingDataA != null) {
                c = fhVar2;
                d = advertisingDataManager$AdvertisingDataA;
                return;
            }
        }
    }
}

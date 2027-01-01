package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.w;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class aa extends z9 {
    public final /* synthetic */ int a;

    public /* synthetic */ aa(int i2) {
        this.a = i2;
    }

    @Override // defpackage.z9
    public final Intent a(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.a) {
            case 0:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                intentPutExtra.getClass();
                return intentPutExtra;
            case 1:
                String str = (String) obj;
                str.getClass();
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str});
                intentPutExtra2.getClass();
                return intentPutExtra2;
            case 2:
                Intent intent = (Intent) obj;
                intent.getClass();
                return intent;
            default:
                IntentSenderRequest intentSenderRequestA = (IntentSenderRequest) obj;
                Intent intent2 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent fillInIntent = intentSenderRequestA.getFillInIntent();
                if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        yu0 yu0Var = new yu0(intentSenderRequestA.getIntentSender());
                        yu0Var.h(null);
                        yu0Var.i(intentSenderRequestA.getFlagsValues(), intentSenderRequestA.getFlagsMask());
                        intentSenderRequestA = yu0Var.a();
                    }
                }
                intent2.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequestA);
                if (w.J(2)) {
                    intent2.toString();
                }
                return intent2;
        }
    }

    @Override // defpackage.z9
    public opb b(Context context, Object obj) {
        int i2 = 2;
        switch (this.a) {
            case 0:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                if (strArr.length == 0) {
                    return new opb((Serializable) b.d(), i2);
                }
                int length = strArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        int iB = t76.b(strArr.length);
                        if (iB < 16) {
                            iB = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
                        for (String str : strArr) {
                            Pair pair = new Pair(str, Boolean.TRUE);
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                        return new opb(linkedHashMap, i2);
                    }
                    if (pq1.checkSelfPermission(context, strArr[i3]) != 0) {
                        return null;
                    }
                    i3++;
                }
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                if (pq1.checkSelfPermission(context, str2) == 0) {
                    return new opb(Boolean.TRUE, i2);
                }
                return null;
            default:
                return super.b(context, obj);
        }
    }

    @Override // defpackage.z9
    public final Object c(int i2, Intent intent) {
        boolean z = false;
        switch (this.a) {
            case 0:
                if (i2 != -1) {
                    return b.d();
                }
                if (intent == null) {
                    return b.d();
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return b.d();
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i3 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i3 == 0));
                }
                return b.o(CollectionsKt.v0(oz.v(stringArrayExtra), arrayList));
            case 1:
                if (intent == null || i2 != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra2 != null) {
                    for (int i4 : intArrayExtra2) {
                        if (i4 == 0) {
                            z = true;
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                return new ActivityResult(i2, intent);
            default:
                return new ActivityResult(i2, intent);
        }
    }
}

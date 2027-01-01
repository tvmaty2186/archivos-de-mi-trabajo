package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.DeveloperProvidedBillingDetails;
import com.android.billingclient.api.DeveloperProvidedBillingListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.UserChoiceBillingListener;
import com.android.billingclient.api.UserChoiceDetails;
import com.android.billingclient.api.k;
import com.android.billingclient.api.zzcy;
import com.google.android.gms.internal.play_billing.zzbw;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zzjd;
import com.google.android.gms.internal.play_billing.zzjk;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y9c extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ yh2 c;

    public y9c(yh2 yh2Var, boolean z) {
        this.c = yh2Var;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter) {
        y9c y9cVar;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    y9cVar = this;
                    context.registerReceiver(y9cVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.b ? 4 : 2);
                } else {
                    y9cVar = this;
                    context.registerReceiver(y9cVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                y9cVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void c(Context context) {
        if (!this.a) {
            zzc.zzo("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.a = false;
        }
    }

    public final void d(Bundle bundle, BillingResult billingResult, int i2, zzjk zzjkVar, long j, boolean z) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            yh2 yh2Var = this.c;
            if (byteArray != null) {
                ((y8c) ((icc) yh2Var.f)).d(zziw.zzc(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, z);
            } else {
                ((y8c) ((icc) yh2Var.f)).d(zzcy.zzb(zzjd.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i2, billingResult, null, zzjkVar), j, z);
            }
        } catch (Throwable unused) {
            zzc.zzo("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzjk zzjkVar;
        int i2;
        int i3;
        BillingResult billingResultZzi;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    zzjkVar = zzjk.ALTERNATIVE_BILLING_ACTION;
                } else {
                    zzjkVar = zzjk.BROADCAST_ACTION_UNSPECIFIED;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                zzjkVar = zzjk.LOCAL_PURCHASES_UPDATED_ACTION;
            } else {
                zzjkVar = zzjk.BROADCAST_ACTION_UNSPECIFIED;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            zzjkVar = zzjk.PURCHASES_UPDATED_ACTION;
        } else {
            zzjkVar = zzjk.BROADCAST_ACTION_UNSPECIFIED;
        }
        zzjk zzjkVar2 = zzjkVar;
        zzjk zzjkVar3 = zzjk.LOCAL_PURCHASES_UPDATED_ACTION;
        if (zzjkVar2.equals(zzjkVar3) || zzjkVar2.equals(zzjk.ALTERNATIVE_BILLING_ACTION)) {
            i2 = 2;
            i3 = 2;
        } else {
            i3 = zzjkVar2.equals(zzjk.PURCHASES_UPDATED_ACTION) ? 32 : 1;
            i2 = 2;
        }
        Bundle extras = intent.getExtras();
        yh2 yh2Var = this.c;
        if (extras == null) {
            zzc.zzo("BillingBroadcastManager", "Bundle is null.");
            icc iccVar = (icc) yh2Var.f;
            zzjd zzjdVar = zzjd.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            BillingResult billingResult = k.f508h;
            ((y8c) iccVar).a(zzcy.zzb(zzjdVar, i3, billingResult, null, zzjkVar2));
            PurchasesUpdatedListener purchasesUpdatedListener = (PurchasesUpdatedListener) yh2Var.c;
            if (purchasesUpdatedListener != null) {
                purchasesUpdatedListener.onPurchasesUpdated(billingResult, null);
                return;
            }
            return;
        }
        if (i3 == i2) {
            int i4 = zzc.zza;
            BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
            builderNewBuilder.setResponseCode(zzc.zzb(intent.getExtras(), "BillingBroadcastManager"));
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                zzc.zzo("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    zzc.zzn("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else {
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    } else {
                        zzc.zzo("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                    }
                    builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(iIntValue);
                    builderNewBuilder.setDebugMessage(zzc.zzk(intent.getExtras(), "BillingBroadcastManager"));
                    billingResultZzi = builderNewBuilder.build();
                }
            }
            iIntValue = 0;
            builderNewBuilder.setOnPurchasesUpdatedSubResponseCode(iIntValue);
            builderNewBuilder.setDebugMessage(zzc.zzk(intent.getExtras(), "BillingBroadcastManager"));
            billingResultZzi = builderNewBuilder.build();
        } else {
            billingResultZzi = zzc.zzi(intent, "BillingBroadcastManager");
        }
        BillingResult billingResult2 = billingResultZzi;
        long j = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (zzjkVar2.equals(zzjk.PURCHASES_UPDATED_ACTION) || zzjkVar2.equals(zzjkVar3)) {
            List<Purchase> listZzm = zzc.zzm(extras);
            if (billingResult2.getResponseCode() == 0) {
                ((y8c) ((icc) yh2Var.f)).f(zzcy.zzc(i3, zzjkVar2), j, z);
            } else {
                d(extras, billingResult2, i3, zzjkVar2, j, z);
            }
            ((PurchasesUpdatedListener) yh2Var.c).onPurchasesUpdated(billingResult2, listZzm);
            return;
        }
        if (zzjkVar2.equals(zzjk.ALTERNATIVE_BILLING_ACTION)) {
            if (billingResult2.getResponseCode() != 0) {
                d(extras, billingResult2, i3, zzjkVar2, j, z);
                ((PurchasesUpdatedListener) yh2Var.c).onPurchasesUpdated(billingResult2, zzbw.zzk());
                return;
            }
            yh2Var.getClass();
            PurchasesUpdatedListener purchasesUpdatedListener2 = (PurchasesUpdatedListener) yh2Var.c;
            icc iccVar2 = (icc) yh2Var.f;
            DeveloperProvidedBillingListener developerProvidedBillingListener = (DeveloperProvidedBillingListener) yh2Var.e;
            UserChoiceBillingListener userChoiceBillingListener = (UserChoiceBillingListener) yh2Var.d;
            if (userChoiceBillingListener == null && developerProvidedBillingListener == null) {
                zzc.zzo("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                zzjd zzjdVar2 = zzjd.NULL_DEVELOPER_MANAGED_BILLING_LISTENER;
                BillingResult billingResult3 = k.f508h;
                ((y8c) iccVar2).d(zzcy.zzb(zzjdVar2, i3, billingResult3, null, zzjkVar2), j, z);
                purchasesUpdatedListener2.onPurchasesUpdated(billingResult3, zzbw.zzk());
                return;
            }
            String string = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
            if (string == null) {
                zzc.zzo("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                zzjd zzjdVar3 = zzjd.MISSING_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                BillingResult billingResult4 = k.f508h;
                ((y8c) iccVar2).d(zzcy.zzb(zzjdVar3, i3, billingResult4, null, zzjkVar2), j, z);
                purchasesUpdatedListener2.onPurchasesUpdated(billingResult4, zzbw.zzk());
                return;
            }
            try {
                if (userChoiceBillingListener != null) {
                    userChoiceBillingListener.userSelectedAlternativeBilling(new UserChoiceDetails(string));
                } else {
                    if (developerProvidedBillingListener == null) {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(string).optJSONArray("products");
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray == null) {
                            throw null;
                        }
                        for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i5);
                            if (jSONObjectOptJSONObject != null) {
                                arrayList.add(new com.android.billingclient.api.zzc(jSONObjectOptJSONObject));
                            }
                        }
                        throw null;
                    }
                    developerProvidedBillingListener.onUserSelectedDeveloperBilling(new DeveloperProvidedBillingDetails(string));
                }
                ((y8c) iccVar2).f(zzcy.zzc(i3, zzjkVar2), j, z);
            } catch (JSONException unused) {
                zzc.zzo("BillingBroadcastManager", "Error when parsing invalid user choice data: [" + string + "]");
                zzjd zzjdVar4 = zzjd.INVALID_ALTERNATIVE_BILLING_USER_CHOICE_DATA;
                BillingResult billingResult5 = k.f508h;
                ((y8c) iccVar2).d(zzcy.zzb(zzjdVar4, i3, billingResult5, null, zzjkVar2), j, z);
                purchasesUpdatedListener2.onPurchasesUpdated(billingResult5, zzbw.zzk());
            }
        }
    }
}

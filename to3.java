package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class to3 implements SuccessContinuation {
    public final /* synthetic */ FirebaseMessaging a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zw9 c;

    public /* synthetic */ to3(FirebaseMessaging firebaseMessaging, String str, zw9 zw9Var) {
        this.a = firebaseMessaging;
        this.b = str;
        this.c = zw9Var;
    }

    public Task a() {
        FirebaseMessaging firebaseMessaging = this.a;
        tr trVar = firebaseMessaging.c;
        return trVar.o(new Bundle(), vj6.b((go3) trVar.a), Marker.ANY_MARKER).continueWith(new sx(4), new ho3(trVar, 23)).onSuccessTask(firebaseMessaging.g, new to3(firebaseMessaging, this.b, this.c));
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        String string;
        FirebaseMessaging firebaseMessaging = this.a;
        String str = this.b;
        zw9 zw9Var = this.c;
        String str2 = (String) obj;
        qp9 qp9VarC = FirebaseMessaging.c(firebaseMessaging.b);
        go3 go3Var = firebaseMessaging.a;
        go3Var.a();
        String strD = "[DEFAULT]".equals(go3Var.b) ? "" : go3Var.d();
        String strA = firebaseMessaging.f1098h.a();
        synchronized (qp9VarC) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(BidResponsed.KEY_TOKEN, str2);
                jSONObject.put("appVersion", strA);
                jSONObject.put("timestamp", jCurrentTimeMillis);
                string = jSONObject.toString();
            } catch (JSONException e) {
                e.toString();
                string = null;
            }
            if (string != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) qp9VarC.a).edit();
                editorEdit.putString(strD + "|T|" + str + "|*", string);
                editorEdit.commit();
            }
        }
        if (zw9Var == null || !str2.equals(zw9Var.a)) {
            go3 go3Var2 = firebaseMessaging.a;
            go3Var2.a();
            if ("[DEFAULT]".equals(go3Var2.b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    go3Var2.a();
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra(BidResponsed.KEY_TOKEN, str2);
                new pz(firebaseMessaging.b).f0(intent);
            }
        }
        return Tasks.forResult(str2);
    }
}

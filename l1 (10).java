package com.facebook.internal;

import android.app.ProgressDialog;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookGraphResponseException;
import com.facebook.FacebookRequestError;
import defpackage.st1;
import defpackage.ti9;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class l1 extends AsyncTask {
    public final String a;
    public final Bundle b;
    public Exception[] c = new Exception[0];
    public final /* synthetic */ n1 d;

    public l1(n1 n1Var, String str, Bundle bundle) {
        this.d = n1Var;
        this.a = str;
        this.b = bundle;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [com.facebook.internal.k1] */
    public final String[] a(Void... voidArr) {
        if (!st1.a.contains(this)) {
            try {
                voidArr.getClass();
                String[] stringArray = this.b.getStringArray("media");
                if (stringArray != null) {
                    final String[] strArr = new String[stringArray.length];
                    this.c = new Exception[stringArray.length];
                    final CountDownLatch countDownLatch = new CountDownLatch(stringArray.length);
                    ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
                    AccessToken.Companion.getClass();
                    AccessToken accessTokenD = com.facebook.e.d();
                    try {
                        int length = stringArray.length;
                        for (final int i2 = 0; i2 < length; i2++) {
                            if (isCancelled()) {
                                Iterator it = concurrentLinkedQueue.iterator();
                                while (it.hasNext()) {
                                    ((com.facebook.r0) it.next()).cancel(true);
                                }
                            } else {
                                Uri uri = Uri.parse(stringArray[i2]);
                                if (g1.z(uri)) {
                                    strArr[i2] = uri.toString();
                                    countDownLatch.countDown();
                                } else {
                                    ?? r9 = new com.facebook.n0() { // from class: com.facebook.internal.k1
                                        @Override // com.facebook.n0
                                        public final void a(com.facebook.t0 t0Var) {
                                            String[] strArr2 = strArr;
                                            int i3 = i2;
                                            t0Var.getClass();
                                            try {
                                                FacebookRequestError facebookRequestError = t0Var.c;
                                                String str = "Error staging photo.";
                                                if (facebookRequestError != null) {
                                                    String errorMessage = facebookRequestError.getErrorMessage();
                                                    if (errorMessage != null) {
                                                        str = errorMessage;
                                                    }
                                                    throw new FacebookGraphResponseException(t0Var, str);
                                                }
                                                JSONObject jSONObject = t0Var.b;
                                                if (jSONObject == null) {
                                                    throw new FacebookException("Error staging photo.");
                                                }
                                                String strOptString = jSONObject.optString("uri");
                                                if (strOptString == null) {
                                                    throw new FacebookException("Error staging photo.");
                                                }
                                                strArr2[i3] = strOptString;
                                                countDownLatch.countDown();
                                            } catch (Exception e) {
                                                this.c[i3] = e;
                                            }
                                        }
                                    };
                                    uri.getClass();
                                    concurrentLinkedQueue.add(ti9.d(accessTokenD, uri, r9).d());
                                }
                            }
                        }
                        countDownLatch.await();
                        return strArr;
                    } catch (Exception unused) {
                        Iterator it2 = concurrentLinkedQueue.iterator();
                        while (it2.hasNext()) {
                            ((com.facebook.r0) it2.next()).cancel(true);
                        }
                    }
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final void b(String[] strArr) {
        Bundle bundle = this.b;
        n1 n1Var = this.d;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            ProgressDialog progressDialog = n1Var.e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            for (Exception exc : this.c) {
                if (exc != null) {
                    n1Var.e(exc);
                    return;
                }
            }
            if (strArr == null) {
                n1Var.e(new FacebookException("Failed to stage photos for web dialog"));
                return;
            }
            List listAsList = Arrays.asList(strArr);
            listAsList.getClass();
            if (listAsList.contains(null)) {
                n1Var.e(new FacebookException("Failed to stage photos for web dialog"));
                return;
            }
            g1.F(bundle, new JSONArray((Collection) listAsList));
            n1Var.a = g1.a(bundle, com.facebook.appevents.g.f(), com.facebook.j0.e() + "/dialog/" + this.a).toString();
            ImageView imageView = n1Var.f;
            if (imageView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            n1Var.f((imageView.getDrawable().getIntrinsicWidth() / 2) + 1);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return a((Void[]) objArr);
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            b((String[]) obj);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}

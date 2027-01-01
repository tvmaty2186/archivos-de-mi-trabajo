package com.facebook.login;

import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.t0;
import defpackage.bi2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements com.facebook.n0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DeviceAuthDialog b;

    public /* synthetic */ f(DeviceAuthDialog deviceAuthDialog, int i2) {
        this.a = i2;
        this.b = deviceAuthDialog;
    }

    @Override // com.facebook.n0
    public final void a(t0 t0Var) {
        FacebookException facebookException;
        int i2 = this.a;
        DeviceAuthDialog deviceAuthDialog = this.b;
        switch (i2) {
            case 0:
                t0Var.getClass();
                if (!deviceAuthDialog.e.get()) {
                    FacebookRequestError facebookRequestError = t0Var.c;
                    if (facebookRequestError != null) {
                        int subErrorCode = facebookRequestError.getSubErrorCode();
                        if (subErrorCode == 1349174 || subErrorCode == 1349172) {
                            deviceAuthDialog.p();
                        } else if (subErrorCode == 1349152) {
                            DeviceAuthDialog.RequestState requestState = deviceAuthDialog.f922h;
                            if (requestState != null) {
                                bi2.a(requestState.getUserCode());
                            }
                            LoginClient.Request request = deviceAuthDialog.k;
                            if (request == null) {
                                deviceAuthDialog.l();
                            } else {
                                deviceAuthDialog.s(request);
                            }
                        } else if (subErrorCode != 1349173) {
                            FacebookRequestError facebookRequestError2 = t0Var.c;
                            if (facebookRequestError2 == null || (facebookException = facebookRequestError2.getException()) == null) {
                                facebookException = new FacebookException();
                            }
                            deviceAuthDialog.m(facebookException);
                        } else {
                            deviceAuthDialog.l();
                        }
                    } else {
                        try {
                            JSONObject jSONObject = t0Var.b;
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            String string = jSONObject.getString(AccessToken.ACCESS_TOKEN_KEY);
                            string.getClass();
                            deviceAuthDialog.n(string, jSONObject.getLong(AccessToken.EXPIRES_IN_KEY), Long.valueOf(jSONObject.optLong(AccessToken.DATA_ACCESS_EXPIRATION_TIME)));
                        } catch (JSONException e) {
                            deviceAuthDialog.m(new FacebookException(e));
                            return;
                        }
                    }
                    break;
                }
                break;
            default:
                t0Var.getClass();
                if (!deviceAuthDialog.f923i) {
                    FacebookRequestError facebookRequestError3 = t0Var.c;
                    if (facebookRequestError3 != null) {
                        FacebookException exception = facebookRequestError3.getException();
                        if (exception == null) {
                            exception = new FacebookException();
                        }
                        deviceAuthDialog.m(exception);
                    } else {
                        JSONObject jSONObject2 = t0Var.b;
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        DeviceAuthDialog.RequestState requestState2 = new DeviceAuthDialog.RequestState();
                        try {
                            requestState2.setUserCode(jSONObject2.getString("user_code"));
                            requestState2.setRequestCode(jSONObject2.getString("code"));
                            requestState2.setInterval(jSONObject2.getLong("interval"));
                            deviceAuthDialog.q(requestState2);
                        } catch (JSONException e2) {
                            deviceAuthDialog.m(new FacebookException(e2));
                        }
                    }
                    break;
                }
                break;
        }
    }
}

package defpackage;

import android.credentials.ClearCredentialStateException;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import androidx.credentials.b;
import androidx.credentials.exceptions.ClearCredentialUnknownException;
import androidx.credentials.exceptions.CreateCredentialCancellationException;
import androidx.credentials.exceptions.CreateCredentialCustomException;
import androidx.credentials.exceptions.CreateCredentialInterruptedException;
import androidx.credentials.exceptions.CreateCredentialNoCreateOptionException;
import androidx.credentials.exceptions.CreateCredentialUnknownException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialCustomException;
import androidx.credentials.exceptions.GetCredentialInterruptedException;
import androidx.credentials.exceptions.GetCredentialUnknownException;
import androidx.credentials.exceptions.NoCredentialException;
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialDomException;
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialException;
import androidx.credentials.exceptions.publickeycredential.GetPublicKeyCredentialDomException;
import androidx.credentials.exceptions.publickeycredential.GetPublicKeyCredentialException;
import androidx.credentials.internal.FrameworkClassParsingException;
import io.adjoe.foundation.C3013d;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mw1 implements OutcomeReceiver {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ iw1 b;

    public mw1(iw1 iw1Var, b bVar) {
        this.b = iw1Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    public final void onError(Throwable th) {
        Object createCredentialCustomException;
        Object getCredentialCustomException;
        int i2 = this.a;
        iw1 iw1Var = this.b;
        switch (i2) {
            case 0:
                ((ClearCredentialStateException) th).getClass();
                Log.i("CredManProvService", "ClearCredentialStateException error returned from framework");
                ((wt9) iw1Var).onError(new ClearCredentialUnknownException(null, 1, null));
                break;
            case 1:
                CreateCredentialException createCredentialException = (CreateCredentialException) th;
                createCredentialException.getClass();
                Log.i("CredManProvService", "CreateCredentialResponse error returned from framework");
                C3013d c3013d = (C3013d) iw1Var;
                switch (createCredentialException.getType()) {
                    case "android.credentials.CreateCredentialException.TYPE_USER_CANCELED":
                        createCredentialCustomException = new CreateCredentialCancellationException(createCredentialException.getMessage());
                        break;
                    case "android.credentials.CreateCredentialException.TYPE_UNKNOWN":
                        createCredentialCustomException = new CreateCredentialUnknownException(createCredentialException.getMessage());
                        break;
                    case "android.credentials.CreateCredentialException.TYPE_INTERRUPTED":
                        createCredentialCustomException = new CreateCredentialInterruptedException(createCredentialException.getMessage());
                        break;
                    case "android.credentials.CreateCredentialException.TYPE_NO_CREATE_OPTIONS":
                        createCredentialCustomException = new CreateCredentialNoCreateOptionException(createCredentialException.getMessage());
                        break;
                    default:
                        String type = createCredentialException.getType();
                        type.getClass();
                        if (!d.y(type, CreatePublicKeyCredentialDomException.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION, false)) {
                            String type2 = createCredentialException.getType();
                            type2.getClass();
                            createCredentialCustomException = new CreateCredentialCustomException(type2, createCredentialException.getMessage());
                            break;
                        } else {
                            xv1 xv1Var = CreatePublicKeyCredentialException.Companion;
                            String type3 = createCredentialException.getType();
                            type3.getClass();
                            String message = createCredentialException.getMessage();
                            xv1Var.getClass();
                            createCredentialCustomException = xv1.a(type3, message);
                            break;
                        }
                }
                c3013d.onError(createCredentialCustomException);
                break;
            default:
                GetCredentialException getCredentialException = (GetCredentialException) th;
                getCredentialException.getClass();
                Log.i("CredManProvService", "GetCredentialResponse error returned from framework");
                switch (getCredentialException.getType()) {
                    case "android.credentials.GetCredentialException.TYPE_UNKNOWN":
                        getCredentialCustomException = new GetCredentialUnknownException(getCredentialException.getMessage());
                        break;
                    case "android.credentials.GetCredentialException.TYPE_INTERRUPTED":
                        getCredentialCustomException = new GetCredentialInterruptedException(getCredentialException.getMessage());
                        break;
                    case "android.credentials.GetCredentialException.TYPE_USER_CANCELED":
                        getCredentialCustomException = new GetCredentialCancellationException(getCredentialException.getMessage());
                        break;
                    case "android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL":
                        getCredentialCustomException = new NoCredentialException(getCredentialException.getMessage());
                        break;
                    default:
                        String type4 = getCredentialException.getType();
                        type4.getClass();
                        if (!d.y(type4, GetPublicKeyCredentialDomException.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION, false)) {
                            String type5 = getCredentialException.getType();
                            type5.getClass();
                            getCredentialCustomException = new GetCredentialCustomException(type5, getCredentialException.getMessage());
                            break;
                        } else {
                            f84 f84Var = GetPublicKeyCredentialException.Companion;
                            String type6 = getCredentialException.getType();
                            type6.getClass();
                            String message2 = getCredentialException.getMessage();
                            f84Var.getClass();
                            getCredentialCustomException = f84.a(type6, message2);
                            break;
                        }
                }
                iw1Var.onError(getCredentialCustomException);
                break;
        }
    }

    public final void onResult(Object obj) {
        Object uv1Var;
        x3 zx1Var;
        int i2 = this.a;
        iw1 iw1Var = this.b;
        switch (i2) {
            case 0:
                Log.i("CredManProvService", "Clear result returned from framework: ");
                ((wt9) iw1Var).onResult((Void) obj);
                return;
            case 1:
                CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) obj;
                createCredentialResponse.getClass();
                Log.i("CredManProvService", "Create Result returned from framework: ");
                C3013d c3013d = (C3013d) iw1Var;
                Bundle data = createCredentialResponse.getData();
                data.getClass();
                try {
                    try {
                        String string = data.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON");
                        string.getClass();
                        uv1Var = new zv1(string, data);
                        break;
                    } catch (FrameworkClassParsingException unused) {
                        uv1Var = new uv1();
                    }
                    c3013d.onResult(uv1Var);
                    return;
                } catch (Exception unused2) {
                    throw new FrameworkClassParsingException();
                }
            default:
                GetCredentialResponse getCredentialResponse = (GetCredentialResponse) obj;
                getCredentialResponse.getClass();
                Log.i("CredManProvService", "GetCredentialResponse returned from framework");
                Credential credential = getCredentialResponse.getCredential();
                credential.getClass();
                String type = credential.getType();
                type.getClass();
                Bundle data2 = credential.getData();
                data2.getClass();
                try {
                    if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                        try {
                            String string2 = data2.getString("androidx.credentials.BUNDLE_KEY_ID");
                            String string3 = data2.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                            string2.getClass();
                            string3.getClass();
                            zx1Var = new sl7(string3, data2);
                        } catch (Exception unused3) {
                            throw new FrameworkClassParsingException();
                        }
                    } else {
                        if (!type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                            throw new FrameworkClassParsingException();
                        }
                        try {
                            String string4 = data2.getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON");
                            string4.getClass();
                            zx1Var = new cc8(string4, data2);
                        } catch (Exception unused4) {
                            throw new FrameworkClassParsingException();
                        }
                    }
                    break;
                } catch (FrameworkClassParsingException unused5) {
                    zx1Var = new zx1(type, data2);
                }
                iw1Var.onResult(new x74(zx1Var));
                return;
        }
    }

    public mw1(C3013d c3013d, yv1 yv1Var, b bVar) {
        this.b = c3013d;
    }

    public mw1(wt9 wt9Var) {
        this.b = wt9Var;
    }
}

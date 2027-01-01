package defpackage;

import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import com.crazymaple.im.client.Client;
import com.google.android.gms.tasks.OnSuccessListener;
import com.newleaf.app.android.victor.cmsrn.bridge.permission.NativePermissionModule;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j91 implements zo1, OnSuccessListener, xu8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ j91(int i2, Function1 function1) {
        this.a = i2;
        this.b = function1;
    }

    @Override // defpackage.zo1
    public void accept(Object obj) {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                Client.Companion companion = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 1:
                Client.Companion companion2 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 2:
                Client.Companion companion3 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 3:
                Client.Companion companion4 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 4:
                Client.Companion companion5 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 5:
                Client.Companion companion6 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 6:
                Client.Companion companion7 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 7:
                Client.Companion companion8 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 8:
                Client.Companion companion9 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 9:
                Client.Companion companion10 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 10:
                Client.Companion companion11 = Client.INSTANCE;
                function1.invoke(obj);
                break;
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            default:
                function1.invoke(obj);
                break;
            case 23:
                function1.invoke(obj);
                break;
            case 24:
                function1.invoke(obj);
                break;
            case 25:
                function1.invoke(obj);
                break;
        }
    }

    @Override // defpackage.xu8
    public void b(boolean z, ArrayList arrayList, ArrayList arrayList2) {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 16:
                NativePermissionModule.requestAndroidPermission$lambda$2(function1, z, arrayList, arrayList2);
                break;
            case 17:
                NativePermissionModule.requestAndroidPermission$lambda$4(function1, z, arrayList, arrayList2);
                break;
            case 18:
                NativePermissionModule.requestPhotoPermission$lambda$1(function1, z, arrayList, arrayList2);
                break;
            case 19:
                NativePermissionModule.requestPhotoPermission$lambda$3(function1, z, arrayList, arrayList2);
                break;
            case 20:
                NativePermissionModule.requestPhotoPermission$lambda$5(function1, z, arrayList, arrayList2);
                break;
            case 21:
                if (!z) {
                    rv.B("deny permission " + arrayList2);
                    function1.invoke(Boolean.FALSE);
                } else {
                    function1.invoke(Boolean.TRUE);
                }
                break;
            default:
                if (!z) {
                    rv.B("deny permission " + arrayList2);
                    function1.invoke(Boolean.FALSE);
                } else {
                    function1.invoke(Boolean.TRUE);
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 11:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0(function1, obj);
                break;
            case 12:
                HiddenActivity.handleCreatePublicKeyCredential$lambda$2$lambda$0(function1, obj);
                break;
            case 13:
                HiddenActivity.handleCreatePassword$lambda$14$lambda$12(function1, obj);
                break;
            case 14:
                HiddenActivity.handleGetSignInIntent$lambda$6$lambda$4(function1, obj);
                break;
            default:
                HiddenActivity.handleBeginSignIn$lambda$10$lambda$8(function1, obj);
                break;
        }
    }
}

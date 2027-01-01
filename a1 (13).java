package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.facebook.login.GetTokenLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.newleaf.app.android.victor.config.AppConstants;
import defpackage.ai;
import defpackage.hf6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a1 implements ServiceConnection {
    public final Context a;
    public final ai b;
    public hf6 c;
    public boolean d;
    public Messenger e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f914i;
    public final String j;

    public a1(Context context, String str, String str2) {
        str.getClass();
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext != null ? applicationContext : context;
        this.f = 65536;
        this.g = AppConstants.LOGIN_ACTIVITY_RESULT_CODE;
        this.f913h = str;
        this.f914i = 20121101;
        this.j = str2;
        this.b = new ai(this, 16);
    }

    public final void a(Bundle bundle) {
        if (this.d) {
            this.d = false;
            hf6 hf6Var = this.c;
            if (hf6Var != null) {
                GetTokenLoginMethodHandler.tryAuthorize$lambda$1((GetTokenLoginMethodHandler) hf6Var.b, (LoginClient.Request) hf6Var.c, bundle);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClass();
        iBinder.getClass();
        this.e = new Messenger(iBinder);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f913h);
        String str = this.j;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        Message messageObtain = Message.obtain((Handler) null, this.f);
        messageObtain.arg1 = this.f914i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.b);
        try {
            Messenger messenger = this.e;
            if (messenger != null) {
                messenger.send(messageObtain);
            }
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
        this.e = null;
        try {
            this.a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}

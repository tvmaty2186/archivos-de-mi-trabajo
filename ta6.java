package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ta6 extends MediaBrowser.ConnectionCallback {
    public final /* synthetic */ p52 a;

    public ta6(p52 p52Var) {
        this.a = p52Var;
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnected() {
        p52 p52Var = this.a;
        wa6 wa6Var = (wa6) p52Var.a;
        if (wa6Var != null) {
            nr1 nr1Var = wa6Var.d;
            MediaBrowser mediaBrowser = wa6Var.b;
            try {
                Bundle extras = mediaBrowser.getExtras();
                if (extras != null) {
                    boolean z = false;
                    extras.getInt("extra_service_version", 0);
                    IBinder binder = extras.getBinder("extra_messenger");
                    if (binder != null) {
                        Bundle bundle = wa6Var.c;
                        j72 j72Var = new j72(29, z);
                        j72Var.b = new Messenger(binder);
                        j72Var.c = bundle;
                        wa6Var.f = j72Var;
                        Messenger messenger = new Messenger(nr1Var);
                        wa6Var.g = messenger;
                        nr1Var.getClass();
                        nr1Var.c = new WeakReference(messenger);
                        try {
                            j72 j72Var2 = wa6Var.f;
                            Context context = wa6Var.a;
                            Messenger messenger2 = wa6Var.g;
                            j72Var2.getClass();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("data_package_name", context.getPackageName());
                            bundle2.putInt("data_calling_pid", Process.myPid());
                            bundle2.putBundle("data_root_hints", (Bundle) j72Var2.c);
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 6;
                            messageObtain.arg1 = 1;
                            messageObtain.setData(bundle2);
                            messageObtain.replyTo = messenger2;
                            ((Messenger) j72Var2.b).send(messageObtain);
                        } catch (RemoteException unused) {
                            Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                        }
                    }
                    zo4 zo4VarF = yo4.F(extras.getBinder("extra_session_binder"));
                    if (zo4VarF != null) {
                        wa6Var.f4475h = MediaSessionCompat$Token.fromToken(mediaBrowser.getSessionToken(), zo4VarF);
                    }
                }
            } catch (IllegalStateException e) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e);
            }
        }
        Context context2 = (Context) p52Var.b;
        wa6 wa6Var2 = (wa6) ((ab6) p52Var.f).b;
        if (wa6Var2.f4475h == null) {
            wa6Var2.f4475h = MediaSessionCompat$Token.fromToken(wa6Var2.b.getSessionToken());
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = wa6Var2.f4475h;
        new ConcurrentHashMap();
        if (mediaSessionCompat$Token == null) {
            zg0.p("sessionToken must not be null");
            return;
        }
        a aVar = new a(context2, mediaSessionCompat$Token);
        KeyEvent keyEvent = (KeyEvent) ((Intent) p52Var.d).getParcelableExtra("android.intent.extra.KEY_EVENT");
        if (keyEvent == null) {
            zg0.p("KeyEvent may not be null");
        } else {
            aVar.a.dispatchMediaButtonEvent(keyEvent);
            p52Var.f();
        }
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionFailed() {
        this.a.f();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionSuspended() {
        p52 p52Var = this.a;
        wa6 wa6Var = (wa6) p52Var.a;
        if (wa6Var != null) {
            wa6Var.f = null;
            wa6Var.g = null;
            wa6Var.f4475h = null;
            nr1 nr1Var = wa6Var.d;
            nr1Var.getClass();
            nr1Var.c = new WeakReference(null);
        }
        p52Var.f();
    }
}

package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.ResultReceiver;
import defpackage.j2b;
import defpackage.uc6;
import defpackage.yk7;
import defpackage.yo4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final MediaSessionCompat$Token e;

    public a(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.e = mediaSessionCompat$Token;
        MediaController mediaController = new MediaController(context, (MediaSession.Token) mediaSessionCompat$Token.getToken());
        this.a = mediaController;
        if (mediaSessionCompat$Token.getExtraBinder() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ResultReceiver(this) { // from class: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver
                private WeakReference<a> mMediaControllerImpl;

                {
                    super(null);
                    this.mMediaControllerImpl = new WeakReference<>(this);
                }

                @Override // android.os.ResultReceiver
                public final void onReceiveResult(int i2, Bundle bundle) {
                    a aVar = this.mMediaControllerImpl.get();
                    if (aVar == null || bundle == null) {
                        return;
                    }
                    synchronized (aVar.b) {
                        try {
                            aVar.e.setExtraBinder(yo4.F(bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER")));
                            aVar.e.setSession2Token(yk7.x(bundle));
                            ArrayList arrayList = aVar.c;
                            if (aVar.e.getExtraBinder() != null) {
                                Iterator it = arrayList.iterator();
                                if (!it.hasNext()) {
                                    arrayList.clear();
                                } else {
                                    if (it.next() == null) {
                                        aVar.d.put(null, new uc6());
                                        throw null;
                                    }
                                    j2b.c();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }
}

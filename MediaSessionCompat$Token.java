package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import defpackage.e2b;
import defpackage.ya6;
import defpackage.yk7;
import defpackage.yo4;
import defpackage.zg0;
import defpackage.zo4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new ya6(4);
    private zo4 mExtraBinder;
    private final Object mInner;
    private final Object mLock = new Object();
    private e2b mSession2Token;

    public MediaSessionCompat$Token(Object obj, zo4 zo4Var, e2b e2bVar) {
        this.mInner = obj;
        this.mExtraBinder = zo4Var;
        this.mSession2Token = e2bVar;
    }

    public static MediaSessionCompat$Token fromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(MediaSessionCompat$Token.class.getClassLoader());
        zo4 zo4VarF = yo4.F(bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER"));
        e2b e2bVarX = yk7.x(bundle);
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) bundle.getParcelable("android.support.v4.media.session.TOKEN");
        if (mediaSessionCompat$Token == null) {
            return null;
        }
        return new MediaSessionCompat$Token(mediaSessionCompat$Token.mInner, zo4VarF, e2bVarX);
    }

    public static MediaSessionCompat$Token fromToken(Object obj, zo4 zo4Var) {
        if (obj != null) {
            if (obj instanceof MediaSession.Token) {
                return new MediaSessionCompat$Token(obj, zo4Var, null);
            }
            zg0.p("token is not a valid MediaSession.Token object");
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        Object obj2 = this.mInner;
        Object obj3 = ((MediaSessionCompat$Token) obj).mInner;
        if (obj2 == null) {
            return obj3 == null;
        }
        if (obj3 == null) {
            return false;
        }
        return obj2.equals(obj3);
    }

    public zo4 getExtraBinder() {
        zo4 zo4Var;
        synchronized (this.mLock) {
            zo4Var = this.mExtraBinder;
        }
        return zo4Var;
    }

    public e2b getSession2Token() {
        e2b e2bVar;
        synchronized (this.mLock) {
            e2bVar = this.mSession2Token;
        }
        return e2bVar;
    }

    public Object getToken() {
        return this.mInner;
    }

    public int hashCode() {
        Object obj = this.mInner;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public void setExtraBinder(zo4 zo4Var) {
        synchronized (this.mLock) {
            this.mExtraBinder = zo4Var;
        }
    }

    public void setSession2Token(e2b e2bVar) {
        synchronized (this.mLock) {
            this.mSession2Token = e2bVar;
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.TOKEN", this);
        synchronized (this.mLock) {
            try {
                zo4 zo4Var = this.mExtraBinder;
                if (zo4Var != null) {
                    bundle.putBinder("android.support.v4.media.session.EXTRA_BINDER", zo4Var.asBinder());
                }
                e2b e2bVar = this.mSession2Token;
                if (e2bVar != null && e2bVar != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("a", new ParcelImpl(e2bVar));
                    bundle.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable((Parcelable) this.mInner, i2);
    }

    public static MediaSessionCompat$Token fromToken(Object obj) {
        return fromToken(obj, null);
    }
}

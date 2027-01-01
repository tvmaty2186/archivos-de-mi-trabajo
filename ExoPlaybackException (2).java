package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.facebook.g0;
import defpackage.iya;
import defpackage.jna;
import defpackage.js1;
import defpackage.ju0;
import defpackage.m53;
import defpackage.ne6;
import defpackage.ox3;
import defpackage.qd1;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ExoPlaybackException extends PlaybackException {
    public static final ju0 CREATOR = new m53(8);
    private static final int FIELD_IS_RECOVERABLE = 1006;
    private static final int FIELD_RENDERER_FORMAT = 1004;
    private static final int FIELD_RENDERER_FORMAT_SUPPORT = 1005;
    private static final int FIELD_RENDERER_INDEX = 1003;
    private static final int FIELD_RENDERER_NAME = 1002;
    private static final int FIELD_TYPE = 1001;
    public static final int TYPE_REMOTE = 3;
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    final boolean isRecoverable;

    @Nullable
    public final ne6 mediaPeriodId;

    @Nullable
    public final ox3 rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;

    @Nullable
    public final String rendererName;
    public final int type;

    private ExoPlaybackException(Bundle bundle) {
        super(bundle);
        this.type = bundle.getInt(PlaybackException.keyForField(1001), 2);
        this.rendererName = bundle.getString(PlaybackException.keyForField(1002));
        this.rendererIndex = bundle.getInt(PlaybackException.keyForField(1003), -1);
        Bundle bundle2 = bundle.getBundle(PlaybackException.keyForField(1004));
        this.rendererFormat = bundle2 == null ? null : (ox3) ox3.H.b(bundle2);
        this.rendererFormatSupport = bundle.getInt(PlaybackException.keyForField(1005), 4);
        this.isRecoverable = bundle.getBoolean(PlaybackException.keyForField(FIELD_IS_RECOVERABLE), false);
        this.mediaPeriodId = null;
    }

    public static /* synthetic */ ExoPlaybackException a(Bundle bundle) {
        return new ExoPlaybackException(bundle);
    }

    public static ExoPlaybackException createForRemote(String str) {
        return new ExoPlaybackException(3, null, str, 1001, null, -1, null, 4, false);
    }

    public static ExoPlaybackException createForRenderer(Throwable th, String str, int i2, @Nullable ox3 ox3Var, int i3, boolean z, int i4) {
        if (ox3Var == null) {
            i3 = 4;
        }
        return new ExoPlaybackException(1, th, null, i4, str, i2, ox3Var, i3, z);
    }

    public static ExoPlaybackException createForSource(IOException iOException, int i2) {
        return new ExoPlaybackException(0, iOException, i2);
    }

    @Deprecated
    public static ExoPlaybackException createForUnexpected(RuntimeException runtimeException) {
        return createForUnexpected(runtimeException, 1000);
    }

    private static String deriveMessage(int i2, @Nullable String str, @Nullable String str2, int i3, @Nullable ox3 ox3Var, int i4) {
        String string;
        String str3;
        if (i2 == 0) {
            string = "Source error";
        } else if (i2 != 1) {
            string = i2 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i3);
            sb.append(", format=");
            sb.append(ox3Var);
            sb.append(", format_supported=");
            int i5 = iya.a;
            if (i4 == 0) {
                str3 = "NO";
            } else if (i4 == 1) {
                str3 = "NO_UNSUPPORTED_TYPE";
            } else if (i4 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    g0.e();
                    return null;
                }
                str3 = "YES";
            }
            sb.append(str3);
            string = sb.toString();
        }
        return !TextUtils.isEmpty(str) ? js1.i(string, ": ", str) : string;
    }

    @CheckResult
    public ExoPlaybackException copyWithMediaPeriodId(@Nullable ne6 ne6Var) {
        String message = getMessage();
        int i2 = iya.a;
        return new ExoPlaybackException(message, getCause(), this.errorCode, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, ne6Var, this.timestampMs, this.isRecoverable);
    }

    @Override // com.google.android.exoplayer2.PlaybackException
    public boolean errorInfoEquals(@Nullable PlaybackException playbackException) {
        if (!super.errorInfoEquals(playbackException)) {
            return false;
        }
        int i2 = iya.a;
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
        return this.type == exoPlaybackException.type && iya.a(this.rendererName, exoPlaybackException.rendererName) && this.rendererIndex == exoPlaybackException.rendererIndex && iya.a(this.rendererFormat, exoPlaybackException.rendererFormat) && this.rendererFormatSupport == exoPlaybackException.rendererFormatSupport && iya.a(this.mediaPeriodId, exoPlaybackException.mediaPeriodId) && this.isRecoverable == exoPlaybackException.isRecoverable;
    }

    public Exception getRendererException() {
        jna.h(this.type == 1);
        Throwable cause = getCause();
        cause.getClass();
        return (Exception) cause;
    }

    public IOException getSourceException() {
        jna.h(this.type == 0);
        Throwable cause = getCause();
        cause.getClass();
        return (IOException) cause;
    }

    public RuntimeException getUnexpectedException() {
        jna.h(this.type == 2);
        Throwable cause = getCause();
        cause.getClass();
        return (RuntimeException) cause;
    }

    @Override // com.google.android.exoplayer2.PlaybackException
    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(PlaybackException.keyForField(1001), this.type);
        bundle.putString(PlaybackException.keyForField(1002), this.rendererName);
        bundle.putInt(PlaybackException.keyForField(1003), this.rendererIndex);
        if (this.rendererFormat != null) {
            String strKeyForField = PlaybackException.keyForField(1004);
            ox3 ox3Var = this.rendererFormat;
            qd1 qd1Var = ox3Var.x;
            List list = ox3Var.n;
            Bundle bundle2 = new Bundle();
            bundle2.putString(Integer.toString(0, 36), ox3Var.a);
            bundle2.putString(Integer.toString(1, 36), ox3Var.b);
            bundle2.putString(Integer.toString(2, 36), ox3Var.c);
            bundle2.putInt(Integer.toString(3, 36), ox3Var.d);
            bundle2.putInt(Integer.toString(4, 36), ox3Var.e);
            bundle2.putInt(Integer.toString(5, 36), ox3Var.f);
            bundle2.putInt(Integer.toString(6, 36), ox3Var.g);
            bundle2.putString(Integer.toString(7, 36), ox3Var.f3848i);
            bundle2.putParcelable(Integer.toString(8, 36), ox3Var.j);
            bundle2.putString(Integer.toString(9, 36), ox3Var.k);
            bundle2.putString(Integer.toString(10, 36), ox3Var.l);
            bundle2.putInt(Integer.toString(11, 36), ox3Var.m);
            for (int i2 = 0; i2 < list.size(); i2++) {
                bundle2.putByteArray(ox3.c(i2), (byte[]) list.get(i2));
            }
            bundle2.putParcelable(Integer.toString(13, 36), ox3Var.o);
            bundle2.putLong(Integer.toString(14, 36), ox3Var.p);
            bundle2.putInt(Integer.toString(15, 36), ox3Var.q);
            bundle2.putInt(Integer.toString(16, 36), ox3Var.r);
            bundle2.putFloat(Integer.toString(17, 36), ox3Var.s);
            bundle2.putInt(Integer.toString(18, 36), ox3Var.t);
            bundle2.putFloat(Integer.toString(19, 36), ox3Var.u);
            bundle2.putByteArray(Integer.toString(20, 36), ox3Var.v);
            bundle2.putInt(Integer.toString(21, 36), ox3Var.w);
            if (qd1Var != null) {
                String string = Integer.toString(22, 36);
                Bundle bundle3 = new Bundle();
                bundle3.putInt(Integer.toString(0, 36), qd1Var.a);
                bundle3.putInt(Integer.toString(1, 36), qd1Var.b);
                bundle3.putInt(Integer.toString(2, 36), qd1Var.c);
                bundle3.putByteArray(Integer.toString(3, 36), qd1Var.d);
                bundle2.putBundle(string, bundle3);
            }
            bundle2.putInt(Integer.toString(23, 36), ox3Var.y);
            bundle2.putInt(Integer.toString(24, 36), ox3Var.z);
            bundle2.putInt(Integer.toString(25, 36), ox3Var.A);
            bundle2.putInt(Integer.toString(26, 36), ox3Var.B);
            bundle2.putInt(Integer.toString(27, 36), ox3Var.C);
            bundle2.putInt(Integer.toString(28, 36), ox3Var.D);
            bundle2.putInt(Integer.toString(29, 36), ox3Var.E);
            bundle.putBundle(strKeyForField, bundle2);
        }
        bundle.putInt(PlaybackException.keyForField(1005), this.rendererFormatSupport);
        bundle.putBoolean(PlaybackException.keyForField(FIELD_IS_RECOVERABLE), this.isRecoverable);
        return bundle;
    }

    public static ExoPlaybackException createForUnexpected(RuntimeException runtimeException, int i2) {
        return new ExoPlaybackException(2, runtimeException, i2);
    }

    private ExoPlaybackException(int i2, @Nullable Throwable th, @Nullable String str, int i3, @Nullable String str2, int i4, @Nullable ox3 ox3Var, int i5, boolean z) {
        this(deriveMessage(i2, str, str2, i4, ox3Var, i5), th, i3, i2, str2, i4, ox3Var, i5, null, SystemClock.elapsedRealtime(), z);
    }

    private ExoPlaybackException(int i2, Throwable th, int i3) {
        this(i2, th, null, i3, null, -1, null, 4, false);
    }

    private ExoPlaybackException(String str, @Nullable Throwable th, int i2, int i3, @Nullable String str2, int i4, @Nullable ox3 ox3Var, int i5, @Nullable ne6 ne6Var, long j, boolean z) {
        super(str, th, i2, j);
        jna.d(!z || i3 == 1);
        jna.d(th != null || i3 == 3);
        this.type = i3;
        this.rendererName = str2;
        this.rendererIndex = i4;
        this.rendererFormat = ox3Var;
        this.rendererFormatSupport = i5;
        this.mediaPeriodId = ne6Var;
        this.isRecoverable = z;
    }
}

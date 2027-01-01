package com.mbridge.msdk.tracker;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class x {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final p g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f1555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f1556i;
    public final f j;

    private x(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.e;
        this.e = bVar.f;
        this.f = bVar.g;
        this.g = bVar.d;
        this.f1555h = bVar.f1557h;
        this.f1556i = bVar.f1558i;
        this.j = bVar.j;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        private p d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f1557h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private w f1558i;
        private f j;
        private int a = 50;
        private int b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        private int c = 1;
        private int e = 2;
        private int f = 50;
        private int g = 604800000;

        public x a() {
            if (y.b(this.f1557h) && com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", "decorate can not be null");
            }
            if (y.b(this.f1558i) && com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", "responseHandler can not be null");
            }
            if ((y.b(this.d) || y.b(this.d.b())) && com.mbridge.msdk.tracker.a.a) {
                Log.e("TrackManager", "networkStackConfig or stack can not be null");
            }
            return new x(this);
        }

        public b b(int i2) {
            if (i2 <= 0) {
                this.a = 50;
                return this;
            }
            this.a = i2;
            return this;
        }

        public b c(int i2) {
            if (i2 < 0) {
                this.b = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
                return this;
            }
            this.b = i2;
            return this;
        }

        public b d(int i2) {
            if (i2 < 0) {
                this.f = 50;
                return this;
            }
            this.f = i2;
            return this;
        }

        public b e(int i2) {
            if (i2 <= 0) {
                this.e = 2;
                return this;
            }
            this.e = i2;
            return this;
        }

        public b a(int i2, p pVar) {
            this.c = i2;
            this.d = pVar;
            return this;
        }

        public b a(int i2) {
            if (i2 < 0) {
                this.g = 604800000;
                return this;
            }
            this.g = i2;
            return this;
        }

        public b a(d dVar) {
            this.f1557h = dVar;
            return this;
        }

        public b a(w wVar) {
            this.f1558i = wVar;
            return this;
        }

        public b a(f fVar) {
            this.j = fVar;
            return this;
        }
    }
}

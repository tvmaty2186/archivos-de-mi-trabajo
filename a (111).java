package io.bidmachine.analytics.internal.x;

import android.content.Context;
import defpackage.j2b;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.I.g;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends io.bidmachine.analytics.internal.w.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0462a f3154h = new C0462a(null);
    private final String g = "aexs";

    @Override // io.bidmachine.analytics.internal.w.a
    public File a(ReaderConfig.Rule rule) {
        if (rule instanceof ReaderConfig.Rule.GeneralRule) {
            return new File(g.b(((ReaderConfig.Rule.GeneralRule) rule).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_PATH java.lang.String()));
        }
        j2b.h("Check failed.");
        return null;
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.x.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0462a {
        public /* synthetic */ C0462a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0462a() {
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public String a() {
        return this.g;
    }
}

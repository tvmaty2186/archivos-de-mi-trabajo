package io.bidmachine.analytics.internal.y;

import android.content.Context;
import defpackage.j2b;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.I.g;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends io.bidmachine.analytics.internal.w.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0463a f3155i = new C0463a(null);
    private final Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f3156h = "aints";

    public a(Function0 function0) {
        this.g = function0;
    }

    @Override // io.bidmachine.analytics.internal.w.a
    public File a(ReaderConfig.Rule rule) {
        if (rule instanceof ReaderConfig.Rule.GeneralRule) {
            return new File((File) this.g.invoke(), g.b(((ReaderConfig.Rule.GeneralRule) rule).getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_PATH java.lang.String()));
        }
        j2b.h("Check failed.");
        return null;
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.y.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0463a {
        public /* synthetic */ C0463a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0463a() {
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public String a() {
        return this.f3156h;
    }
}

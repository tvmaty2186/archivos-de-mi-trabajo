package io.bidmachine.iab.script;

import android.webkit.ValueCallback;
import io.bidmachine.iab.mraid.e;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements ValueCallback {
    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        e.b("ScriptInjector", new Function0() { // from class: io.bidmachine.iab.script.ScriptInjector$g
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "evaluate js complete";
            }
        });
    }
}

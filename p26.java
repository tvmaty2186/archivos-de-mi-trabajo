package defpackage;

import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.h;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p26 implements h {
    @Override // com.facebook.react.h
    public final List a(ReactApplicationContext reactApplicationContext) {
        return a.b(new LottieAnimationViewManager());
    }

    @Override // com.facebook.react.h
    public final List b(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return EmptyList.INSTANCE;
    }
}

package com.facebook;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.internal.n1;
import defpackage.st1;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ y(KeyEvent.Callback callback, int i2) {
        this.a = i2;
        this.b = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i2) {
            case 0:
                FacebookButtonBase facebookButtonBase = (FacebookButtonBase) callback;
                int i3 = FacebookButtonBase.f885i;
                Set set = st1.a;
                if (!set.contains(FacebookButtonBase.class)) {
                    try {
                        Context context = facebookButtonBase.getContext();
                        if (!set.contains(facebookButtonBase)) {
                            try {
                                com.facebook.appevents.k kVar = new com.facebook.appevents.k(context, (String) null);
                                String str = facebookButtonBase.analyticsButtonTappedEventName;
                                j0 j0Var = j0.a;
                                if (y0.c()) {
                                    kVar.g(null, str);
                                }
                            } catch (Throwable th) {
                                st1.a(facebookButtonBase, th);
                            }
                        }
                        View.OnClickListener onClickListener = facebookButtonBase.d;
                        if (onClickListener == null) {
                            View.OnClickListener onClickListener2 = facebookButtonBase.c;
                            if (onClickListener2 != null) {
                                onClickListener2.onClick(view);
                            }
                        } else {
                            onClickListener.onClick(view);
                        }
                    } catch (Throwable th2) {
                        st1.a(FacebookButtonBase.class, th2);
                        return;
                    }
                    break;
                }
                break;
            case 1:
                ((n1) callback).cancel();
                break;
            case 2:
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b) callback).a).a("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
                break;
            default:
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.u) callback).b.invoke();
                break;
        }
    }
}

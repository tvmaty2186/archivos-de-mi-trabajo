package io.bidmachine.rendering.view;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.newleaf.app.android.victor.R;
import defpackage.c94;
import defpackage.f78;
import defpackage.g78;
import defpackage.h78;
import defpackage.js1;
import defpackage.px8;
import io.bidmachine.rendering.internal.view.privacy.b;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends Dialog {
    public static WeakReference c = new WeakReference(null);
    public final h78 a;
    public final Lazy b;

    public a(final Context context, h78 h78Var) {
        super(context, R.style.Bm_BottomSheetDialog);
        this.a = h78Var;
        this.b = kotlin.a.b(new Function0() { // from class: io.bidmachine.rendering.view.PrivacySheetDialog$b
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b invoke() {
                return new b(context);
            }
        });
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.b;
        b bVar = (b) lazy.getValue();
        bVar.setOnCloseClickListener(new Function0() { // from class: io.bidmachine.rendering.view.PrivacySheetDialog$a
            {
                super(0);
            }

            public final void a() {
                this.a.dismiss();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        });
        setContentView(bVar);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
            if (Build.VERSION.SDK_INT >= 30) {
                window.setDecorFitsSystemWindows(false);
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
            }
        }
        b bVar2 = (b) lazy.getValue();
        h78 h78Var = this.a;
        bVar2.setTitle(h78Var.a);
        bVar2.setSubtitle(h78Var.b);
        bVar2.c(h78Var.c, new Function1() { // from class: io.bidmachine.rendering.view.PrivacySheetDialog$c
            {
                super(1);
            }

            public final void a(g78 g78Var) {
                g78Var.getClass();
                a aVar = this.a;
                WeakReference weakReference = a.c;
                aVar.getClass();
                String str = g78Var.c;
                int i2 = f78.$EnumSwitchMapping$0[g78Var.a.ordinal()];
                if (i2 == 1) {
                    try {
                        px8 px8Var = Result.Companion;
                        Context context = aVar.getContext();
                        context.getClass();
                        Result.m806constructorimpl(c94.u(context, str));
                        return;
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                        return;
                    }
                }
                if (i2 != 2) {
                    return;
                }
                try {
                    px8 px8Var3 = Result.Companion;
                    Context context2 = aVar.getContext();
                    context2.getClass();
                    ClipboardManager clipboardManager = null;
                    try {
                        Object systemService = context2.getSystemService("clipboard");
                        if (!(systemService instanceof ClipboardManager)) {
                            systemService = null;
                        }
                        clipboardManager = (ClipboardManager) systemService;
                    } catch (Throwable unused) {
                    }
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("", str));
                    }
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    js1.u(th2);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((g78) obj);
                return Unit.a;
            }
        });
        bVar2.b(h78Var.d, h78Var.e);
    }
}

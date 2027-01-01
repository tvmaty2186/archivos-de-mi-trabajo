package com.newleaf.app.android.victor.webReward;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.v57;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/EarnRewardWebView;", "Lcom/newleaf/app/android/victor/webReward/BaseRewardWebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "", "", "f", "Lkotlin/jvm/functions/Function1;", "getOnReceiveJsMsg", "()Lkotlin/jvm/functions/Function1;", "setOnReceiveJsMsg", "(Lkotlin/jvm/functions/Function1;)V", "onReceiveJsMsg", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EarnRewardWebView extends BaseRewardWebView {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function1 onReceiveJsMsg;
    public final LinkedHashSet g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarnRewardWebView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.g = new LinkedHashSet();
    }

    @Override // com.newleaf.app.android.victor.webReward.BaseRewardWebView
    public final void b(String str) {
        str.getClass();
        Function1 function1 = this.onReceiveJsMsg;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        LinkedHashSet<String> linkedHashSet = this.g;
        try {
            super.destroy();
        } finally {
            for (String str : linkedHashSet) {
                Lazy lazy = b.d;
                v57.p().r(str);
            }
            linkedHashSet.clear();
        }
    }

    @Nullable
    public final Function1<String, Unit> getOnReceiveJsMsg() {
        return this.onReceiveJsMsg;
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str) {
        String path;
        String absolutePath;
        str.getClass();
        Uri uri = Uri.parse(str);
        String str2 = null;
        if (!Intrinsics.b(uri.getScheme(), "file")) {
            uri = null;
        }
        if (uri != null && (path = uri.getPath()) != null) {
            if (StringsKt.V(path)) {
                path = null;
            }
            if (path != null && (absolutePath = new File(path).getAbsolutePath()) != null && this.g.add(absolutePath)) {
                str2 = absolutePath;
            }
        }
        if (str2 != null) {
            Lazy lazy = b.d;
            b bVarP = v57.p();
            bVarP.getClass();
            synchronized (bVarP.b) {
                try {
                    LinkedHashMap linkedHashMap = bVarP.b;
                    Integer num = (Integer) linkedHashMap.get(str2);
                    linkedHashMap.put(str2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        try {
            super.loadUrl(str);
        } catch (Throwable th2) {
            if (str2 != null) {
                this.g.remove(str2);
                Lazy lazy2 = b.d;
                v57.p().r(str2);
            }
            throw th2;
        }
    }

    public final void setOnReceiveJsMsg(@Nullable Function1<? super String, Unit> function1) {
        this.onReceiveJsMsg = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EarnRewardWebView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ EarnRewardWebView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }
}

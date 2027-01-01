package io.bidmachine.rendering.utils;

import android.graphics.Point;
import android.view.View;
import defpackage.a91;
import io.bidmachine.rendering.ad.view.AdView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class a {
    public static final View a(View view) {
        view.getClass();
        UiUtilsKt$a uiUtilsKt$a = new Function1() { // from class: io.bidmachine.rendering.utils.UiUtilsKt$a
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(View view2) {
                view2.getClass();
                return Boolean.valueOf(view2 instanceof AdView);
            }
        };
        view.getClass();
        uiUtilsKt$a.getClass();
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (((Boolean) uiUtilsKt$a.invoke(view2)).booleanValue()) {
                return view2;
            }
            parent = view2.getParent();
        }
        return null;
    }

    public static final a91 b(View view, Point point) {
        point.getClass();
        view.getClass();
        View viewA = a(view);
        if (viewA == null || viewA.getWidth() <= 0 || viewA.getHeight() <= 0) {
            return null;
        }
        int[] iArr = new int[2];
        viewA.getLocationOnScreen(iArr);
        return new a91(point.x - iArr[0], point.y - iArr[1], viewA.getWidth(), viewA.getHeight());
    }
}

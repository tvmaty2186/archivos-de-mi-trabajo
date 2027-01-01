package io.bidmachine.rendering.internal.view;

import android.content.Context;
import android.graphics.Color;
import android.widget.FrameLayout;
import defpackage.cd1;
import defpackage.ci2;
import defpackage.e1b;
import defpackage.ed3;
import defpackage.ef7;
import defpackage.eg0;
import defpackage.fd3;
import defpackage.gb6;
import defpackage.hl4;
import defpackage.i5c;
import defpackage.ib0;
import defpackage.jx;
import defpackage.mc;
import defpackage.md1;
import defpackage.od;
import defpackage.p53;
import defpackage.qk9;
import defpackage.r3c;
import defpackage.yc3;
import io.bidmachine.rendering.model.AdElementType;
import io.bidmachine.rendering.model.CacheType;
import io.bidmachine.rendering.model.EventTaskType;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.model.SideType;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class f extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public final io.bidmachine.util.c a;
    public final io.bidmachine.rendering.internal.controller.d b;
    public final d c;
    public r3c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, od odVar) {
        od odVar2;
        super(context);
        context.getClass();
        io.bidmachine.util.c cVar = new io.bidmachine.util.c("PlaceholderView");
        this.a = cVar;
        io.bidmachine.util.c cVar2 = new io.bidmachine.util.c("PlaceholderViewAdPhaseController");
        io.bidmachine.rendering.internal.state.a aVar = new io.bidmachine.rendering.internal.state.a(cVar2.toString(), io.bidmachine.rendering.internal.d.f3246i);
        if (odVar == null) {
            CacheType cacheType = i5c.a;
            io.bidmachine.rendering.model.a aVar2 = new io.bidmachine.rendering.model.a(-1);
            String str = "MRAID";
            mc mcVar = new mc(AdElementType.Mraid, str, new gb6(new hl4("<!DOCTYPE html><html><head><meta name=\"viewport\" content=\"width=device-width, initial-scale=1\"><style>.loader {position: absolute; top:50%; left:50%; border: 4px solid #00000000; border-radius: 50%; border-top: 4px solid #FFFFFF; width: 40px; height: 40px; -webkit-animation: spin 1s linear infinite; /* Safari */ animation: spin 1s linear infinite;}/* Safari */@-webkit-keyframes spin { 0% { -webkit-transform: rotate(0deg); } 100% { -webkit-transform: rotate(360deg); }}@keyframes spin { 0% { transform: rotate(0deg); } 100% { transform: rotate(360deg); }}</style></head><body><div class=\"loader\"></div></body></html>")), new p53(null, null, 131071), new jx(65535, null), 8088);
            ArrayList arrayList = aVar2.b;
            arrayList.add(mcVar);
            AdElementType adElementType = AdElementType.Image;
            SideType sideType = SideType.Right;
            qk9 qk9Var = new qk9(sideType, "system");
            SideType sideType2 = SideType.Top;
            String str2 = "CLOSE";
            mc mcVar2 = new mc(adElementType, str2, null, new p53(new qk9(sideType2, "system"), qk9Var, 124828), new jx(65273, Integer.valueOf(Color.parseColor("#FFFFFF"))), 8084);
            ArrayList arrayList2 = aVar2.c;
            arrayList2.add(mcVar2);
            gb6 gb6Var = null;
            String str3 = "COUNTDOWN";
            arrayList2.add(new mc(AdElementType.Countdown, str3, gb6Var, new p53(new qk9(sideType2, "system"), new qk9(sideType, "system"), 124828), new jx(65151, Integer.valueOf(Color.parseColor("#FFFFFF"))), 8092));
            aVar2.a(new yc3(EventType.OnImpression, "system", null, kotlin.collections.a.b(new ed3(kotlin.collections.a.b(new fd3(EventTaskType.Start, "COUNTDOWN", "3000", null, 24))))));
            aVar2.a(new yc3(EventType.OnClick, "CLOSE", null, kotlin.collections.a.b(new ed3(kotlin.collections.a.b(new fd3(EventTaskType.Skip, "system", "true", null, 24))))));
            aVar2.a(new yc3(EventType.OnComplete, "COUNTDOWN", null, kotlin.collections.a.b(new ed3(cd1.i(new fd3(EventTaskType.Show, "CLOSE", "true", null, 24), new fd3(EventTaskType.Hide, "COUNTDOWN", "true", null, 24))))));
            ib0 ib0Var = new ib0(1.0f, new md1(new eg0((Object) new ef7(-16777216), false)), null);
            aVar2.f3267h = ib0Var;
            odVar2 = new od(-1, ib0Var, arrayList, arrayList2, aVar2.d, aVar2.e, aVar2.f, aVar2.g);
        } else {
            odVar2 = odVar;
        }
        this.b = new io.bidmachine.rendering.internal.controller.d(context, odVar2, cVar, cVar2, aVar, new e1b(this, 5));
        d dVar = new d(context);
        this.c = dVar;
        addView(dVar, ci2.a());
        dVar.a();
    }

    @Nullable
    public final r3c getListener() {
        return this.d;
    }

    public final void setListener(@Nullable r3c r3cVar) {
        this.d = r3cVar;
    }
}

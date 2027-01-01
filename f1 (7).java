package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.de1;
import defpackage.hw6;
import defpackage.jx6;
import defpackage.v09;
import defpackage.xi7;
import java.io.IOException;
import kotlin.jvm.functions.Function2;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f1 implements Function2 {
    public static final f1 b = new f1(0);
    public static final f1 c = new f1(1);
    public static final f1 d = new f1(2);
    public static final f1 e = new f1(3);
    public static final f1 f = new f1(4);
    public static final f1 g = new f1(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f1 f1839h = new f1(6);
    public final /* synthetic */ int a;

    public /* synthetic */ f1(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        switch (this.a) {
            case 0:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) ((al1) obj);
                dVar.O(-1165352185);
                androidx.compose.runtime.internal.a aVarD = h1.d(0L, 0L, 0L, null, null, 0L, null, null, dVar, 1023);
                dVar.p(false);
                return aVarD;
            case 1:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) ((al1) obj);
                dVar2.O(1971947846);
                androidx.compose.runtime.internal.a aVarD2 = com.facebook.appevents.i.d(null, null, 0L, 0L, 0L, null, null, dVar2, 255);
                dVar2.p(false);
                return aVarD2;
            case 2:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) ((al1) obj);
                dVar3.O(489092871);
                androidx.compose.runtime.internal.a aVarC = com.moloco.sdk.internal.publisher.w.c(null, null, 0L, 0L, 0L, null, null, dVar3, 255);
                dVar3.p(false);
                return aVarC;
            case 3:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) ((al1) obj);
                dVar4.O(-462412988);
                dVar4.O(-926425258);
                v09 v09Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d;
                androidx.compose.runtime.internal.a aVarS = hw6.S(dVar4, 432764356, new a1(new xi7(4.0f, 4.0f, 4.0f, 4.0f), jx6.G(dVar4, R.string.com_moloco_sdk_xenoss_player_learn_more), ((de1) dVar4.j(androidx.compose.material.b.a)).b()));
                dVar4.p(false);
                dVar4.p(false);
                return aVarS;
            case 4:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar5 = (androidx.compose.runtime.d) ((al1) obj);
                dVar5.O(-185458362);
                androidx.compose.runtime.internal.a aVarE = h1.e(null, null, 0L, dVar5, 7);
                dVar5.p(false);
                return aVarE;
            case 5:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar6 = (androidx.compose.runtime.d) ((al1) obj);
                dVar6.O(1409102370);
                androidx.compose.runtime.internal.a aVarC2 = c0.c(null, null, dVar6, 3);
                dVar6.p(false);
                return aVarC2;
            default:
                ((Number) obj2).intValue();
                androidx.compose.runtime.d dVar7 = (androidx.compose.runtime.d) ((al1) obj);
                dVar7.O(-1364519647);
                dVar7.p(false);
                return null;
        }
    }
}

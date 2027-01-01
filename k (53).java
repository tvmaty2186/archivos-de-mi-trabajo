package com.moloco.sdk.internal.publisher.nativead.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.q;
import com.newleaf.app.android.victor.R;
import defpackage.gr3;
import defpackage.u44;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k implements u44 {
    public final /* synthetic */ int a;

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                Context context = (Context) obj;
                gr3 gr3Var = (gr3) obj2;
                gr3 gr3Var2 = (gr3) obj3;
                context.getClass();
                gr3Var.getClass();
                gr3Var2.getClass();
                return new n(context, gr3Var, gr3Var2, 1728);
            case 1:
                Context context2 = (Context) obj;
                gr3 gr3Var3 = (gr3) obj2;
                gr3 gr3Var4 = (gr3) obj3;
                context2.getClass();
                gr3Var3.getClass();
                gr3Var4.getClass();
                return new q(context2, gr3Var3, gr3Var4, Integer.valueOf(R.drawable.moloco_twotone_play_arrow_24), Integer.valueOf(R.drawable.moloco_twotone_pause_24), context2.getString(R.string.moloco_playback_control_icon_content_description), context2.getString(R.string.moloco_playback_control_parent_content_description));
            default:
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                str.getClass();
                str3.getClass();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setPackage("com.android.vending");
                String strConcat = "https://play.google.com/d?id=".concat(str);
                if (str2 != null) {
                    strConcat = strConcat + "&referrer=" + str2;
                }
                Uri uri = Uri.parse(strConcat);
                uri.getClass();
                intent.setData(uri);
                intent.putExtra("overlay", true);
                intent.putExtra("callerId", str3);
                return intent;
        }
    }
}

package com.facebook.internal;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.FacebookException;
import com.facebook.share.model.ShareContent;
import defpackage.ba;
import defpackage.dv9;
import defpackage.ha;
import defpackage.ki9;
import defpackage.z32;
import defpackage.zg0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {
    public static final Object f = new Object();
    public final Activity a;
    public final com.facebook.d b;
    public List c;
    public final int d;
    public com.facebook.v e;

    public l(com.facebook.d dVar, int i2) {
        this.b = dVar;
        this.a = null;
        this.d = i2;
        if (dVar.k() != null) {
            return;
        }
        zg0.p("Cannot use a fragment that is not attached to an activity");
        throw null;
    }

    public abstract a a();

    public final Activity b() {
        Activity activity = this.a;
        if (activity != null) {
            return activity;
        }
        com.facebook.d dVar = this.b;
        if (dVar != null) {
            return dVar.k();
        }
        return null;
    }

    public abstract List c();

    /* JADX WARN: Type inference failed for: r8v4, types: [T, ga] */
    public final void d(ShareContent shareContent) {
        a aVarA;
        if (this.c == null) {
            this.c = c();
        }
        List list = this.c;
        list.getClass();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                aVarA = null;
                break;
            }
            ki9 ki9Var = (ki9) it.next();
            if (ki9Var.a(shareContent, true)) {
                try {
                    aVarA = ki9Var.b(shareContent);
                    break;
                } catch (FacebookException e) {
                    a aVarA2 = a();
                    p0.i(aVarA2, e);
                    aVarA = aVarA2;
                }
            }
        }
        if (aVarA == null) {
            aVarA = a();
            p0.i(aVarA, new FacebookException("Unable to show the provided content via the web or the installed version of the Facebook app. Some dialogs are only supported starting API 14."));
        }
        if (b() instanceof ha) {
            ComponentCallbacks2 componentCallbacks2B = b();
            componentCallbacks2B.getClass();
            androidx.activity.result.a activityResultRegistry = ((ha) componentCallbacks2B).getActivityResultRegistry();
            activityResultRegistry.getClass();
            com.facebook.v vVar = this.e;
            Intent intentC = aVarA.c();
            if (intentC != null) {
                int iB = aVarA.b();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ?? C = activityResultRegistry.c(dv9.h("facebook-dialog-request-", iB), new ba(1), new z32(vVar, iB, ref$ObjectRef, 5));
                ref$ObjectRef.element = C;
                C.b(intentC);
                aVarA.d();
            }
            aVarA.d();
            return;
        }
        com.facebook.d dVar = this.b;
        if (dVar == null) {
            Activity activity = this.a;
            if (activity != null) {
                activity.startActivityForResult(aVarA.c(), aVarA.b());
                aVarA.d();
                return;
            }
            return;
        }
        Intent intentC2 = aVarA.c();
        int iB2 = aVarA.b();
        Fragment fragment = (Fragment) dVar.b;
        if (fragment != null) {
            fragment.startActivityForResult(intentC2, iB2);
        } else {
            android.app.Fragment fragment2 = (android.app.Fragment) dVar.c;
            if (fragment2 != null) {
                fragment2.startActivityForResult(intentC2, iB2);
            }
        }
        aVarA.d();
    }

    public l(Activity activity, int i2) {
        activity.getClass();
        this.a = activity;
        this.b = null;
        this.d = i2;
        this.e = null;
    }
}

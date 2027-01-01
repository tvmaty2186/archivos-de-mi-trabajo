package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.R;
import defpackage.cz1;
import defpackage.dz1;
import defpackage.m91;
import defpackage.oy1;
import defpackage.shb;
import defpackage.vy1;
import defpackage.xy1;
import defpackage.yy1;
import defpackage.yz0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class g1 {
    private final com.applovin.impl.sdk.l a;
    private vy1 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends cz1 {
        public a() {
        }

        @Override // defpackage.cz1
        public void onCustomTabsServiceConnected(ComponentName componentName, vy1 vy1Var) {
            g1.this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                g1.this.a.Q().a("CustomTabsManager", "Connection successful: " + componentName);
            }
            g1.this.b = vy1Var;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            g1.this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                g1.this.a.Q().a("CustomTabsManager", "Service disconnected: " + componentName);
            }
            g1.this.b = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b extends oy1 {
        private final WeakReference a;

        public b(com.applovin.impl.adview.a aVar) {
            this.a = new WeakReference(aVar);
        }

        @Override // defpackage.oy1
        public void onNavigationEvent(int i2, Bundle bundle) {
            com.applovin.impl.adview.a aVar = (com.applovin.impl.adview.a) this.a.get();
            if (aVar == null) {
                g1.this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    g1.this.a.Q().b("CustomTabsManager", "Unable to track navigation event (" + i2 + "). Controller is null.");
                }
                return;
            }
            com.applovin.impl.sdk.ad.b bVarG = aVar.g();
            if (bVarG == null) {
                g1.this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    g1.this.a.Q().b("CustomTabsManager", "Unable to track navigation event (" + i2 + "). No ad specified.");
                    return;
                }
                return;
            }
            switch (i2) {
                case 1:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsNavigationStarted(bVarG);
                    }
                    break;
                case 2:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsNavigationFinished(bVarG);
                    }
                    break;
                case 3:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsNavigationFailed(bVarG);
                    }
                    break;
                case 4:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsNavigationAborted(bVarG);
                    }
                    break;
                case 5:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsTabShown(bVarG);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_shown"), null);
                    x2.c(aVar.e(), bVarG, aVar.i());
                    break;
                case 6:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsTabHidden(bVarG);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_hidden"), null);
                    x2.a(aVar.e(), bVarG, aVar.i());
                    break;
                default:
                    g1.this.a.Q();
                    if (com.applovin.impl.sdk.p.a()) {
                        g1.this.a.Q().a("CustomTabsManager", "Unknown navigation event: " + i2);
                    }
                    break;
            }
        }

        @Override // defpackage.oy1
        public void onRelationshipValidationResult(int i2, Uri uri, boolean z, Bundle bundle) {
            g1.this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVarQ = g1.this.a.Q();
                StringBuilder sb = new StringBuilder("Validation ");
                yz0.l(i2, z ? "succeeded" : "failed", " for session-URL relation(", "), requestedOrigin(", sb);
                sb.append(uri);
                sb.append(")");
                pVarQ.a("CustomTabsManager", sb.toString());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class c extends oy1 {
        private final WeakReference a;

        public c(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.a = new WeakReference(appLovinNativeAdImpl);
        }

        @Override // defpackage.oy1
        public void onNavigationEvent(int i2, Bundle bundle) {
            AppLovinNativeAdImpl appLovinNativeAdImpl = (AppLovinNativeAdImpl) this.a.get();
            if (appLovinNativeAdImpl == null) {
                g1.this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    g1.this.a.Q().b("CustomTabsManager", "Unable to track navigation event (" + i2 + "). Native ad is null.");
                }
                return;
            }
            switch (i2) {
                case 1:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsNavigationStarted(appLovinNativeAdImpl);
                    }
                    break;
                case 2:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsNavigationFinished(appLovinNativeAdImpl);
                    }
                    break;
                case 3:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsNavigationFailed(appLovinNativeAdImpl);
                    }
                    break;
                case 4:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsNavigationAborted(appLovinNativeAdImpl);
                    }
                    break;
                case 5:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsTabShown(appLovinNativeAdImpl);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_shown"), null);
                    break;
                case 6:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsTabHidden(appLovinNativeAdImpl);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_hidden"), null);
                    break;
                default:
                    g1.this.a.Q();
                    if (com.applovin.impl.sdk.p.a()) {
                        g1.this.a.Q().a("CustomTabsManager", "Unknown navigation event: " + i2);
                    }
                    break;
            }
        }

        @Override // defpackage.oy1
        public void onRelationshipValidationResult(int i2, Uri uri, boolean z, Bundle bundle) {
            g1.this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVarQ = g1.this.a.Q();
                StringBuilder sb = new StringBuilder("Validation ");
                yz0.l(i2, z ? "succeeded" : "failed", " for session-URL relation(", "), requestedOrigin(", sb);
                sb.append(uri);
                sb.append(")");
                pVarQ.a("CustomTabsManager", sb.toString());
            }
        }
    }

    public g1(com.applovin.impl.sdk.l lVar) {
        this.a = lVar;
    }

    private yy1 a(h1 h1Var, Bundle bundle, dz1 dz1Var, Activity activity) {
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Creating Custom Tabs intent");
        }
        xy1 xy1Var = new xy1(dz1Var);
        boolean zBooleanValue = ((Boolean) this.a.a(c5.w7)).booleanValue();
        Intent intent = xy1Var.a;
        if (zBooleanValue) {
            xy1Var.c = ActivityOptions.makeCustomAnimation(activity, R.anim.applovin_slide_up_animation, R.anim.applovin_slide_down_animation);
            intent.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", ActivityOptions.makeCustomAnimation(activity, R.anim.applovin_slide_up_animation, R.anim.applovin_slide_down_animation).toBundle());
        }
        if (h1Var != null) {
            Integer numH = h1Var.h();
            if (numH != null) {
                int iIntValue = numH.intValue() | (-16777216);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", iIntValue);
                xy1Var.e = bundle2;
            }
            Integer numA = h1Var.a();
            if (numA != null) {
                int iIntValue2 = numA.intValue() | (-16777216);
                if (xy1Var.d == null) {
                    xy1Var.d = new SparseArray();
                }
                SparseArray sparseArray = xy1Var.d;
                Bundle bundle3 = new Bundle();
                bundle3.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", iIntValue2);
                sparseArray.put(2, bundle3);
            }
            Boolean boolI = h1Var.i();
            if (boolI != null) {
                intent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", boolI.booleanValue());
            }
            Boolean boolG = h1Var.g();
            if (boolG != null) {
                intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", boolG.booleanValue() ? 1 : 0);
            }
            Boolean boolC = h1Var.c();
            if (boolC != null) {
                xy1Var.g = boolC.booleanValue();
            }
            Integer numF = h1Var.f();
            if (numF != null) {
                xy1Var.b(numF.intValue());
            }
        }
        yy1 yy1VarA = xy1Var.a();
        Intent intent2 = yy1VarA.a;
        if (h1Var != null) {
            String strD = h1Var.d();
            if (strD != null) {
                intent2.putExtra("android.intent.extra.REFERRER", Uri.parse(strD));
            }
            if (!bundle.isEmpty()) {
                intent2.putExtra("com.android.browser.headers", bundle);
            }
        }
        return yy1VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(h1 h1Var, dz1 dz1Var) {
        vy1 vy1Var = this.b;
        vy1Var.getClass();
        try {
            vy1Var.a.warmup(0L);
        } catch (RemoteException unused) {
        }
        if (h1Var == null) {
            return;
        }
        Integer numE = h1Var.e();
        String strB = h1Var.b();
        if (numE == null || TextUtils.isEmpty(strB)) {
            return;
        }
        com.applovin.impl.sdk.l lVar = this.a;
        if (dz1Var == null) {
            lVar.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().b("CustomTabsManager", "Cannot validate session-URL relation because the session is null");
                return;
            }
            return;
        }
        lVar.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Validating session-URL relation: " + numE + " with digital asset link: " + strB);
        }
        int iIntValue = numE.intValue();
        Uri uri = Uri.parse(strB);
        if (iIntValue < 1 || iIntValue > 2) {
            return;
        }
        try {
            dz1Var.b.validateRelationship(dz1Var.c, iIntValue, uri, new Bundle());
        } catch (RemoteException unused2) {
        }
    }

    public void b(List list, dz1 dz1Var) {
        if (list.isEmpty()) {
            return;
        }
        if (dz1Var == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Custom Tabs session is null, cannot warmup urls");
                return;
            }
            return;
        }
        a("warmup urls", new shb(this, 18, list, dz1Var));
    }

    public void a() {
        if (((Boolean) this.a.a(c5.t7)).booleanValue() && this.b == null) {
            String strB = vy1.b(com.applovin.impl.sdk.l.p(), this.a.c(c5.u7), true);
            String strB2 = vy1.b(com.applovin.impl.sdk.l.p(), null, false);
            LinkedList linkedList = new LinkedList();
            if (((Boolean) this.a.a(c5.v7)).booleanValue()) {
                CollectionUtils.addUniqueObjectIfExists(strB2, linkedList);
                CollectionUtils.addUniqueObjectIfExists(strB, linkedList);
            } else {
                CollectionUtils.addUniqueObjectIfExists(strB, linkedList);
                CollectionUtils.addUniqueObjectIfExists(strB2, linkedList);
            }
            if (linkedList.isEmpty()) {
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().b("CustomTabsManager", "Unable to find a supported Custom Tabs package name");
                    return;
                }
                return;
            }
            a(linkedList);
        }
    }

    private void a(LinkedList linkedList) {
        boolean zA = false;
        try {
            zA = vy1.a(com.applovin.impl.sdk.l.p(), (String) linkedList.poll(), new a());
            if (!zA) {
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().b("CustomTabsManager", "Custom Tabs service not available");
                }
            }
            if (zA || linkedList.isEmpty()) {
                return;
            }
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Retrying with next package name...");
            }
            a(linkedList);
        } catch (Throwable th) {
            try {
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().a("CustomTabsManager", "Failed to bind to service", th);
                }
                if (zA) {
                    return;
                }
            } finally {
                if (!zA && !linkedList.isEmpty()) {
                    this.a.Q();
                    if (com.applovin.impl.sdk.p.a()) {
                        this.a.Q().a("CustomTabsManager", "Retrying with next package name...");
                    }
                    a(linkedList);
                }
            }
        }
    }

    public dz1 a(com.applovin.impl.adview.a aVar) {
        vy1 vy1Var = this.b;
        com.applovin.impl.sdk.l lVar = this.a;
        if (vy1Var == null) {
            lVar.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        lVar.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            dz1 dz1VarC = this.b.c(new b(aVar));
            a(dz1VarC, aVar.g());
            return dz1VarC;
        } catch (Exception e) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Failed to create Custom Tabs session", e);
            }
            return null;
        }
    }

    public dz1 a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        vy1 vy1Var = this.b;
        com.applovin.impl.sdk.l lVar = this.a;
        if (vy1Var == null) {
            lVar.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        lVar.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            dz1 dz1VarC = this.b.c(new c(appLovinNativeAdImpl));
            a(dz1VarC, appLovinNativeAdImpl);
            return dz1VarC;
        } catch (Exception e) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Failed to create Custom Tabs session", e);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List list, dz1 dz1Var) {
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Warming up URLs: " + list);
        }
        boolean zMayLaunchUrl = false;
        String str = (String) list.remove(0);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.customtabs.otherurls.URL", Uri.parse(str2));
            arrayList.add(bundle);
        }
        Uri uri = Uri.parse(str);
        dz1Var.getClass();
        try {
            zMayLaunchUrl = dz1Var.b.mayLaunchUrl(dz1Var.c, uri, new Bundle(), arrayList);
        } catch (RemoteException unused) {
        }
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Warmup for URLs ".concat(zMayLaunchUrl ? "succeeded" : "failed"));
        }
    }

    public void a(Uri uri, com.applovin.impl.adview.a aVar, Activity activity) {
        if (aVar.h() == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().b("CustomTabsManager", "Unable to launch URL in Custom Tabs. No Custom Tabs session found.");
            }
            a(uri, activity);
            return;
        }
        boolean zA = a("launch uri", new m91(this, aVar, activity, uri, 28));
        com.applovin.impl.sdk.l lVar = this.a;
        if (zA) {
            lVar.o0().pauseForClick();
            return;
        }
        lVar.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().b("CustomTabsManager", "Opening in Custom Tabs failed: " + uri);
        }
        a(uri, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.adview.a aVar, Activity activity, Uri uri) {
        a(aVar, activity).a(activity, uri);
    }

    public boolean a(Uri uri, AppLovinNativeAdImpl appLovinNativeAdImpl, Activity activity) {
        if (appLovinNativeAdImpl.getCustomTabsSession() == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().b("CustomTabsManager", "Unable to launch URL in Custom Tabs. No Custom Tabs session found.");
            }
            a(uri, activity);
            return false;
        }
        boolean zA = a("launch uri", new m91(this, appLovinNativeAdImpl, activity, uri, 27));
        com.applovin.impl.sdk.l lVar = this.a;
        if (zA) {
            lVar.o0().pauseForClick();
            return zA;
        }
        lVar.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().b("CustomTabsManager", "Opening in Custom Tabs failed: " + uri);
        }
        a(uri, activity);
        return zA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinNativeAdImpl appLovinNativeAdImpl, Activity activity, Uri uri) {
        a(appLovinNativeAdImpl, activity).a(activity, uri);
    }

    private void a(dz1 dz1Var, com.applovin.impl.sdk.ad.b bVar) {
        if (bVar == null || !bVar.isCustomTabsClientWarmupEnabled()) {
            return;
        }
        a(bVar.getCustomTabsSettings(), dz1Var);
    }

    private void a(dz1 dz1Var, AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (appLovinNativeAdImpl == null || !appLovinNativeAdImpl.isCustomTabsClientWarmupEnabled()) {
            return;
        }
        a(appLovinNativeAdImpl.getCustomTabsSettings(), dz1Var);
    }

    private void a(h1 h1Var, dz1 dz1Var) {
        a("client warmup", new shb(this, 17, h1Var, dz1Var));
    }

    private yy1 a(com.applovin.impl.adview.a aVar, Activity activity) {
        com.applovin.impl.sdk.ad.b bVarG = aVar.g();
        return a(bVarG != null ? bVarG.getCustomTabsSettings() : null, bVarG != null ? bVarG.getCustomTabsHeaders() : Bundle.EMPTY, aVar.h(), activity);
    }

    private yy1 a(AppLovinNativeAdImpl appLovinNativeAdImpl, Activity activity) {
        return a(appLovinNativeAdImpl.getCustomTabsSettings(), appLovinNativeAdImpl.getCustomTabsHeaders(), appLovinNativeAdImpl.getCustomTabsSession(), activity);
    }

    private void a(Uri uri, Activity activity) {
        if (((Boolean) this.a.a(c5.x7)).booleanValue()) {
            q7.a(uri, activity, this.a);
        }
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_failure"), CollectionUtils.map("url", uri));
    }

    private boolean a(String str, Runnable runnable) {
        try {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Running operation: " + str);
            }
            runnable.run();
            this.a.Q();
            if (!com.applovin.impl.sdk.p.a()) {
                return true;
            }
            this.a.Q().a("CustomTabsManager", "Finished operation: " + str);
            return true;
        } catch (Throwable th) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Failed to run operation: " + str, th);
            }
            this.a.E().a("CustomTabsManager", str, th);
            return false;
        }
    }
}

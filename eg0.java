package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.b;
import androidx.core.app.NotificationCompat;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.datatransport.Priority;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzkh;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import com.newleaf.app.android.victor.proxy.ProxyFinishersLinkedList;
import com.newleaf.app.android.victor.proxy.ProxyFinishersList;
import java.io.File;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class eg0 implements afb, gm3, PurchasesResponseListener, ae8, bi6, gu8, zzg {
    public boolean a;
    public Object b;

    public eg0(int i2) {
        switch (i2) {
            case 11:
                this.b = new Handler(Looper.getMainLooper(), new ih0(2));
                break;
            default:
                this.b = new HashMap();
                this.a = true;
                break;
        }
    }

    public static void e(Field field, AbstractCollection abstractCollection) throws IllegalAccessException, NoSuchFieldException {
        field.setAccessible(true);
        Field declaredField = Field.class.getDeclaredField("accessFlags");
        declaredField.setAccessible(true);
        declaredField.setInt(field, field.getModifiers() & (-17));
        field.set(null, abstractCollection);
    }

    public static eg0 i(Context context) {
        boolean z = false;
        Float fValueOf = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
                if (intExtra != -1 && (intExtra == 2 || intExtra == 5)) {
                    z = true;
                }
                int intExtra2 = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (intExtra2 != -1 && intExtra3 != -1) {
                    fValueOf = Float.valueOf(intExtra2 / intExtra3);
                }
            }
        } catch (IllegalStateException e) {
            Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
        }
        return new eg0(fValueOf, z);
    }

    public void B(zzkh zzkhVar) {
        if (this.a) {
            zzc.zzo("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((kc1) this.b).g(new u80(zzkhVar, Priority.DEFAULT, null), new gha(false));
        } catch (Throwable unused) {
            zzc.zzo("BillingLogger", "logging failed.");
        }
    }

    @Override // defpackage.bi6
    public boolean I(hh6 hh6Var) {
        ((dfa) this.b).b.onMenuOpened(108, hh6Var);
        return true;
    }

    @Override // defpackage.ae8
    public void a(c38 c38Var, int i2) {
        StringBuilder sb = (StringBuilder) this.b;
        if (this.a) {
            this.a = false;
        } else {
            sb.append(", ");
        }
        sb.append(i2);
    }

    @Override // defpackage.bi6
    public void b(hh6 hh6Var, boolean z) {
        b bVar;
        dfa dfaVar = (dfa) this.b;
        if (this.a) {
            return;
        }
        this.a = true;
        ActionMenuView actionMenuView = dfaVar.a.a.a;
        if (actionMenuView != null && (bVar = actionMenuView.t) != null) {
            bVar.h();
            q5 q5Var = bVar.u;
            if (q5Var != null && q5Var.b()) {
                q5Var.f4633i.dismiss();
            }
        }
        dfaVar.b.onPanelClosed(108, hh6Var);
        this.a = false;
    }

    @Override // defpackage.gm3
    public void c(File file) {
        ou0 ou0Var;
        aa1 aa1VarH;
        if (this.a && (aa1VarH = ou0.h((ou0Var = (ou0) this.b), file)) != null) {
            String str = aa1VarH.b;
            if (str != ".tmp") {
                gf8.n(str == ".cnt");
                return;
            }
            long jLastModified = file.lastModified();
            ((ib9) ou0Var.e).getClass();
            if (jLastModified > System.currentTimeMillis() - 1800000) {
                return;
            }
        }
        file.delete();
    }

    public void d() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
        Class<?> cls = Class.forName("android.app.QueuedWork");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            Field declaredField = cls.getDeclaredField("sPendingWorkFinishers");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            ConcurrentLinkedQueue concurrentLinkedQueue = obj instanceof ConcurrentLinkedQueue ? (ConcurrentLinkedQueue) obj : null;
            if (concurrentLinkedQueue != null) {
                e(declaredField, new ProxyFinishersLinkedList(concurrentLinkedQueue));
            }
        } else {
            Field declaredField2 = cls.getDeclaredField("sFinishers");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(null);
            LinkedList linkedList = obj2 instanceof LinkedList ? (LinkedList) obj2 : null;
            if (linkedList != null) {
                e(declaredField2, new ProxyFinishersList(linkedList));
            }
        }
        if (i2 < 26) {
            return;
        }
        new ou0(this).i();
    }

    public boolean f() {
        return this.a;
    }

    @Override // defpackage.gm3
    public void g(File file) {
        ou0 ou0Var = (ou0) this.b;
        if (!((File) ou0Var.b).equals(file) && !this.a) {
            file.delete();
        }
        if (this.a && file.equals((File) ou0Var.c)) {
            this.a = false;
        }
    }

    @Override // defpackage.gm3
    public void h(File file) {
        if (this.a || !file.equals((File) ((ou0) this.b).c)) {
            return;
        }
        this.a = true;
    }

    public Float j() {
        return (Float) this.b;
    }

    public int k() {
        Float f;
        if (!this.a || (f = (Float) this.b) == null) {
            return 1;
        }
        return ((double) f.floatValue()) < 0.99d ? 2 : 3;
    }

    public void l() {
        this.a = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0036  */
    public boolean m(CharSequence charSequence, int i2) {
        char c = 0;
        if (charSequence == null || i2 < 0 || charSequence.length() - i2 < 0) {
            gx8.c();
            return false;
        }
        if (((mf9) this.b) == null) {
            return f();
        }
        c = 2;
        for (int i3 = 0; i3 < i2 && c == 2; i3++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i3));
            eg0 eg0Var = n9a.a;
            if (directionality == 0) {
                c = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        c = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        c = 2;
                        continue;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return f();
        }
        return false;
    }

    public void n() {
        this.a = false;
    }

    public void o() {
        this.a = false;
    }

    @Override // defpackage.gu8
    public void onError(eb3 eb3Var) {
        eb3Var.getClass();
    }

    @Override // com.android.billingclient.api.PurchasesResponseListener
    public void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        jna jnaVar = (jna) this.b;
        billingResult.getClass();
        list.getClass();
        if (billingResult.getResponseCode() != 0) {
            zy5.a.f("cms_pay", "queryPurchasedInfo fail 666");
            b17 b17Var = new b17(billingResult.getResponseCode(), null, billingResult.getDebugMessage());
            if (jnaVar != null) {
                jnaVar.Q(b17Var);
                return;
            } else {
                opb.e().g("onSkuQueryFail", b17Var);
                return;
            }
        }
        zy5.a.f("cms_pay", "queryPurchasedInfo su 555 mPurchasesList:" + list.size());
        b17 b17Var2 = new b17(400, list.size() > 0 ? (Purchase) list.get(0) : null, "query purchased success");
        b17Var2.e = this.a ? "subs" : "inapp";
        if (jnaVar != null) {
            jnaVar.R(b17Var2, list);
        } else {
            opb.e().g("onSkuQuerySuccess", b17Var2);
        }
    }

    @Override // defpackage.qx8
    public void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        tyb tybVar = (tyb) this.b;
        if (tybVar.y.compareAndSet(false, this.a)) {
            tybVar.x.setImageBitmap(bitmap);
        }
    }

    public void p(byte b) {
        ((m10) this.b).z(String.valueOf(b));
    }

    public void q(char c) {
        m10 m10Var = (m10) this.b;
        m10Var.p(m10Var.b, 1);
        char[] cArr = (char[]) m10Var.c;
        int i2 = m10Var.b;
        m10Var.b = i2 + 1;
        cArr[i2] = c;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    @Override // defpackage.afb
    public ktb r(View view, ktb ktbVar, cw5 cw5Var) {
        boolean z;
        itb itbVar = ktbVar.a;
        wy4 wy4VarF = itbVar.f(7);
        wy4 wy4VarF2 = itbVar.f(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.b;
        int i2 = wy4VarF.b;
        int i3 = wy4VarF.c;
        int i4 = wy4VarF.a;
        bottomSheetBehavior.w = i2;
        boolean zY = f94.y(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z2 = bottomSheetBehavior.o;
        if (z2) {
            int iA = ktbVar.a();
            bottomSheetBehavior.v = iA;
            paddingBottom = iA + cw5Var.d;
        }
        if (bottomSheetBehavior.p) {
            paddingLeft = (zY ? cw5Var.c : cw5Var.a) + i4;
        }
        if (bottomSheetBehavior.q) {
            paddingRight = (zY ? cw5Var.a : cw5Var.c) + i3;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z3 = true;
        if (!bottomSheetBehavior.s || marginLayoutParams.leftMargin == i4) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i4;
            z = true;
        }
        if (bottomSheetBehavior.t && marginLayoutParams.rightMargin != i3) {
            marginLayoutParams.rightMargin = i3;
            z = true;
        }
        if (bottomSheetBehavior.u) {
            int i5 = marginLayoutParams.topMargin;
            int i6 = wy4VarF.b;
            if (i5 != i6) {
                marginLayoutParams.topMargin = i6;
            } else {
                z3 = z;
            }
        } else {
            z3 = z;
        }
        if (z3) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z4 = this.a;
        if (z4) {
            bottomSheetBehavior.m = wy4VarF2.d;
        }
        if (!z2 && !z4) {
            return ktbVar;
        }
        bottomSheetBehavior.V();
        return ktbVar;
    }

    public void s(int i2) {
        ((m10) this.b).z(String.valueOf(i2));
    }

    public void t(long j) {
        ((m10) this.b).z(String.valueOf(j));
    }

    public void u(String str) {
        str.getClass();
        ((m10) this.b).z(str);
    }

    public void v(short s) {
        ((m10) this.b).z(String.valueOf(s));
    }

    public void w(String str) {
        byte b;
        str.getClass();
        m10 m10Var = (m10) this.b;
        m10Var.p(m10Var.b, str.length() + 2);
        char[] cArr = (char[]) m10Var.c;
        int i2 = m10Var.b;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = ty9.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    m10Var.p(i5, 2);
                    char cCharAt = str.charAt(i6);
                    byte[] bArr2 = ty9.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i7 = i5 + 1;
                        ((char[]) m10Var.c)[i5] = cCharAt;
                        i5 = i7;
                    } else if (b == 1) {
                        String str2 = ty9.a[cCharAt];
                        str2.getClass();
                        m10Var.p(i5, str2.length());
                        str2.getChars(0, str2.length(), (char[]) m10Var.c, i5);
                        int length3 = str2.length() + i5;
                        m10Var.b = length3;
                        i5 = length3;
                    } else {
                        char[] cArr2 = (char[]) m10Var.c;
                        cArr2[i5] = '\\';
                        cArr2[i5 + 1] = (char) b;
                        i5 += 2;
                        m10Var.b = i5;
                    }
                }
                m10Var.p(i5, 1);
                ((char[]) m10Var.c)[i5] = '\"';
                m10Var.b = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        m10Var.b = i4 + 1;
    }

    public void x(String str, HashMap map) {
        if (this.a) {
            ((HashMap) this.b).put(str, map);
        } else {
            j2b.h("Underlying map has already been built");
        }
    }

    public synchronized void y(fw8 fw8Var, boolean z) {
        try {
            if (this.a || z) {
                ((Handler) this.b).obtainMessage(1, fw8Var).sendToTarget();
            } else {
                this.a = true;
                fw8Var.recycle();
                this.a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public Object zza() {
        return HsdpDeepLinkServiceFactory.lambda$createInternal$0((Context) this.b, this.a);
    }

    public void A() {
    }

    public void z() {
    }

    public /* synthetic */ eg0(Object obj, byte b) {
        this.b = obj;
    }

    public /* synthetic */ eg0(Object obj, boolean z) {
        this.a = z;
        this.b = obj;
    }

    public /* synthetic */ eg0(boolean z, Object obj) {
        this.a = z;
        this.b = obj;
    }

    public /* synthetic */ eg0(Object obj) {
        this.b = obj;
        this.a = true;
    }

    public eg0(mf9 mf9Var, boolean z) {
        this((Object) mf9Var, (byte) 0);
        this.a = z;
    }
}

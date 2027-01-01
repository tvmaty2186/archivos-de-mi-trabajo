package defpackage;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.q;
import com.facebook.react.bridge.UiThreadUtil;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.google.android.material.textfield.TextInputLayout;
import com.newleaf.app.android.victor.common.vote.v2.VotePreviousWinsRankingDialog;
import com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.player.newunlock.VipListViewStyle3;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import com.newleaf.app.android.victor.vip.v2.VipListViewV4;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.tapjoy.TJOfferwallDiscoverView;
import com.tiktok.appevents.DeeplinkCallbackWrapper;
import com.tiktok.appevents.TTAppEventLogger;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.services.ads.UnityAdsImplementation;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.VideoPlayerActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rz9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rz9(mgb mgbVar, VipListViewStyle3 vipListViewStyle3) {
        this.a = 25;
        this.b = mgbVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        Window window;
        int i2 = this.a;
        String str = null;
        ViewGroup.LayoutParams layoutParams = null;
        Map mapUnmodifiableMap = null;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                float[] fArr = StyledPlayerControlView.x0;
                ((StyledPlayerControlView) obj).n();
                return;
            case 1:
                ((SubscribeSuccessDialog) obj).u();
                return;
            case 2:
                i2a.a.getClass();
                db2.c.execute((yz7) obj);
                return;
            case 3:
                g3a g3aVar = (g3a) obj;
                if (d12.c.enableViewRecycling()) {
                    mab mabVar = g3aVar.g;
                    int i4 = g3aVar.o;
                    synchronized (mabVar) {
                        arrayList = new ArrayList(mabVar.a.values());
                    }
                    lp0 lp0Var = new lp0(arrayList, i4, 10);
                    if (UiThreadUtil.isOnUiThread()) {
                        lp0Var.invoke();
                    } else {
                        UiThreadUtil.runOnUiThread(new rz9(lp0Var, 23));
                    }
                }
                g3aVar.m = new gr9();
                for (Map.Entry entry : g3aVar.d.entrySet()) {
                    g3aVar.m.d(((Integer) entry.getKey()).intValue(), g3aVar);
                    g3a.g((f3a) entry.getValue());
                }
                g3aVar.d = null;
                g3aVar.f = null;
                g3aVar.f2825h = null;
                g3aVar.f2826i = null;
                g3aVar.c = null;
                g3aVar.e.clear();
                xi3.f("g3a", "Surface [" + g3aVar.o + "] was stopped on SurfaceMountingManager.");
                return;
            case 4:
                ((TJOfferwallDiscoverView) obj).a();
                return;
            case 5:
                TTAppEventLogger.lambda$fetchDeferredDeeplinkWithCompletion$9((DeeplinkCallbackWrapper) obj);
                return;
            case 6:
                int i5 = TestDialogActivity.O;
                ((xw5) obj).dismiss();
                return;
            case 7:
                ((TextInputLayout) obj).d.requestLayout();
                return;
            case 8:
                mwb mwbVar = (mwb) obj;
                WindowManager.LayoutParams layoutParams2 = mwbVar.d;
                if (mwbVar.b == null || layoutParams2 == null) {
                    zg0.p("WindowParams and view cannot be empty");
                    return;
                }
                if (mwbVar.e) {
                    mwbVar.a();
                }
                try {
                    mwbVar.c.addView(mwbVar.b, layoutParams2);
                    mwbVar.e = true;
                    if (mwbVar.f != 0) {
                        jea jeaVar = new jea(mwbVar);
                        long j = mwbVar.f;
                        if (j < 0) {
                            j = 0;
                        }
                        try {
                            mwb.f3677h.postAtTime(jeaVar, mwbVar, SystemClock.uptimeMillis() + j);
                        } catch (WindowManager.BadTokenException e) {
                            e = e;
                        } catch (IllegalStateException e2) {
                            e = e2;
                        }
                    }
                    kea keaVar = mwbVar.g;
                    if (keaVar != null) {
                        keaVar.b.getApplication().registerActivityLifecycleCallbacks(keaVar);
                        return;
                    }
                    return;
                } catch (WindowManager.BadTokenException | IllegalStateException | NullPointerException e3) {
                    e = e3;
                }
                e.printStackTrace();
                return;
            case 9:
                ((Toast) obj).show();
                return;
            case 10:
                ((po9) obj).h();
                return;
            case 11:
                yea yeaVar = (yea) obj;
                if (st1.a.contains(yea.class)) {
                    return;
                }
                try {
                    yeaVar.a();
                    return;
                } catch (Throwable th) {
                    st1.a(yea.class, th);
                    return;
                }
            case 12:
                UnityAdsImplementation.lambda$load$2((InternalLoadListener) obj);
                return;
            case 13:
                ImageView imageView = (ImageView) obj;
                Drawable drawable = imageView.getDrawable();
                if (drawable == null) {
                    return;
                }
                float width = imageView.getWidth();
                float height = imageView.getHeight();
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = drawable.getIntrinsicHeight();
                if (width <= 0.0f || height <= 0.0f || intrinsicWidth <= 0.0f || intrinsicHeight <= 0.0f) {
                    return;
                }
                float f = height / intrinsicHeight;
                Matrix matrix = new Matrix();
                matrix.setScale(width / intrinsicWidth, f);
                imageView.setImageMatrix(matrix);
                return;
            case 14:
                em3 em3Var = (em3) obj;
                synchronized (((AtomicMarkableReference) em3Var.g)) {
                    try {
                        if (((AtomicMarkableReference) em3Var.g).isMarked()) {
                            str = (String) ((AtomicMarkableReference) em3Var.g).getReference();
                            ((AtomicMarkableReference) em3Var.g).set(str, false);
                            i3 = 1;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (i3 != 0) {
                    ((rj6) em3Var.b).i((String) em3Var.a, str);
                    return;
                }
                return;
            case 15:
                uo3 uo3Var = (uo3) obj;
                ((AtomicReference) uo3Var.c).set(null);
                synchronized (uo3Var) {
                    if (((AtomicMarkableReference) uo3Var.b).isMarked()) {
                        pm5 pm5Var = (pm5) ((AtomicMarkableReference) uo3Var.b).getReference();
                        synchronized (pm5Var) {
                            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(pm5Var.a));
                        }
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) uo3Var.b;
                        atomicMarkableReference.set((pm5) atomicMarkableReference.getReference(), false);
                    }
                }
                if (mapUnmodifiableMap != null) {
                    em3 em3Var2 = (em3) uo3Var.d;
                    ((rj6) em3Var2.b).h((String) em3Var2.a, mapUnmodifiableMap, uo3Var.a);
                    return;
                }
                return;
            case 16:
                pza pzaVar = (pza) obj;
                VastView vastView = pzaVar.g;
                if (vastView != null) {
                    vastView.t();
                }
                pzaVar.g = null;
                return;
            case 17:
                c5b c5bVar = (c5b) obj;
                z85 z85Var = c5bVar.c;
                if (z85Var.d.isLayoutRequested() || z85Var.v.isLayoutRequested() || z85Var.u.isLayoutRequested() || z85Var.r.isLayoutRequested()) {
                    c5bVar.c();
                    return;
                } else {
                    z85Var.d.removeOnLayoutChangeListener(c5bVar.f410h);
                    c5bVar.b();
                    return;
                }
            case 18:
                ((k5b) obj).V();
                return;
            case 19:
                ((h5b) obj).invoke();
                return;
            case 20:
                VideoPlayerActivity videoPlayerActivity = (VideoPlayerActivity) obj;
                MediaView mediaView = VideoPlayerActivity.e;
                try {
                    videoPlayerActivity.getWindow().clearFlags(128);
                    return;
                } catch (Exception e4) {
                    az5.i(e4);
                    return;
                }
            case 21:
                ((nc9) obj).invoke();
                return;
            case 22:
                ((nc9) obj).invoke();
                return;
            case 23:
                ((lp0) obj).invoke();
                return;
            case 24:
                ybb ybbVar = (ybb) obj;
                if (st1.a.contains(ybb.class)) {
                    return;
                }
                try {
                    WeakReference weakReference = ybbVar.a;
                    View viewP = rv.P((Activity) weakReference.get());
                    Activity activity = (Activity) weakReference.get();
                    if (viewP != null && activity != null) {
                        ArrayList arrayListA = e2a.a(viewP);
                        int size = arrayListA.size();
                        while (i3 < size) {
                            Object obj2 = arrayListA.get(i3);
                            i3++;
                            View view = (View) obj2;
                            if (!ib9.p(view)) {
                                String strD = e2a.d(view);
                                if (strD.length() > 0 && strD.length() <= 300) {
                                    HashSet hashSet = acb.e;
                                    String localClassName = activity.getLocalClassName();
                                    localClassName.getClass();
                                    u57.h(view, viewP, localClassName);
                                }
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                } catch (Throwable th3) {
                    st1.a(ybb.class, th3);
                    return;
                }
            case 25:
                mgb mgbVar = (mgb) obj;
                int i6 = VipListViewStyle3.c;
                View view2 = ((bc5) mgbVar.getDataBinding()).B;
                ViewGroup.LayoutParams layoutParams3 = ((bc5) mgbVar.getDataBinding()).B.getLayoutParams();
                layoutParams3.height = ((bc5) mgbVar.getDataBinding()).s.getHeight();
                view2.setLayoutParams(layoutParams3);
                mgbVar.d = true;
                View view3 = ((bc5) mgbVar.getDataBinding()).B;
                view3.getClass();
                int width2 = ((bc5) mgbVar.getDataBinding()).s.getWidth();
                view3.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "translationX", 0.0f, (goa.e(236.0f) + width2) * 2);
                objectAnimatorOfFloat.setDuration(3000L);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat.setRepeatCount(2);
                objectAnimatorOfFloat.start();
                mgbVar.c = objectAnimatorOfFloat;
                return;
            case 26:
                VipListViewV2.e((VipListViewV2) obj);
                return;
            case 27:
                VipListViewV4.g((VipListViewV4) obj);
                return;
            case 28:
                int i7 = VipMainActivityV2.W;
                VipListViewV4 vipListViewV4 = ((ta) ((VipMainActivityV2) obj).C()).x;
                q adapter = vipListViewV4.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemRangeChanged(0, vipListViewV4.a.size());
                }
                vipListViewV4.requestLayout();
                return;
            default:
                VotePreviousWinsRankingDialog votePreviousWinsRankingDialog = (VotePreviousWinsRankingDialog) obj;
                int iH = z69.h();
                FragmentActivity activity2 = votePreviousWinsRankingDialog.getActivity();
                if (activity2 != null) {
                    u8b.n(activity2);
                }
                int i8 = (int) (iH * 0.8f);
                Dialog dialog = votePreviousWinsRankingDialog.getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setLayout(window.getAttributes().width, i8);
                }
                ConstraintLayout constraintLayout = ((dn2) votePreviousWinsRankingDialog.o()).q;
                ViewGroup.LayoutParams layoutParams4 = ((dn2) votePreviousWinsRankingDialog.o()).q.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.height = i8;
                    layoutParams = layoutParams4;
                }
                constraintLayout.setLayoutParams(layoutParams);
                return;
        }
    }

    public /* synthetic */ rz9(yz7 yz7Var, int i2) {
        this.a = 2;
        this.b = yz7Var;
    }

    public /* synthetic */ rz9(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}

package defpackage;

import android.app.job.JobParameters;
import android.content.Intent;
import android.os.Parcelable;
import android.text.Spannable;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.strictmode.Violation;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.crazymaple.eventtracking.EventTrackingClient;
import com.crazymaple.eventtracking.TrackingCallback;
import com.crazymaple.eventtracking.UploadResult;
import com.crazymaple.eventtracking.internal.EventChannelRuntime;
import com.crazymaple.eventtracking.internal.db.EventQueueStore;
import com.crazymaple.eventtracking.internal.db.QueuedEvent;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.database.ForyouCacheEntity;
import com.newleaf.app.android.victor.database.ForyouCacheRepository;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.login.email.v2.EmailLoginActivityV2;
import com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity;
import com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity;
import com.newleaf.app.android.victor.player.exitRecommend.ExitPlayRetainDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmDialog;
import com.newleaf.app.android.victor.view.ExpandTextView;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.vungle.ads.internal.persistence.FilePreferences;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ld2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ld2(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:229:0x05df  */
    /* JADX WARN: Code duplicated, block: B:237:0x05fe A[Catch: all -> 0x0602, TryCatch #2 {all -> 0x0602, blocks: (B:235:0x05f6, B:237:0x05fe, B:240:0x0604), top: B:343:0x05f6 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0604 A[Catch: all -> 0x0602, TRY_LEAVE, TryCatch #2 {all -> 0x0602, blocks: (B:235:0x05f6, B:237:0x05fe, B:240:0x0604), top: B:343:0x05f6 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0613 A[LOOP:2: B:162:0x040e->B:244:0x0613, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:343:0x05f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0612 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x05ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x05e7 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:244:0x0613, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws DispatchException {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = this.a;
        long j3 = C.TIME_UNSET;
        boolean z3 = true;
        switch (i2) {
            case 0:
                vj2 vj2Var = (vj2) this.b;
                DeleteAccountConfirmDialog deleteAccountConfirmDialog = (DeleteAccountConfirmDialog) this.c;
                MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = vj2Var.r;
                maxDialogHeightNestedScrollView.getClass();
                maxDialogHeightNestedScrollView.z(0.8f, 0);
                vj2Var.r.requestLayout();
                View view = vj2Var.d;
                view.getClass();
                if (!view.isLaidOut() || view.isLayoutRequested()) {
                    view.addOnLayoutChangeListener(new qh(deleteAccountConfirmDialog, 7));
                    return;
                } else {
                    deleteAccountConfirmDialog.u();
                    return;
                }
            case 1:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) this.b;
                Set set = (Set) this.c;
                if (!discoverContentFragment.isAdded() || discoverContentFragment.getView() == null) {
                    return;
                }
                ObservableArrayList observableArrayList = ((c) discoverContentFragment.l()).f2035i;
                int size = observableArrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        return;
                    }
                    T t = observableArrayList.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        cd1.n();
                        throw null;
                    }
                    zq2 zq2Var = t instanceof zq2 ? (zq2) t : null;
                    if (zq2Var != null) {
                        ArrayList arrayListE = zq2Var.e();
                        if (!arrayListE.isEmpty()) {
                            int size2 = arrayListE.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj = arrayListE.get(i6);
                                i6++;
                                set.getClass();
                                if (CollectionsKt.H(set, ((SeriesCombineInfo) obj).getId())) {
                                    q adapter = ((xz3) discoverContentFragment.k()).s.getAdapter();
                                    if (adapter == null) {
                                        break;
                                    }
                                    adapter.notifyItemChanged(i3, new sr7(set));
                                    break;
                                }
                            }
                        }
                    }
                    i3 = i5;
                }
                break;
            case 2:
                Parcelable parcelable = (Parcelable) this.b;
                RecyclerView recyclerView = (RecyclerView) this.c;
                try {
                    if (parcelable != null) {
                        v layoutManager = recyclerView.getLayoutManager();
                        if (layoutManager != null) {
                            layoutManager.onRestoreInstanceState(parcelable);
                        }
                    } else {
                        recyclerView.scrollToPosition(0);
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    rv.B("DiscoverTrendRankViewHolderV2 setRankListData post error=" + e);
                    return;
                }
            case 3:
                yu2 yu2Var = (yu2) this.b;
                RecyclerView recyclerView2 = (RecyclerView) this.c;
                if (yu2Var.j.contains(recyclerView2)) {
                    q adapter2 = recyclerView2.getAdapter();
                    ho2 ho2Var = adapter2 instanceof ho2 ? (ho2) adapter2 : null;
                    if (ho2Var == null) {
                        return;
                    }
                    int childCount = recyclerView2.getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        int childAdapterPosition = recyclerView2.getChildAdapterPosition(recyclerView2.getChildAt(i7));
                        Object objR = CollectionsKt.R(childAdapterPosition, ho2Var.getItems());
                        HallBookBean hallBookBean = objR instanceof HallBookBean ? (HallBookBean) objR : null;
                        if (hallBookBean != null) {
                            yu2Var.g(recyclerView2, childAdapterPosition, yu2.c(hallBookBean));
                        }
                    }
                    return;
                }
                return;
            case 4:
                iw2 iw2Var = (iw2) this.b;
                if (((ArrayDeque) iw2Var.d).offer((Runnable) this.c)) {
                    iw2Var.a();
                    return;
                } else {
                    j2b.h("cannot enqueue any more runnables");
                    return;
                }
            case 5:
                r7 r7Var = (r7) this.b;
                EmailLoginActivityV2 emailLoginActivityV2 = (EmailLoginActivityV2) this.c;
                int i8 = EmailLoginActivityV2.F;
                AppCompatEditText appCompatEditText = r7Var.s;
                appCompatEditText.requestFocus();
                Object systemService = emailLoginActivityV2.getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(appCompatEditText, 1);
                    return;
                }
                return;
            case 6:
                t7 t7Var = (t7) this.b;
                EmailPasswordSettingActivity emailPasswordSettingActivity = (EmailPasswordSettingActivity) this.c;
                int i9 = EmailPasswordSettingActivity.F;
                AppCompatEditText appCompatEditText2 = t7Var.u;
                appCompatEditText2.requestFocus();
                Object systemService2 = emailPasswordSettingActivity.getSystemService("input_method");
                InputMethodManager inputMethodManager2 = systemService2 instanceof InputMethodManager ? (InputMethodManager) systemService2 : null;
                if (inputMethodManager2 != null) {
                    inputMethodManager2.showSoftInput(appCompatEditText2, 1);
                    return;
                }
                return;
            case 7:
                w7 w7Var = (w7) this.b;
                EnterEmailActivity enterEmailActivity = (EnterEmailActivity) this.c;
                int i10 = EnterEmailActivity.F;
                AppCompatEditText appCompatEditText3 = w7Var.r;
                appCompatEditText3.requestFocus();
                Object systemService3 = enterEmailActivity.getSystemService("input_method");
                InputMethodManager inputMethodManager3 = systemService3 instanceof InputMethodManager ? (InputMethodManager) systemService3 : null;
                if (inputMethodManager3 != null) {
                    inputMethodManager3.showSoftInput(appCompatEditText3, 1);
                    return;
                }
                return;
            case 8:
                EventChannelRuntime eventChannelRuntime = (EventChannelRuntime) this.b;
                TrackingCallback trackingCallback = (TrackingCallback) this.c;
                trackingCallback.getClass();
                List listB = a.b(trackingCallback);
                while (true) {
                    List<TrackingCallback> list = listB;
                    eventChannelRuntime.a("开始批量上传", null);
                    int i11 = eventChannelRuntime.d;
                    EventQueueStore eventQueueStore = eventChannelRuntime.store;
                    ReentrantReadWriteLock.WriteLock writeLock = eventChannelRuntime.f762h.writeLock();
                    try {
                        eventChannelRuntime.f763i.await();
                        Throwable th = (Throwable) eventChannelRuntime.j.invoke();
                        try {
                            if (th != null) {
                                throw th;
                            }
                            writeLock.lock();
                            try {
                                int i12 = eventChannelRuntime.e;
                                int i13 = 0;
                                while (true) {
                                    if (i13 < i12) {
                                        List<QueuedEvent> listNextNormal = eventQueueStore.nextNormal(i11);
                                        if (!listNextNormal.isEmpty()) {
                                            eventChannelRuntime.a("读取上传批次：事件数量=" + listNextNormal.size(), null);
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj2 : listNextNormal) {
                                                try {
                                                    if (!eventChannelRuntime.m.isValidObject(((QueuedEvent) obj2).getPayloadJson())) {
                                                        arrayList.add(obj2);
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                                                int size3 = arrayList.size();
                                                int i14 = 0;
                                                while (i14 < size3) {
                                                    Object obj3 = arrayList.get(i14);
                                                    i14++;
                                                    arrayList2.add(Long.valueOf(((QueuedEvent) obj3).getId()));
                                                }
                                                eventQueueStore.deleteByIds(arrayList2);
                                                eventChannelRuntime.a("删除 " + arrayList.size() + " 条无效 JSON 事件", null);
                                            }
                                            HashSet hashSet = new HashSet();
                                            int size4 = arrayList.size();
                                            int i15 = 0;
                                            while (i15 < size4) {
                                                Object obj4 = arrayList.get(i15);
                                                i15++;
                                                hashSet.add(Long.valueOf(((QueuedEvent) obj4).getId()));
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            for (Object obj5 : listNextNormal) {
                                                if (!hashSet.contains(Long.valueOf(((QueuedEvent) obj5).getId()))) {
                                                    arrayList3.add(obj5);
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                ArrayList arrayList4 = new ArrayList(dd1.o(arrayList3, 10));
                                                int size5 = arrayList3.size();
                                                int i16 = 0;
                                                while (i16 < size5) {
                                                    Object obj6 = arrayList3.get(i16);
                                                    i16++;
                                                    arrayList4.add(((QueuedEvent) obj6).toUploadEvent());
                                                }
                                                UploadResult uploadResultB = eventChannelRuntime.b(arrayList4);
                                                if (uploadResultB.getIsSuccessful()) {
                                                    ArrayList arrayList5 = new ArrayList(dd1.o(arrayList3, 10));
                                                    int size6 = arrayList3.size();
                                                    int i17 = 0;
                                                    while (i17 < size6) {
                                                        Object obj7 = arrayList3.get(i17);
                                                        i17++;
                                                        arrayList5.add(Long.valueOf(((QueuedEvent) obj7).getId()));
                                                    }
                                                    eventQueueStore.deleteByIds(arrayList5);
                                                } else {
                                                    ArrayList arrayList6 = new ArrayList(dd1.o(arrayList3, 10));
                                                    int size7 = arrayList3.size();
                                                    int i18 = 0;
                                                    while (i18 < size7) {
                                                        Object obj8 = arrayList3.get(i18);
                                                        i18++;
                                                        arrayList6.add(Long.valueOf(((QueuedEvent) obj8).getId()));
                                                    }
                                                    eventQueueStore.incrementRetries(arrayList6);
                                                    String str = uploadResultB.getCom.google.android.gms.fido.u2f.api.common.ErrorResponseData.JSON_ERROR_MESSAGE java.lang.String();
                                                    if (str == null) {
                                                        str = "Event upload failed";
                                                    }
                                                    th = new IllegalStateException(str, uploadResultB.getCause());
                                                    writeLock.unlock();
                                                    for (TrackingCallback trackingCallback2 : list) {
                                                        if (th == null) {
                                                            eventChannelRuntime.p.invoke(trackingCallback2);
                                                        } else {
                                                            eventChannelRuntime.q.invoke(trackingCallback2, th);
                                                        }
                                                    }
                                                    synchronized (eventChannelRuntime.s) {
                                                        try {
                                                            if (eventChannelRuntime.u.isEmpty()) {
                                                                eventChannelRuntime.t = false;
                                                                listB = null;
                                                            } else {
                                                                listB = CollectionsKt.q0(eventChannelRuntime.u);
                                                                eventChannelRuntime.u.clear();
                                                            }
                                                        } catch (Throwable th3) {
                                                            throw th3;
                                                        }
                                                    }
                                                    if (listB == null) {
                                                        return;
                                                    }
                                                    eventChannelRuntime.a("执行合并后的批量补跑，请求数量=" + listB.size(), null);
                                                    z3 = true;
                                                }
                                            }
                                            if (listNextNormal.size() >= i11) {
                                                i13++;
                                                z3 = true;
                                            }
                                        }
                                    }
                                    eventChannelRuntime.a("批量上传结束", null);
                                    writeLock.unlock();
                                    th = null;
                                    while (r2.hasNext()) {
                                        if (th == null) {
                                            eventChannelRuntime.p.invoke(trackingCallback2);
                                        } else {
                                            eventChannelRuntime.q.invoke(trackingCallback2, th);
                                        }
                                    }
                                    synchronized (eventChannelRuntime.s) {
                                        if (eventChannelRuntime.u.isEmpty()) {
                                            eventChannelRuntime.t = false;
                                            listB = null;
                                        } else {
                                            listB = CollectionsKt.q0(eventChannelRuntime.u);
                                            eventChannelRuntime.u.clear();
                                        }
                                        if (listB == null) {
                                            return;
                                        }
                                        eventChannelRuntime.a("执行合并后的批量补跑，请求数量=" + listB.size(), null);
                                        z3 = true;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                z3 = true;
                            }
                            eventChannelRuntime.a("批量上传失败", th);
                            if (z3) {
                                writeLock.unlock();
                            }
                            while (r2.hasNext()) {
                                if (th == null) {
                                    eventChannelRuntime.p.invoke(trackingCallback2);
                                } else {
                                    eventChannelRuntime.q.invoke(trackingCallback2, th);
                                }
                            }
                            synchronized (eventChannelRuntime.s) {
                                if (eventChannelRuntime.u.isEmpty()) {
                                    eventChannelRuntime.t = false;
                                    listB = null;
                                } else {
                                    listB = CollectionsKt.q0(eventChannelRuntime.u);
                                    eventChannelRuntime.u.clear();
                                }
                                if (listB == null) {
                                    return;
                                }
                                eventChannelRuntime.a("执行合并后的批量补跑，请求数量=" + listB.size(), null);
                                z3 = true;
                            }
                        } catch (Throwable th5) {
                            if (z3) {
                                writeLock.unlock();
                            }
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        z3 = false;
                    }
                }
                break;
            case 9:
                EventTrackingClient eventTrackingClient = (EventTrackingClient) this.b;
                TrackingCallback trackingCallback3 = (TrackingCallback) this.c;
                EventTrackingClient.Companion companion = EventTrackingClient.INSTANCE;
                trackingCallback3.getClass();
                try {
                    eventTrackingClient.f.await();
                    Throwable illegalStateException = eventTrackingClient.l;
                    if (illegalStateException == null) {
                        illegalStateException = new IllegalStateException("Performance event tracking is not configured");
                    }
                    eventTrackingClient.f(trackingCallback3, illegalStateException);
                    return;
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    eventTrackingClient.f(trackingCallback3, e2);
                    return;
                }
            case 10:
                po5 po5Var = (po5) this.b;
                ExitPlayRetainDialog exitPlayRetainDialog = (ExitPlayRetainDialog) this.c;
                AppCompatTextView appCompatTextView = po5Var.x;
                MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView2 = po5Var.u;
                float fG = goa.g(16.0f) + appCompatTextView.getHeight();
                int height = po5Var.w.getHeight();
                Number numberValueOf = height > 0 ? Integer.valueOf(height) : null;
                if (numberValueOf == null) {
                    numberValueOf = Float.valueOf(goa.g(22.0f));
                }
                int iE = goa.e(21.0f) + po5Var.q.getHeight() + goa.e(16.0f) + po5Var.r.getHeight() + goa.e(16.0f) + numberValueOf.intValue() + goa.e(12.0f);
                FragmentActivity activity = exitPlayRetainDialog.getActivity();
                if (activity == null || !u8b.n(activity)) {
                    maxDialogHeightNestedScrollView2.z(0.8f, (int) (iE + fG));
                } else {
                    maxDialogHeightNestedScrollView2.z(0.85f, (int) (iE + fG));
                }
                maxDialogHeightNestedScrollView2.requestLayout();
                return;
            case 11:
                qo5 qo5Var = (qo5) this.b;
                ExitRecommendDialog exitRecommendDialog = (ExitRecommendDialog) this.c;
                AppCompatTextView appCompatTextView2 = qo5Var.y;
                MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView3 = qo5Var.u;
                float fG2 = goa.g(10.0f) + goa.g(16.0f) + appCompatTextView2.getHeight();
                float fG3 = goa.g(21.0f) + goa.g(24.0f) + qo5Var.q.getHeight();
                FragmentActivity activity2 = exitRecommendDialog.getActivity();
                if (activity2 == null || u8b.n(activity2)) {
                    maxDialogHeightNestedScrollView3.z(0.8f, (int) (fG2 + fG3));
                } else {
                    maxDialogHeightNestedScrollView3.z(0.8f, (int) (fG2 + fG3));
                }
                maxDialogHeightNestedScrollView3.requestLayout();
                return;
            case 12:
                ro5 ro5Var = (ro5) this.b;
                ExitRecommendV3Dialog exitRecommendV3Dialog = (ExitRecommendV3Dialog) this.c;
                AppCompatTextView appCompatTextView3 = ro5Var.y;
                MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView4 = ro5Var.t;
                float fG4 = goa.g(10.0f) + goa.g(16.0f) + appCompatTextView3.getHeight();
                float fG5 = goa.g(21.0f) + goa.g(24.0f) + ro5Var.q.getHeight();
                FragmentActivity activity3 = exitRecommendV3Dialog.getActivity();
                if (activity3 == null || u8b.n(activity3)) {
                    maxDialogHeightNestedScrollView4.z(0.8f, (int) (fG4 + fG5));
                } else {
                    maxDialogHeightNestedScrollView4.z(0.8f, (int) (fG4 + fG5));
                }
                maxDialogHeightNestedScrollView4.requestLayout();
                return;
            case 13:
                rf3 rf3Var = (rf3) this.b;
                eu6 eu6Var = (eu6) this.c;
                int i19 = rf3Var.I - eu6Var.b;
                rf3Var.I = i19;
                if (eu6Var.d) {
                    rf3Var.J = eu6Var.f;
                    rf3Var.K = true;
                }
                if (i19 == 0) {
                    lda ldaVar = ((xt7) eu6Var.e).a;
                    if (!rf3Var.h0.a.p() && ldaVar.p()) {
                        rf3Var.i0 = -1;
                        rf3Var.j0 = 0L;
                    }
                    if (!ldaVar.p()) {
                        List listAsList = Arrays.asList(((g18) ldaVar).f2821h);
                        bxb.m(listAsList.size() == rf3Var.p.size());
                        for (int i20 = 0; i20 < listAsList.size(); i20++) {
                            ((pf3) rf3Var.p.get(i20)).b = (lda) listAsList.get(i20);
                        }
                    }
                    if (rf3Var.K) {
                        if (((xt7) eu6Var.e).b.equals(rf3Var.h0.b) && ((xt7) eu6Var.e).d == rf3Var.h0.s) {
                            z3 = false;
                        }
                        if (z3) {
                            if (ldaVar.p() || ((xt7) eu6Var.e).b.b()) {
                                j3 = ((xt7) eu6Var.e).d;
                            } else {
                                xt7 xt7Var = (xt7) eu6Var.e;
                                xe6 xe6Var = xt7Var.b;
                                long j4 = xt7Var.d;
                                Object obj9 = xe6Var.a;
                                gda gdaVar = rf3Var.o;
                                ldaVar.g(obj9, gdaVar);
                                j3 = j4 + gdaVar.e;
                            }
                        }
                        j = j3;
                        z = z3;
                    } else {
                        j = -9223372036854775807L;
                        z = false;
                    }
                    rf3Var.K = false;
                    rf3Var.Q((xt7) eu6Var.e, 1, z, rf3Var.J, j, -1, false);
                    return;
                }
                return;
            case 14:
                sf3 sf3Var = (sf3) this.b;
                yf3 yf3Var = (yf3) this.c;
                int i21 = sf3Var.H - yf3Var.c;
                sf3Var.H = i21;
                if (yf3Var.d) {
                    sf3Var.I = yf3Var.e;
                    sf3Var.J = true;
                }
                if (yf3Var.f) {
                    sf3Var.K = yf3Var.g;
                }
                if (i21 == 0) {
                    kda kdaVar = yf3Var.b.a;
                    if (!sf3Var.j0.a.p() && kdaVar.p()) {
                        sf3Var.k0 = -1;
                        sf3Var.l0 = 0L;
                    }
                    if (!kdaVar.p()) {
                        List listAsList2 = Arrays.asList(((h18) kdaVar).f2904h);
                        jna.h(listAsList2.size() == sf3Var.o.size());
                        for (int i22 = 0; i22 < listAsList2.size(); i22++) {
                            ((qf3) sf3Var.o.get(i22)).b = (kda) listAsList2.get(i22);
                        }
                    }
                    if (sf3Var.J) {
                        if (yf3Var.b.b.equals(sf3Var.j0.b) && yf3Var.b.d == sf3Var.j0.r) {
                            z3 = false;
                        }
                        if (z3) {
                            if (kdaVar.p() || yf3Var.b.b.a()) {
                                j3 = yf3Var.b.d;
                            } else {
                                yt7 yt7Var = yf3Var.b;
                                ye6 ye6Var = yt7Var.b;
                                long j5 = yt7Var.d;
                                Object obj10 = ye6Var.a;
                                hda hdaVar = sf3Var.n;
                                kdaVar.g(obj10, hdaVar);
                                j3 = j5 + hdaVar.e;
                            }
                        }
                        j2 = j3;
                        z2 = z3;
                    } else {
                        j2 = -9223372036854775807L;
                        z2 = false;
                    }
                    sf3Var.J = false;
                    sf3Var.W(yf3Var.b, 1, sf3Var.K, false, z2, sf3Var.I, j2, -1, false);
                    return;
                }
                return;
            case 15:
                ExpandTextView.h((ExpandTextView) this.b, (String) this.c);
                return;
            case 16:
                ExpandTextView.i((ExpandTextView) this.b, (Spannable) this.c);
                return;
            case 17:
                ExpandTextView2.i((ExpandTextView2) this.b, (String) this.c);
                return;
            case 18:
                ExpandTextView2.h((ExpandTextView2) this.b, (Spannable) this.c);
                return;
            case 19:
                ((kk3) this.b).a((Intent) this.c);
                return;
            case 20:
                FilePreferences.a((File) this.b, (HashMap) this.c);
                return;
            case 21:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(firebaseMessaging.a());
                    return;
                } catch (Exception e3) {
                    taskCompletionSource.setException(e3);
                    return;
                }
            case 22:
                ForyouCacheRepository.insert$lambda$0((ForyouCacheRepository) this.b, (ForyouCacheEntity) this.c);
                return;
            case 23:
                String str2 = (String) this.b;
                Violation violation = (Violation) this.c;
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in ".concat(str2), violation);
                throw violation;
            case 24:
                ((zz0) this.b).H((yg4) this.c, Unit.a);
                return;
            case 25:
                ((l82) ((sj4) ((nk4) this.b).c.b).b.d.get(((rj4) this.c).m)).c(true);
                return;
            case 26:
                hs4 hs4Var = (hs4) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource2.setResult(hs4Var.d());
                    return;
                } catch (Exception e4) {
                    taskCompletionSource2.setException(e4);
                    return;
                }
            case 27:
                InteractNewRechargeDialog interactNewRechargeDialog = (InteractNewRechargeDialog) this.b;
                MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) this.c;
                maxHeightRecyclerView.getClass();
                interactNewRechargeDialog.L(maxHeightRecyclerView);
                return;
            case 28:
                InteractPlayerOptionsView.r((InteractPlayerOptionsView) this.b, (uo4) this.c);
                return;
            default:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.b;
                JobParameters jobParameters = (JobParameters) this.c;
                int i23 = JobInfoSchedulerService.a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
        }
    }
}

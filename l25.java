package defpackage;

import android.content.Intent;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.room.RoomDatabase;
import androidx.room.b;
import com.crazymaple.apm.runtime.internal.a;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.discover.dialog.NegativeFeedBackDialog;
import com.newleaf.app.android.victor.hall.foryou.view.PreferenceSavedTipView;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.d;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.paylib.dialog.PaymentProtectionDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerAudioDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerControlViewLand;
import com.newleaf.app.android.victor.player.dialog.PlayerQualityDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedRateDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSubtitleDialog;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatChildView;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatView;
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.profile.myprops.history.PropsHistoryActivity;
import com.newleaf.app.android.victor.profile.myprops.props.MyPropsFragment;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.ExpandTextView;
import com.newleaf.app.android.victor.view.ExpandTextView2;
import io.bidmachine.iab.mraid.MraidActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l25 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l25(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a aVar;
        String str;
        int i2 = this.a;
        int i3 = 2;
        String str2 = "discover";
        boolean z = true;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i4 = InteractPlayerOptionsView.D;
                ((InteractPlayerOptionsView) obj).z();
                return Unit.a;
            case 1:
                RoomDatabase roomDatabase = ((b) obj).a;
                if (roomDatabase.inCompatibilityMode() && !roomDatabase.isOpenInternal$room_runtime()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                Function0 function0 = ((uka) obj).o;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            case 3:
                MainFragment mainFragment = (MainFragment) obj;
                h46 h46Var = (h46) CollectionsKt.R(mainFragment.f1991h, mainFragment.g);
                TabType tabType = h46Var != null ? h46Var.a : null;
                int i5 = tabType == null ? -1 : i46.$EnumSwitchMapping$0[tabType.ordinal()];
                if (i5 != 1) {
                    if (i5 == 2) {
                        str2 = "for_you";
                    } else if (i5 == 3) {
                        str2 = "library_main";
                    } else if (i5 == 4) {
                        str2 = "earn_rewards";
                    } else if (i5 == 5) {
                        str2 = "profile_main";
                    }
                }
                u57.l("main_scene", str2, "close", null, null, null, null, 0, 248);
                return Unit.a;
            case 4:
                SparseArray sparseArray = MraidActivity.e;
                return "Exception during showing MraidInterstitial in MraidActivity: " + ((Exception) obj);
            case 5:
                int i6 = MyListEditView.z;
                ((MyListEditView) obj).s();
                return Unit.a;
            case 6:
                ((com.newleaf.app.android.victor.profile.myprops.props.a) ((MyPropsFragment) obj).l()).j(true);
                return Unit.a;
            case 7:
                MyPropsManageActivity myPropsManageActivity = (MyPropsManageActivity) obj;
                int i7 = MyPropsManageActivity.E;
                Intent intent = new Intent(myPropsManageActivity, (Class<?>) PropsHistoryActivity.class);
                intent.putExtra("_pre_page_name", "props_management");
                myPropsManageActivity.startActivity(intent);
                lt8.a.L0("props_history_entrance_click", "props_management", myPropsManageActivity.D);
                return Unit.a;
            case 8:
                return ((os) obj).b;
            case 9:
                ((NegativeFeedBackDialog) obj).dismissAllowingStateLoss();
                return Unit.a;
            case 10:
                t17 t17Var = (t17) obj;
                boolean z2 = t17Var.e;
                t17Var.e = !z2;
                d dVar = t17Var.b;
                if (z2) {
                    ej ejVar = dVar.q;
                    if (ejVar != null) {
                        ejVar.k().setMute(true);
                    }
                } else {
                    ej ejVar2 = dVar.q;
                    if (ejVar2 != null) {
                        ejVar2.k().setMute(false);
                    }
                }
                t17Var.getAdapter().notifyItemRangeChanged(0, dVar.k.size(), "SoundSwitch");
                g gVar = g.a;
                boolean z3 = t17Var.e;
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var.g(xxa.a.A() + "#foryou_new_book_play_sound_switch", z3);
                return Unit.a;
            case 11:
                NovelActivity novelActivity = (NovelActivity) obj;
                int i8 = NovelActivity.E;
                c cVar = (c) novelActivity.D();
                String str3 = ((c) novelActivity.D()).g;
                String strT = ((c) novelActivity.D()).T();
                if (strT.length() == 0) {
                    strT = ((c) novelActivity.D()).f808h;
                }
                cVar.d0(str3, strT);
                return Unit.a;
            case 12:
                ExpandTextView2 expandTextView2 = ((ub5) obj).v;
                mg3 clickableSpan = expandTextView2.getClickableSpan();
                if (clickableSpan != null) {
                    expandTextView2.getClass();
                    clickableSpan.b.invoke();
                }
                return Unit.a;
            case 13:
                c cVar2 = (c) obj;
                cVar2.w0 = false;
                mr6 mr6VarV = cVar2.v();
                Boolean bool = Boolean.TRUE;
                mr6VarV.setValue(bool);
                cVar2.r().setValue(bool);
                return Unit.a;
            case 14:
                return w34.i("kotlin.Unit", pz9.u, new SerialDescriptor[0], new ks6((zq1) obj, 16));
            case 15:
                zb7 zb7Var = (zb7) obj;
                if (fi4.g == zb7Var && (aVar = zb7Var.a) != null) {
                    aVar.b();
                }
                return Unit.a;
            case 16:
                androidx.room.coroutines.d dVar2 = (androidx.room.coroutines.d) obj;
                return dVar2.a.open(dVar2.b);
            case 17:
                ((PaymentProtectionDialog) obj).dismissAllowingStateLoss();
                return Unit.a;
            case 18:
                int i9 = PlayStatisticsFloatContainer.I;
                ((PlayStatisticsFloatContainer) obj).r();
                return Unit.a;
            case 19:
                PlayStatisticsFloatView playStatisticsFloatView = (PlayStatisticsFloatView) obj;
                PlayStatisticsFloatChildView playStatisticsFloatChildView = playStatisticsFloatView.A;
                z = (playStatisticsFloatChildView != null ? playStatisticsFloatChildView.getShape() : null) == PlayStatisticsFloatChildView.Shape.CIRCLE;
                ViewGroup.LayoutParams layoutParams = playStatisticsFloatView.getLayoutParams();
                ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = z ? goa.e(6.0f) : 0;
                    playStatisticsFloatView.setLayoutParams(layoutParams2);
                    if (!z) {
                        playStatisticsFloatView.setTranslationX(0.0f);
                    }
                }
                return Unit.a;
            case 20:
                ((PlayerAudioDialog) obj).dismiss();
                return Unit.a;
            case 21:
                PlayerControlViewLand playerControlViewLand = (PlayerControlViewLand) obj;
                if (!playerControlViewLand.b) {
                    tp4.D(playerControlViewLand, false, false, 4);
                }
                return Unit.a;
            case 22:
                PlayerQualityDialog playerQualityDialog = (PlayerQualityDialog) obj;
                playerQualityDialog.dismiss();
                r55 r55Var = playerQualityDialog.f2189h;
                if (r55Var != null) {
                    r55Var.invoke();
                }
                return Unit.a;
            case 23:
                PlayerSpeedRateDialog playerSpeedRateDialog = (PlayerSpeedRateDialog) obj;
                playerSpeedRateDialog.dismiss();
                Function0 function1 = playerSpeedRateDialog.f2193h;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.a;
            case 24:
                PlayerSubtitleDialog playerSubtitleDialog = (PlayerSubtitleDialog) obj;
                playerSubtitleDialog.dismiss();
                ev7 ev7Var = playerSubtitleDialog.f2195h;
                if (ev7Var != null) {
                    ev7Var.invoke();
                }
                return Unit.a;
            case 25:
                ExpandTextView expandTextView = ((qc5) obj).w;
                lg3 clickableSpan2 = expandTextView.getClickableSpan();
                if (clickableSpan2 != null) {
                    expandTextView.getClass();
                    clickableSpan2.c.invoke();
                }
                return Unit.a;
            case 26:
                qv7 qv7Var = ((y08) obj).f;
                if (qv7Var != null) {
                    qv7Var.invoke();
                }
                return Unit.a;
            case 27:
                final u18 u18Var = (u18) obj;
                return new tb3() { // from class: t18
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
                    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
                    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
                    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
                    /* JADX WARN: Code duplicated, block: B:39:0x007d A[ORIG_RETURN, RETURN] */
                    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
                    /* JADX WARN: Code duplicated, block: B:48:0x007f A[EDGE_INSN: B:48:0x007f->B:41:0x007f BREAK  A[LOOP:0: B:35:0x006d->B:50:?], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:49:0x007d A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:35:0x006d->B:50:?, LOOP_END, SYNTHETIC] */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // defpackage.tb3
                    public final boolean a(int i10, String str4) {
                        mh5 mh5Var;
                        Object obj2;
                        Iterator it;
                        str4.getClass();
                        u18 u18Var2 = u18Var;
                        String str5 = u18Var2.f4250i;
                        if (str5 == null) {
                            Intrinsics.h("_eventName");
                            throw null;
                        }
                        if (str4.equals(str5)) {
                            switch (str4.hashCode()) {
                                case -1304584214:
                                    if (str4.equals("topPointerDown")) {
                                        mh5Var = u18Var2.l;
                                        if (mh5Var != null) {
                                            Intrinsics.h("eventState");
                                            throw null;
                                        }
                                        obj2 = mh5Var.f.get(Integer.valueOf(mh5Var.b));
                                        if (obj2 != null) {
                                            j2b.h("Required value was null.");
                                            return false;
                                        }
                                        it = ((List) obj2).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                break;
                                            }
                                            if (((cga) it.next()).a == i10) {
                                                return true;
                                            }
                                        }
                                    } else if (u18Var2.c == i10) {
                                        return true;
                                    }
                                case -1304316135:
                                    if (str4.equals("topPointerMove")) {
                                        mh5Var = u18Var2.l;
                                        if (mh5Var != null) {
                                            Intrinsics.h("eventState");
                                            throw null;
                                        }
                                        obj2 = mh5Var.f.get(Integer.valueOf(mh5Var.b));
                                        if (obj2 != null) {
                                            j2b.h("Required value was null.");
                                            return false;
                                        }
                                        it = ((List) obj2).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                break;
                                                break;
                                            }
                                            if (((cga) it.next()).a == i10) {
                                                return true;
                                            }
                                        }
                                    } else if (u18Var2.c == i10) {
                                        return true;
                                    }
                                case -1304250340:
                                    if (str4.equals("topPointerOver")) {
                                        mh5Var = u18Var2.l;
                                        if (mh5Var != null) {
                                            Intrinsics.h("eventState");
                                            throw null;
                                        }
                                        obj2 = mh5Var.f.get(Integer.valueOf(mh5Var.b));
                                        if (obj2 != null) {
                                            j2b.h("Required value was null.");
                                            return false;
                                        }
                                        it = ((List) obj2).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                break;
                                                break;
                                            }
                                            if (((cga) it.next()).a == i10) {
                                                return true;
                                            }
                                        }
                                    } else if (u18Var2.c == i10) {
                                        return true;
                                    }
                                case -1065042973:
                                    if (str4.equals("topPointerUp")) {
                                        mh5Var = u18Var2.l;
                                        if (mh5Var != null) {
                                            Intrinsics.h("eventState");
                                            throw null;
                                        }
                                        obj2 = mh5Var.f.get(Integer.valueOf(mh5Var.b));
                                        if (obj2 != null) {
                                            j2b.h("Required value was null.");
                                            return false;
                                        }
                                        it = ((List) obj2).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                break;
                                                break;
                                            }
                                            if (((cga) it.next()).a == i10) {
                                                return true;
                                            }
                                        }
                                    } else if (u18Var2.c == i10) {
                                        return true;
                                    }
                                case 383186882:
                                    if (str4.equals("topPointerCancel")) {
                                        mh5Var = u18Var2.l;
                                        if (mh5Var != null) {
                                            Intrinsics.h("eventState");
                                            throw null;
                                        }
                                        obj2 = mh5Var.f.get(Integer.valueOf(mh5Var.b));
                                        if (obj2 != null) {
                                            j2b.h("Required value was null.");
                                            return false;
                                        }
                                        it = ((List) obj2).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                break;
                                                break;
                                            }
                                            if (((cga) it.next()).a == i10) {
                                                return true;
                                            }
                                        }
                                    } else if (u18Var2.c == i10) {
                                        return true;
                                    }
                                case 1343400710:
                                    if (str4.equals("topPointerOut")) {
                                        mh5Var = u18Var2.l;
                                        if (mh5Var != null) {
                                            Intrinsics.h("eventState");
                                            throw null;
                                        }
                                        obj2 = mh5Var.f.get(Integer.valueOf(mh5Var.b));
                                        if (obj2 != null) {
                                            j2b.h("Required value was null.");
                                            return false;
                                        }
                                        it = ((List) obj2).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                break;
                                                break;
                                            }
                                            if (((cga) it.next()).a == i10) {
                                                return true;
                                            }
                                        }
                                    } else if (u18Var2.c == i10) {
                                        return true;
                                    }
                                default:
                                    if (u18Var2.c == i10) {
                                        return true;
                                    }
                                    break;
                            }
                        }
                        return false;
                    }
                };
            case 28:
                r28 r28Var = (r28) obj;
                yb9 yb9VarI = w34.i("kotlinx.serialization.Polymorphic", p28.r, new SerialDescriptor[0], new rz7(r28Var, i3));
                KClass kClass = r28Var.a;
                kClass.getClass();
                return new tq1(yb9VarI, kClass);
            default:
                PreferenceSavedTipView preferenceSavedTipView = (PreferenceSavedTipView) obj;
                Function0 function2 = preferenceSavedTipView.t;
                if (function2 != null && (str = (String) function2.invoke()) != null) {
                    str2 = str;
                }
                com.newleaf.app.android.victor.profile.preference.a.e("setting_click", str2, null, null, 12);
                e46 e46Var = preferenceSavedTipView.u;
                if (e46Var != null) {
                    e46Var.invoke();
                }
                return Unit.a;
        }
    }
}

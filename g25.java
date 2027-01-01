package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractOptionInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.PopupData;
import com.newleaf.app.android.victor.interackPlayer.bean.VibEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.VibInfo;
import com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractPlayerOptionsViewModel;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class g25 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractPlayerOptionsFragment b;

    public /* synthetic */ g25(InteractPlayerOptionsFragment interactPlayerOptionsFragment, int i2) {
        this.a = i2;
        this.b = interactPlayerOptionsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String duration;
        InteractClipEntity interactClipEntity;
        ArrayList arrayList;
        VibEntity vib;
        List<VibInfo> list;
        List list2;
        PlayInfo clipPlayInfo;
        String fps;
        int i2 = this.a;
        InteractPlayerOptionsFragment interactPlayerOptionsFragment = this.b;
        int i3 = 0;
        int i4 = 1;
        switch (i2) {
            case 0:
                n25 n25Var = (n25) obj;
                n25Var.getClass();
                String str = n25Var.a;
                boolean z = n25Var.f;
                i4 = (z || n25Var.b <= 0) ? 0 : 1;
                LinkedHashMap linkedHashMapN = v10.n("_action", "click_option", "_scene_name", "chap_play_scene");
                linkedHashMapN.put("_page_name", "player");
                linkedHashMapN.put("_pre_page_name", interactPlayerOptionsFragment.v().Z);
                InteractEntity interactEntity = interactPlayerOptionsFragment.v().s;
                if (interactEntity != null) {
                    linkedHashMapN.put("_story_id", interactEntity.getBook_id());
                    linkedHashMapN.put("_chap_id", interactEntity.getChapter_id());
                    linkedHashMapN.put("_chap_order_id", Integer.valueOf(interactEntity.getSerial_number()));
                    linkedHashMapN.put("t_book_id", interactEntity.getT_book_id());
                }
                InteractClipEntity interactClipEntity2 = interactPlayerOptionsFragment.v().t;
                if (interactClipEntity2 != null) {
                    linkedHashMapN.put("clip_id", interactClipEntity2.getClip_id());
                    ArrayList arrayList2 = new ArrayList();
                    List<InteractOptionInfo> options = interactClipEntity2.getOptions();
                    if (options != null) {
                        Iterator<T> it = options.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            int i5 = i3 + 1;
                            if (i3 < 0) {
                                cd1.n();
                                throw null;
                            }
                            InteractOptionInfo interactOptionInfo = (InteractOptionInfo) next;
                            String target = interactOptionInfo.getTarget();
                            int clip_num = interactOptionInfo.getClip_num();
                            int source_clip_num = interactOptionInfo.getSource_clip_num();
                            StringBuilder sb = new StringBuilder();
                            sb.append(i5);
                            sb.append(SubSlotAdStatusManager.SPLIT_S);
                            sb.append(target);
                            sb.append(SubSlotAdStatusManager.SPLIT_S);
                            sb.append(clip_num);
                            String strJ = jl5.j(sb, SubSlotAdStatusManager.SPLIT_S, source_clip_num);
                            if (Intrinsics.b(interactOptionInfo.getTarget(), str)) {
                                linkedHashMapN.put("option_click", strJ);
                            }
                            arrayList2.add(strJ);
                            i3 = i5;
                        }
                    }
                    linkedHashMapN.put("option_show", CollectionsKt.U(arrayList2, ",", null, null, null, 62));
                }
                linkedHashMapN.put("is_pay", Integer.valueOf(i4));
                linkedHashMapN.put("duration", Long.valueOf((SystemClock.elapsedRealtime() - ((Number) interactPlayerOptionsFragment.p.getSecond()).longValue()) / 1000));
                lt8.a.I("m_custom_event", "option_clip_page_click", linkedHashMapN);
                InteractOptionInfo interactOptionInfo2 = n25Var.e;
                if (z) {
                    interactPlayerOptionsFragment.w(interactOptionInfo2);
                } else {
                    ((InteractPlayerOptionsViewModel) interactPlayerOptionsFragment.l()).f2098i = interactOptionInfo2;
                    interactPlayerOptionsFragment.z(interactOptionInfo2);
                }
                return Unit.a;
            case 1:
                UIStatus uIStatus = (UIStatus) obj;
                int i6 = uIStatus != null ? j25.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                Lazy lazy = interactPlayerOptionsFragment.f2081h;
                if (i6 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                }
                return Unit.a;
            case 2:
                Long l = (Long) obj;
                InteractClipEntity interactClipEntity3 = interactPlayerOptionsFragment.v().t;
                interactPlayerOptionsFragment.o = (interactClipEntity3 == null || (clipPlayInfo = interactClipEntity3.getClipPlayInfo()) == null || (fps = clipPlayInfo.getFps()) == null) ? 24 : Integer.parseInt(fps);
                l.getClass();
                long jLongValue = l.longValue();
                InteractClipEntity interactClipEntity4 = interactPlayerOptionsFragment.v().t;
                List<PopupData> popup = interactClipEntity4 != null ? interactClipEntity4.getPopup() : null;
                if (popup != null) {
                    Iterator<T> it2 = popup.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            if (!interactPlayerOptionsFragment.n) {
                                break;
                            }
                            interactPlayerOptionsFragment.n = false;
                            AppCompatTextView appCompatTextView = ((g04) interactPlayerOptionsFragment.k()).t;
                            appCompatTextView.getClass();
                            u8b.i(appCompatTextView, 250L);
                            break;
                        }
                        PopupData popupData = (PopupData) it2.next();
                        String content = popupData.getContent();
                        if (content != null && content.length() != 0 && jLongValue > x05.a(popupData.getFrame_start(), interactPlayerOptionsFragment.o) && jLongValue < x05.a(popupData.getFrame_end(), interactPlayerOptionsFragment.o)) {
                            String content2 = popupData.getContent();
                            if (!interactPlayerOptionsFragment.n) {
                                interactPlayerOptionsFragment.n = true;
                                ((g04) interactPlayerOptionsFragment.k()).t.setText(content2);
                                AppCompatTextView appCompatTextView2 = ((g04) interactPlayerOptionsFragment.k()).t;
                                appCompatTextView2.getClass();
                                u8b.v(appCompatTextView2, 250L);
                                break;
                            }
                            break;
                        }
                    }
                } else if (interactPlayerOptionsFragment.n) {
                    interactPlayerOptionsFragment.n = false;
                    AppCompatTextView appCompatTextView3 = ((g04) interactPlayerOptionsFragment.k()).t;
                    appCompatTextView3.getClass();
                    u8b.i(appCompatTextView3, 250L);
                }
                long jLongValue2 = l.longValue();
                InteractClipEntity interactClipEntity5 = interactPlayerOptionsFragment.v().t;
                if (interactClipEntity5 != null && (vib = interactClipEntity5.getVib()) != null && (list = vib.getList()) != null) {
                    Pair pair = interactPlayerOptionsFragment.f2082i;
                    String strI = do3.i(interactClipEntity5.getChapter_id(), interactClipEntity5.getClip_id());
                    if (pair == null || !strI.equals(pair.getFirst())) {
                        List listI0 = CollectionsKt.i0(list, new se7(20));
                        interactPlayerOptionsFragment.f2082i = new Pair(strI, listI0);
                        list2 = listI0;
                    } else {
                        list2 = (List) pair.getSecond();
                    }
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            interactPlayerOptionsFragment.j = null;
                            break;
                        }
                        VibInfo vibInfo = (VibInfo) it3.next();
                        if (jLongValue2 >= x05.a(vibInfo.getFrame_start(), interactPlayerOptionsFragment.o)) {
                            if (!Intrinsics.b(interactPlayerOptionsFragment.j, vibInfo)) {
                                interactPlayerOptionsFragment.j = vibInfo;
                                i2b.a();
                                break;
                            }
                            break;
                        }
                    }
                }
                InteractClipEntity interactClipEntity6 = interactPlayerOptionsFragment.v().t;
                long jA = x05.a(interactClipEntity6 != null ? interactClipEntity6.getOption_open_frame() : 0, interactPlayerOptionsFragment.o);
                InteractClipEntity interactClipEntity7 = interactPlayerOptionsFragment.v().t;
                int option_open_duration = interactClipEntity7 != null ? interactClipEntity7.getOption_open_duration() : 0;
                long jA2 = option_open_duration <= 0 ? 0L : x05.a(option_open_duration, interactPlayerOptionsFragment.o) + jA;
                InteractClipEntity interactClipEntity8 = interactPlayerOptionsFragment.v().t;
                if (interactClipEntity8 == null || !x05.b(interactClipEntity8) || l.longValue() < jA || (jA2 != 0 && l.longValue() > jA2)) {
                    InteractPlayerOptionsView interactPlayerOptionsView = interactPlayerOptionsFragment.k;
                    if (interactPlayerOptionsView != null) {
                        interactPlayerOptionsView.A();
                    }
                    long jLongValue3 = l.longValue();
                    InteractClipEntity interactClipEntity9 = interactPlayerOptionsFragment.v().t;
                    if (interactClipEntity9 != null) {
                        if (interactClipEntity9.getIs_option_next() == 1) {
                            PlayInfo clipPlayInfo2 = interactClipEntity9.getClipPlayInfo();
                            long j = ((long) (((clipPlayInfo2 == null || (duration = clipPlayInfo2.getDuration()) == null) ? 0.0d : Double.parseDouble(duration)) * 1000.0d)) - jLongValue3;
                            if (1 > j || j >= 3501) {
                                interactPlayerOptionsFragment.x();
                            } else if (!interactPlayerOptionsFragment.m) {
                                interactPlayerOptionsFragment.m = true;
                                ((g04) interactPlayerOptionsFragment.k()).r.setFrame(0);
                                ((g04) interactPlayerOptionsFragment.k()).q.setPadding(ji1.x() ? z69.a(12.0f) : 0, 0, ji1.x() ? 0 : z69.a(12.0f), 0);
                                int i7 = 2;
                                if (ji1.x()) {
                                    LinearLayout linearLayout = ((g04) interactPlayerOptionsFragment.k()).q;
                                    linearLayout.getClass();
                                    f25 f25Var = new f25(interactPlayerOptionsFragment, i4);
                                    linearLayout.setVisibility(0);
                                    r34.h(linearLayout, new float[]{linearLayout.getWidth(), 0.0f}, new jx1(f25Var, 29));
                                } else {
                                    LinearLayout linearLayout2 = ((g04) interactPlayerOptionsFragment.k()).q;
                                    linearLayout2.getClass();
                                    f25 f25Var2 = new f25(interactPlayerOptionsFragment, i7);
                                    Lazy lazy2 = u8b.a;
                                    linearLayout2.setVisibility(0);
                                    r34.h(linearLayout2, new float[]{-linearLayout2.getWidth(), 0.0f}, new pr9(f25Var2, 17));
                                }
                            }
                        } else {
                            interactPlayerOptionsFragment.x();
                        }
                    }
                } else {
                    InteractPlayerOptionsView interactPlayerOptionsView2 = interactPlayerOptionsFragment.k;
                    if (interactPlayerOptionsView2 == null) {
                        Context contextRequireContext = interactPlayerOptionsFragment.requireContext();
                        contextRequireContext.getClass();
                        interactPlayerOptionsView2 = new InteractPlayerOptionsView(contextRequireContext, null);
                        interactPlayerOptionsView2.setElevation(goa.e(1.0f));
                        interactPlayerOptionsFragment.k = interactPlayerOptionsView2;
                        View view = ((g04) interactPlayerOptionsFragment.k()).d;
                        view.getClass();
                        ((FrameLayout) view).addView(interactPlayerOptionsView2, 0, new FrameLayout.LayoutParams(-1, -1));
                        interactPlayerOptionsView2.A();
                        interactPlayerOptionsView2.setOnShowGuidelines(new f25(interactPlayerOptionsFragment, 3));
                        interactPlayerOptionsView2.setActionShowPayPanel(new f25(interactPlayerOptionsFragment, 4));
                    }
                    if (!goa.k(interactPlayerOptionsView2) && (interactClipEntity = interactPlayerOptionsFragment.v().t) != null) {
                        String strI2 = do3.i(interactClipEntity.getChapter_id(), interactClipEntity.getClip_id());
                        if (!strI2.equals(interactPlayerOptionsFragment.p.getFirst())) {
                            interactPlayerOptionsFragment.p = new Pair(strI2, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        List<InteractOptionInfo> options2 = interactClipEntity.getOptions();
                        if (options2 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : options2) {
                                InteractOptionInfo interactOptionInfo3 = (InteractOptionInfo) obj2;
                                if (interactOptionInfo3.getPre_condition() == null ? true : interactPlayerOptionsFragment.v().m(interactOptionInfo3.getPre_condition())) {
                                    arrayList3.add(obj2);
                                }
                            }
                            arrayList = new ArrayList(dd1.o(arrayList3, 10));
                            int size = arrayList3.size();
                            int i8 = 0;
                            while (i8 < size) {
                                Object obj3 = arrayList3.get(i8);
                                i8++;
                                InteractOptionInfo interactOptionInfo4 = (InteractOptionInfo) obj3;
                                String target2 = interactOptionInfo4.getTarget();
                                String str2 = target2 == null ? "" : target2;
                                int clip_num2 = interactOptionInfo4.getClip_num();
                                int source_clip_num2 = interactOptionInfo4.getSource_clip_num();
                                String title = interactOptionInfo4.getTitle();
                                arrayList.add(new n25(str2, clip_num2, source_clip_num2, title == null ? "" : title, interactOptionInfo4, interactOptionInfo4.is_unlocked() == 1, interactOptionInfo4.getUnlock_option_card()));
                            }
                        } else {
                            arrayList = new ArrayList();
                        }
                        String option_open_question = interactClipEntity.getOption_open_question();
                        Lazy lazy3 = qy9.a;
                        interactPlayerOptionsView2.D(option_open_question != null ? option_open_question : "", arrayList, new g25(interactPlayerOptionsFragment, i3));
                    }
                    interactPlayerOptionsFragment.x();
                }
                return Unit.a;
            default:
                if (((Boolean) obj).booleanValue()) {
                    InteractOptionInfo interactOptionInfo5 = ((InteractPlayerOptionsViewModel) interactPlayerOptionsFragment.l()).f2098i;
                    if (interactOptionInfo5 != null) {
                        interactOptionInfo5.set_unlocked(1);
                        if (((InteractPlayerOptionsViewModel) interactPlayerOptionsFragment.l()).k == InteractPlayerOptionsViewModel.UnlockClipType.OptionCard) {
                            c cVar = lt8.a;
                            InteractEntity interactEntity2 = interactPlayerOptionsFragment.v().s;
                            String book_id = interactEntity2 != null ? interactEntity2.getBook_id() : null;
                            InteractEntity interactEntity3 = interactPlayerOptionsFragment.v().s;
                            String chapter_id = interactEntity3 != null ? interactEntity3.getChapter_id() : null;
                            InteractEntity interactEntity4 = interactPlayerOptionsFragment.v().s;
                            Integer numValueOf = interactEntity4 != null ? Integer.valueOf(interactEntity4.getSerial_number()) : null;
                            int unlock_option_card = interactOptionInfo5.getUnlock_option_card();
                            InteractClipEntity interactClipEntity10 = interactPlayerOptionsFragment.v().t;
                            c.W(cVar, "chap_play_scene", "player", book_id, chapter_id, numValueOf, "interactive_story_choice_pass", 0, unlock_option_card, "unlock_choice_exp", null, null, null, 0, interactClipEntity10 != null ? interactClipEntity10.getClip_id() : null, xxa.a.n(), 7680);
                        } else if (interactOptionInfo5.getClip_num() > 0) {
                            c cVar2 = lt8.a;
                            InteractEntity interactEntity5 = interactPlayerOptionsFragment.v().s;
                            String book_id2 = interactEntity5 != null ? interactEntity5.getBook_id() : null;
                            InteractEntity interactEntity6 = interactPlayerOptionsFragment.v().s;
                            String chapter_id2 = interactEntity6 != null ? interactEntity6.getChapter_id() : null;
                            InteractEntity interactEntity7 = interactPlayerOptionsFragment.v().s;
                            Integer numValueOf2 = interactEntity7 != null ? Integer.valueOf(interactEntity7.getSerial_number()) : null;
                            Integer numValueOf3 = Integer.valueOf(interactOptionInfo5.getClip_num());
                            Integer numValueOf4 = Integer.valueOf(xxa.a.y());
                            InteractPlayletEntity interactPlayletEntity = interactPlayerOptionsFragment.v().r;
                            String t_book_id = interactPlayletEntity != null ? interactPlayletEntity.getT_book_id() : null;
                            String str3 = interactPlayerOptionsFragment.v().w;
                            InteractClipEntity interactClipEntity11 = interactPlayerOptionsFragment.v().t;
                            cVar2.O("chap_play_scene", "player", book_id2, chapter_id2, numValueOf2, "vc_01", numValueOf3, numValueOf4, "clip_option_exp", t_book_id, (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str3, (13312 & 4096) != 0 ? "" : interactClipEntity11 != null ? interactClipEntity11.getClip_id() : null, (13312 & 8192) != 0 ? "" : interactOptionInfo5.getTarget(), (13312 & 16384) != 0 ? "" : interactPlayerOptionsFragment.v().W);
                        }
                        interactPlayerOptionsFragment.w(interactOptionInfo5);
                    }
                } else {
                    InteractPlayerOptionsView interactPlayerOptionsView3 = interactPlayerOptionsFragment.k;
                    if (interactPlayerOptionsView3 != null) {
                        interactPlayerOptionsView3.A();
                    }
                    LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_RESUME, Boolean.TYPE).post(Boolean.FALSE);
                }
                return Unit.a;
        }
    }
}

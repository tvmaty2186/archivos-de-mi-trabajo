package com.newleaf.app.android.victor.player.view;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import defpackage.fp4;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerContainerView2$showRemindLayout$1$1$6$1", f = "PlayerContainerView2.kt", i = {}, l = {5508}, m = "invokeSuspend", n = {}, nl = {5509}, s = {}, v = 2)
final class PlayerContainerView2$showRemindLayout$1$1$6$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $llRemind;
    final /* synthetic */ PlayletEntity $this_apply;
    final /* synthetic */ TextView $tvRemind;
    int label;
    final /* synthetic */ PlayerContainerView2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerContainerView2$showRemindLayout$1$1$6$1(PlayerContainerView2 playerContainerView2, PlayletEntity playletEntity, View view, TextView textView, Continuation<? super PlayerContainerView2$showRemindLayout$1$1$6$1> continuation) {
        super(2, continuation);
        this.this$0 = playerContainerView2;
        this.$this_apply = playletEntity;
        this.$llRemind = view;
        this.$tvRemind = textView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerContainerView2$showRemindLayout$1$1$6$1(this.this$0, this.$this_apply, this.$llRemind, this.$tvRemind, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerContainerView2$showRemindLayout$1$1$6$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        final int i3 = 1;
        if (i2 == 0) {
            kotlin.b.b(obj);
            com.newleaf.app.android.victor.notice.c noticeSubscribeManager = this.this$0.getNoticeSubscribeManager();
            String book_id = this.$this_apply.getBook_id();
            this.label = 1;
            obj = noticeSubscribeManager.m(book_id, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            PlayerContainerView2 playerContainerView2 = this.this$0;
            int i4 = PlayerContainerView2.m0;
            playerContainerView2.Z();
            return Unit.a;
        }
        final int i5 = 2;
        if (bool.booleanValue()) {
            com.newleaf.app.android.victor.notice.c noticeSubscribeManager2 = this.this$0.getNoticeSubscribeManager();
            String book_id2 = this.$this_apply.getBook_id();
            final View view = this.$llRemind;
            final TextView textView = this.$tvRemind;
            final PlayerContainerView2 playerContainerView3 = this.this$0;
            final int i6 = 0;
            fp4.a(noticeSubscribeManager2, book_id2, null, new Function1() { // from class: mw7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i7 = i6;
                    PlayerContainerView2 playerContainerView4 = playerContainerView3;
                    TextView textView2 = textView;
                    View view2 = view;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    switch (i7) {
                        case 0:
                            if (zBooleanValue) {
                                if (view2 != null) {
                                    view2.setSelected(false);
                                }
                                if (textView2 != null) {
                                    textView2.setText(playerContainerView4.getContext().getString(R.string.remind_me));
                                }
                            }
                            int i8 = PlayerContainerView2.m0;
                            playerContainerView4.Z();
                            break;
                        case 1:
                            if (zBooleanValue) {
                                if (view2 != null) {
                                    view2.setSelected(true);
                                }
                                if (textView2 != null) {
                                    textView2.setText(playerContainerView4.getContext().getString(R.string.notice_reserved));
                                }
                            }
                            int i9 = PlayerContainerView2.m0;
                            playerContainerView4.Z();
                            break;
                        default:
                            if (zBooleanValue) {
                                if (view2 != null) {
                                    view2.setSelected(true);
                                }
                                if (textView2 != null) {
                                    textView2.setText(playerContainerView4.getContext().getString(R.string.notice_reserved));
                                }
                            }
                            int i10 = PlayerContainerView2.m0;
                            playerContainerView4.Z();
                            break;
                    }
                    return Unit.a;
                }
            }, 2);
        } else {
            long online_count_down = this.$this_apply.getOnline_count_down();
            PlayerContainerView2 playerContainerView4 = this.this$0;
            if (online_count_down > 0) {
                com.newleaf.app.android.victor.notice.c noticeSubscribeManager3 = playerContainerView4.getNoticeSubscribeManager();
                String book_id3 = this.$this_apply.getBook_id();
                final View view2 = this.$llRemind;
                final TextView textView2 = this.$tvRemind;
                final PlayerContainerView2 playerContainerView5 = this.this$0;
                noticeSubscribeManager3.k(book_id3, new Function1() { // from class: mw7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i7 = i3;
                        PlayerContainerView2 playerContainerView6 = playerContainerView5;
                        TextView textView3 = textView2;
                        View view3 = view2;
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        switch (i7) {
                            case 0:
                                if (zBooleanValue) {
                                    if (view3 != null) {
                                        view3.setSelected(false);
                                    }
                                    if (textView3 != null) {
                                        textView3.setText(playerContainerView6.getContext().getString(R.string.remind_me));
                                    }
                                }
                                int i8 = PlayerContainerView2.m0;
                                playerContainerView6.Z();
                                break;
                            case 1:
                                if (zBooleanValue) {
                                    if (view3 != null) {
                                        view3.setSelected(true);
                                    }
                                    if (textView3 != null) {
                                        textView3.setText(playerContainerView6.getContext().getString(R.string.notice_reserved));
                                    }
                                }
                                int i9 = PlayerContainerView2.m0;
                                playerContainerView6.Z();
                                break;
                            default:
                                if (zBooleanValue) {
                                    if (view3 != null) {
                                        view3.setSelected(true);
                                    }
                                    if (textView3 != null) {
                                        textView3.setText(playerContainerView6.getContext().getString(R.string.notice_reserved));
                                    }
                                }
                                int i10 = PlayerContainerView2.m0;
                                playerContainerView6.Z();
                                break;
                        }
                        return Unit.a;
                    }
                });
            } else {
                com.newleaf.app.android.victor.notice.c noticeSubscribeManager4 = playerContainerView4.getNoticeSubscribeManager();
                String book_id4 = this.$this_apply.getBook_id();
                final View view3 = this.$llRemind;
                final TextView textView3 = this.$tvRemind;
                final PlayerContainerView2 playerContainerView6 = this.this$0;
                noticeSubscribeManager4.p(book_id4, new Function1() { // from class: mw7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i7 = i5;
                        PlayerContainerView2 playerContainerView7 = playerContainerView6;
                        TextView textView4 = textView3;
                        View view4 = view3;
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        switch (i7) {
                            case 0:
                                if (zBooleanValue) {
                                    if (view4 != null) {
                                        view4.setSelected(false);
                                    }
                                    if (textView4 != null) {
                                        textView4.setText(playerContainerView7.getContext().getString(R.string.remind_me));
                                    }
                                }
                                int i8 = PlayerContainerView2.m0;
                                playerContainerView7.Z();
                                break;
                            case 1:
                                if (zBooleanValue) {
                                    if (view4 != null) {
                                        view4.setSelected(true);
                                    }
                                    if (textView4 != null) {
                                        textView4.setText(playerContainerView7.getContext().getString(R.string.notice_reserved));
                                    }
                                }
                                int i9 = PlayerContainerView2.m0;
                                playerContainerView7.Z();
                                break;
                            default:
                                if (zBooleanValue) {
                                    if (view4 != null) {
                                        view4.setSelected(true);
                                    }
                                    if (textView4 != null) {
                                        textView4.setText(playerContainerView7.getContext().getString(R.string.notice_reserved));
                                    }
                                }
                                int i10 = PlayerContainerView2.m0;
                                playerContainerView7.Z();
                                break;
                        }
                        return Unit.a;
                    }
                });
            }
        }
        return Unit.a;
    }
}

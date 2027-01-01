package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.hall.bean.ContinueBook;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.ex0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.xxa;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2$preloadStarPlay$1", f = "ContinuousWatchView2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ContinuousWatchView2$preloadStarPlay$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ContinuousWatchView2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuousWatchView2$preloadStarPlay$1(ContinuousWatchView2 continuousWatchView2, Continuation<? super ContinuousWatchView2$preloadStarPlay$1> continuation) {
        super(2, continuation);
        this.this$0 = continuousWatchView2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContinuousWatchView2$preloadStarPlay$1 continuousWatchView2$preloadStarPlay$1 = new ContinuousWatchView2$preloadStarPlay$1(this.this$0, continuation);
        continuousWatchView2$preloadStarPlay$1.L$0 = obj;
        return continuousWatchView2$preloadStarPlay$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ContinuousWatchView2$preloadStarPlay$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        try {
            ContinueBook continueBook = this.this$0.u;
            if (continueBook == null) {
                return Unit.a;
            }
            CacheBookRepository companion = CacheBookRepository.INSTANCE.getInstance();
            String book_id = continueBook.getBook_id();
            if (book_id == null) {
                book_id = "";
            }
            CacheBookEntity cacheBookEntity = (CacheBookEntity) CollectionsKt.firstOrNull(companion.queryByBookId(book_id));
            if (cacheBookEntity == null) {
                return Unit.a;
            }
            this.this$0.L = cacheBookEntity.playedTime;
            String str = cacheBookEntity.subtitleLang;
            String str2 = ex0.a + "/" + xxa.a.z() + "/" + continueBook.getBook_id() + ".text";
            if (!new File(str2).exists()) {
                return Unit.a;
            }
            PlayletEntity playletEntity = (PlayletEntity) qc4.a.fromJson(ex0.h(str2), PlayletEntity.class);
            ContinuousWatchView2 continuousWatchView2 = this.this$0;
            playletEntity.getClass();
            StartPlay startPlayQ = ContinuousWatchView2.q(continuousWatchView2, continueBook, playletEntity);
            if (startPlayQ == null) {
                return Unit.a;
            }
            if (str != null && str.length() != 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                List<String> vtt_lang = startPlayQ.getVtt_lang();
                if (vtt_lang != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : vtt_lang) {
                        String str3 = (String) obj2;
                        if (str3.length() > 0 && !str3.equals(str)) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList.addAll(arrayList2);
                }
                startPlayQ.setVtt_lang(arrayList);
            }
            continueBook.setStartPlay(startPlayQ);
            return Unit.a;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

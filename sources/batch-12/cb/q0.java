package cb;

import core.request.result.AssetData;
import core.request.result.GetItemDataResult;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q0 extends j<va.i0> {
    private String b;
    private final String c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<GetItemDataResult, td.t> {
        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((GetItemDataResult) obj);
            return td.t.a;
        }

        public final void b(GetItemDataResult getItemDataResult) {
            String actorDisplay;
            String director;
            String tags;
            if (getItemDataResult.getData().getAssetData() != null) {
                AssetData assetData = getItemDataResult.getData().getAssetData();
                String description = null;
                if (assetData != null) {
                    q0 q0Var = q0.this;
                    AssetData assetData2 = getItemDataResult.getData().getAssetData();
                    if (assetData2 != null) {
                        tags = assetData2.getTags();
                    } else {
                        tags = null;
                    }
                    assetData.setTags(q0Var.d(tags));
                }
                AssetData assetData3 = getItemDataResult.getData().getAssetData();
                if (assetData3 != null) {
                    q0 q0Var2 = q0.this;
                    AssetData assetData4 = getItemDataResult.getData().getAssetData();
                    if (assetData4 != null) {
                        director = assetData4.getDirector();
                    } else {
                        director = null;
                    }
                    assetData3.setDirector(q0Var2.d(director));
                }
                AssetData assetData5 = getItemDataResult.getData().getAssetData();
                if (assetData5 != null) {
                    q0 q0Var3 = q0.this;
                    AssetData assetData6 = getItemDataResult.getData().getAssetData();
                    if (assetData6 != null) {
                        actorDisplay = assetData6.getActorDisplay();
                    } else {
                        actorDisplay = null;
                    }
                    assetData5.setActorDisplay(q0Var3.d(actorDisplay));
                }
                AssetData assetData7 = getItemDataResult.getData().getAssetData();
                if (assetData7 != null) {
                    q0 q0Var4 = q0.this;
                    AssetData assetData8 = getItemDataResult.getData().getAssetData();
                    if (assetData8 != null) {
                        description = assetData8.getDescription();
                    }
                    assetData7.setDescriptionCompt(q0Var4.d(description));
                }
            }
        }
    }

    public static final class b extends ya.a<GetItemDataResult> {
        b() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetItemDataResult getItemDataResult) {
            kotlin.jvm.internal.k.f(getItemDataResult, "t");
            super.onNext(getItemDataResult);
            if (getItemDataResult.getData().getAssetData() != null) {
                q0.this.a().q2(getItemDataResult);
            } else {
                q0.this.a().v1("portal100022");
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            q0.this.a().v1(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(va.i0 i0Var, String str) {
        super(i0Var);
        kotlin.jvm.internal.k.f(i0Var, "view");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        this.b = str;
        this.c = q0.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(String str) {
        if (str != null) {
            return me.l.m(str, "\n", "", false, 4, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void e(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "type");
        Observable observableA = wa.b.a(db.f.f.a().K(str, str2, str3, this.b), a().N3());
        final a aVar = new a();
        observableA.doOnNext(new Consumer() { // from class: cb.p0
            public final void accept(Object obj) {
                q0.f(aVar, obj);
            }
        }).subscribe(new b());
    }

    public /* synthetic */ q0(va.i0 i0Var, String str, int i, kotlin.jvm.internal.g gVar) {
        this(i0Var, (i & 2) != 0 ? "io2main" : str);
    }
}

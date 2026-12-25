package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$styleable;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z0 {

    public static final class a implements le.b<View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1324a;

        a(ViewGroup viewGroup) {
            this.f1324a = viewGroup;
        }

        @Override // le.b
        public Iterator<View> iterator() {
            return z0.c(this.f1324a);
        }
    }

    public static final class c implements Iterator<View>, fe.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1331b;

        c(ViewGroup viewGroup) {
            this.f1331b = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public View next() {
            ViewGroup viewGroup = this.f1331b;
            int i = this.f1330a;
            this.f1330a = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1330a < this.f1331b.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f1331b;
            int i = this.f1330a - 1;
            this.f1330a = i;
            viewGroup.removeViewAt(i);
        }
    }

    @yd.e(c = "androidx.core.view.ViewGroupKt$descendants$1", f = "ViewGroup.kt", l = {R$styleable.AppCompatTheme_selectableItemBackground, R$styleable.AppCompatTheme_spinnerDropDownItemStyle}, m = "invokeSuspend")
    static final class b extends yd.j implements ee.p<le.d<? super View>, wd.d<? super td.t>, Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f1325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f1326d;
        Object e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f1328g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f1329h;
        final /* synthetic */ ViewGroup i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ViewGroup viewGroup, wd.d dVar) {
            super(2, dVar);
            this.i = viewGroup;
        }

        public final wd.d<td.t> b(Object obj, wd.d<?> dVar) {
            kotlin.jvm.internal.k.f(dVar, "completion");
            b bVar = new b(this.i, dVar);
            bVar.f1325c = obj;
            return bVar;
        }

        @Override // ee.p
        public final Object invoke(le.d<? super View> dVar, wd.d<? super td.t> dVar2) {
            return ((b) b(dVar, dVar2)).h(td.t.a);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x004f */
        /* JADX WARN: Code duplicated, block: B:14:0x006b */
        /* JADX WARN: Code duplicated, block: B:15:0x006c */
        /* JADX WARN: Code duplicated, block: B:18:0x0077 */
        /* JADX WARN: Code duplicated, block: B:20:0x0090 */
        /* JADX WARN: Code duplicated, block: B:21:0x0091 */
        /* JADX WARN: Code duplicated, block: B:23:0x009a */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0091 -> B:22:0x0093). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009a -> B:24:0x009e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
            kcn96a.kjvsq2: Regions stack size limit reached
            	at dw5mv4.ngr4dr.w888ba(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:52)
            	at dw5mv4.ngr4dr.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:9)
            */
        public final java.lang.Object h(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = xd.b.c()
                int r1 = r11.f1329h
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L3e
                if (r1 == r3) goto L29
                if (r1 != r2) goto L20
                int r1 = r11.f1328g
                int r4 = r11.f1327f
                java.lang.Object r5 = r11.f1326d
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                java.lang.Object r6 = r11.f1325c
                le.d r6 = (le.d) r6
                td.n.b(r12)
                r12 = r11
                goto L93
            L20:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L29:
                int r1 = r11.f1328g
                int r4 = r11.f1327f
                java.lang.Object r5 = r11.e
                android.view.View r5 = (android.view.View) r5
                java.lang.Object r6 = r11.f1326d
                android.view.ViewGroup r6 = (android.view.ViewGroup) r6
                java.lang.Object r7 = r11.f1325c
                le.d r7 = (le.d) r7
                td.n.b(r12)
                r12 = r11
                goto L73
            L3e:
                td.n.b(r12)
                java.lang.Object r12 = r11.f1325c
                le.d r12 = (le.d) r12
                android.view.ViewGroup r1 = r11.i
                int r4 = r1.getChildCount()
                r5 = 0
                r6 = r11
            L4d:
                if (r5 >= r4) goto La3
                android.view.View r7 = r1.getChildAt(r5)
                java.lang.String r8 = "getChildAt(index)"
                kotlin.jvm.internal.k.e(r7, r8)
                r6.f1325c = r12
                r6.f1326d = r1
                r6.e = r7
                r6.f1327f = r5
                r6.f1328g = r4
                r6.f1329h = r3
                java.lang.Object r8 = r12.a(r7, r6)
                if (r8 != r0) goto L6c
                return r0
            L6c:
                r9 = r7
                r7 = r12
                r12 = r6
                r6 = r1
                r1 = r4
                r4 = r5
                r5 = r9
            L73:
                boolean r8 = r5 instanceof android.view.ViewGroup
                if (r8 == 0) goto L9a
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                le.b r5 = androidx.core.view.z0.b(r5)
                r12.f1325c = r7
                r12.f1326d = r6
                r8 = 0
                r12.e = r8
                r12.f1327f = r4
                r12.f1328g = r1
                r12.f1329h = r2
                java.lang.Object r5 = r7.d(r5, r12)
                if (r5 != r0) goto L91
                return r0
            L91:
                r5 = r6
                r6 = r7
            L93:
                r9 = r6
                r6 = r12
                r12 = r9
                r10 = r5
                r5 = r1
                r1 = r10
                goto L9e
            L9a:
                r5 = r1
                r1 = r6
                r6 = r12
                r12 = r7
            L9e:
                int r4 = r4 + r3
                r9 = r5
                r5 = r4
                r4 = r9
                goto L4d
            La3:
                td.t r12 = td.t.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.z0.b.h(java.lang.Object):java.lang.Object");
        }
    }

    public static final le.b<View> a(ViewGroup viewGroup) {
        kotlin.jvm.internal.k.f(viewGroup, "$this$children");
        return new a(viewGroup);
    }

    public static final le.b<View> b(ViewGroup viewGroup) {
        kotlin.jvm.internal.k.f(viewGroup, "$this$descendants");
        return le.e.b(new b(viewGroup, null));
    }

    public static final Iterator<View> c(ViewGroup viewGroup) {
        kotlin.jvm.internal.k.f(viewGroup, "$this$iterator");
        return new c(viewGroup);
    }
}

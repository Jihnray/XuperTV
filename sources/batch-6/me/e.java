package me;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e implements le.b<je.c> {
    private final CharSequence a;
    private final int b;
    private final int c;
    private final ee.p<CharSequence, Integer, td.l<Integer, Integer>> d;

    public static final class a implements Iterator<je.c>, fe.a {
        private int a = -1;
        private int b;
        private int c;
        private je.c d;
        private int e;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        a() {
            int iF = je.d.f(e.this.b, 0, e.this.a.length());
            this.b = iF;
            this.c = iF;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0031 */
        /* JADX WARN: Code duplicated, block: B:17:0x0098 */
        /* JADX WARN: Code duplicated, block: B:9:0x0023 */
        private final void a() {
            td.l lVar;
            if (this.c < 0) {
                this.a = 0;
                this.d = null;
                return;
            }
            if (e.this.c > 0) {
                int i = this.e + 1;
                this.e = i;
                if (i >= e.this.c) {
                    this.d = new je.c(this.b, v.w(e.this.a));
                    this.c = -1;
                } else if (this.c > e.this.a.length() && (lVar = (td.l) e.this.d.invoke(e.this.a, Integer.valueOf(this.c))) != null) {
                    int iIntValue = ((Number) lVar.a()).intValue();
                    int iIntValue2 = ((Number) lVar.b()).intValue();
                    this.d = je.d.h(this.b, iIntValue);
                    int i2 = iIntValue + iIntValue2;
                    this.b = i2;
                    this.c = i2 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.d = new je.c(this.b, v.w(e.this.a));
                    this.c = -1;
                }
            } else if (this.c > e.this.a.length()) {
                this.d = new je.c(this.b, v.w(e.this.a));
                this.c = -1;
            } else {
                int iIntValue3 = ((Number) lVar.a()).intValue();
                int iIntValue4 = ((Number) lVar.b()).intValue();
                this.d = je.d.h(this.b, iIntValue3);
                int i3 = iIntValue3 + iIntValue4;
                this.b = i3;
                this.c = i3 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public je.c next() {
            if (this.a == -1) {
                a();
            }
            if (this.a == 0) {
                throw new NoSuchElementException();
            }
            je.c cVar = this.d;
            kotlin.jvm.internal.k.d(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.a = -1;
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                a();
            }
            return this.a == 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(CharSequence charSequence, int i, int i2, ee.p<? super CharSequence, ? super Integer, td.l<Integer, Integer>> pVar) {
        kotlin.jvm.internal.k.f(charSequence, "input");
        kotlin.jvm.internal.k.f(pVar, "getNextMatch");
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = pVar;
    }

    public Iterator<je.c> iterator() {
        return new a();
    }
}

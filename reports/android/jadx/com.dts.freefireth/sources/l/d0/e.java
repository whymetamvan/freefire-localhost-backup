package l.d0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
final class e implements l.c0.c<l.a0.f> {
    private final CharSequence a;
    private final int b;
    private final int c;
    private final l.y.b.p<CharSequence, Integer, l.l<Integer, Integer>> d;

    public static final class a implements Iterator<l.a0.f>, l.y.c.q.a {
        private int a = -1;
        private int b;
        private int c;
        private l.a0.f d;
        private int e;

        a() {
            int iE = l.a0.i.e(e.this.b, 0, e.this.a.length());
            this.b = iE;
            this.c = iE;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.c
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.a = r1
                r0 = 0
                r6.d = r0
                goto L99
            Lc:
                l.d0.e r0 = l.d0.e.this
                int r0 = l.d0.e.d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.e
                int r0 = r0 + r3
                r6.e = r0
                l.d0.e r4 = l.d0.e.this
                int r4 = l.d0.e.d(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.c
                l.d0.e r4 = l.d0.e.this
                java.lang.CharSequence r4 = l.d0.e.c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                l.a0.f r0 = new l.a0.f
                int r1 = r6.b
                l.d0.e r4 = l.d0.e.this
                java.lang.CharSequence r4 = l.d0.e.c(r4)
                int r4 = l.d0.q.H(r4)
                r0.<init>(r1, r4)
            L42:
                r6.d = r0
            L44:
                r6.c = r2
                goto L97
            L47:
                l.d0.e r0 = l.d0.e.this
                l.y.b.p r0 = l.d0.e.b(r0)
                l.d0.e r4 = l.d0.e.this
                java.lang.CharSequence r4 = l.d0.e.c(r4)
                int r5 = r6.c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.b(r4, r5)
                l.l r0 = (l.l) r0
                if (r0 != 0) goto L73
                l.a0.f r0 = new l.a0.f
                int r1 = r6.b
                l.d0.e r4 = l.d0.e.this
                java.lang.CharSequence r4 = l.d0.e.c(r4)
                int r4 = l.d0.q.H(r4)
                r0.<init>(r1, r4)
                goto L42
            L73:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.b
                l.a0.f r4 = l.a0.g.i(r4, r2)
                r6.d = r4
                int r2 = r2 + r0
                r6.b = r2
                if (r0 != 0) goto L95
                r1 = 1
            L95:
                int r2 = r2 + r1
                goto L44
            L97:
                r6.a = r3
            L99:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l.d0.e.a.a():void");
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public l.a0.f next() {
            if (this.a == -1) {
                a();
            }
            if (this.a == 0) {
                throw new NoSuchElementException();
            }
            l.a0.f fVar = this.d;
            if (fVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            this.d = null;
            this.a = -1;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                a();
            }
            return this.a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(CharSequence charSequence, int i2, int i3, l.y.b.p<? super CharSequence, ? super Integer, l.l<Integer, Integer>> pVar) {
        l.y.c.i.e(charSequence, "input");
        l.y.c.i.e(pVar, "getNextMatch");
        this.a = charSequence;
        this.b = i2;
        this.c = i3;
        this.d = pVar;
    }

    @Override // l.c0.c
    public Iterator<l.a0.f> iterator() {
        return new a();
    }
}

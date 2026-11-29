package n;

import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class o extends l.t.b<e> implements RandomAccess {
    public static final a d = new a(null);
    private final e[] b;
    private final int[] c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(l.y.c.f fVar) {
            this();
        }

        private final void a(long j2, b bVar, int i2, List<? extends e> list, int i3, int i4, List<Integer> list2) {
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            b bVar2;
            int i10 = i2;
            if (!(i3 < i4)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (i3 < i4) {
                int i11 = i3;
                while (true) {
                    int i12 = i11 + 1;
                    if (!(list.get(i11).t() >= i10)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (i12 >= i4) {
                        break;
                    } else {
                        i11 = i12;
                    }
                }
            }
            e eVar = list.get(i3);
            e eVar2 = list.get(i4 - 1);
            if (i10 == eVar.t()) {
                int iIntValue = list2.get(i3).intValue();
                int i13 = i3 + 1;
                e eVar3 = list.get(i13);
                i5 = i13;
                i6 = iIntValue;
                eVar = eVar3;
            } else {
                i5 = i3;
                i6 = -1;
            }
            if (eVar.e(i10) == eVar2.e(i10)) {
                int iMin = Math.min(eVar.t(), eVar2.t());
                if (i10 < iMin) {
                    int i14 = i10;
                    i7 = 0;
                    while (true) {
                        int i15 = i14 + 1;
                        if (eVar.e(i14) != eVar2.e(i14)) {
                            break;
                        }
                        i7++;
                        if (i15 >= iMin) {
                            break;
                        } else {
                            i14 = i15;
                        }
                    }
                } else {
                    i7 = 0;
                }
                long jC = j2 + c(bVar) + 2 + i7 + 1;
                bVar.C0(-i7);
                bVar.C0(i6);
                int i16 = i10 + i7;
                if (i10 < i16) {
                    while (true) {
                        int i17 = i10 + 1;
                        bVar.C0(eVar.e(i10) & 255);
                        if (i17 >= i16) {
                            break;
                        } else {
                            i10 = i17;
                        }
                    }
                }
                if (i5 + 1 == i4) {
                    if (!(i16 == list.get(i5).t())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    bVar.C0(list2.get(i5).intValue());
                    return;
                } else {
                    b bVar3 = new b();
                    bVar.C0(((int) (c(bVar3) + jC)) * (-1));
                    a(jC, bVar3, i16, list, i5, i4, list2);
                    bVar.y0(bVar3);
                    return;
                }
            }
            int i18 = i5 + 1;
            int i19 = 1;
            if (i18 < i4) {
                while (true) {
                    int i20 = i18 + 1;
                    if (list.get(i18 - 1).e(i10) != list.get(i18).e(i10)) {
                        i19++;
                    }
                    if (i20 >= i4) {
                        break;
                    } else {
                        i18 = i20;
                    }
                }
            }
            long jC2 = j2 + c(bVar) + 2 + (i19 * 2);
            bVar.C0(i19);
            bVar.C0(i6);
            if (i5 < i4) {
                int i21 = i5;
                while (true) {
                    int i22 = i21 + 1;
                    byte bE = list.get(i21).e(i10);
                    if (i21 == i5 || bE != list.get(i21 - 1).e(i10)) {
                        bVar.C0(bE & 255);
                    }
                    if (i22 >= i4) {
                        break;
                    } else {
                        i21 = i22;
                    }
                }
            }
            b bVar4 = new b();
            while (i5 < i4) {
                byte bE2 = list.get(i5).e(i10);
                int i23 = i5 + 1;
                if (i23 < i4) {
                    int i24 = i23;
                    while (true) {
                        int i25 = i24 + 1;
                        if (bE2 != list.get(i24).e(i10)) {
                            i8 = i24;
                            break;
                        } else if (i25 >= i4) {
                            break;
                        } else {
                            i24 = i25;
                        }
                    }
                    i8 = i4;
                } else {
                    i8 = i4;
                }
                if (i23 == i8 && i10 + 1 == list.get(i5).t()) {
                    bVar.C0(list2.get(i5).intValue());
                    i9 = i8;
                    bVar2 = bVar4;
                } else {
                    bVar.C0(((int) (jC2 + c(bVar4))) * (-1));
                    i9 = i8;
                    bVar2 = bVar4;
                    a(jC2, bVar4, i10 + 1, list, i5, i8, list2);
                }
                bVar4 = bVar2;
                i5 = i9;
            }
            bVar.y0(bVar4);
        }

        static /* synthetic */ void b(a aVar, long j2, b bVar, int i2, List list, int i3, int i4, List list2, int i5, Object obj) {
            aVar.a((i5 & 1) != 0 ? 0L : j2, bVar, (i5 & 4) != 0 ? 0 : i2, list, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? list.size() : i4, list2);
        }

        private final long c(b bVar) {
            return bVar.r0() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:60:0x00e1, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final n.o d(n.e... r17) {
            /*
                Method dump skipped, instructions count: 324
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: n.o.a.d(n.e[]):n.o");
        }
    }

    private o(e[] eVarArr, int[] iArr) {
        this.b = eVarArr;
        this.c = iArr;
    }

    public /* synthetic */ o(e[] eVarArr, int[] iArr, l.y.c.f fVar) {
        this(eVarArr, iArr);
    }

    @Override // l.t.a
    public int b() {
        return this.b.length;
    }

    public /* bridge */ boolean c(e eVar) {
        return super.contains(eVar);
    }

    @Override // l.t.a, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof e) {
            return c((e) obj);
        }
        return false;
    }

    @Override // l.t.b, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public e get(int i2) {
        return this.b[i2];
    }

    public final e[] f() {
        return this.b;
    }

    public final int[] h() {
        return this.c;
    }

    @Override // l.t.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof e) {
            return j((e) obj);
        }
        return -1;
    }

    public /* bridge */ int j(e eVar) {
        return super.indexOf(eVar);
    }

    public /* bridge */ int l(e eVar) {
        return super.lastIndexOf(eVar);
    }

    @Override // l.t.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof e) {
            return l((e) obj);
        }
        return -1;
    }
}

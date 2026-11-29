package j.d.a.c.f.h;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* loaded from: classes.dex */
final class g extends e0 {

    /* renamed from: g, reason: collision with root package name */
    static final e0 f1981g = new g(null, new Object[0], 0);

    @CheckForNull
    private final transient Object d;
    final transient Object[] e;
    private final transient int f;

    private g(@CheckForNull Object obj, Object[] objArr, int i2) {
        this.d = obj;
        this.e = objArr;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object[]] */
    static g f(int i2, Object[] objArr, d0 d0Var) {
        short[] sArr;
        Object[] objArr2;
        int i3 = i2;
        Object[] objArrCopyOf = objArr;
        if (i3 == 0) {
            return (g) f1981g;
        }
        Object obj = null;
        if (i3 == 1) {
            Object obj2 = objArrCopyOf[0];
            obj2.getClass();
            Object obj3 = objArrCopyOf[1];
            obj3.getClass();
            w.a(obj2, obj3);
            return new g(null, objArrCopyOf, 1);
        }
        t.b(i3, objArrCopyOf.length >> 1, "index");
        char c = 2;
        int iMax = Math.max(i3, 2);
        int i4 = 1073741824;
        if (iMax < 751619276) {
            int iHighestOneBit = Integer.highestOneBit(iMax - 1);
            i4 = iHighestOneBit + iHighestOneBit;
            while (true) {
                double d = i4;
                Double.isNaN(d);
                if (d * 0.7d >= iMax) {
                    break;
                }
                i4 += i4;
            }
        } else if (iMax >= 1073741824) {
            throw new IllegalArgumentException("collection too large");
        }
        if (i3 == 1) {
            Object obj4 = objArrCopyOf[0];
            obj4.getClass();
            Object obj5 = objArrCopyOf[1];
            obj5.getClass();
            w.a(obj4, obj5);
        } else {
            int i5 = i4 - 1;
            char c2 = 65535;
            if (i4 <= 128) {
                byte[] bArr = new byte[i4];
                Arrays.fill(bArr, (byte) -1);
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    int i8 = i7 + i7;
                    int i9 = i6 + i6;
                    Object obj6 = objArrCopyOf[i8];
                    obj6.getClass();
                    Object obj7 = objArrCopyOf[i8 ^ 1];
                    obj7.getClass();
                    w.a(obj6, obj7);
                    int iA = x.a(obj6.hashCode());
                    while (true) {
                        int i10 = iA & i5;
                        int i11 = bArr[i10] & 255;
                        if (i11 == 255) {
                            bArr[i10] = (byte) i9;
                            if (i6 < i7) {
                                objArrCopyOf[i9] = obj6;
                                objArrCopyOf[i9 ^ 1] = obj7;
                            }
                            i6++;
                        } else {
                            if (obj6.equals(objArrCopyOf[i11])) {
                                int i12 = i11 ^ 1;
                                Object obj8 = objArrCopyOf[i12];
                                obj8.getClass();
                                c0 c0Var = new c0(obj6, obj7, obj8);
                                objArrCopyOf[i12] = obj7;
                                obj = c0Var;
                                break;
                            }
                            iA = i10 + 1;
                        }
                    }
                }
                if (i6 == i3) {
                    obj = bArr;
                    c = 2;
                } else {
                    sArr = new Object[]{bArr, Integer.valueOf(i6), obj};
                }
            } else if (i4 <= 32768) {
                sArr = new short[i4];
                Arrays.fill(sArr, (short) -1);
                int i13 = 0;
                for (int i14 = 0; i14 < i3; i14++) {
                    int i15 = i14 + i14;
                    int i16 = i13 + i13;
                    Object obj9 = objArrCopyOf[i15];
                    obj9.getClass();
                    Object obj10 = objArrCopyOf[i15 ^ 1];
                    obj10.getClass();
                    w.a(obj9, obj10);
                    int iA2 = x.a(obj9.hashCode());
                    while (true) {
                        int i17 = iA2 & i5;
                        char c3 = (char) sArr[i17];
                        if (c3 == 65535) {
                            sArr[i17] = (short) i16;
                            if (i13 < i14) {
                                objArrCopyOf[i16] = obj9;
                                objArrCopyOf[i16 ^ 1] = obj10;
                            }
                            i13++;
                        } else {
                            if (obj9.equals(objArrCopyOf[c3])) {
                                int i18 = c3 ^ 1;
                                Object obj11 = objArrCopyOf[i18];
                                obj11.getClass();
                                c0 c0Var2 = new c0(obj9, obj10, obj11);
                                objArrCopyOf[i18] = obj10;
                                obj = c0Var2;
                                break;
                            }
                            iA2 = i17 + 1;
                        }
                    }
                }
                if (i13 != i3) {
                    c = 2;
                    objArr2 = new Object[]{sArr, Integer.valueOf(i13), obj};
                    obj = objArr2;
                }
            } else {
                sArr = new int[i4];
                Arrays.fill((int[]) sArr, -1);
                int i19 = 0;
                int i20 = 0;
                while (i19 < i3) {
                    int i21 = i19 + i19;
                    int i22 = i20 + i20;
                    Object obj12 = objArrCopyOf[i21];
                    obj12.getClass();
                    Object obj13 = objArrCopyOf[i21 ^ 1];
                    obj13.getClass();
                    w.a(obj12, obj13);
                    int iA3 = x.a(obj12.hashCode());
                    while (true) {
                        int i23 = iA3 & i5;
                        ?? r15 = sArr[i23];
                        if (r15 == c2) {
                            sArr[i23] = i22;
                            if (i20 < i19) {
                                objArrCopyOf[i22] = obj12;
                                objArrCopyOf[i22 ^ 1] = obj13;
                            }
                            i20++;
                        } else {
                            if (obj12.equals(objArrCopyOf[r15])) {
                                int i24 = r15 ^ 1;
                                Object obj14 = objArrCopyOf[i24];
                                obj14.getClass();
                                c0 c0Var3 = new c0(obj12, obj13, obj14);
                                objArrCopyOf[i24] = obj13;
                                obj = c0Var3;
                                break;
                            }
                            iA3 = i23 + 1;
                            c2 = 65535;
                        }
                    }
                    i19++;
                    c2 = 65535;
                }
                if (i20 != i3) {
                    c = 2;
                    objArr2 = new Object[]{sArr, Integer.valueOf(i20), obj};
                    obj = objArr2;
                }
            }
            obj = sArr;
            c = 2;
        }
        boolean z = obj instanceof Object[];
        Object obj15 = obj;
        if (z) {
            Object[] objArr3 = (Object[]) obj;
            d0Var.c = (c0) objArr3[c];
            Object obj16 = objArr3[0];
            int iIntValue = ((Integer) objArr3[1]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            obj15 = obj16;
            i3 = iIntValue;
        }
        return new g(obj15, objArrCopyOf, i3);
    }

    @Override // j.d.a.c.f.h.e0
    final y a() {
        return new f(this.e, 1, this.f);
    }

    @Override // j.d.a.c.f.h.e0
    final f0 c() {
        return new d(this, this.e, 0, this.f);
    }

    @Override // j.d.a.c.f.h.e0
    final f0 d() {
        return new e(this, new f(this.e, 0, this.f));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0009 A[EDGE_INSN: B:43:0x0009->B:4:0x0009 BREAK  A[LOOP:0: B:15:0x0038->B:21:0x004e], EDGE_INSN: B:45:0x0009->B:4:0x0009 BREAK  A[LOOP:1: B:25:0x0063->B:31:0x007a], EDGE_INSN: B:47:0x0009->B:4:0x0009 BREAK  A[LOOP:2: B:33:0x0089->B:42:0x00a0]] */
    @Override // j.d.a.c.f.h.e0, java.util.Map
    @javax.annotation.CheckForNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(@javax.annotation.CheckForNull java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.d
            java.lang.Object[] r1 = r9.e
            int r2 = r9.f
            r3 = 0
            if (r10 != 0) goto Lc
        L9:
            r10 = r3
            goto L9c
        Lc:
            r4 = 1
            if (r2 != r4) goto L22
            r0 = 0
            r0 = r1[r0]
            r0.getClass()
            boolean r10 = r0.equals(r10)
            if (r10 == 0) goto L9
            r10 = r1[r4]
            r10.getClass()
            goto L9c
        L22:
            if (r0 != 0) goto L25
            goto L9
        L25:
            boolean r2 = r0 instanceof byte[]
            r5 = -1
            if (r2 == 0) goto L51
            r2 = r0
            byte[] r2 = (byte[]) r2
            int r0 = r2.length
            int r6 = r0 + (-1)
            int r0 = r10.hashCode()
            int r0 = j.d.a.c.f.h.x.a(r0)
        L38:
            r0 = r0 & r6
            r5 = r2[r0]
            r7 = 255(0xff, float:3.57E-43)
            r5 = r5 & r7
            if (r5 != r7) goto L41
            goto L9
        L41:
            r7 = r1[r5]
            boolean r7 = r10.equals(r7)
            if (r7 == 0) goto L4e
            r10 = r5 ^ 1
            r10 = r1[r10]
            goto L9c
        L4e:
            int r0 = r0 + 1
            goto L38
        L51:
            boolean r2 = r0 instanceof short[]
            if (r2 == 0) goto L7d
            r2 = r0
            short[] r2 = (short[]) r2
            int r0 = r2.length
            int r6 = r0 + (-1)
            int r0 = r10.hashCode()
            int r0 = j.d.a.c.f.h.x.a(r0)
        L63:
            r0 = r0 & r6
            short r5 = r2[r0]
            char r5 = (char) r5
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r5 != r7) goto L6d
            goto L9
        L6d:
            r7 = r1[r5]
            boolean r7 = r10.equals(r7)
            if (r7 == 0) goto L7a
            r10 = r5 ^ 1
            r10 = r1[r10]
            goto L9c
        L7a:
            int r0 = r0 + 1
            goto L63
        L7d:
            int[] r0 = (int[]) r0
            int r2 = r0.length
            int r2 = r2 + r5
            int r6 = r10.hashCode()
            int r6 = j.d.a.c.f.h.x.a(r6)
        L89:
            r6 = r6 & r2
            r7 = r0[r6]
            if (r7 != r5) goto L90
            goto L9
        L90:
            r8 = r1[r7]
            boolean r8 = r10.equals(r8)
            if (r8 == 0) goto La0
            r10 = r7 ^ 1
            r10 = r1[r10]
        L9c:
            if (r10 != 0) goto L9f
            return r3
        L9f:
            return r10
        La0:
            int r6 = r6 + 1
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: j.d.a.c.f.h.g.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f;
    }
}

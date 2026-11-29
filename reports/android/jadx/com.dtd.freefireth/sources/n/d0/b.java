package n.d0;

import l.y.c.i;
import n.e;

/* loaded from: classes.dex */
public final class b {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x007c A[EDGE_INSN: B:261:0x007c->B:55:0x007c BREAK  A[LOOP:1: B:31:0x004d->B:59:0x0082, LOOP_LABEL: LOOP:0: B:3:0x0008->B:289:0x0008], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int c(byte[] r19, int r20) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.d0.b.c(byte[], int):int");
    }

    public static final void d(e eVar, n.b bVar, int i2, int i3) {
        i.e(eVar, "<this>");
        i.e(bVar, "buffer");
        bVar.x0(eVar.f(), i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (!('a' <= c && c <= 'f')) {
            c2 = 'A';
            if (!('A' <= c && c <= 'F')) {
                throw new IllegalArgumentException(i.k("Unexpected hex digit: ", Character.valueOf(c)));
            }
        }
        return (c - c2) + 10;
    }

    public static final char[] f() {
        return a;
    }
}

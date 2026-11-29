package com.facebook.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

/* loaded from: classes.dex */
public final class b0 {
    private static final String a;
    private static File b;
    public static final b0 c = new b0();

    public static final class a {
        private final String a;
        private final String b;
        private boolean c;
        private boolean d;
        private final UUID e;
        private final Bitmap f;

        /* renamed from: g, reason: collision with root package name */
        private final Uri f598g;

        /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(java.util.UUID r6, android.graphics.Bitmap r7, android.net.Uri r8) {
            /*
                r5 = this;
                java.lang.String r0 = "callId"
                l.y.c.i.e(r6, r0)
                r5.<init>()
                r5.e = r6
                r5.f = r7
                r5.f598g = r8
                r0 = 0
                r1 = 1
                if (r8 == 0) goto L5e
                java.lang.String r7 = r8.getScheme()
                java.lang.String r2 = "content"
                boolean r2 = l.d0.g.l(r2, r7, r1)
                if (r2 == 0) goto L33
                r5.c = r1
                java.lang.String r7 = r8.getAuthority()
                r2 = 0
                if (r7 == 0) goto L31
                r3 = 2
                java.lang.String r4 = "media"
                boolean r7 = l.d0.g.x(r7, r4, r2, r3, r0)
                if (r7 != 0) goto L31
                goto L60
            L31:
                r1 = 0
                goto L60
            L33:
                java.lang.String r2 = r8.getScheme()
                java.lang.String r3 = "file"
                boolean r2 = l.d0.g.l(r3, r2, r1)
                if (r2 == 0) goto L40
                goto L60
            L40:
                boolean r1 = com.facebook.internal.h0.a0(r8)
                if (r1 == 0) goto L47
                goto L62
            L47:
                com.facebook.n r6 = new com.facebook.n
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r0 = "Unsupported scheme for media Uri : "
                r8.append(r0)
                r8.append(r7)
                java.lang.String r7 = r8.toString()
                r6.<init>(r7)
                throw r6
            L5e:
                if (r7 == 0) goto L87
            L60:
                r5.d = r1
            L62:
                boolean r7 = r5.d
                if (r7 != 0) goto L67
                goto L6f
            L67:
                java.util.UUID r7 = java.util.UUID.randomUUID()
                java.lang.String r0 = r7.toString()
            L6f:
                r5.b = r0
                boolean r7 = r5.d
                if (r7 != 0) goto L7a
                java.lang.String r6 = java.lang.String.valueOf(r8)
                goto L84
            L7a:
                com.facebook.FacebookContentProvider$a r7 = com.facebook.FacebookContentProvider.b
                java.lang.String r8 = com.facebook.r.g()
                java.lang.String r6 = r7.a(r8, r6, r0)
            L84:
                r5.a = r6
                return
            L87:
                com.facebook.n r6 = new com.facebook.n
                java.lang.String r7 = "Cannot share media without a bitmap or Uri set"
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.b0.a.<init>(java.util.UUID, android.graphics.Bitmap, android.net.Uri):void");
        }

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.a;
        }

        public final Bitmap c() {
            return this.f;
        }

        public final UUID d() {
            return this.e;
        }

        public final Uri e() {
            return this.f598g;
        }

        public final boolean f() {
            return this.d;
        }

        public final boolean g() {
            return this.c;
        }
    }

    static {
        String name = b0.class.getName();
        l.y.c.i.d(name, "NativeAppCallAttachmentStore::class.java.name");
        a = name;
    }

    private b0() {
    }

    public static final void a(Collection<a> collection) {
        File fileG;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (b == null) {
            b();
        }
        f();
        ArrayList<File> arrayList = new ArrayList();
        try {
            for (a aVar : collection) {
                if (aVar.f() && (fileG = g(aVar.d(), aVar.a(), true)) != null) {
                    arrayList.add(fileG);
                    if (aVar.c() != null) {
                        c.k(aVar.c(), fileG);
                    } else if (aVar.e() != null) {
                        c.l(aVar.e(), aVar.g(), fileG);
                    }
                }
            }
        } catch (IOException e) {
            Log.e(a, "Got unexpected exception:" + e);
            for (File file : arrayList) {
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
            }
            throw new com.facebook.n(e);
        }
    }

    public static final void b() {
        h0.p(h());
    }

    public static final void c(UUID uuid) {
        l.y.c.i.e(uuid, "callId");
        File fileI = i(uuid, false);
        if (fileI != null) {
            h0.p(fileI);
        }
    }

    public static final a d(UUID uuid, Bitmap bitmap) {
        l.y.c.i.e(uuid, "callId");
        l.y.c.i.e(bitmap, "attachmentBitmap");
        return new a(uuid, bitmap, null);
    }

    public static final a e(UUID uuid, Uri uri) {
        l.y.c.i.e(uuid, "callId");
        l.y.c.i.e(uri, "attachmentUri");
        return new a(uuid, null, uri);
    }

    public static final File f() {
        File fileH = h();
        if (fileH != null) {
            fileH.mkdirs();
        }
        return fileH;
    }

    public static final File g(UUID uuid, String str, boolean z) {
        l.y.c.i.e(uuid, "callId");
        File fileI = i(uuid, z);
        if (fileI == null) {
            return null;
        }
        try {
            return new File(fileI, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static final synchronized File h() {
        if (b == null) {
            b = new File(com.facebook.r.f().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
        }
        return b;
    }

    public static final File i(UUID uuid, boolean z) {
        l.y.c.i.e(uuid, "callId");
        if (b == null) {
            return null;
        }
        File file = new File(b, uuid.toString());
        if (z && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static final File j(UUID uuid, String str) {
        if (h0.Y(str) || uuid == null) {
            throw new FileNotFoundException();
        }
        try {
            return g(uuid, str, false);
        } catch (IOException unused) {
            throw new FileNotFoundException();
        }
    }

    private final void k(Bitmap bitmap, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        } finally {
            h0.i(fileOutputStream);
        }
    }

    private final void l(Uri uri, boolean z, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            h0.o(!z ? new FileInputStream(uri.getPath()) : com.facebook.r.f().getContentResolver().openInputStream(uri), fileOutputStream);
        } finally {
            h0.i(fileOutputStream);
        }
    }
}

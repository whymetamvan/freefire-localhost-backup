package com.facebook.j0.t;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.facebook.r;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l.d0.q;
import l.y.c.i;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {
    public static final d f = new d();
    private static final HashMap<String, Method> a = new HashMap<>();
    private static final HashMap<String, Class<?>> b = new HashMap<>();
    private static final String c = r.f().getPackageName();
    private static final SharedPreferences d = r.f().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
    private static final SharedPreferences e = r.f().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    private d() {
    }

    public static final Object a(Context context, IBinder iBinder) {
        if (com.facebook.internal.m0.i.a.d(d.class)) {
            return null;
        }
        try {
            i.e(context, "context");
            return f.n(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, d.class);
            return null;
        }
    }

    public static final void b() {
        SharedPreferences.Editor editorPutLong;
        if (com.facebook.internal.m0.i.a.d(d.class)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = d;
            long j2 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j2 == 0) {
                editorPutLong = sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis);
            } else if (jCurrentTimeMillis - j2 <= 604800) {
                return;
            } else {
                editorPutLong = sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis);
            }
            editorPutLong.apply();
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, d.class);
        }
    }

    private final ArrayList<String> c(ArrayList<String> arrayList) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return null;
        }
        try {
            ArrayList<String> arrayList2 = new ArrayList<>();
            SharedPreferences.Editor editorEdit = e.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                try {
                    JSONObject jSONObject = new JSONObject(next);
                    String string = jSONObject.getString("productId");
                    long j2 = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j2 / 1000) <= 86400 && !i.a(e.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList2.add(next);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList2;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
            return null;
        }
    }

    private final Class<?> d(Context context, String str) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return null;
        }
        try {
            HashMap<String, Class<?>> map = b;
            Class<?> clsLoadClass = map.get(str);
            if (clsLoadClass != null) {
                return clsLoadClass;
            }
            try {
                clsLoadClass = context.getClassLoader().loadClass(str);
                i.d(clsLoadClass, "classObj");
                map.put(str, clsLoadClass);
                return clsLoadClass;
            } catch (ClassNotFoundException unused) {
                return clsLoadClass;
            }
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.reflect.Method e(java.lang.Class<?> r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            boolean r1 = com.facebook.internal.m0.i.a.d(r12)
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.util.HashMap<java.lang.String, java.lang.reflect.Method> r1 = com.facebook.j0.t.d.a     // Catch: java.lang.Throwable -> Lb5
            java.lang.Object r3 = r1.get(r14)     // Catch: java.lang.Throwable -> Lb5
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch: java.lang.Throwable -> Lb5
            if (r3 == 0) goto L15
            return r3
        L15:
            int r4 = r14.hashCode()     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r5 = 4
            r6 = 2
            java.lang.String r7 = "Integer.TYPE"
            r8 = 3
            r9 = 0
            r10 = 1
            switch(r4) {
                case -1801122596: goto L81;
                case -1450694211: goto L6b;
                case -1123215065: goto L5c;
                case -594356707: goto L3f;
                case -573310373: goto L25;
                default: goto L23;
            }
        L23:
            goto L99
        L25:
            java.lang.String r4 = "getSkuDetails"
            boolean r4 = r14.equals(r4)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            if (r4 == 0) goto L99
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            l.y.c.i.d(r5, r7)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r9] = r5     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r10] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r6] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Class<android.os.Bundle> r0 = android.os.Bundle.class
            r4[r8] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            goto L9a
        L3f:
            java.lang.String r4 = "getPurchaseHistory"
            boolean r4 = r14.equals(r4)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            if (r4 == 0) goto L99
            r4 = 5
            java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            l.y.c.i.d(r11, r7)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r9] = r11     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r10] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r6] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r8] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Class<android.os.Bundle> r0 = android.os.Bundle.class
            r4[r5] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            goto L9a
        L5c:
            java.lang.String r0 = "asInterface"
            boolean r0 = r14.equals(r0)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            if (r0 == 0) goto L99
            java.lang.Class[] r4 = new java.lang.Class[r10]     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Class<android.os.IBinder> r0 = android.os.IBinder.class
            r4[r9] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            goto L9a
        L6b:
            java.lang.String r4 = "isBillingSupported"
            boolean r4 = r14.equals(r4)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            if (r4 == 0) goto L99
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            l.y.c.i.d(r5, r7)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r9] = r5     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r10] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r6] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            goto L9a
        L81:
            java.lang.String r4 = "getPurchases"
            boolean r4 = r14.equals(r4)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            if (r4 == 0) goto L99
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            l.y.c.i.d(r5, r7)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r9] = r5     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r10] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r6] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r4[r8] = r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            goto L9a
        L99:
            r4 = r2
        L9a:
            if (r4 != 0) goto La5
            java.lang.Class[] r0 = new java.lang.Class[r10]     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            r0[r9] = r2     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.reflect.Method r13 = r13.getDeclaredMethod(r14, r0)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            goto Lb0
        La5:
            int r0 = r4.length     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r4, r0)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.Class[] r0 = (java.lang.Class[]) r0     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
            java.lang.reflect.Method r13 = r13.getDeclaredMethod(r14, r0)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
        Lb0:
            r3 = r13
            r1.put(r14, r3)     // Catch: java.lang.NoSuchMethodException -> Lb4 java.lang.Throwable -> Lb5
        Lb4:
            return r3
        Lb5:
            r13 = move-exception
            com.facebook.internal.m0.i.a.b(r13, r12)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.t.d.e(java.lang.Class, java.lang.String):java.lang.reflect.Method");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.ArrayList<java.lang.String> f(android.content.Context r17, java.lang.Object r18, java.lang.String r19) {
        /*
            r16 = this;
            boolean r0 = com.facebook.internal.m0.i.a.d(r16)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La2
            r0.<init>()     // Catch: java.lang.Throwable -> La2
            boolean r2 = r16.o(r17, r18, r19)     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto La1
            r2 = 0
            r3 = r1
            r4 = 0
            r5 = 0
        L17:
            r6 = 5
            java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> La2
            r6 = 6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> La2
            r12[r2] = r6     // Catch: java.lang.Throwable -> La2
            java.lang.String r6 = com.facebook.j0.t.d.c     // Catch: java.lang.Throwable -> La2
            r13 = 1
            r12[r13] = r6     // Catch: java.lang.Throwable -> La2
            r6 = 2
            r12[r6] = r19     // Catch: java.lang.Throwable -> La2
            r6 = 3
            r12[r6] = r3     // Catch: java.lang.Throwable -> La2
            r3 = 4
            android.os.Bundle r6 = new android.os.Bundle     // Catch: java.lang.Throwable -> La2
            r6.<init>()     // Catch: java.lang.Throwable -> La2
            r12[r3] = r6     // Catch: java.lang.Throwable -> La2
            java.lang.String r9 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r10 = "getPurchaseHistory"
            r7 = r16
            r8 = r17
            r11 = r18
            java.lang.Object r3 = r7.n(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> La2
            if (r3 == 0) goto L98
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La2
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch: java.lang.Throwable -> La2
            java.lang.String r10 = "RESPONSE_CODE"
            int r10 = r3.getInt(r10)     // Catch: java.lang.Throwable -> La2
            if (r10 != 0) goto L98
            java.lang.String r10 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r10 = r3.getStringArrayList(r10)     // Catch: java.lang.Throwable -> La2
            if (r10 == 0) goto L98
            java.lang.String r11 = "purchaseDetails.getStrin…SE_DATA_LIST) ?: continue"
            l.y.c.i.d(r10, r11)     // Catch: java.lang.Throwable -> La2
            java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> La2
        L66:
            boolean r11 = r10.hasNext()     // Catch: java.lang.Throwable -> La2
            if (r11 == 0) goto L91
            java.lang.Object r11 = r10.next()     // Catch: java.lang.Throwable -> La2
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> La2
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8e java.lang.Throwable -> La2
            r12.<init>(r11)     // Catch: org.json.JSONException -> L8e java.lang.Throwable -> La2
            java.lang.String r14 = "purchaseTime"
            long r14 = r12.getLong(r14)     // Catch: org.json.JSONException -> L8e java.lang.Throwable -> La2
            long r14 = r14 / r8
            long r14 = r6 - r14
            r12 = 1200(0x4b0, float:1.682E-42)
            long r8 = (long) r12     // Catch: org.json.JSONException -> L8e java.lang.Throwable -> La2
            int r12 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r12 <= 0) goto L89
            r5 = 1
            goto L91
        L89:
            r0.add(r11)     // Catch: org.json.JSONException -> L8e java.lang.Throwable -> La2
            int r4 = r4 + 1
        L8e:
            r8 = 1000(0x3e8, double:4.94E-321)
            goto L66
        L91:
            java.lang.String r6 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r3 = r3.getString(r6)     // Catch: java.lang.Throwable -> La2
            goto L99
        L98:
            r3 = r1
        L99:
            r6 = 30
            if (r4 >= r6) goto La1
            if (r3 == 0) goto La1
            if (r5 == 0) goto L17
        La1:
            return r0
        La2:
            r0 = move-exception
            r2 = r16
            com.facebook.internal.m0.i.a.b(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.t.d.f(android.content.Context, java.lang.Object, java.lang.String):java.util.ArrayList");
    }

    public static final ArrayList<String> g(Context context, Object obj) {
        d dVar;
        Class<?> clsD;
        if (com.facebook.internal.m0.i.a.d(d.class)) {
            return null;
        }
        try {
            i.e(context, "context");
            ArrayList<String> arrayList = new ArrayList<>();
            return (obj == null || (clsD = (dVar = f).d(context, "com.android.vending.billing.IInAppBillingService")) == null || dVar.e(clsD, "getPurchaseHistory") == null) ? arrayList : dVar.c(dVar.f(context, obj, "inapp"));
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, d.class);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.ArrayList<java.lang.String> h(android.content.Context r13, java.lang.Object r14, java.lang.String r15) {
        /*
            r12 = this;
            boolean r0 = com.facebook.internal.m0.i.a.d(r12)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L63
            r0.<init>()     // Catch: java.lang.Throwable -> L63
            if (r14 != 0) goto L10
            return r0
        L10:
            boolean r2 = r12.o(r13, r14, r15)     // Catch: java.lang.Throwable -> L63
            if (r2 == 0) goto L62
            r2 = 0
            r3 = r1
            r4 = 0
        L19:
            r5 = 4
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L63
            r5 = 3
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L63
            r11[r2] = r6     // Catch: java.lang.Throwable -> L63
            r6 = 1
            java.lang.String r7 = com.facebook.j0.t.d.c     // Catch: java.lang.Throwable -> L63
            r11[r6] = r7     // Catch: java.lang.Throwable -> L63
            r6 = 2
            r11[r6] = r15     // Catch: java.lang.Throwable -> L63
            r11[r5] = r3     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r9 = "getPurchases"
            r6 = r12
            r7 = r13
            r10 = r14
            java.lang.Object r3 = r6.n(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L63
            if (r3 == 0) goto L5b
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = "RESPONSE_CODE"
            int r5 = r3.getInt(r5)     // Catch: java.lang.Throwable -> L63
            if (r5 != 0) goto L5b
            java.lang.String r5 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r5 = r3.getStringArrayList(r5)     // Catch: java.lang.Throwable -> L63
            if (r5 == 0) goto L62
            int r6 = r5.size()     // Catch: java.lang.Throwable -> L63
            int r4 = r4 + r6
            r0.addAll(r5)     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r3 = r3.getString(r5)     // Catch: java.lang.Throwable -> L63
            goto L5c
        L5b:
            r3 = r1
        L5c:
            r5 = 30
            if (r4 >= r5) goto L62
            if (r3 != 0) goto L19
        L62:
            return r0
        L63:
            r13 = move-exception
            com.facebook.internal.m0.i.a.b(r13, r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.j0.t.d.h(android.content.Context, java.lang.Object, java.lang.String):java.util.ArrayList");
    }

    public static final ArrayList<String> i(Context context, Object obj) {
        if (com.facebook.internal.m0.i.a.d(d.class)) {
            return null;
        }
        try {
            i.e(context, "context");
            d dVar = f;
            return dVar.c(dVar.h(context, obj, "inapp"));
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, d.class);
            return null;
        }
    }

    public static final ArrayList<String> j(Context context, Object obj) {
        if (com.facebook.internal.m0.i.a.d(d.class)) {
            return null;
        }
        try {
            i.e(context, "context");
            d dVar = f;
            return dVar.c(dVar.h(context, obj, "subs"));
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, d.class);
            return null;
        }
    }

    public static final Map<String, String> k(Context context, ArrayList<String> arrayList, Object obj, boolean z) {
        if (com.facebook.internal.m0.i.a.d(d.class)) {
            return null;
        }
        try {
            i.e(context, "context");
            i.e(arrayList, "skuList");
            Map<String, String> mapP = f.p(arrayList);
            ArrayList<String> arrayList2 = new ArrayList<>();
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!mapP.containsKey(next)) {
                    arrayList2.add(next);
                }
            }
            mapP.putAll(f.l(context, arrayList2, obj, z));
            return mapP;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, d.class);
            return null;
        }
    }

    private final Map<String, String> l(Context context, ArrayList<String> arrayList, Object obj, boolean z) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return null;
        }
        try {
            Map<String, String> linkedHashMap = new LinkedHashMap<>();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                Object[] objArr = new Object[4];
                objArr[0] = 3;
                objArr[1] = c;
                objArr[2] = z ? "subs" : "inapp";
                objArr[3] = bundle;
                Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, objArr);
                if (objN != null) {
                    Bundle bundle2 = (Bundle) objN;
                    if (bundle2.getInt("RESPONSE_CODE") == 0) {
                        ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                String str = arrayList.get(i2);
                                i.d(str, "skuList[i]");
                                String str2 = stringArrayList.get(i2);
                                i.d(str2, "skuDetailsList[i]");
                                linkedHashMap.put(str, str2);
                            }
                        }
                        q(linkedHashMap);
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
            return null;
        }
    }

    private final Object n(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodE;
        if (com.facebook.internal.m0.i.a.d(this)) {
            return null;
        }
        try {
            Class<?> clsD = d(context, str);
            if (clsD != null && (methodE = e(clsD, str2)) != null) {
                if (obj != null) {
                    obj = clsD.cast(obj);
                }
                try {
                    return methodE.invoke(obj, Arrays.copyOf(objArr, objArr.length));
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
            return null;
        }
    }

    private final boolean o(Context context, Object obj, String str) {
        if (com.facebook.internal.m0.i.a.d(this) || obj == null) {
            return false;
        }
        try {
            Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, c, str});
            if (objN != null) {
                return ((Integer) objN).intValue() == 0;
            }
            return false;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
            return false;
        }
    }

    private final Map<String, String> p(ArrayList<String> arrayList) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                String string = d.getString(next, null);
                if (string != null) {
                    List listI0 = q.i0(string, new String[]{";"}, false, 2, 2, null);
                    if (jCurrentTimeMillis - Long.parseLong((String) listI0.get(0)) < 43200) {
                        i.d(next, "sku");
                        linkedHashMap.put(next, listI0.get(1));
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
            return null;
        }
    }

    private final void q(Map<String, String> map) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = d.edit();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                editorEdit.putString(entry.getKey(), jCurrentTimeMillis + ';' + entry.getValue());
            }
            editorEdit.apply();
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
        }
    }

    public final boolean m(String str) {
        if (com.facebook.internal.m0.i.a.d(this)) {
            return false;
        }
        try {
            i.e(str, "skuDetail");
            try {
                String strOptString = new JSONObject(str).optString("freeTrialPeriod");
                if (strOptString != null) {
                    return strOptString.length() > 0;
                }
                return false;
            } catch (JSONException unused) {
                return false;
            }
        } catch (Throwable th) {
            com.facebook.internal.m0.i.a.b(th, this);
            return false;
        }
    }
}

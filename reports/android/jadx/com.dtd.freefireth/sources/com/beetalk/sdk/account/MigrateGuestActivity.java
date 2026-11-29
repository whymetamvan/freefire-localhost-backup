package com.beetalk.sdk.account;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.UriPermission;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.FF.voiceengine.FFVoiceConst;
import com.beetalk.sdk.g;
import com.beetalk.sdk.x.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MigrateGuestActivity extends Activity {
    private int a = 0;

    private boolean a() {
        String strF = f();
        if (strF == null) {
            strF = Uri.parse("content://com.android.externalstorage.documents/document/primary:com.garena.msdk").toString();
        }
        com.beetalk.sdk.x.a.a("checkSAFPermission: guest: " + strF, new Object[0]);
        for (UriPermission uriPermission : getContentResolver().getPersistedUriPermissions()) {
            com.beetalk.sdk.x.a.a("checkSAFPermission: " + uriPermission.getUri().toString(), new Object[0]);
            if (uriPermission.getUri().toString().equals(strF) && uriPermission.isReadPermission() && uriPermission.isWritePermission()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0190 A[Catch: IOException -> 0x015f, TRY_ENTER, TRY_LEAVE, TryCatch #16 {IOException -> 0x015f, blocks: (B:85:0x0190, B:70:0x015b), top: B:119:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(android.net.Uri r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.account.MigrateGuestActivity.b(android.net.Uri):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(android.net.Uri r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.account.MigrateGuestActivity.c(android.net.Uri):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:?, code lost:
    
        throw r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        throw r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005a, code lost:
    
        if (r8 != null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        r0.a("application/dat", e());
        com.beetalk.sdk.x.a.c("guestFile does not exist.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        r0 = getContentResolver().openFileDescriptor(r8.d(), "rwt").getFileDescriptor();
        r3 = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(r0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008e, code lost:
    
        r4 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0093, code lost:
    
        r5 = r3.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0097, code lost:
    
        if (r5 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0099, code lost:
    
        r4.append(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009d, code lost:
    
        r4 = n(r4.toString());
        r5 = com.beetalk.sdk.t.a.s().g();
        r6 = com.beetalk.sdk.t.a.s().d();
        r4.remove(r5);
        r4.remove(r6);
        r5 = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(r0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ca, code lost:
    
        r5.write(h(r4));
        r5.flush();
        com.beetalk.sdk.x.a.a("doResetGuest success", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00db, code lost:
    
        k(0, r12.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e2, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e6, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e7, code lost:
    
        com.beetalk.sdk.x.a.b(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f3, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f4, code lost:
    
        r7 = r3;
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f7, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f8, code lost:
    
        r7 = r5;
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fd, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ff, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0100, code lost:
    
        r7 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0102, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0103, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0104, code lost:
    
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0107, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0108, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0109, code lost:
    
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010b, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010c, code lost:
    
        l("reset IO: " + r12.getMessage());
        r12.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0127, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012b, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012c, code lost:
    
        com.beetalk.sdk.x.a.b(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012f, code lost:
    
        if (r7 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0131, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0135, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0136, code lost:
    
        com.beetalk.sdk.x.a.b(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013a, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013b, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013d, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013e, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013f, code lost:
    
        l("reset: " + r12.getMessage());
        com.beetalk.sdk.x.a.b(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015a, code lost:
    
        if (r7 != null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015c, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0160, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0161, code lost:
    
        com.beetalk.sdk.x.a.b(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0164, code lost:
    
        if (r5 != null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0166, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0169, code lost:
    
        if (r2 == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016b, code lost:
    
        j(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x016e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x016f, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0170, code lost:
    
        if (r7 != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0172, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0176, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0177, code lost:
    
        com.beetalk.sdk.x.a.b(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017a, code lost:
    
        if (r5 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x017c, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0180, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0181, code lost:
    
        com.beetalk.sdk.x.a.b(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0185, code lost:
    
        throw r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0166 A[Catch: IOException -> 0x0135, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x0135, blocks: (B:75:0x0166, B:60:0x0131), top: B:94:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(android.net.Uri r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.beetalk.sdk.account.MigrateGuestActivity.d(android.net.Uri):void");
    }

    private String e() {
        Integer numC = d.c(g.s());
        if (numC.intValue() == -1 || numC.intValue() == 100006) {
            return "guest.dat";
        }
        return "guest" + d.c(g.s()) + ".dat";
    }

    private String f() {
        return getPreferences(0).getString("last_guest_uri", null);
    }

    public static Intent g() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse("content://com.android.externalstorage.documents/document/primary:com.garena.msdk"));
        return intent;
    }

    private String h(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("guest_account_info", new JSONObject(map));
        } catch (JSONException e) {
            com.beetalk.sdk.x.a.b(e);
        }
        return jSONObject.toString();
    }

    private void i() {
        try {
            startActivityForResult(g(), FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        } catch (ActivityNotFoundException e) {
            l("request: " + e.getMessage());
            finish();
        }
    }

    private void j(int i2) {
        k(i2, null);
    }

    private void k(int i2, String str) {
        Intent intent = new Intent();
        intent.putExtra("KEY_SAF_PERMISSION_RET", i2);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("KEY_SAF_REQ_URI", str);
        }
        com.beetalk.sdk.x.a.a("@MigrateGuestActivity.setActivityResult: " + i2, new Object[0]);
        setResult(-1, intent);
    }

    private void l(String str) {
        Intent intent = new Intent();
        intent.putExtra("KEY_SAF_PERMISSION_RET", 3);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("KEY_SAF_EXCEPTION", str);
        }
        com.beetalk.sdk.x.a.a("@MigrateGuestActivity.setExceptionResult: " + str, new Object[0]);
        setResult(-1, intent);
    }

    private void m(String str) {
        getPreferences(0).edit().putString("last_guest_uri", str).commit();
    }

    private Map<String, String> n(String str) throws JSONException {
        HashMap map = new HashMap();
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str).getJSONObject("guest_account_info");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            } catch (JSONException e) {
                com.beetalk.sdk.x.a.b(e);
            }
        }
        return map;
    }

    private void o() throws Throwable {
        Uri uri = Uri.parse(f());
        com.beetalk.sdk.x.a.a("workWithPermission: " + uri.toString(), new Object[0]);
        int i2 = this.a;
        if (i2 == 1001) {
            c(uri);
            return;
        }
        if (i2 == 2001 || i2 == 3001) {
            b(uri);
        } else {
            if (i2 != 4001) {
                return;
            }
            d(uri);
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) throws Throwable {
        super.onActivityResult(i2, i3, intent);
        if (1000 == i2 && i3 == -1 && intent != null) {
            Uri data = intent.getData();
            if (data != null) {
                getContentResolver().takePersistableUriPermission(data, (intent.getFlags() & 1) | 2);
                m(data.toString());
                o();
                finish();
            }
            com.beetalk.sdk.x.a.c("treeUri is null", new Object[0]);
        } else {
            com.beetalk.sdk.x.a.c("onActivityResult do not grant SAF permission from user", new Object[0]);
        }
        j(2);
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            this.a = intent.getIntExtra("RequestCode", 0);
        }
        if (this.a == 0) {
            l("onCreate no intent");
        } else {
            if (!a()) {
                int i2 = this.a;
                if (i2 != 3001 && i2 != 4001) {
                    i();
                    return;
                } else {
                    j(2);
                    finish();
                    return;
                }
            }
            o();
        }
        finish();
    }
}
